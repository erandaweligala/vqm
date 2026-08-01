package com.adl.et.telco.dte.epc.vqm.external.adaptor;

import com.adl.et.telco.dte.epc.vqm.application.exception.AsyncExecutorException;
import com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.core.task.TaskExecutor;

import java.lang.reflect.Field;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AsyncAdaptorTest {
    @Mock
    private ExecutorService executorService;
    @Mock
    private TaskExecutor executor;

    private AsyncAdaptorInterface asyncAdaptor;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
        asyncAdaptor = new AsyncAdaptor(executor);
        setPrivateField(asyncAdaptor,"defaultTimeOut",1000L);
    }

   /* @Test
    void runAll_SuccessfulExecution() throws AsyncExecutorException {
        *//*Runnable task1 = mock(Runnable.class);
        Runnable task2 = mock(Runnable.class);

        asyncAdaptor.runAll(5000L, task1, task2);

        verify(executor, times(2)).execute(any());*//*
    }*/
    @Test
    void runAll_ExecutionException() {
        Runnable task1 = mock(Runnable.class);
        Runnable task2 = mock(Runnable.class);

        // Mock ExecutorService to return a future that throws ExecutionException upon get()
        when(executorService.submit(any(Runnable.class))).thenAnswer(invocation -> {
            Runnable runnable = invocation.getArgument(0);
            Future<?> future = mock(Future.class);
            doThrow(new ExecutionException("Simulated execution exception", null)).when(future).get();
            return future;
        });

        // Assert that AsyncExecutorException is thrown when ExecutionException occurs
        assertThrows(AsyncExecutorException.class, () -> {
            asyncAdaptor.runAll(1000L, task1, task2);
        });
    }

    @Test
    void runAll_TimeoutException() {
        Runnable task1 = mock(Runnable.class);
        Runnable task2 = mock(Runnable.class);

        assertThrows(AsyncExecutorException.class, () -> {
            asyncAdaptor.runAll(1000L, task1, task2);
        });
    }

    @Test
    void runAsync_SuccessfulExecution() {
        Runnable task = mock(Runnable.class);

        asyncAdaptor.runAsync(task);

        verify(executor, times(1)).execute(task);
    }

   /* @Test
    void supplyAll_SuccessfulExecution() throws AsyncExecutorException {
        Supplier<String> task1 = () -> "Result 1";
        Supplier<Integer> task2 = () -> 10;

        CompletableFuture<Object>[] futures = asyncAdaptor.supplyAll(5000L, task1, task2);

        assertAll(
                () -> verify(executor, times(2)).execute(any()),
                () -> {
                    for (CompletableFuture<Object> future : futures) {
                        future.join();
                    }
                }
        );
    }*/

    @Test
    void supplyAll_TimeoutException() {
        Supplier<String> task1 = () -> {
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Result 1";
        };

        Supplier<Integer> task2 = () -> 10;

        assertThrows(AsyncExecutorException.class, () -> {
            asyncAdaptor.supplyAll(1000L, task1, task2);
        });
    }

    private void setPrivateField(Object targetObject, String fieldName, Object valueToSetOnThisField) {
        try {
            Field f = targetObject.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            f.set(targetObject, valueToSetOnThisField);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
