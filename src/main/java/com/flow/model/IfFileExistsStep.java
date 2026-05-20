package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IfFileExistsStep implements FlowStep {
    private String id;
    private String path;
    private String onExists;
    private String onNotExists;

    @Override
    public StepType getStepType() { return StepType.IF_FILE_EXISTS; }
}
