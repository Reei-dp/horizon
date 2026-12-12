/*
 * Copyright (c) 2000, 2022, Oracle and/or its affiliates. All rights reserved.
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


package java.util;


/**
 * This class implements the {@code Map} interface with a hash table, using
 * reference-equality in place of object-equality when comparing keys (and
 * values).  In other words, in an {@code IdentityHashMap}, two keys
 * {@code k1} and {@code k2} are considered equal if and only if
 * {@code (k1==k2)}.  (In normal {@code Map} implementations (like
 * {@code HashMap}) two keys {@code k1} and {@code k2} are considered equal
 * if and only if {@code (k1==null ? k2==null : k1.equals(k2))}.)
 *
 * <p><b>This class is <i>not</i> a general-purpose {@code Map}
 * implementation!  While this class implements the {@code Map} interface, it
 * intentionally violates {@code Map's} general contract, which mandates the
 * use of the {@code equals} method when comparing objects.  This class is
 * designed for use only in the rare cases wherein reference-equality
 * semantics are required.</b>
 *
 * <p>The view collections of this map also have reference-equality semantics
 * for their elements. See the {@link keySet() keySet}, {@link values() values},
 * and {@link entrySet() entrySet} methods for further information.
 *
 * <p>A typical use of this class is <i>topology-preserving object graph
 * transformations</i>, such as serialization or deep-copying.  To perform such
 * a transformation, a program must maintain a "node table" that keeps track
 * of all the object references that have already been processed.  The node
 * table must not equate distinct objects even if they happen to be equal.
 * Another typical use of this class is to maintain <i>proxy objects</i>.  For
 * example, a debugging facility might wish to maintain a proxy object for
 * each object in the program being debugged.
 *
 * <p>This class provides all of the optional map operations, and permits
 * {@code null} values and the {@code null} key.  This class makes no
 * guarantees as to the order of the map; in particular, it does not guarantee
 * that the order will remain constant over time.
 *
 * <p>This class provides constant-time performance for the basic
 * operations ({@code get} and {@code put}), assuming the system
 * identity hash function ({@link java.lang.System#identityHashCode(java.lang.Object) System.identityHashCode(Object)})
 * disperses elements properly among the buckets.
 *
 * <p>This class has one tuning parameter (which affects performance but not
 * semantics): <i>expected maximum size</i>.  This parameter is the maximum
 * number of key-value mappings that the map is expected to hold.  Internally,
 * this parameter is used to determine the number of buckets initially
 * comprising the hash table.  The precise relationship between the expected
 * maximum size and the number of buckets is unspecified.
 *
 * <p>If the size of the map (the number of key-value mappings) sufficiently
 * exceeds the expected maximum size, the number of buckets is increased.
 * Increasing the number of buckets ("rehashing") may be fairly expensive, so
 * it pays to create identity hash maps with a sufficiently large expected
 * maximum size.  On the other hand, iteration over collection views requires
 * time proportional to the number of buckets in the hash table, so it
 * pays not to set the expected maximum size too high if you are especially
 * concerned with iteration performance or memory usage.
 *
 * <p><strong>Note that this implementation is not synchronized.</strong>
 * If multiple threads access an identity hash map concurrently, and at
 * least one of the threads modifies the map structurally, it <i>must</i>
 * be synchronized externally.  (A structural modification is any operation
 * that adds or deletes one or more mappings; merely changing the value
 * associated with a key that an instance already contains is not a
 * structural modification.)  This is typically accomplished by
 * synchronizing on some object that naturally encapsulates the map.
 *
 * If no such object exists, the map should be "wrapped" using the
 * {@link java.util.Collections#synchronizedMap Collections.synchronizedMap}
 * method.  This is best done at creation time, to prevent accidental
 * unsynchronized access to the map:<pre>
 *   Map m = Collections.synchronizedMap(new IdentityHashMap(...));</pre>
 *
 * <p>The iterators returned by the {@code iterator} method of the
 * collections returned by all of this class's "collection view
 * methods" are <i>fail-fast</i>: if the map is structurally modified
 * at any time after the iterator is created, in any way except
 * through the iterator's own {@code remove} method, the iterator
 * will throw a {@link java.util.ConcurrentModificationException ConcurrentModificationException}.  Thus, in the
 * face of concurrent modification, the iterator fails quickly and
 * cleanly, rather than risking arbitrary, non-deterministic behavior
 * at an undetermined time in the future.
 *
 * <p>Note that the fail-fast behavior of an iterator cannot be guaranteed
 * as it is, generally speaking, impossible to make any hard guarantees in the
 * presence of unsynchronized concurrent modification.  Fail-fast iterators
 * throw {@code ConcurrentModificationException} on a best-effort basis.
 * Therefore, it would be wrong to write a program that depended on this
 * exception for its correctness: <i>fail-fast iterators should be used only
 * to detect bugs.</i>
 *
 * <p>This class is a member of the
 * <a href="{@docRoot}/reference/java/util/package-summary.html#CollectionsFramework">
 * Java Collections Framework</a>.
 *
 * @implNote
 * <p>This is a simple <i>linear-probe</i> hash table,
 * as described for example in texts by Sedgewick and Knuth.  The array
 * contains alternating keys and values, with keys at even indexes and values
 * at odd indexes. (This arrangement has better locality for large
 * tables than does using separate arrays.)  For many Java implementations
 * and operation mixes, this class will yield better performance than
 * {@link java.util.HashMap HashMap}, which uses <i>chaining</i> rather than linear-probing.
 *
 * @param <K> the type of keys maintained by this map
 * @param <V> the type of mapped values
 *
 * @see     java.lang.System#identityHashCode(Object)
 * @see     java.lang.Object#hashCode()
 * @see     java.util.Collection
 * @see     java.util.Map
 * @see     java.util.HashMap
 * @see     java.util.TreeMap
 * @author  Doug Lea and Josh Bloch
 * @since   1.4
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class IdentityHashMap<K, V> extends java.util.AbstractMap<K,V> implements java.lang.Cloneable, java.util.Map<K,V>, java.io.Serializable {

/**
 * Constructs a new, empty identity hash map with a default expected
 * maximum size (21).
 */

