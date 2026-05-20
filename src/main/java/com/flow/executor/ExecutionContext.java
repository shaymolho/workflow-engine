package com.flow.executor;

import com.flow.model.ExitStatus;
import com.flow.model.FlowResult;

import java.util.*;

public class ExecutionContext {
    private final Map<String, Object> variables;
    private final List<String> output = new ArrayList<>();
    private ExitStatus exitStatus;

    public ExecutionContext(Map<String, Object> initialVars) {
        this.variables = new LinkedHashMap<>(initialVars);
    }

    public void set(String name, Object value) { variables.put(name, value); }

    public Object get(String name) { return variables.get(name); }

    public void addOutput(String line) { output.add(line); }

    public void setExitStatus(ExitStatus status) { this.exitStatus = status; }

    // Resolves ${varName} references; returns the string as-is if no match
    public String resolve(String template) {
        if (template == null) return null;
        // TODO: support multi-variable templates like "Hello ${name}, you are ${age}"
        if (template.startsWith("${") && template.endsWith("}")) {
            String varName = template.substring(2, template.length() - 1);
            Object val = variables.get(varName);
            return val != null ? val.toString() : template;
        }
        return template;
    }

    public FlowResult toResult() {
        return new FlowResult(
            exitStatus != null ? exitStatus : ExitStatus.SUCCESS,
            Collections.unmodifiableList(output),
            Collections.unmodifiableMap(variables)
        );
    }
}
