package com.flow.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
    @JsonSubTypes.Type(value = SetVariableStep.class,  name = "set_variable"),
    @JsonSubTypes.Type(value = CallServiceStep.class,  name = "call_service"),
    @JsonSubTypes.Type(value = ReadFileStep.class,     name = "read_file"),
    @JsonSubTypes.Type(value = PrintStep.class,        name = "print"),
    @JsonSubTypes.Type(value = IfEqualsStep.class,     name = "if_equals"),
    @JsonSubTypes.Type(value = IfFileExistsStep.class, name = "if_file_exists"),
    @JsonSubTypes.Type(value = ExitStep.class,         name = "exit"),
})
public interface FlowStep {
    String getId();

    @JsonIgnore
    StepType getStepType();
}
