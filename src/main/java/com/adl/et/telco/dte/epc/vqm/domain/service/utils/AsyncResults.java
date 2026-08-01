package com.adl.et.telco.dte.epc.vqm.domain.service.utils;

import com.adl.et.telco.dte.epc.vqm.application.exception.AsyncExecutorException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * Reads the value out of a future that has already been awaited by
 * {@link com.adl.et.telco.dte.epc.vqm.domain.boundary.AsyncAdaptorInterface#supplyAll}.
 *
 * <p>{@code supplyAll} blocks on {@code allOf(...).get(timeout)} before it hands the futures back, so every
 * future is complete by the time a service reads it and this call never blocks. The handling below therefore
 * covers the theoretically-possible rather than the expected: an interrupt restores the thread's interrupt
 * flag before failing, and an execution failure is reported with its original cause attached instead of the
 * {@link ExecutionException} wrapper.</p>
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AsyncResults {

    /**
     * Read the result of an already completed future.
     *
     * @param future future returned by {@code supplyAll}
     * @param <T>    type the caller expects the supplier to have produced
     * @return the value produced by the supplier
     */
    @SuppressWarnings("unchecked")
    public static <T> T resultOf(CompletableFuture<Object> future) {
        try {
            return (T) future.get();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new AsyncExecutorException(ex);
        } catch (ExecutionException ex) {
            throw new AsyncExecutorException(ex.getCause() != null ? ex.getCause() : ex);
        }
    }
}
