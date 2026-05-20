package com.flow.controller;

import com.flow.executor.FlowExecutor;
import com.flow.model.Flow;
import com.flow.model.FlowResult;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/flows")
public class FlowController {
    private final FlowExecutor executor;

    public FlowController(FlowExecutor executor) {
        this.executor = executor;
    }

    @PostMapping("/execute")
    public FlowResult execute(@RequestBody ExecuteFlowRequest request) throws Exception {
        Map<String, Object> vars = request.getVariables() != null ? request.getVariables() : Map.of();
        return executor.execute(request.getFlow(), vars);
    }




    @PostMapping
    public Flow save(@RequestBody Flow flow) {
        // TODO: delegate to FlowService.save(flow) — persist to DB, return saved entity
        throw new UnsupportedOperationException("not implemented");
    }

    @GetMapping("/{id}")
    public Flow get(@PathVariable String id) {
        // TODO: delegate to FlowService.get(id) — load from DB, throw NotFoundException if missing
        throw new UnsupportedOperationException("not implemented");
    }

    @PostMapping("/{id}/execute")
    public FlowResult executeById(@PathVariable String id,
                                  @RequestBody(required = false) Map<String, Object> variables) throws Exception {
        // TODO: load flow via FlowService.get(id), then delegate to executor.execute(flow, variables)
        throw new UnsupportedOperationException("not implemented");
    }
}
