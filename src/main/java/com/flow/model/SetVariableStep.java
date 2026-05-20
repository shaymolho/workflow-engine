package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SetVariableStep implements FlowStep {
    private String id;
    private String name;
    private String value;
    private String next;

    @Override
    public StepType getStepType() { return StepType.SET_VARIABLE; }
}
