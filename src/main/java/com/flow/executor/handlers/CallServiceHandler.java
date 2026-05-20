package com.flow.executor.handlers;

import com.flow.executor.ExecutionContext;
import com.flow.executor.StepHandler;
import com.flow.model.CallServiceStep;
import com.flow.model.StepType;
import org.springframework.stereotype.Component;

@Component
public class CallServiceHandler implements StepHandler<CallServiceStep> {
    @Override public StepType getStepType() { return StepType.CALL_SERVICE; }

    @Override
    public String execute(CallServiceStep step, ExecutionContext ctx) throws Exception {
        String url = ctx.resolve(step.getUrl());
        String method = step.getMethod() != null ? step.getMethod() : "GET";
        // TODO: attach resolved headers and query params to the request
        // TODO: execute HTTP request (url, method, body)
        // TODO: if response Content-Type is application/json, parse into Map; otherwise store raw string
        String result = "TODO: response from " + method + " " + url;
        ctx.set(step.getStoreAs(), result);
        return step.getNext();
    }
}
