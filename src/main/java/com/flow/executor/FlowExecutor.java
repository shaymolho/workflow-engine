package com.flow.executor;

import com.flow.model.Flow;
import com.flow.model.FlowResult;
import com.flow.model.FlowStep;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class FlowExecutor {
    private final StepHandlerRegistry registry;

    public FlowExecutor(StepHandlerRegistry registry) {
        this.registry = registry;
    }

    public FlowResult execute(Flow flow, Map<String, Object> initialVars) throws Exception {
        ExecutionContext ctx = new ExecutionContext(initialVars);
        String currentStepId = flow.getEntry();

        while (currentStepId != null) {
            FlowStep step = flow.getSteps().get(currentStepId);
            if (step == null) throw new IllegalStateException("Step not found: " + currentStepId);
            currentStepId = registry.dispatch(step, ctx);
        }

        return ctx.toResult();
    }
}
