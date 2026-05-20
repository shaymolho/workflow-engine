package com.flow.executor;

import com.flow.model.FlowStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class StepHandlerRegistry {
    private final Map<StepType, StepHandler<?>> byType;

    public StepHandlerRegistry(List<StepHandler<?>> handlers) {
        this.byType = handlers.stream()
            .collect(Collectors.toUnmodifiableMap(StepHandler::getStepType, h -> h));
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    public String dispatch(FlowStep step, ExecutionContext ctx) throws Exception {
        StepHandler handler = byType.get(step.getStepType());
        if (handler == null) throw new IllegalStateException("No handler registered for: " + step.getStepType());
        return handler.execute(step, ctx);
    }
}
