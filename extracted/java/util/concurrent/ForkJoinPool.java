/*
 * DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
 *
 * This code is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 2 only, as
 * published by the Free Software Foundation.  Oracle designates this
 * particular file as subject to the "Classpath" exception as provided
 * by Oracle in the LICENSE file that accompanied this code.
 *
 * This code is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License
 * version 2 for more details (a copy is included in the LICENSE file that
 * accompanied this code).
 *
 * You should have received a copy of the GNU General Public License version
 * 2 along with this work; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin St, Fifth Floor, Boston, MA 02110-1301 USA.
 *
 * Please contact Oracle, 500 Oracle Parkway, Redwood Shores, CA 94065 USA
 * or visit www.oracle.com if you need additional information or have any
 * questions.
 */

/*
 * This file is available under and governed by the GNU General Public
 * License version 2 only, as published by the Free Software Foundation.
 * However, the following notice accompanied the original version of this
 * file:
 *
 * Written by Doug Lea with assistance from members of JCP JSR-166
 * Expert Group and released to the public domain, as explained at
 * http://creativecommons.org/publicdomain/zero/1.0/
 */


package java.util.concurrent;

import java.lang.Thread.UncaughtExceptionHandler;
import java.security.Permissions;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Predicate;

/**
 * An {@link java.util.concurrent.ExecutorService ExecutorService} for running {@link java.util.concurrent.ForkJoinTask ForkJoinTask}s.
 * A {@code ForkJoinPool} provides the entry point for submissions
 * from non-{@code ForkJoinTask} clients, as well as management and
 * monitoring operations.
 *
 * <p>A {@code ForkJoinPool} differs from other kinds of {@link java.util.concurrent.ExecutorService ExecutorService} mainly by virtue of employing
 * <em>work-stealing</em>: all threads in the pool attempt to find and
 * execute tasks submitted to the pool and/or created by other active
 * tasks (eventually blocking waiting for work if none exist). This
 * enables efficient processing when most tasks spawn other subtasks
 * (as do most {@code ForkJoinTask}s), as well as when many small
 * tasks are submitted to the pool from external clients.  Especially
 * when setting <em>asyncMode</em> to true in constructors, {@code
 * ForkJoinPool}s may also be appropriate for use with event-style
 * tasks that are never joined. All worker threads are initialized
 * with {@link java.lang.Thread#isDaemon Thread.isDaemon} set {@code true}.
 *
 * <p>A static {@link #commonPool()} is available and appropriate for
 * most applications. The common pool is used by any ForkJoinTask that
 * is not explicitly submitted to a specified pool. Using the common
 * pool normally reduces resource usage (its threads are slowly
 * reclaimed during periods of non-use, and reinstated upon subsequent
 * use).
 *
 * <p>For applications that require separate or custom pools, a {@code
 * ForkJoinPool} may be constructed with a given target parallelism
 * level; by default, equal to the number of available processors.
 * The pool attempts to maintain enough active (or available) threads
 * by dynamically adding, suspending, or resuming internal worker
 * threads, even if some tasks are stalled waiting to join others.
 * However, no such adjustments are guaranteed in the face of blocked
 * I/O or other unmanaged synchronization. The nested {@link java.util.concurrent.ForkJoinPool.ManagedBlocker ManagedBlocker} interface enables extension of the kinds of
 * synchronization accommodated. The default policies may be
 * overridden using a constructor with parameters corresponding to
 * those documented in class {@link java.util.concurrent.ThreadPoolExecutor ThreadPoolExecutor}.
 *
 * <p>In addition to execution and lifecycle control methods, this
 * class provides status check methods (for example
 * {@link #getStealCount}) that are intended to aid in developing,
 * tuning, and monitoring fork/join applications. Also, method
 * {@link #toString} returns indications of pool state in a
 * convenient form for informal monitoring.
 *
 * <p>As is the case with other ExecutorServices, there are three
 * main task execution methods summarized in the following table.
 * These are designed to be used primarily by clients not already
 * engaged in fork/join computations in the current pool.  The main
 * forms of these methods accept instances of {@code ForkJoinTask},
 * but overloaded forms also allow mixed execution of plain {@code
 * Runnable}- or {@code Callable}- based activities as well.  However,
 * tasks that are already executing in a pool should normally instead
 * use the within-computation forms listed in the table unless using
 * async event-style tasks that are not usually joined, in which case
 * there is little difference among choice of methods.
 *
 * <table class="plain">
 * <caption>Summary of task execution methods</caption>
 *  <tr>
 *    <td></td>
 *    <th scope="col"> Call from non-fork/join clients</th>
 *    <th scope="col"> Call from within fork/join computations</th>
 *  </tr>
 *  <tr>
 *    <th scope="row" style="text-align:left"> Arrange async execution</th>
 *    <td> {@link #execute(java.util.concurrent.ForkJoinTask)}</td>
 *    <td> {@link java.util.concurrent.ForkJoinTask#fork ForkJoinTask.fork}</td>
 *  </tr>
 *  <tr>
 *    <th scope="row" style="text-align:left"> Await and obtain result</th>
 *    <td> {@link #invoke(java.util.concurrent.ForkJoinTask)}</td>
 *    <td> {@link java.util.concurrent.ForkJoinTask#invoke ForkJoinTask.invoke}</td>
 *  </tr>
 *  <tr>
 *    <th scope="row" style="text-align:left"> Arrange exec and obtain Future</th>
 *    <td> {@link #submit(java.util.concurrent.ForkJoinTask)}</td>
 *    <td> {@link java.util.concurrent.ForkJoinTask#fork ForkJoinTask.fork} (ForkJoinTasks <em>are</em> Futures)</td>
 *  </tr>
 * </table>
 *
 * <p>The parameters used to construct the common pool may be controlled by
 * setting the following {@linkplain java.lang.System#getProperty system properties}:
 * <ul>
 * <li>{@code java.util.concurrent.ForkJoinPool.common.parallelism}
 * - the parallelism level, a non-negative integer
 * <li>{@code java.util.concurrent.ForkJoinPool.common.threadFactory}
 * - the class name of a {@link java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory ForkJoinWorkerThreadFactory}.
 * The {@linkplain java.lang.ClassLoader#getSystemClassLoader() system class loader}
 * is used to load this class.
 * <li>{@code java.util.concurrent.ForkJoinPool.common.exceptionHandler}
 * - the class name of a {@link java.lang.Thread.UncaughtExceptionHandler UncaughtExceptionHandler}.
 * The {@linkplain java.lang.ClassLoader#getSystemClassLoader() system class loader}
 * is used to load this class.
 * <li>{@code java.util.concurrent.ForkJoinPool.common.maximumSpares}
 * - the maximum number of allowed extra threads to maintain target
 * parallelism (default 256).
 * </ul>
 * If no thread factory is supplied via a system property, then the
 * common pool uses a factory that uses the system class loader as the
 * {@linkplain java.lang.Thread#getContextClassLoader() thread context class loader}.
 * In addition, if a {@link java.lang.SecurityManager SecurityManager} is present, then
 * the common pool uses a factory supplying threads that have no
 * {@link java.security.Permissions Permissions} enabled, and are not guaranteed to preserve
 * the values of {@link java.lang.ThreadLocal} variables across tasks.
 *
 * Upon any error in establishing these settings, default parameters
 * are used. It is possible to disable or limit the use of threads in
 * the common pool by setting the parallelism property to zero, and/or
 * using a factory that may return {@code null}. However doing so may
 * cause unjoined tasks to never be executed.
 *
 * @implNote This implementation restricts the maximum number of
 * running threads to 32767. Attempts to create pools with greater
 * than the maximum number result in {@code
 * IllegalArgumentException}. Also, this implementation rejects
 * submitted tasks (that is, by throwing {@link java.util.concurrent.RejectedExecutionException RejectedExecutionException}) only when the pool is shut down or
 * internal resources have been exhausted.
 *
 * @since 1.7
 * @author Doug Lea
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ForkJoinPool extends java.util.concurrent.AbstractExecutorService {

/**
 * Creates a {@code ForkJoinPool} with parallelism equal to {@link
 * java.lang.Runtime#availableProcessors}, using defaults for all
 * other parameters (see {@link #ForkJoinPool(int,java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory,java.lang.Thread.UncaughtExceptionHandler,boolean,int,int,int,java.util.function.Predicate,long,java.util.concurrent.TimeUnit)}).
 *
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 */

