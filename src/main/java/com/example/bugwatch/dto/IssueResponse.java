package com.example.bugwatch.dto;

import com.example.bugwatch.entity.Issue;
import java.time.Instant;

public record IssueResponse(Long id, String title, String description, String status,
                            Instant createdAt, Instant updatedAt) {
  public static IssueResponse from(Issue i){
    return new IssueResponse(i.getId(), i.getTitle(), i.getDescription(),
      i.getStatus().name(), i.getCreatedAt(), i.getUpdatedAt());
  }
}