public IdentityHashMap() { throw new RuntimeException("Stub!"); }

/**
 * Constructs a new, empty map with the specified expected maximum size.
 * Putting more than the expected number of key-value mappings into
 * the map may cause the internal data structure to grow, which may be
 * somewhat time-consuming.
 *
 * @param expectedMaxSize the expected maximum size of the map
 * @throws java.lang.IllegalArgumentException if {@code expectedMaxSize} is negative
 */

public IdentityHashMap(int expectedMaxSize) { throw new RuntimeException("Stub!"); }

/**
 * Constructs a new identity hash map containing the keys-value mappings
 * in the specified map.
 *
 * @param m the map whose mappings are to be placed into this map
 * @throws java.lang.NullPointerException if the specified map is null
 */

public IdentityHashMap(java.util.Map<? extends K,? extends V> m) { throw new RuntimeException("Stub!"); }

/**
 * Removes all of the mappings from this map.
 * The map will be empty after this call returns.
 */

public void clear() { throw new RuntimeException("Stub!"); }

/**
 * Returns a shallow copy of this identity hash map: the keys and values
 * themselves are not cloned.
 *
 * @return a shallow copy of this map
 */

public java.lang.Object clone() { throw new RuntimeException("Stub!"); }

/**
 * Tests whether the specified object reference is a key in this identity
 * hash map. Returns {@code true} if and only if this map contains a mapping
 * with key {@code k} such that {@code (key == k)}.
 *
 * @param   key   possible key
 * @return  {@code true} if the specified object reference is a key
 *          in this map
 * @see     #containsValue(Object)
 */

public boolean containsKey(java.lang.Object key) { throw new RuntimeException("Stub!"); }

/**
 * Tests whether the specified object reference is a value in this identity
 * hash map. Returns {@code true} if and only if this map contains a mapping
 * with value {@code v} such that {@code (value == v)}.
 *
 * @param value value whose presence in this map is to be tested
 * @return {@code true} if this map maps one or more keys to the
 *         specified object reference
 * @see     #containsKey(Object)
 */

public boolean containsValue(java.lang.Object value) { throw new RuntimeException("Stub!"); }

/**
 * Returns a {@link java.util.Set Set} view of the mappings contained in this map.
 * Each element in the returned set is a reference-equality-based
 * {@code Map.Entry}.  The set is backed by the map, so changes
 * to the map are reflected in the set, and vice-versa.  If the
 * map is modified while an iteration over the set is in progress,
 * the results of the iteration are undefined.  The set supports
 * element removal, which removes the corresponding mapping from
 * the map, via the {@code Iterator.remove}, {@code Set.remove},
 * {@code removeAll}, {@code retainAll} and {@code clear}
 * methods.  It does not support the {@code add} or
 * {@code addAll} methods.
 *
 * <p>Like the backing map, the {@code Map.Entry} objects in the set
 * returned by this method define key and value equality as
 * reference-equality rather than object-equality.  This affects the
 * behavior of the {@code equals} and {@code hashCode} methods of these
 * {@code Map.Entry} objects.  A reference-equality based {@code Map.Entry
 * e} is equal to an object {@code o} if and only if {@code o} is a
 * {@code Map.Entry} and {@code e.getKey()==o.getKey() &&
 * e.getValue()==o.getValue()}.  To accommodate these equals
 * semantics, the {@code hashCode} method returns
 * {@code System.identityHashCode(e.getKey()) ^
 * System.identityHashCode(e.getValue())}. (While the keys and values
 * are compared using reference equality, the {@code Map.Entry}
 * objects themselves are not.)
 *
 * <p><b>Owing to the reference-equality-based semantics of the
 * {@code Map.Entry} instances in the set returned by this method,
 * it is possible that the symmetry and transitivity requirements of
 * the {@link java.lang.Object#equals(java.lang.Object) Object.equals(Object)} contract may be violated if any of
 * the entries in the set is compared to a normal map entry, or if
 * the set returned by this method is compared to a set of normal map
 * entries (such as would be returned by a call to this method on a normal
 * map).  However, the {@code Object.equals} contract is guaranteed to
 * hold among identity-based map entries, and among sets of such entries.
 * </b>
 *
 * @return a set view of the identity-mappings contained in this map
 */