public ForkJoinPool() { throw new RuntimeException("Stub!"); }

/**
 * Creates a {@code ForkJoinPool} with the indicated parallelism
 * level, using defaults for all other parameters (see {@link
 * #ForkJoinPool(int,java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory,java.lang.Thread.UncaughtExceptionHandler,boolean,int,int,int,java.util.function.Predicate,long,java.util.concurrent.TimeUnit)}).
 *
 * @param parallelism the parallelism level
 * @throws java.lang.IllegalArgumentException if parallelism less than or
 *         equal to zero, or greater than implementation limit
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 */

public ForkJoinPool(int parallelism) { throw new RuntimeException("Stub!"); }

/**
 * Creates a {@code ForkJoinPool} with the given parameters (using
 * defaults for others -- see {@link #ForkJoinPool(int,java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory,java.lang.Thread.UncaughtExceptionHandler,boolean,int,int,int,java.util.function.Predicate,long,java.util.concurrent.TimeUnit)}).
 *
 * @param parallelism the parallelism level. For default value,
 * use {@link java.lang.Runtime#availableProcessors}.
 * @param factory the factory for creating new threads. For default value,
 * use {@link #defaultForkJoinWorkerThreadFactory}.
 * @param handler the handler for internal worker threads that
 * terminate due to unrecoverable errors encountered while executing
 * tasks. For default value, use {@code null}.
 * @param asyncMode if true,
 * establishes local first-in-first-out scheduling mode for forked
 * tasks that are never joined. This mode may be more appropriate
 * than default locally stack-based mode in applications in which
 * worker threads only process event-style asynchronous tasks.
 * For default value, use {@code false}.
 * @throws java.lang.IllegalArgumentException if parallelism less than or
 *         equal to zero, or greater than implementation limit
 * @throws java.lang.NullPointerException if the factory is null
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 */

