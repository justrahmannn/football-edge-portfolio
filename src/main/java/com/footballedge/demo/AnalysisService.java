package com.footballedge.demo;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
@Service
public class AnalysisService {
 private final FixtureRepository repository;
 public AnalysisService(FixtureRepository repository){this.repository=repository;}
 public record Summary(long matches,double averageGoals,long bothTeamsScored){}
 public Summary summarize(LocalDate cutoff){
 var fixtures=repository.findByPlayedOnBeforeOrderByPlayedOnAsc(cutoff);
 return new Summary(fixtures.size(),fixtures.stream().mapToInt(f->f.getHomeGoals()+f.getAwayGoals()).average().orElse(0),fixtures.stream().filter(f->f.getHomeGoals()>0 && f.getAwayGoals()>0).count());
 }
}