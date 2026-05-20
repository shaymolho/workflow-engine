package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.PrintStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

@Component
public class PrintHandler implements StepHandler<PrintStep> {
    @Override public StepType getStepType() { return StepType.PRINT; }

    @Override
    public String execute(PrintStep step, ExecutionContext ctx) {
        ctx.addOutput(ctx.resolve(step.getValue()));
        return step.getNext();
    }
}