public ForkJoinPool(int parallelism, java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory factory, java.lang.Thread.UncaughtExceptionHandler handler, boolean asyncMode) { throw new RuntimeException("Stub!"); }

/**
 * Creates a {@code ForkJoinPool} with the given parameters.
 *
 * @param parallelism the parallelism level. For default value,
 * use {@link java.lang.Runtime#availableProcessors}.
 *
 * @param factory the factory for creating new threads. For
 * default value, use {@link #defaultForkJoinWorkerThreadFactory}.
 *
 * @param handler the handler for internal worker threads that
 * terminate due to unrecoverable errors encountered while
 * executing tasks. For default value, use {@code null}.
 *
 * @param asyncMode if true, establishes local first-in-first-out
 * scheduling mode for forked tasks that are never joined. This
 * mode may be more appropriate than default locally stack-based
 * mode in applications in which worker threads only process
 * event-style asynchronous tasks.  For default value, use {@code
 * false}.
 *
 * @param corePoolSize the number of threads to keep in the pool
 * (unless timed out after an elapsed keep-alive). Normally (and
 * by default) this is the same value as the parallelism level,
 * but may be set to a larger value to reduce dynamic overhead if
 * tasks regularly block. Using a smaller value (for example
 * {@code 0}) has the same effect as the default.
 *
 * @param maximumPoolSize the maximum number of threads allowed.
 * When the maximum is reached, attempts to replace blocked
 * threads fail.  (However, because creation and termination of
 * different threads may overlap, and may be managed by the given
 * thread factory, this value may be transiently exceeded.)  To
 * arrange the same value as is used by default for the common
 * pool, use {@code 256} plus the {@code parallelism} level. (By
 * default, the common pool allows a maximum of 256 spare
 * threads.)  Using a value (for example {@code
 * Integer.MAX_VALUE}) larger than the implementation's total
 * thread limit has the same effect as using this limit (which is
 * the default).
 *
 * @param minimumRunnable the minimum allowed number of core
 * threads not blocked by a join or {@link java.util.concurrent.ForkJoinPool.ManagedBlocker ManagedBlocker}.  To
 * ensure progress, when too few unblocked threads exist and
 * unexecuted tasks may exist, new threads are constructed, up to
 * the given maximumPoolSize.  For the default value, use {@code
 * 1}, that ensures liveness.  A larger value might improve
 * throughput in the presence of blocked activities, but might
 * not, due to increased overhead.  A value of zero may be
 * acceptable when submitted tasks cannot have dependencies
 * requiring additional threads.
 *
 * @param saturate if non-null, a predicate invoked upon attempts
 * to create more than the maximum total allowed threads.  By
 * default, when a thread is about to block on a join or {@link java.util.concurrent.ForkJoinPool.ManagedBlocker ManagedBlocker}, but cannot be replaced because the
 * maximumPoolSize would be exceeded, a {@link java.util.concurrent.RejectedExecutionException RejectedExecutionException} is thrown.  But if this predicate
 * returns {@code true}, then no exception is thrown, so the pool
 * continues to operate with fewer than the target number of
 * runnable threads, which might not ensure progress.
 *
 * @param keepAliveTime the elapsed time since last use before
 * a thread is terminated (and then later replaced if needed).
 * For the default value, use {@code 60, TimeUnit.SECONDS}.
 *
 * @param unit the time unit for the {@code keepAliveTime} argument
 *
 * @throws java.lang.IllegalArgumentException if parallelism is less than or
 *         equal to zero, or is greater than implementation limit,
 *         or if maximumPoolSize is less than parallelism,
 *         of if the keepAliveTime is less than or equal to zero.
 * @throws java.lang.NullPointerException if the factory is null
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 * @since 9
 */

