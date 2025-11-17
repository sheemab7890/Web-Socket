package com.sheemab.websocket.realtime_fleet_tracking.controller;

import com.sheemab.websocket.realtime_fleet_tracking.dto.DriverLocationEvent;
import com.sheemab.websocket.realtime_fleet_tracking.dto.DriverLocationUpdate;
import com.sheemab.websocket.realtime_fleet_tracking.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class WebSocketLocationController {


    private final Logger log = LoggerFactory.getLogger(WebSocketLocationController.class);
    private final SimpMessagingTemplate messagingTemplate;
    private final AssignmentService assignmentService;


    /**
     * Frontend drivers send their location to /app/driver/location
     */
    @MessageMapping("/driver/location")
    public void handleDriverLocation(@Payload DriverLocationEvent event) {
        if (event == null || event.getDriverId() == null) {
            log.warn("Ignoring invalid driver location payload: {}", event);
            return;
        }


        log.debug("Received location from driver {}: {}/{}", event.getDriverId(), event.getLatitude(), event.getLongitude());


// 1) Broadcast to assigned users
        var assignedUsers = assignmentService.getAssignedUsers(event.getDriverId());
        if (!assignedUsers.isEmpty()) {
            var update = DriverLocationUpdate.of(event);
            for (Long userId : assignedUsers) {
                var destination = "/topic/user/" + userId + "/driver/" + event.getDriverId();
                messagingTemplate.convertAndSend(destination, update);
                log.debug("Sent location to {}", destination);
            }
        }


// 2) Also publish to driver topic (for driver-specific clients or monitoring)
        var driverDestination = "/topic/driver/" + event.getDriverId();
        messagingTemplate.convertAndSend(driverDestination, DriverLocationUpdate.of(event));


    }
}
