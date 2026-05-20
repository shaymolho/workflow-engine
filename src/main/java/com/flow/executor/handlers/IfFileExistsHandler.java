package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.IfFileExistsStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;

@Component
public class IfFileExistsHandler implements StepHandler<IfFileExistsStep> {
    @Override public StepType getStepType() { return StepType.IF_FILE_EXISTS; }

    @Override
    public String execute(IfFileExistsStep step, ExecutionContext ctx) {
        String path = ctx.resolve(step.getPath());
        return Files.exists(Path.of(path)) ? step.getOnExists() : step.getOnNotExists();
    }
}
