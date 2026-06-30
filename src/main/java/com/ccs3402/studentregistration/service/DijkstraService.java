package com.ccs3402.studentregistration.service;

import com.ccs3402.studentregistration.entity.Location;
import com.ccs3402.studentregistration.entity.Route;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

@Service
public class DijkstraService {

    public PathResult findShortestPath(List<Location> locations, List<Route> routes, Long startId, Long destinationId) {
        Map<Long, String> locationNameMap = new LinkedHashMap<>();
        Set<Long> nodeIds = new HashSet<>();
        for (Location location : locations) {
            locationNameMap.put(location.getLocationId(), location.getLocationName());
            nodeIds.add(location.getLocationId());
        }

        Map<Long, List<Edge>> graph = new HashMap<>();
        for (Long nodeId : nodeIds) {
            graph.put(nodeId, new ArrayList<>());
        }

        for (Route route : routes) {
            if (route.getFromLocationId() == null || route.getToLocationId() == null || route.getDistanceKm() == null) {
                continue;
            }
            graph.computeIfAbsent(route.getFromLocationId(), key -> new ArrayList<>())
                    .add(new Edge(route.getToLocationId(), route.getDistanceKm(), route.getRouteId()));

            // Drone routes are treated as bidirectional flight corridors for the demo.
            graph.computeIfAbsent(route.getToLocationId(), key -> new ArrayList<>())
                    .add(new Edge(route.getFromLocationId(), route.getDistanceKm(), route.getRouteId()));
        }

        Map<Long, Double> distance = new HashMap<>();
        Map<Long, Long> previous = new HashMap<>();
        for (Long nodeId : nodeIds) {
            distance.put(nodeId, Double.POSITIVE_INFINITY);
        }
        distance.put(startId, 0.0);

        PriorityQueue<NodeDistance> queue = new PriorityQueue<>(Comparator.comparingDouble(NodeDistance::getDistance));
        queue.add(new NodeDistance(startId, 0.0));

        while (!queue.isEmpty()) {
            NodeDistance current = queue.poll();
            Long currentId = current.getNodeId();

            if (current.getDistance() > distance.getOrDefault(currentId, Double.POSITIVE_INFINITY)) {
                continue;
            }

            if (currentId.equals(destinationId)) {
                break;
            }

            for (Edge edge : graph.getOrDefault(currentId, Collections.emptyList())) {
                double newDistance = distance.getOrDefault(currentId, Double.POSITIVE_INFINITY) + edge.getWeight();
                if (newDistance < distance.getOrDefault(edge.getToNodeId(), Double.POSITIVE_INFINITY)) {
                    distance.put(edge.getToNodeId(), newDistance);
                    previous.put(edge.getToNodeId(), currentId);
                    queue.add(new NodeDistance(edge.getToNodeId(), newDistance));
                }
            }
        }

        if (!distance.containsKey(destinationId) || Double.isInfinite(distance.get(destinationId))) {
            return new PathResult(false, 0.0, Collections.emptyList(), Collections.emptyList(), locationNameMap);
        }

        List<Long> pathIds = new ArrayList<>();
        Long current = destinationId;
        while (current != null) {
            pathIds.add(current);
            current = previous.get(current);
        }
        Collections.reverse(pathIds);

        List<String> pathNames = new ArrayList<>();
        for (Long id : pathIds) {
            pathNames.add(locationNameMap.getOrDefault(id, "Location " + id));
        }

        return new PathResult(true, distance.get(destinationId), pathIds, pathNames, locationNameMap);
    }

    private static class Edge {
        private final Long toNodeId;
        private final double weight;
        private final Long routeId;

        Edge(Long toNodeId, double weight, Long routeId) {
            this.toNodeId = toNodeId;
            this.weight = weight;
            this.routeId = routeId;
        }

        public Long getToNodeId() {
            return toNodeId;
        }

        public double getWeight() {
            return weight;
        }

        public Long getRouteId() {
            return routeId;
        }
    }

    private static class NodeDistance {
        private final Long nodeId;
        private final double distance;

        NodeDistance(Long nodeId, double distance) {
            this.nodeId = nodeId;
            this.distance = distance;
        }

        public Long getNodeId() {
            return nodeId;
        }

        public double getDistance() {
            return distance;
        }
    }

    public static class PathResult {
        private final boolean reachable;
        private final double totalDistance;
        private final List<Long> pathIds;
        private final List<String> pathNames;
        private final Map<Long, String> locationNameMap;

        public PathResult(boolean reachable, double totalDistance, List<Long> pathIds, List<String> pathNames, Map<Long, String> locationNameMap) {
            this.reachable = reachable;
            this.totalDistance = totalDistance;
            this.pathIds = pathIds;
            this.pathNames = pathNames;
            this.locationNameMap = locationNameMap;
        }

        public boolean isReachable() {
            return reachable;
        }

        public double getTotalDistance() {
            return totalDistance;
        }

        public List<Long> getPathIds() {
            return pathIds;
        }

        public List<String> getPathNames() {
            return pathNames;
        }

        public Map<Long, String> getLocationNameMap() {
            return locationNameMap;
        }

        public String getPathText() {
            if (pathNames == null || pathNames.isEmpty()) {
                return "No available path";
            }
            return String.join(" -> ", pathNames);
        }
    }
}
