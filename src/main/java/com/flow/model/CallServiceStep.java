package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CallServiceStep implements FlowStep {
    private String id;
    private String url;
    private String method;
    private Map<String, String> headers;
    private Map<String, String> query;
    private String body;
    private String storeAs;
    private String next;

    @Override
    public StepType getStepType() { return StepType.CALL_SERVICE; }
}
