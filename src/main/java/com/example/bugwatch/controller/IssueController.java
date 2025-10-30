package com.example.bugwatch.controller;

import com.example.bugwatch.dto.CreateIssueDto;
import com.example.bugwatch.dto.IssueResponse;
import com.example.bugwatch.dto.UpdateIssueDto;
import com.example.bugwatch.service.IssueService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/issues")
public class IssueController {
  private final IssueService service;
  public IssueController(IssueService service){ this.service = service; }

  @GetMapping("/{id}")
  public IssueResponse get(@PathVariable Long id){
    return IssueResponse.from(service.getById(id));
  }

  @GetMapping
  public Page<IssueResponse> list(@RequestParam(defaultValue="") String q,
                                  @PageableDefault(size=20) Pageable pageable){
    return service.search(q, pageable).map(IssueResponse::from);
  }

  @PostMapping
  public ResponseEntity<IssueResponse> create(@RequestBody @Valid CreateIssueDto dto){
    var created = service.create(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(IssueResponse.from(created));
  }

  @PatchMapping("/{id}")
  public IssueResponse update(@PathVariable Long id, @RequestBody @Valid UpdateIssueDto dto){
    return IssueResponse.from(service.update(id, dto));
  }
}
