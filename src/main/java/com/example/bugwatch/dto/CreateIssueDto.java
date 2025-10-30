package com.example.bugwatch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateIssueDto(
  @NotBlank @Size(max=140) String title,
  @NotBlank @Size(max=4000) String description
) {}
