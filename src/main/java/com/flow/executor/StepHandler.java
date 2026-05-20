package com.flow.executor;

import com.flow.model.FlowStep;
import com.flow.model.StepType;

public interface StepHandler<T extends FlowStep> {
    StepType getStepType();
    // Returns the id of the next step, or null to stop execution
    String execute(T step, ExecutionContext ctx) throws Exception;
}
