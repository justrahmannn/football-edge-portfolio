package com.footballedge.demo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class DemoIntegrationTest {
 @Autowired MockMvc mvc;
 @Test void cutoffExcludesSameDayAndFutureFixtures() throws Exception {
 mvc.perform(get("/api/demo/summary").param("before","2026-01-03")).andExpect(status().isOk()).andExpect(jsonPath("$.matches").value(2)).andExpect(jsonPath("$.averageGoals").value(1.5)).andExpect(jsonPath("$.bothTeamsScored").value(1));
 }
 @Test void listsSyntheticFixtures() throws Exception {
 mvc.perform(get("/api/demo/fixtures")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(3));
 }
}