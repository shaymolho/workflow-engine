package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.SetVariableStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

@Component
public class SetVariableHandler implements StepHandler<SetVariableStep> {
    @Override public StepType getStepType() { return StepType.SET_VARIABLE; }

    @Override
    public String execute(SetVariableStep step, ExecutionContext ctx) {
        ctx.set(step.getName(), ctx.resolve(step.getValue()));
        return step.getNext();
    }
}
