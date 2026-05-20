package com.flow;

import com.flow.executor.FlowExecutor;
import com.flow.model.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class FlowExecutorSpringTest {
    @Autowired
    private FlowExecutor executor;

    @Test
    void activeUserFlowExitsSuccessAndPrintsMessage() throws Exception {
        Map<String, FlowStep> steps = new LinkedHashMap<>();
        steps.put("set_status", new SetVariableStep("set_status", "status", "active",  "check"));
        steps.put("check",      new IfEqualsStep   ("check", "${status}", "active",    "ok", "not_ok"));
        steps.put("ok",         new PrintStep      ("ok", "User is active!",            "done"));
        steps.put("not_ok",     new PrintStep      ("not_ok", "User is inactive.",      "done"));
        steps.put("done",       new ExitStep       ("done", ExitStatus.SUCCESS, null));

        FlowResult result = executor.execute(new Flow("demo", "set_status", steps), Map.of());

        assertEquals(ExitStatus.SUCCESS,         result.getStatus());
        assertEquals(List.of("User is active!"), result.getOutput());
        assertEquals("active",                   result.getVariables().get("status"));
    }
}
