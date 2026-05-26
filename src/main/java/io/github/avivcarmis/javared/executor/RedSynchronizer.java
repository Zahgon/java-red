package io.github.avivcarmis.javared.executor;

import io.github.avivcarmis.javared.future.RedFuture;
import io.github.avivcarmis.javared.future.RedFutureOf;

/**
 * A class to implement execution of a Red Synchronizer which receive INPUT typed
 * inputs and returns OUTPUT typed outputs
 *
 * @param <INPUT>  type of the input of the execution
 * @param <OUTPUT> type of the output of the execution
 */
abstract public class RedSynchronizer<INPUT, OUTPUT> extends BaseRedSynchronizer {

    // Public
    /**
     * Receive an input and executes it, returns a {@link RedFutureOf}
     * of the execution output.
     *
     * @param input input to execute
     * @return {@link RedFutureOf} of the execution output
     */
    public RedFutureOf<OUTPUT> execute(INPUT input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Private
    /**
     * Implements the execution flow of the Synchronizer
     * @param input input to handle
     * @return the result producing the output of the execution
     * @throws Throwable to enable throwable catching
     */
    abstract protected Result<OUTPUT> handle(INPUT input) throws Throwable;
}
