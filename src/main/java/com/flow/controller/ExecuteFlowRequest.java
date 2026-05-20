package com.flow.controller;

import com.flow.model.Flow;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExecuteFlowRequest {
    private Flow flow;
    private Map<String, Object> variables;
}
