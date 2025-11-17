package com.sheemab.websocket.realtime_fleet_tracking.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AssignmentService {


    // driverId -> set of assigned userIds
    private final Map<Long, Set<Long>> assignments = new ConcurrentHashMap<>();


    public void assignDriverToUser(Long driverId, Long userId) {
        assignments.computeIfAbsent(driverId, k -> Collections.newSetFromMap(new ConcurrentHashMap<>())).add(userId);
    }


    public void unassignDriverFromUser(Long driverId, Long userId) {
        Set<Long> set = assignments.get(driverId);
        if (set != null) set.remove(userId);
    }


    public Set<Long> getAssignedUsers(Long driverId) {
        return assignments.getOrDefault(driverId, Collections.emptySet());
    }


    public void clearAll() { assignments.clear(); }

    @PostConstruct
    public void init() {
        assignDriverToUser(77L, 101L);
        System.out.println("Assigned driver 77 to user 101");
    }
}
