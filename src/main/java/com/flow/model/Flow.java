package com.flow.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flow {
    private String id;
    private String entry;
    private Map<String, FlowStep> steps;
}
