/*
 * Copyright (c) 2023, 2025, Oracle and/or its affiliates. All rights reserved.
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

package java.util.stream;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;

/**
 * Implementations of {@link java.util.stream.Gatherer Gatherer} that provide useful intermediate
 * operations, such as windowing functions, folding functions,
 * transforming elements concurrently, etc.
 *
 * @since 24
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Gatherers {

Gatherers() { throw new RuntimeException("Stub!"); }

/**
 * Returns a Gatherer that performs an ordered, <i>reduction-like</i>,
 * transformation for scenarios where no combiner-function can be
 * implemented, or for reductions which are intrinsically
 * order-dependent.
 *
 * @implSpec If no exceptions are thrown during processing, then this
 * operation only ever produces a single element.
 *
 * <p>Example:
 * {@snippet lang = java:
 * // will contain: Optional["123456789"]
 * Optional<String> numberString =
 *     Stream.of(1,2,3,4,5,6,7,8,9)
 *           .gather(
 *               Gatherers.fold(() -> "", (string, number) -> string + number)
 *            )
 *           .findFirst();
 * }
 *
 * @see java.util.stream.Stream#reduce(Object, BinaryOperator)
 *
 * @param initial the identity value for the fold operation
 * @param folder the folding function
 * @param <T> the type of elements the returned gatherer consumes
 * @param <R> the type of elements the returned gatherer produces
 * @return a new Gatherer
 * @throws java.lang.NullPointerException if any of the parameters are {@code null}
 */

public static <T, R> java.util.stream.Gatherer<T,?,R> fold(java.util.function.Supplier<R> initial, java.util.function.BiFunction<? super R,? super T,? extends R> folder) { throw new RuntimeException("Stub!"); }

/**
 * Returns a Gatherer that performs a Prefix Scan -- an incremental
 * accumulation -- using the provided functions.  Starting with an
 * initial value obtained from the {@code Supplier}, each subsequent
 * value is obtained by applying the {@code BiFunction} to the current
 * value and the next input element, after which the resulting value is
 * produced downstream.
 *
 * <p>Example:
 * {@snippet lang = java:
 * // will contain: ["1", "12", "123", "1234", "12345", "123456", "1234567", "12345678", "123456789"]
 * List<String> numberStrings =
 *     Stream.of(1,2,3,4,5,6,7,8,9)
 *           .gather(
 *               Gatherers.scan(() -> "", (string, number) -> string + number)
 *            )
 *           .toList();
 * }
 *
 * @param initial the supplier of the initial value for the scanner
 * @param scanner the function to apply for each element
 * @param <T> the type of element which this gatherer consumes
 * @param <R> the type of element which this gatherer produces
 * @return a new Gatherer which performs a prefix scan
 * @throws java.lang.NullPointerException if any of the parameters are {@code null}
 */

public static <T, R> java.util.stream.Gatherer<T,?,R> scan(java.util.function.Supplier<R> initial, java.util.function.BiFunction<? super R,? super T,? extends R> scanner) { throw new RuntimeException("Stub!"); }

/**
 * Returns a Gatherer that gathers elements into windows
 * -- encounter-ordered groups of elements -- of a fixed size.
 * If the stream is empty then no window will be produced.
 * The last window may contain fewer elements than the supplied window size.
 *
 * <p>Example:
 * {@snippet lang = java:
 * // will contain: [[1, 2, 3], [4, 5, 6], [7, 8]]
 * List<List<Integer>> windows =
 *     Stream.of(1,2,3,4,5,6,7,8).gather(Gatherers.windowFixed(3)).toList();
 * }
 *
 * @implSpec Each window produced is an unmodifiable List; calls to any
 * mutator method will always cause {@code UnsupportedOperationException}
 * to be thrown. There are no guarantees on the implementation type or
 * serializability of the produced Lists.
 *
 * @apiNote For efficiency reasons, windows may be allocated contiguously
 *          and eagerly. This means that choosing large window sizes for
 *          small streams may use excessive memory for the duration of
 *          evaluation of this operation.
 *
 * @param windowSize the size of the windows
 * @param <TR> the type of elements the returned gatherer consumes
 *             and the contents of the windows it produces
 * @return a new gatherer which groups elements into fixed-size windows
 * @throws java.lang.IllegalArgumentException when {@code windowSize} is less than 1
 */

public static <TR> java.util.stream.Gatherer<TR,?,java.util.List<TR>> windowFixed(int windowSize) { throw new RuntimeException("Stub!"); }

/**
 * Returns a Gatherer that gathers elements into windows --
 * encounter-ordered groups of elements -- of a given size, where each
 * subsequent window includes all elements of the previous window except
 * for the least recent, and adds the next element in the stream.
 * If the stream is empty then no window will be produced. If the size of
 * the stream is smaller than the window size then only one window will
 * be produced, containing all elements in the stream.
 *
 * <p>Example:
 * {@snippet lang = java:
 * // will contain: [[1, 2], [2, 3], [3, 4], [4, 5], [5, 6], [6, 7], [7, 8]]
 * List<List<Integer>> windows2 =
 *     Stream.of(1,2,3,4,5,6,7,8).gather(Gatherers.windowSliding(2)).toList();
 *
 * // will contain: [[1, 2, 3, 4, 5, 6], [2, 3, 4, 5, 6, 7], [3, 4, 5, 6, 7, 8]]
 * List<List<Integer>> windows6 =
 *     Stream.of(1,2,3,4,5,6,7,8).gather(Gatherers.windowSliding(6)).toList();
 * }
 *
 * @implSpec Each window produced is an unmodifiable List; calls to any
 * mutator method will always cause {@code UnsupportedOperationException}
 * to be thrown. There are no guarantees on the implementation type or
 * serializability of the produced Lists.
 *
 * @apiNote For efficiency reasons, windows may be allocated contiguously
 *          and eagerly. This means that choosing large window sizes for
 *          small streams may use excessive memory for the duration of
 *          evaluation of this operation.
 *
 * @param windowSize the size of the windows
 * @param <TR> the type of elements the returned gatherer consumes
 *             and the contents of the windows it produces
 * @return a new gatherer which groups elements into sliding windows
 * @throws java.lang.IllegalArgumentException when windowSize is less than 1
 */

public static <TR> java.util.stream.Gatherer<TR,?,java.util.List<TR>> windowSliding(int windowSize) { throw new RuntimeException("Stub!"); }
}

