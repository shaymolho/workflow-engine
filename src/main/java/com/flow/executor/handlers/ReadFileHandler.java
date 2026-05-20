package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.ReadFileStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

@Component
public class ReadFileHandler implements StepHandler<ReadFileStep> {
    @Override public StepType getStepType() { return StepType.READ_FILE; }

    @Override
    public String execute(ReadFileStep step, ExecutionContext ctx) throws Exception {
        String path = ctx.resolve(step.getPath());
        // TODO: read file at path as UTF-8 string
        String content = "TODO: content of " + path;
        ctx.set(step.getStoreAs(), content);
        return step.getNext();
    }
}
