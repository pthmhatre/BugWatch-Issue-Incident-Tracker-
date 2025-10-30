package com.example.bugwatch.service;

import com.example.bugwatch.entity.Issue;
import com.example.bugwatch.repository.IssueRepository;
import com.example.bugwatch.dto.CreateIssueDto;
import com.example.bugwatch.dto.UpdateIssueDto;
import jakarta.validation.Valid;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class IssueService {
  private final IssueRepository repo;
  public IssueService(IssueRepository repo){ this.repo = repo; }

  @Cacheable(value="issue", key="#id")
  public Issue getById(Long id){
    return repo.findById(id).orElseThrow(() -> new RuntimeException("Issue not found: " + id));
  }

  public Page<Issue> search(String q, Pageable pageable){
    return repo.search(q, pageable);
  }

  @Transactional
  public Issue create(@Valid CreateIssueDto dto){
    Issue i = new Issue();
    i.setTitle(dto.title());
    i.setDescription(dto.description());
    return repo.save(i);
  }

  @Transactional
  public Issue update(Long id, @Valid UpdateIssueDto dto){
    Issue i = getById(id);
    if(dto.title()!=null) i.setTitle(dto.title());
    if(dto.description()!=null) i.setDescription(dto.description());
    if(dto.status()!=null) i.setStatus(dto.status());
    i.setUpdatedAt(Instant.now());
    return repo.save(i);
  }
}