public java.util.Set<java.util.Map.Entry<K,V>> entrySet() { throw new RuntimeException("Stub!"); }

/**
 * Compares the specified object with this map for equality.  Returns
 * {@code true} if the given object is also a map and the two maps
 * represent identical object-reference mappings.  More formally, this
 * map is equal to another map {@code m} if and only if
 * {@code this.entrySet().equals(m.entrySet())}. See the
 * {@link entrySet() entrySet} method for the specification of equality
 * of this map's entries.
 *
 * <p><b>Owing to the reference-equality-based semantics of this map it is
 * possible that the symmetry and transitivity requirements of the
 * {@code Object.equals} contract may be violated if this map is compared
 * to a normal map.  However, the {@code Object.equals} contract is
 * guaranteed to hold among {@code IdentityHashMap} instances.</b>
 *
 * @param  o object to be compared for equality with this map
 * @return {@code true} if the specified object is equal to this map
 * @see java.lang.Object#equals(Object)
 */

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public void forEach(java.util.function.BiConsumer<? super K,? super V> action) { throw new RuntimeException("Stub!"); }

/**
 * Returns the value to which the specified key is mapped,
 * or {@code null} if this map contains no mapping for the key.
 *
 * <p>More formally, if this map contains a mapping from a key
 * {@code k} to a value {@code v} such that {@code (key == k)},
 * then this method returns {@code v}; otherwise it returns
 * {@code null}.  (There can be at most one such mapping.)
 *
 * <p>A return value of {@code null} does not <i>necessarily</i>
 * indicate that the map contains no mapping for the key; it's also
 * possible that the map explicitly maps the key to {@code null}.
 * The {@link #containsKey containsKey} operation may be used to
 * distinguish these two cases.
 *
 * @see #put(Object, Object)
 */

public V get(java.lang.Object key) { throw new RuntimeException("Stub!"); }

/**
 * Returns the hash code value for this map.  The hash code of a map is
 * defined to be the sum of the hash codes of each entry of this map.
 * See the {@link entrySet() entrySet} method for a specification of the
 * hash code of this map's entries.
 *
 * <p>This specification ensures that {@code m1.equals(m2)}
 * implies that {@code m1.hashCode()==m2.hashCode()} for any two
 * {@code IdentityHashMap} instances {@code m1} and {@code m2}, as
 * required by the general contract of {@link java.lang.Object#hashCode Object.hashCode}.
 *
 * <p><b>Owing to the reference-equality-based semantics of the
 * {@code Map.Entry} instances in the set returned by this map's
 * {@code entrySet} method, it is possible that the contractual
 * requirement of {@code Object.hashCode} mentioned in the previous
 * paragraph will be violated if one of the two objects being compared is
 * an {@code IdentityHashMap} instance and the other is a normal map.</b>
 *
 * @return the hash code value for this map
 * @see java.lang.Object#equals(Object)
 * @see #equals(Object)
 */

public int hashCode() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if this identity hash map contains no key-value
 * mappings.
 *
 * @return {@code true} if this identity hash map contains no key-value
 *         mappings
 */

public boolean isEmpty() { throw new RuntimeException("Stub!"); }

