package com.footballedge.demo;
import java.time.LocalDate;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.format.annotation.DateTimeFormat;
@RestController
@RequestMapping("/api/demo")
public class DemoController {
 private final FixtureRepository repository;
 private final AnalysisService service;
 public DemoController(FixtureRepository repository,AnalysisService service){this.repository=repository;this.service=service;}
 @GetMapping("/fixtures") public List<Fixture> fixtures(){return repository.findAll(org.springframework.data.domain.Sort.by("playedOn","id"));}
 @GetMapping("/summary") public AnalysisService.Summary summary(@RequestParam("before") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate before){return service.summarize(before);}
}