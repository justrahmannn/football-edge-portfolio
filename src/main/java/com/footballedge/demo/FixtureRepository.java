package com.footballedge.demo;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FixtureRepository extends JpaRepository<Fixture,Long> {
 List<Fixture> findByPlayedOnBeforeOrderByPlayedOnAsc(LocalDate cutoff);
}