public ForkJoinPool(int parallelism, java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory factory, java.lang.Thread.UncaughtExceptionHandler handler, boolean asyncMode, int corePoolSize, int maximumPoolSize, int minimumRunnable, java.util.function.Predicate<? super java.util.concurrent.ForkJoinPool> saturate, long keepAliveTime, java.util.concurrent.TimeUnit unit) { throw new RuntimeException("Stub!"); }

/**
 * If called by a ForkJoinTask operating in this pool, equivalent
 * in effect to {@link java.util.concurrent.ForkJoinTask#helpQuiesce ForkJoinTask.helpQuiesce}. Otherwise,
 * waits and/or attempts to assist performing tasks until this
 * pool {@link #isQuiescent} or the indicated timeout elapses.
 *
 * @param timeout the maximum time to wait
 * @param unit the time unit of the timeout argument
 * @return {@code true} if quiescent; {@code false} if the
 * timeout elapsed.
 */

public boolean awaitQuiescence(long timeout, java.util.concurrent.TimeUnit unit) { throw new RuntimeException("Stub!"); }

/**
 * Blocks until all tasks have completed execution after a
 * shutdown request, or the timeout occurs, or the current thread
 * is interrupted, whichever happens first. Because the {@link
 * #commonPool()} never terminates until program shutdown, when
 * applied to the common pool, this method is equivalent to {@link
 * #awaitQuiescence(long,java.util.concurrent.TimeUnit)} but always returns {@code false}.
 *
 * @param timeout the maximum time to wait
 * @param unit the time unit of the timeout argument
 * @return {@code true} if this executor terminated and
 *         {@code false} if the timeout elapsed before termination
 * @throws java.lang.InterruptedException if interrupted while waiting
 */

public boolean awaitTermination(long timeout, java.util.concurrent.TimeUnit unit) throws java.lang.InterruptedException { throw new RuntimeException("Stub!"); }

/**
 * Unless this is the {@link #commonPool()}, initiates an orderly
 * shutdown in which previously submitted tasks are executed, but
 * no new tasks will be accepted, and waits until all tasks have
 * completed execution and the executor has terminated.
 *
 * <p> If already terminated, or this is the {@link
 * #commonPool()}, this method has no effect on execution, and
 * does not wait. Otherwise, if interrupted while waiting, this
 * method stops all executing tasks as if by invoking {@link
 * #shutdownNow()}. It then continues to wait until all actively
 * executing tasks have completed. Tasks that were awaiting
 * execution are not executed. The interrupt status will be
 * re-asserted before this method returns.
 *
 * @throws java.lang.SecurityException if a security manager exists and
 *         shutting down this ExecutorService may manipulate
 *         threads that the caller is not permitted to modify
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")},
 *         or the security manager's {@code checkAccess} method
 *         denies access.
 * @since 19
 */

public void close() { throw new RuntimeException("Stub!"); }

/**
 * Returns the common pool instance. This pool is statically
 * constructed; its run state is unaffected by attempts to {@link
 * #shutdown} or {@link #shutdownNow}. However this pool and any
 * ongoing processing are automatically terminated upon program
 * {@link java.lang.System#exit System.exit}.  Any program that relies on asynchronous
 * task processing to complete before program termination should
 * invoke {@code commonPool().}{@link #awaitQuiescence awaitQuiescence},
 * before exit.
 *
 * @return the common pool instance
 * @since 1.8
 */

public static java.util.concurrent.ForkJoinPool commonPool() { throw new RuntimeException("Stub!"); }

