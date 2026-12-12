package com.footballedge.demo;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
class AnalysisServiceTest {
 @Test void summarizesHistoricalFixtures(){
 var repo=mock(FixtureRepository.class);
 var cutoff=LocalDate.of(2026,1,3);
 when(repo.findByPlayedOnBeforeOrderByPlayedOnAsc(cutoff)).thenReturn(List.of(new Fixture("A","B",cutoff.minusDays(1),2,1),new Fixture("C","D",cutoff.minusDays(2),0,0)));
 var result=new AnalysisService(repo).summarize(cutoff);
 assertEquals(2,result.matches());assertEquals(1.5,result.averageGoals(),0.001);assertEquals(1,result.bothTeamsScored());
 verify(repo).findByPlayedOnBeforeOrderByPlayedOnAsc(cutoff);
 }
 @Test void emptyHistoryReturnsZero(){
 var repo=mock(FixtureRepository.class);var cutoff=LocalDate.of(2025,1,1);
 when(repo.findByPlayedOnBeforeOrderByPlayedOnAsc(cutoff)).thenReturn(List.of());
 assertEquals(new AnalysisService.Summary(0,0,0),new AnalysisService(repo).summarize(cutoff));
 }
}