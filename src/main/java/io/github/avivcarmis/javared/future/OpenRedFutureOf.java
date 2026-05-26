package io.github.avivcarmis.javared.future;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import io.github.avivcarmis.javared.future.callbacks.Callback;
import io.github.avivcarmis.javared.future.callbacks.EmptyCallback;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/**
 * An implementation of {@link RedFutureOf}, which represents the settable side of the typed future.
 * A future of this type may be resolved or failed, as well as attach with callbacks.
 *
 * @param <T> the type of the future value
 */
public class OpenRedFutureOf<T> extends BaseOpenRedFuture<T> implements RedFutureOf<T> {

    // Fields
    /**
     * the resulted value of the future
     */
    private final AtomicReference<T> _value;

    // Constructors
    @SuppressWarnings("WeakerAccess")
    protected OpenRedFutureOf() {
        _value = new AtomicReference<>(null);
    }

    // Public
    /**
     * Resolves the future, marking it successfully completed.
     * As result of this method invocation, all registered success and finally callbacks
     * will be invoked.
     * If the future is already completed, a warning will be logged. @see {@link #resolve(Object, boolean)}
     *
     * @param value the value to resolve the future with
     */
    public void resolve(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolves the future, marking it successfully completed.
     * As result of this method invocation, all registered success and finally callbacks
     * will be invoked.
     * If the future is already completed, this call will be ignored.
     *
     * @param value the value to resolve the future with
     */
    public void tryResolve(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells the current open future to follow the given future status.
     * When the given future will be resolved or failed, the current future will respectively
     * be directly resolved or failed by the same thread.
     * If the given future is already resolved or failed, the current future will respectively
     * be directly resolved or failed by the current thread.
     * Note that if the future is already completed when trying to follow the given future status,
     * a warning will be logged and the second completion invocation will be ignored.
     * Thus, trying to follow more than one future is illegal.
     *
     * @param future future to follow
     */
    public void follow(RedFutureOf<T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells the current open future to follow the given future status.
     * When the given future will be resolved or failed, the current future will respectively
     * queued to be resolved or failed with the given executor.
     * If the given future is already resolved or failed, the current future will respectively
     * be queued to be resolved or failed with the given executor.
     * Note that if the future is already completed when trying to follow the given future status,
     * a warning will be logged and the second completion invocation will be ignored.
     * Thus, trying to follow more than one future is illegal.
     *
     * @param executor to execute the completion of this future
     * @param future   future to follow
     */
    public void follow(Executor executor, RedFutureOf<T> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells the current open future to follow the given future status.
     * When the given future will be resolved or failed, the current future will respectively
     * be directly resolved or failed by the same thread.
     * If the given future is already resolved or failed, the current future will respectively
     * be directly resolved or failed by the current thread.
     * Note that if the future is already completed when trying to follow the given future status,
     * a warning will be logged and the second completion invocation will be ignored.
     * Thus, trying to follow more than one future is illegal.
     *
     * @param listenableFuture future to follow
     */
    public void follow(ListenableFuture<T> listenableFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Tells the current open future to follow the given future status.
     * When the given future will be resolved or failed, the current future will respectively
     * queued to be resolved or failed with the given executor.
     * If the given future is already resolved or failed, the current future will respectively
     * be queued to be resolved or failed with the given executor.
     * Note that if the future is already completed when trying to follow the given future status,
     * a warning will be logged and the second completion invocation will be ignored.
     * Thus, trying to follow more than one future is illegal.
     *
     * @param executor           to execute the completion of this future
     * @param listenableFuture   future to follow
     */
    public void follow(Executor executor, ListenableFuture<T> listenableFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addSuccessCallback(Callback<T> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addSuccessCallback(Executor executor, Callback<T> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T tryGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T waitAndGet() throws ExecutionException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T waitAndGet(long timeout, TimeUnit unit) throws ExecutionException, InterruptedException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addSuccessCallback(EmptyCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addSuccessCallback(Executor executor, EmptyCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addFailureCallback(Callback<Throwable> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addFailureCallback(Executor executor, Callback<Throwable> callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addFinallyCallback(EmptyCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedFutureOf<T> addFinallyCallback(Executor executor, EmptyCallback callback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