/**
 * Removes all available unexecuted submitted and forked tasks
 * from scheduling queues and adds them to the given collection,
 * without altering their execution status. These may include
 * artificially generated or wrapped tasks. This method is
 * designed to be invoked only when the pool is known to be
 * quiescent. Invocations at other times may not remove all
 * tasks. A failure encountered while attempting to add elements
 * to collection {@code c} may result in elements being in
 * neither, either or both collections when the associated
 * exception is thrown.  The behavior of this operation is
 * undefined if the specified collection is modified while the
 * operation is in progress.
 *
 * @param c the collection to transfer elements into
 * @return the number of elements transferred
 */

protected int drainTasksTo(java.util.Collection<? super java.util.concurrent.ForkJoinTask<?>> c) { throw new RuntimeException("Stub!"); }

/**
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public void execute(java.lang.Runnable task) { throw new RuntimeException("Stub!"); }

/**
 * Arranges for (asynchronous) execution of the given task.
 *
 * @param task the task
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public void execute(java.util.concurrent.ForkJoinTask<?> task) { throw new RuntimeException("Stub!"); }

/**
 * Submits the given task as if submitted from a non-{@code ForkJoinTask}
 * client. The task is added to a scheduling queue for submissions to the
 * pool even when called from a thread in the pool.
 *
 * @implSpec
 * This method is equivalent to {@link #submit(java.util.concurrent.ForkJoinTask)} when called
 * from a thread that is not in this pool.
 *
 * @return the task
 * @param task the task to submit
 * @param <T> the type of the task's result
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 * @since 20
 */

public <T> java.util.concurrent.ForkJoinTask<T> externalSubmit(java.util.concurrent.ForkJoinTask<T> task) { throw new RuntimeException("Stub!"); }

/**
 * Returns an estimate of the number of threads that are currently
 * stealing or executing tasks. This method may overestimate the
 * number of active threads.
 *
 * @return the number of active threads
 */

public int getActiveThreadCount() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if this pool uses local first-in-first-out
 * scheduling mode for forked tasks that are never joined.
 *
 * @return {@code true} if this pool uses async mode
 */

public boolean getAsyncMode() { throw new RuntimeException("Stub!"); }

/**
 * Returns the targeted parallelism level of the common pool.
 *
 * @return the targeted parallelism level of the common pool
 * @since 1.8
 */

public static int getCommonPoolParallelism() { throw new RuntimeException("Stub!"); }

/**
 * Returns the factory used for constructing new workers.
 *
 * @return the factory used for constructing new workers
 */

public java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory getFactory() { throw new RuntimeException("Stub!"); }

/**
 * Returns the targeted parallelism level of this pool.
 *
 * @return the targeted parallelism level of this pool
 */

public int getParallelism() { throw new RuntimeException("Stub!"); }

/**
 * Returns the number of worker threads that have started but not
 * yet terminated.  The result returned by this method may differ
 * from {@link #getParallelism} when threads are created to
 * maintain parallelism when others are cooperatively blocked.
 *
 * @return the number of worker threads
 */

public int getPoolSize() { throw new RuntimeException("Stub!"); }

/**
 * Returns an estimate of the number of tasks submitted to this
 * pool that have not yet begun executing.  This method may take
 * time proportional to the number of submissions.
 *
 * @return the number of queued submissions
 */

public int getQueuedSubmissionCount() { throw new RuntimeException("Stub!"); }

/**
 * Returns an estimate of the total number of tasks currently held
 * in queues by worker threads (but not including tasks submitted
 * to the pool that have not begun executing). This value is only
 * an approximation, obtained by iterating across all threads in
 * the pool. This method may be useful for tuning task
 * granularities.
 *
 * @return the number of queued tasks
 * @see java.util.concurrent.ForkJoinWorkerThread#getQueuedTaskCount()
 */

public long getQueuedTaskCount() { throw new RuntimeException("Stub!"); }

/**
 * Returns an estimate of the number of worker threads that are
 * not blocked waiting to join tasks or for other managed
 * synchronization. This method may overestimate the
 * number of running threads.
 *
 * @return the number of worker threads
 */

public int getRunningThreadCount() { throw new RuntimeException("Stub!"); }

/**
 * Returns an estimate of the total number of completed tasks that
 * were executed by a thread other than their submitter. The
 * reported value underestimates the actual total number of steals
 * when the pool is not quiescent. This value may be useful for
 * monitoring and tuning fork/join programs: in general, steal
 * counts should be high enough to keep threads busy, but low
 * enough to avoid overhead and contention across threads.
 *
 * @return the number of steals
 */

public long getStealCount() { throw new RuntimeException("Stub!"); }

