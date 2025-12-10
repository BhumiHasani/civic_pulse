package com.civicpulse.dto;

import java.time.LocalDateTime;

public class AdminDtos {
    public record AssignRequest(Long officerId, String priority, LocalDateTime resolutionDeadline) {}
    public record AssignResponse(Long complaintId, String status) {}
}
