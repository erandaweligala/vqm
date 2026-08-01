package com.adl.et.telco.dte.epc.vqm.util;

import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import lombok.SneakyThrows;
import org.mockito.invocation.InvocationOnMock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.task.TaskExecutor;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;

public class AsyncTestAdaptor implements AsyncAdaptorInterface {
    @Autowired
    TaskExecutor executor;

    @Override
    public void runAll(Long timeOut,Runnable... tasks) {
        Arrays.stream(tasks).forEach(Runnable::run);
    }

    @Override
    public void runAsync(Runnable task) {
        task.run();
    }

    @Override
    @SneakyThrows
    public CompletableFuture<Object>[] supplyAll(Long timeOut,Supplier<?>... tasks) {
        doAnswer(
                (InvocationOnMock invocation) -> {
                    ((Runnable) invocation.getArguments()[0]).run();
                    return null;
                }
        ).when(executor).execute(any(Runnable.class));

        CompletableFuture<Object>[] completableFutures = Arrays.stream(tasks)
                .map(task -> CompletableFuture.supplyAsync(task, executor)).collect(Collectors.toList())
                .toArray(new CompletableFuture[]{});

        try {
            CompletableFuture.allOf(completableFutures).get();
            return completableFutures;
        } catch (ExecutionException | InterruptedException e) {

            throw e.getCause();
        }
    }


}
