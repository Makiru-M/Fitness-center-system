package com.fitness.dto.manager;

import java.time.LocalDateTime;

public record ManagerVisitDto(
        Integer visitId,
        Integer clientId,
        String clientName,
        String hallName,
        LocalDateTime checkInTime,
        String itemName
) {}
