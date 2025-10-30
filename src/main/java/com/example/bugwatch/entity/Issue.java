package com.example.bugwatch.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "issues")
public class Issue {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 140)
  private String title;

  @Column(nullable = false, length = 4000)
  private String description;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private Status status = Status.OPEN;

  @Column(nullable = false)
  private Instant createdAt = Instant.now();

  @Column(nullable = false)
  private Instant updatedAt = Instant.now();

  @Version
  private long version;

  public enum Status { OPEN, IN_PROGRESS, RESOLVED, CLOSED }

  // getters and setters
  public Long getId(){ return id; }
  public void setId(Long id){ this.id = id; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public String getDescription(){ return description; }
  public void setDescription(String description){ this.description = description; }
  public Status getStatus(){ return status; }
  public void setStatus(Status status){ this.status = status; }
  public Instant getCreatedAt(){ return createdAt; }
  public void setCreatedAt(Instant createdAt){ this.createdAt = createdAt; }
  public Instant getUpdatedAt(){ return updatedAt; }
  public void setUpdatedAt(Instant updatedAt){ this.updatedAt = updatedAt; }
  public long getVersion(){ return version; }
  public void setVersion(long version){ this.version = version; }
}
