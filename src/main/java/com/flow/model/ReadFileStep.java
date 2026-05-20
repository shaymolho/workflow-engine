package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReadFileStep implements FlowStep {
    private String id;
    private String path;
    private String storeAs;
    private String next;

    @Override
    public StepType getStepType() { return StepType.READ_FILE; }
}
