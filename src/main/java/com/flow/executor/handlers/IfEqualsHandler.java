package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.IfEqualsStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

@Component
public class IfEqualsHandler implements StepHandler<IfEqualsStep> {
    @Override public StepType getStepType() { return StepType.IF_EQUALS; }

    @Override
    public String execute(IfEqualsStep step, ExecutionContext ctx) {
        String left = ctx.resolve(step.getLeft());
        String right = ctx.resolve(step.getRight());
        return left.equals(right) ? step.getOnTrue() : step.getOnFalse();
    }
}
