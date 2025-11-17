package com.sheemab.websocket.realtime_fleet_tracking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DriverLocationUpdate {
    private String eventType;
    private DriverLocationEvent data;


    public static DriverLocationUpdate of(DriverLocationEvent e) {
        return new DriverLocationUpdate("LOCATION_UPDATE", e);
    }
}
