package com.example.bugwatch.dto;

import com.example.bugwatch.entity.Issue.Status;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Size;

public record UpdateIssueDto(
  @Nullable @Size(max=140) String title,
  @Nullable @Size(max=4000) String description,
  @Nullable Status status
) {}
