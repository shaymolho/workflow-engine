package com.flow.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.flow.executor.FlowExecutor;
import com.flow.model.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FlowController.class)
class FlowControllerTest {
    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;
    @MockBean
    FlowExecutor executor;

    @Test
    void execute_validFlow_returns200WithResult() throws Exception {
        FlowResult result = new FlowResult(ExitStatus.SUCCESS, List.of("User is active!"), Map.of("status", "active"));
        when(executor.execute(any(), any())).thenReturn(result);

        Map<String, FlowStep> steps = new LinkedHashMap<>();
        steps.put("s1", new SetVariableStep("s1", "status", "active", "done"));
        steps.put("done", new ExitStep("done", ExitStatus.SUCCESS, null));
        ExecuteFlowRequest request = new ExecuteFlowRequest(new Flow("test", "s1", steps), Map.of());
        System.out.println(objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(request));

        mockMvc.perform(post("/api/flows/execute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.output[0]").value("User is active!"))
                .andExpect(jsonPath("$.variables.status").value("active"));
    }

    @Test
    void activeUserFlowExitsSuccessAndPrintsMessage() throws Exception {
        FlowResult result = new FlowResult(ExitStatus.SUCCESS, List.of("User is active!"), Map.of("status", "active"));
        when(executor.execute(any(), any())).thenReturn(result);

        Map<String, FlowStep> steps = new LinkedHashMap<>();
        steps.put("set_status", new SetVariableStep("set_status", "status", "active", "check"));
        steps.put("check", new IfEqualsStep("check", "${status}", "active", "ok", "not_ok"));
        steps.put("ok", new PrintStep("ok", "User is active!", "done"));
        steps.put("not_ok", new PrintStep("not_ok", "User is inactive.", "done"));
        steps.put("done", new ExitStep("done", ExitStatus.SUCCESS, null));
        ExecuteFlowRequest request = new ExecuteFlowRequest(new Flow("demo", "set_status", steps), Map.of());
        System.out.println(objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(request));

        mockMvc.perform(post("/api/flows/execute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.output[0]").value("User is active!"))
                .andExpect(jsonPath("$.variables.status").value("active"));
    }

    @Test
    void weatherFlow_hotWeather_setsDestinationBeachAndSucceeds() throws Exception {
        FlowResult result = new FlowResult(ExitStatus.SUCCESS, List.of(),
                Map.of("weather", "hot", "destination", "beach"));
        when(executor.execute(any(), any())).thenReturn(result);

        ExecuteFlowRequest request = new ExecuteFlowRequest(weatherFlow(), Map.of());
        System.out.println(objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(request));

        mockMvc.perform(post("/api/flows/execute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"))
                .andExpect(jsonPath("$.variables.destination").value("beach"));
    }

    @Test
    void weatherFlow_coldWeather_printsTooColAndFails() throws Exception {
        FlowResult result = new FlowResult(ExitStatus.FAILURE, List.of("too cold"),
                Map.of("weather", "cold"));
        when(executor.execute(any(), any())).thenReturn(result);

        mockMvc.perform(post("/api/flows/execute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new ExecuteFlowRequest(weatherFlow(), Map.of()))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("FAILURE"))
                .andExpect(jsonPath("$.output[0]").value("too cold"));
    }

    private Flow weatherFlow() {
        Map<String, FlowStep> steps = new LinkedHashMap<>();
        steps.put("start", new CallServiceStep("start", "https://api.weather.com/current", "GET", null, null, null, "weather", "weather_result"));
        steps.put("weather_result", new IfEqualsStep("weather_result", "${weather}", "hot", "hot", "not_hot"));
        steps.put("hot", new SetVariableStep("hot", "destination", "beach", "exit_success"));
        steps.put("not_hot", new PrintStep("not_hot", "too cold", "exit_failure"));
        steps.put("exit_success", new ExitStep("exit_success", ExitStatus.SUCCESS, null));
        steps.put("exit_failure", new ExitStep("exit_failure", ExitStatus.FAILURE, null));
        return new Flow("weather-check", "a", steps);
    }

    @Test
    void execute_unknownStepType_returns400() throws Exception {
        when(executor.execute(any(), any()))
                .thenThrow(new IllegalStateException("No handler registered for: UNKNOWN"));

        Map<String, FlowStep> steps = Map.of("done", new ExitStep("done", ExitStatus.FAILURE, null));
        ExecuteFlowRequest request = new ExecuteFlowRequest(new Flow("test", "done", steps), null);

        mockMvc.perform(post("/api/flows/execute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("No handler registered for: UNKNOWN"));
    }

    @Test
    void execute_unexpectedError_returns500() throws Exception {
        when(executor.execute(any(), any()))
                .thenThrow(new RuntimeException("unexpected failure"));

        Map<String, FlowStep> steps = Map.of("done", new ExitStep("done", ExitStatus.SUCCESS, null));
        ExecuteFlowRequest request = new ExecuteFlowRequest(new Flow("test", "done", steps), null);

        mockMvc.perform(post("/api/flows/execute")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("unexpected failure"));
    }
}
