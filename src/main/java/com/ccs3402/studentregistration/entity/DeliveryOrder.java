package com.ccs3402.studentregistration.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "DRONE_DELIVERY")
public class DeliveryOrder {

    @Id
    @Column(name = "DELIVERY_ID")
    private Long deliveryId;

    @Column(name = "START_LOCATION_ID")
    private Long startLocationId;

    @Column(name = "DESTINATION_LOCATION_ID")
    private Long destinationLocationId;

    @Column(name = "PACKAGE_NAME")
    private String packageName;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "REQUEST_DATE")
    private Date requestDate;

    public DeliveryOrder() {
    }

    public Long getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Long deliveryId) {
        this.deliveryId = deliveryId;
    }

    public Long getStartLocationId() {
        return startLocationId;
    }

    public void setStartLocationId(Long startLocationId) {
        this.startLocationId = startLocationId;
    }

    public Long getDestinationLocationId() {
        return destinationLocationId;
    }

    public void setDestinationLocationId(Long destinationLocationId) {
        this.destinationLocationId = destinationLocationId;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }
}
