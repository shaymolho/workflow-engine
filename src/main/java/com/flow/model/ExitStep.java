package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExitStep implements FlowStep {
    private String id;
    private ExitStatus status;
    private String message;

    @Override
    public StepType getStepType() { return StepType.EXIT; }
}