/**
 * Returns the handler for internal worker threads that terminate
 * due to unrecoverable errors encountered while executing tasks.
 *
 * @return the handler, or {@code null} if none
 */

public java.lang.Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if there are any tasks submitted to this
 * pool that have not yet begun executing.
 *
 * @return {@code true} if there are any queued submissions
 */

public boolean hasQueuedSubmissions() { throw new RuntimeException("Stub!"); }

/**
 * Performs the given task, returning its result upon completion.
 * If the computation encounters an unchecked Exception or Error,
 * it is rethrown as the outcome of this invocation.  Rethrown
 * exceptions behave in the same way as regular exceptions, but,
 * when possible, contain stack traces (as displayed for example
 * using {@code ex.printStackTrace()}) of both the current thread
 * as well as the thread actually encountering the exception;
 * minimally only the latter.
 *
 * @param task the task
 * @param <T> the type of the task's result
 * @return the task's result
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public <T> T invoke(java.util.concurrent.ForkJoinTask<T> task) { throw new RuntimeException("Stub!"); }

/**
 * @throws java.lang.NullPointerException       {@inheritDoc}
 * @throws java.util.concurrent.RejectedExecutionException {@inheritDoc}
 */

public <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks) { throw new RuntimeException("Stub!"); }

public <T> java.util.List<java.util.concurrent.Future<T>> invokeAll(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks, long timeout, java.util.concurrent.TimeUnit unit) throws java.lang.InterruptedException { throw new RuntimeException("Stub!"); }

public <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException { throw new RuntimeException("Stub!"); }

public <T> T invokeAny(java.util.Collection<? extends java.util.concurrent.Callable<T>> tasks, long timeout, java.util.concurrent.TimeUnit unit) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if all worker threads are currently idle.
 * An idle worker is one that cannot obtain a task to execute
 * because none are available to steal from other threads, and
 * there are no pending submissions to the pool. This method is
 * conservative; it might not return {@code true} immediately upon
 * idleness of all threads, but will eventually become true if
 * threads remain inactive.
 *
 * @return {@code true} if all threads are currently idle
 */

public boolean isQuiescent() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if this pool has been shut down.
 *
 * @return {@code true} if this pool has been shut down
 */

public boolean isShutdown() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if all tasks have completed following shut down.
 *
 * @return {@code true} if all tasks have completed following shut down
 */

public boolean isTerminated() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if the process of termination has
 * commenced but not yet completed.  This method may be useful for
 * debugging. A return of {@code true} reported a sufficient
 * period after shutdown may indicate that submitted tasks have
 * ignored or suppressed interruption, or are waiting for I/O,
 * causing this executor not to properly terminate. (See the
 * advisory notes for class {@link java.util.concurrent.ForkJoinTask ForkJoinTask} stating that
 * tasks should not normally entail blocking operations.  But if
 * they do, they must abort them on interrupt.)
 *
 * @return {@code true} if terminating but not yet terminated
 */

public boolean isTerminating() { throw new RuntimeException("Stub!"); }

/**
 * Submits the given task without guaranteeing that it will
 * eventually execute in the absence of available active threads.
 * In some contexts, this method may reduce contention and
 * overhead by relying on context-specific knowledge that existing
 * threads (possibly including the calling thread if operating in
 * this pool) will eventually be available to execute the task.
 *
 * @param task the task
 * @param <T> the type of the task's result
 * @return the task
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 * @since 19
 */

public <T> java.util.concurrent.ForkJoinTask<T> lazySubmit(java.util.concurrent.ForkJoinTask<T> task) { throw new RuntimeException("Stub!"); }

/**
 * Runs the given possibly blocking task.  When {@linkplain java.util.concurrent.ForkJoinTask#inForkJoinPool() running in a ForkJoinPool}, this
 * method possibly arranges for a spare thread to be activated if
 * necessary to ensure sufficient parallelism while the current
 * thread is blocked in {@link java.util.concurrent.ForkJoinPool.ManagedBlocker#block blocker.block()}.
 *
 * <p>This method repeatedly calls {@code blocker.isReleasable()} and
 * {@code blocker.block()} until either method returns {@code true}.
 * Every call to {@code blocker.block()} is preceded by a call to
 * {@code blocker.isReleasable()} that returned {@code false}.
 *
 * <p>If not running in a ForkJoinPool, this method is
 * behaviorally equivalent to
 * <pre> {@code
 * while (!blocker.isReleasable())
 *   if (blocker.block())
 *     break;}</pre>
 *
 * If running in a ForkJoinPool, the pool may first be expanded to
 * ensure sufficient parallelism available during the call to
 * {@code blocker.block()}.
 *
 * @param blocker the blocker task
 * @throws java.lang.InterruptedException if {@code blocker.block()} did so
 */

