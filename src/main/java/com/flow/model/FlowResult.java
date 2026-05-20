package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@AllArgsConstructor
public class FlowResult {
    private ExitStatus status;
    private List<String> output;
    private Map<String, Object> variables;
}
