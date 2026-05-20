package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.ExitStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

@Component
public class ExitHandler implements StepHandler<ExitStep> {
    @Override public StepType getStepType() { return StepType.EXIT; }

    @Override
    public String execute(ExitStep step, ExecutionContext ctx) {
        ctx.setExitStatus(step.getStatus());
        return null; // signals the executor to stop
    }
}