public static void managedBlock(java.util.concurrent.ForkJoinPool.ManagedBlocker blocker) throws java.lang.InterruptedException { throw new RuntimeException("Stub!"); }

protected <T> java.util.concurrent.RunnableFuture<T> newTaskFor(java.lang.Runnable runnable, T value) { throw new RuntimeException("Stub!"); }

protected <T> java.util.concurrent.RunnableFuture<T> newTaskFor(java.util.concurrent.Callable<T> callable) { throw new RuntimeException("Stub!"); }

/**
 * Removes and returns the next unexecuted submission if one is
 * available.  This method may be useful in extensions to this
 * class that re-assign work in systems with multiple pools.
 *
 * @return the next submission, or {@code null} if none
 */

protected java.util.concurrent.ForkJoinTask<?> pollSubmission() { throw new RuntimeException("Stub!"); }

/**
 * Changes the target parallelism of this pool, controlling the
 * future creation, use, and termination of worker threads.
 * Applications include contexts in which the number of available
 * processors changes over time.
 *
 * @implNote This implementation restricts the maximum number of
 * running threads to 32767
 *
 * @param size the target parallelism level
 * @return the previous parallelism level.
 * @throws java.lang.IllegalArgumentException if size is less than 1 or
 *         greater than the maximum supported by this pool.
 * @throws java.lang.UnsupportedOperationException this is the{@link
 *         #commonPool()} and parallelism level was set by System
 *         property {@systemProperty
 *         java.util.concurrent.ForkJoinPool.common.parallelism}.
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 * @since 19
 */

public int setParallelism(int size) { throw new RuntimeException("Stub!"); }

/**
 * Possibly initiates an orderly shutdown in which previously
 * submitted tasks are executed, but no new tasks will be
 * accepted. Invocation has no effect on execution state if this
 * is the {@link #commonPool()}, and no additional effect if
 * already shut down.  Tasks that are in the process of being
 * submitted concurrently during the course of this method may or
 * may not be rejected.
 *
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 */

public void shutdown() { throw new RuntimeException("Stub!"); }

/**
 * Possibly attempts to cancel and/or stop all tasks, and reject
 * all subsequently submitted tasks.  Invocation has no effect on
 * execution state if this is the {@link #commonPool()}, and no
 * additional effect if already shut down. Otherwise, tasks that
 * are in the process of being submitted or executed concurrently
 * during the course of this method may or may not be
 * rejected. This method cancels both existing and unexecuted
 * tasks, in order to permit termination in the presence of task
 * dependencies. So the method always returns an empty list
 * (unlike the case for some other Executors).
 *
 * @return an empty list
 * @throws java.lang.SecurityException if a security manager exists and
 *         the caller is not permitted to modify threads
 *         because it does not hold {@link
 *         java.lang.RuntimePermission}{@code ("modifyThread")}
 */

public java.util.List<java.lang.Runnable> shutdownNow() { throw new RuntimeException("Stub!"); }

/**
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public java.util.concurrent.ForkJoinTask<?> submit(java.lang.Runnable task) { throw new RuntimeException("Stub!"); }

/**
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public <T> java.util.concurrent.ForkJoinTask<T> submit(java.lang.Runnable task, T result) { throw new RuntimeException("Stub!"); }

/**
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public <T> java.util.concurrent.ForkJoinTask<T> submit(java.util.concurrent.Callable<T> task) { throw new RuntimeException("Stub!"); }

/**
 * Submits a ForkJoinTask for execution.
 *
 * @implSpec
 * This method is equivalent to {@link #externalSubmit(java.util.concurrent.ForkJoinTask)}
 * when called from a thread that is not in this pool.
 *
 * @param task the task to submit
 * @param <T> the type of the task's result
 * @return the task
 * @throws java.lang.NullPointerException if the task is null
 * @throws java.util.concurrent.RejectedExecutionException if the task cannot be
 *         scheduled for execution
 */

public <T> java.util.concurrent.ForkJoinTask<T> submit(java.util.concurrent.ForkJoinTask<T> task) { throw new RuntimeException("Stub!"); }