/**
 * Returns an identity-based set view of the keys contained in this map.
 * The set is backed by the map, so changes to the map are reflected in
 * the set, and vice-versa.  If the map is modified while an iteration
 * over the set is in progress, the results of the iteration are
 * undefined.  The set supports element removal, which removes the
 * corresponding mapping from the map, via the {@code Iterator.remove},
 * {@code Set.remove}, {@code removeAll}, {@code retainAll}, and
 * {@code clear} methods.  It does not support the {@code add} or
 * {@code addAll} methods.
 *
 * <p><b>While the object returned by this method implements the
 * {@code Set} interface, it does <i>not</i> obey {@code Set's} general
 * contract.  Like its backing map, the set returned by this method
 * defines element equality as reference-equality rather than
 * object-equality.  This affects the behavior of its {@code contains},
 * {@code remove}, {@code containsAll}, {@code equals}, and
 * {@code hashCode} methods.</b>
 *
 * <p><b>The {@code equals} method of the returned set returns {@code true}
 * only if the specified object is a set containing exactly the same
 * object references as the returned set.  The symmetry and transitivity
 * requirements of the {@code Object.equals} contract may be violated if
 * the set returned by this method is compared to a normal set.  However,
 * the {@code Object.equals} contract is guaranteed to hold among sets
 * returned by this method.</b>
 *
 * <p>The {@code hashCode} method of the returned set returns the sum of
 * the <i>identity hashcodes</i> of the elements in the set, rather than
 * the sum of their hashcodes.  This is mandated by the change in the
 * semantics of the {@code equals} method, in order to enforce the
 * general contract of the {@code Object.hashCode} method among sets
 * returned by this method.
 *
 * @return an identity-based set view of the keys contained in this map
 * @see java.lang.Object#equals(Object)
 * @see java.lang.System#identityHashCode(Object)
 */

public java.util.Set<K> keySet() { throw new RuntimeException("Stub!"); }

/**
 * Associates the specified value with the specified key in this identity
 * hash map. If this map already {@link containsKey(Object) contains}
 * a mapping for the key, the old value is replaced, otherwise, a new mapping
 * is inserted into this map.
 *
 * @param key the key with which the specified value is to be associated
 * @param value the value to be associated with the specified key
 * @return the previous value associated with {@code key}, or
 *         {@code null} if there was no mapping for {@code key}.
 *         (A {@code null} return can also indicate that the map
 *         previously associated {@code null} with {@code key}.)
 * @see     java.lang.Object#equals(Object)
 * @see     #get(Object)
 * @see     #containsKey(Object)
 */

public V put(K key, V value) { throw new RuntimeException("Stub!"); }

/**
 * Copies all of the mappings from the specified map to this map.
 * For each mapping in the specified map, if this map already
 * {@link containsKey(Object) contains} a mapping for the key,
 * its value is replaced with the value from the specified map;
 * otherwise, a new mapping is inserted into this map.
 *
 * @param m mappings to be stored in this map
 * @throws java.lang.NullPointerException if the specified map is null
 */

public void putAll(java.util.Map<? extends K,? extends V> m) { throw new RuntimeException("Stub!"); }

/**
 * Removes the mapping for this key from this map if present.
 * The mapping is removed if and only if the mapping has a key
 * {@code k} such that (key == k).
 *
 * @param key key whose mapping is to be removed from the map
 * @return the previous value associated with {@code key}, or
 *         {@code null} if there was no mapping for {@code key}.
 *         (A {@code null} return can also indicate that the map
 *         previously associated {@code null} with {@code key}.)
 */

public V remove(java.lang.Object key) { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}
 *
 * <p>More formally, if this map contains a mapping from a key
 * {@code k} to a value {@code v} such that {@code (key == k)}
 * and {@code (value == v)}, then this method removes the mapping
 * for this key and returns {@code true}; otherwise it returns
 * {@code false}.
 */

public boolean remove(java.lang.Object key, java.lang.Object value) { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}
 *
 * <p>More formally, if this map contains a mapping from a key
 * {@code k} to a value {@code v} such that {@code (key == k)}
 * and {@code (oldValue == v)}, then this method associates
 * {@code k} with {@code newValue} and returns {@code true};
 * otherwise it returns {@code false}.
 */

public boolean replace(K key, V oldValue, V newValue) { throw new RuntimeException("Stub!"); }

public void replaceAll(java.util.function.BiFunction<? super K,? super V,? extends V> function) { throw new RuntimeException("Stub!"); }

/**
 * Returns the number of key-value mappings in this identity hash map.
 *
 * @return the number of key-value mappings in this map
 */

public int size() { throw new RuntimeException("Stub!"); }

/**
 * Returns a {@link java.util.Collection Collection} view of the values contained in this map.
 * The collection is backed by the map, so changes to the map are
 * reflected in the collection, and vice-versa.  If the map is
 * modified while an iteration over the collection is in progress,
 * the results of the iteration are undefined.  The collection
 * supports element removal, which removes the corresponding
 * mapping from the map, via the {@code Iterator.remove},
 * {@code Collection.remove}, {@code removeAll},
 * {@code retainAll} and {@code clear} methods.  It does not
 * support the {@code add} or {@code addAll} methods.
 *
 * <p><b>While the object returned by this method implements the
 * {@code Collection} interface, it does <i>not</i> obey
 * {@code Collection's} general contract.  Like its backing map,
 * the collection returned by this method defines element equality as
 * reference-equality rather than object-equality.  This affects the
 * behavior of its {@code contains}, {@code remove} and
 * {@code containsAll} methods.</b>
 */

public java.util.Collection<V> values() { throw new RuntimeException("Stub!"); }
}

