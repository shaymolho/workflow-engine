package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IfEqualsStep implements FlowStep {
    private String id;
    private String left;
    private String right;
    private String onTrue;
    private String onFalse;

    @Override
    public StepType getStepType() { return StepType.IF_EQUALS; }
}