/**
 * Returns a string identifying this pool, as well as its state,
 * including indications of run state, parallelism level, and
 * worker and task counts.
 *
 * @return a string identifying this pool, as well as its state
 */

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/**
 * Creates a new ForkJoinWorkerThread. This factory is used unless
 * overridden in ForkJoinPool constructors.
 */

public static final java.util.concurrent.ForkJoinPool.ForkJoinWorkerThreadFactory defaultForkJoinWorkerThreadFactory;
static { defaultForkJoinWorkerThreadFactory = null; }
/**
 * Factory for creating new {@link java.util.concurrent.ForkJoinWorkerThread ForkJoinWorkerThread}s.
 * A {@code ForkJoinWorkerThreadFactory} must be defined and used
 * for {@code ForkJoinWorkerThread} subclasses that extend base
 * functionality or initialize threads with different contexts.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface ForkJoinWorkerThreadFactory {

/**
 * Returns a new worker thread operating in the given pool.
 * Returning null or throwing an exception may result in tasks
 * never being executed.  If this method throws an exception,
 * it is relayed to the caller of the method (for example
 * {@code execute}) causing attempted thread creation. If this
 * method returns null or throws an exception, it is not
 * retried until the next attempted creation (for example
 * another call to {@code execute}).
 *
 * @param pool the pool this thread works in
 * @return the new worker thread, or {@code null} if the request
 *         to create a thread is rejected
 * @throws java.lang.NullPointerException if the pool is null
 */

public java.util.concurrent.ForkJoinWorkerThread newThread(java.util.concurrent.ForkJoinPool pool);
}

/**
 * Interface for extending managed parallelism for tasks running
 * in {@link java.util.concurrent.ForkJoinPool ForkJoinPool}s.
 *
 * <p>A {@code ManagedBlocker} provides two methods.  Method
 * {@link #isReleasable} must return {@code true} if blocking is
 * not necessary. Method {@link #block} blocks the current thread
 * if necessary (perhaps internally invoking {@code isReleasable}
 * before actually blocking). These actions are performed by any
 * thread invoking {@link java.util.concurrent.ForkJoinPool#managedBlock(java.util.concurrent.ForkJoinPool.ManagedBlocker)  }.  The unusual
 * methods in this API accommodate synchronizers that may, but
 * don't usually, block for long periods. Similarly, they allow
 * more efficient internal handling of cases in which additional
 * workers may be, but usually are not, needed to ensure
 * sufficient parallelism.  Toward this end, implementations of
 * method {@code isReleasable} must be amenable to repeated
 * invocation. Neither method is invoked after a prior invocation
 * of {@code isReleasable} or {@code block} returns {@code true}.
 *
 * <p>For example, here is a ManagedBlocker based on a
 * ReentrantLock:
 * <pre> {@code
 * class ManagedLocker implements ManagedBlocker {
 *   final ReentrantLock lock;
 *   boolean hasLock = false;
 *   ManagedLocker(ReentrantLock lock) { this.lock = lock; }
 *   public boolean block() {
 *     if (!hasLock)
 *       lock.lock();
 *     return true;
 *   }
 *   public boolean isReleasable() {
 *     return hasLock || (hasLock = lock.tryLock());
 *   }
 * }}</pre>
 *
 * <p>Here is a class that possibly blocks waiting for an
 * item on a given queue:
 * <pre> {@code
 * class QueueTaker<E> implements ManagedBlocker {
 *   final BlockingQueue<E> queue;
 *   volatile E item = null;
 *   QueueTaker(BlockingQueue<E> q) { this.queue = q; }
 *   public boolean block() throws InterruptedException {
 *     if (item == null)
 *       item = queue.take();
 *     return true;
 *   }
 *   public boolean isReleasable() {
 *     return item != null || (item = queue.poll()) != null;
 *   }
 *   public E getItem() { // call after pool.managedBlock completes
 *     return item;
 *   }
 * }}</pre>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface ManagedBlocker {

/**
 * Possibly blocks the current thread, for example waiting for
 * a lock or condition.
 *
 * @return {@code true} if no additional blocking is necessary
 * (i.e., if isReleasable would return true)
 * @throws java.lang.InterruptedException if interrupted while waiting
 * (the method is not required to do so, but is allowed to)
 */

public boolean block() throws java.lang.InterruptedException;

/**
 * Returns {@code true} if blocking is unnecessary.
 * @return {@code true} if blocking is unnecessary
 */

public boolean isReleasable();
}

}

