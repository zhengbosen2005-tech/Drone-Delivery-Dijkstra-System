package com.ccs3402.studentregistration.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "DRONE_ROUTE")
public class Route {

    @Id
    @Column(name = "ROUTE_ID")
    private Long routeId;

    @Column(name = "FROM_LOCATION_ID")
    private Long fromLocationId;

    @Column(name = "TO_LOCATION_ID")
    private Long toLocationId;

    @Column(name = "DISTANCE_KM")
    private Double distanceKm;

    @Column(name = "RISK_LEVEL")
    private String riskLevel;

    public Route() {
    }

    public Long getRouteId() {
        return routeId;
    }

    public void setRouteId(Long routeId) {
        this.routeId = routeId;
    }

    public Long getFromLocationId() {
        return fromLocationId;
    }

    public void setFromLocationId(Long fromLocationId) {
        this.fromLocationId = fromLocationId;
    }

    public Long getToLocationId() {
        return toLocationId;
    }

    public void setToLocationId(Long toLocationId) {
        this.toLocationId = toLocationId;
    }

    public Double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
}
