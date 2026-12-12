package com.footballedge.demo;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name="fixtures")
public class Fixture {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String homeTeam;
 private String awayTeam;
 private LocalDate playedOn;
 private int homeGoals;
 private int awayGoals;
 protected Fixture() {}
 public Fixture(String homeTeam,String awayTeam,LocalDate playedOn,int homeGoals,int awayGoals) {
 this.homeTeam=homeTeam;this.awayTeam=awayTeam;this.playedOn=playedOn;this.homeGoals=homeGoals;this.awayGoals=awayGoals;
 }
 public Long getId(){return id;}
 public String getHomeTeam(){return homeTeam;}
 public String getAwayTeam(){return awayTeam;}
 public LocalDate getPlayedOn(){return playedOn;}
 public int getHomeGoals(){return homeGoals;}
 public int getAwayGoals(){return awayGoals;}
}