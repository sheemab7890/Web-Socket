package com.sheemab.websocket.realtime_fleet_tracking.dto;

import lombok.Data;

@Data
public class DriverLocationEvent {
    private Long driverId;
    private Long userId; // required when driver is assigned to a user
    private Double latitude;
    private Double longitude;
    private Long timestamp;
}
