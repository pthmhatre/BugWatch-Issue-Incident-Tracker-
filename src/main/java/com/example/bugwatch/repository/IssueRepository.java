package com.example.bugwatch.repository;

import com.example.bugwatch.entity.Issue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IssueRepository extends JpaRepository<Issue, Long> {
  @Query("select i from Issue i where lower(i.title) like lower(concat('%', :q, '%'))")
  Page<Issue> search(@Param("q") String q, Pageable pageable);
}
