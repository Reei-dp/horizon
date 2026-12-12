/*
 * Copyright 2020 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package android.app.appsearch;

import android.app.appsearch.exceptions.AppSearchException;
import java.util.List;
import java.util.concurrent.Executor;

/**
 * Provides a connection to a single AppSearch database.
 *
 * <p>An {@link android.app.appsearch.AppSearchSession AppSearchSession} instance provides access to database operations such as setting a
 * schema, adding documents, and searching.
 *
 * <p>This class is thread safe.
 *
 * @see android.app.appsearch.GlobalSearchSession
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AppSearchSession implements java.io.Closeable {

AppSearchSession() { throw new RuntimeException("Stub!"); }

/**
 * Closes the {@link android.app.appsearch.AppSearchSession AppSearchSession} to persist all schema and document updates, additions,
 * and deletes to disk.
 */

public void close() { throw new RuntimeException("Stub!"); }

/**
 * Commits the blobs to make it retrievable and immutable.
 *
 * <p>After this call, the blob is readable via {@link #openBlobForRead}. Any change to the
 * content or rewrite via {@link #openBlobForWrite} of this blob won't be allowed.
 *
 * <p>If the blob is already stored in AppSearch and committed. A failed {@link android.app.appsearch.AppSearchResult AppSearchResult}
 * with error code {@link android.app.appsearch.AppSearchResult#RESULT_ALREADY_EXISTS AppSearchResult.RESULT_ALREADY_EXISTS} will be associated with the
 * {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}.
 *
 * <p>If the blob content doesn't match the digest in {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}, a failed
 * {@link android.app.appsearch.AppSearchResult AppSearchResult} with error code {@link android.app.appsearch.AppSearchResult#RESULT_INVALID_ARGUMENT AppSearchResult.RESULT_INVALID_ARGUMENT} will
 * be associated with the {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}. The pending Blob file will be removed
 * from AppSearch.
 *
 * <p>Pending blobs won't be lost or auto-commit if {@link android.app.appsearch.AppSearchSession AppSearchSession} closed. Pending
 * blobs will store in disk rather than memory. You can re-open {@link android.app.appsearch.AppSearchSession AppSearchSession} and
 * re-write the pending blobs.
 *
 * <p>The default time to recycle pending and orphan blobs is 1 week. A blob will be considered
 * as an orphan if no {@link android.app.appsearch.GenericDocument GenericDocument} references it.
 *
 * @param handles The {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}s that identifies the blobs.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the {@link android.app.appsearch.CommitBlobResponse CommitBlobResponse}.
 * This value cannot be {@code null}.
 * @see android.app.appsearch.GenericDocument.Builder#setPropertyBlobHandle
 */

public void commitBlob(@android.annotation.NonNull java.util.Set<android.app.appsearch.AppSearchBlobHandle> handles, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.CommitBlobResponse>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Gets {@link android.app.appsearch.GenericDocument GenericDocument} objects by document IDs in a namespace from the {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * @param request a request containing a namespace and IDs to get documents for.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the pending result of performing this operation. The keys
 *     of the {@link android.app.appsearch.AppSearchBatchResult AppSearchBatchResult} represent the input document IDs from the {@link android.app.appsearch.GetByDocumentIdRequest GetByDocumentIdRequest} object. The values are either the corresponding {@link android.app.appsearch.GenericDocument GenericDocument} object for the ID on success, or an {@link android.app.appsearch.AppSearchResult AppSearchResult} object on
 *     failure. For example, if an ID is not found, the value for that ID will be set to an
 *     {@link android.app.appsearch.AppSearchResult AppSearchResult} object with result code: {@link android.app.appsearch.AppSearchResult#RESULT_NOT_FOUND      }. If an unexpected internal error occurs in the
 *     AppSearch service, {@link android.app.appsearch.BatchResultCallback#onSystemError BatchResultCallback.onSystemError} will be invoked with a
 *     {@link java.lang.Throwable Throwable}.

 * This value cannot be {@code null}.
 */

public void getByDocumentId(@android.annotation.NonNull android.app.appsearch.GetByDocumentIdRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.app.appsearch.BatchResultCallback<java.lang.String,android.app.appsearch.GenericDocument> callback) { throw new RuntimeException("Stub!"); }

/**
 * Retrieves the set of all namespaces in the current database with at least one document.
 *
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the namespaces.

 * This value cannot be {@code null}.
 */

public void getNamespaces(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<java.util.Set<java.lang.String>>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Retrieves the schema most recently successfully provided to {@link #setSchema}.
 *
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the pending results of schema.

 * This value cannot be {@code null}.
 */

public void getSchema(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.GetSchemaResponse>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Gets the storage info for this {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * <p>This may take time proportional to the number of documents and may be inefficient to call
 * repeatedly.
 *
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the storage info.

 * This value cannot be {@code null}.
 */

public void getStorageInfo(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.StorageInfo>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Opens a batch of AppSearch Blobs for reading.
 *
 * <p>Only blobs committed via {@link #commitBlob} are available for reading.
 *
 * <p class="caution">The returned {@link android.app.appsearch.OpenBlobForReadResponse OpenBlobForReadResponse} must be closed after use to
 * avoid resource leaks. Failing to close it will result in system file descriptor exhaustion.
 *
 * @param handles The {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}s that identifies the blobs.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the {@link android.app.appsearch.OpenBlobForReadResponse OpenBlobForReadResponse}.
 * This value cannot be {@code null}.
 * @see android.app.appsearch.GenericDocument.Builder#setPropertyBlobHandle
 */

public void openBlobForRead(@android.annotation.NonNull java.util.Set<android.app.appsearch.AppSearchBlobHandle> handles, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.OpenBlobForReadResponse>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Opens a batch of AppSearch Blobs for writing.
 *
 * <p>A "blob" is a large binary object. It is used to store a significant amount of data that
 * is not searchable, such as images, videos, audio files, or other binary data. Unlike other
 * fields in AppSearch, blobs are stored as blob files on disk rather than in memory, and use
 * {@link android.os.ParcelFileDescriptor} to read and write. This allows for efficient handling
 * of large, non-searchable content.
 *
 * <p>Once done writing, call {@link #commitBlob} to commit blob files.
 *
 * <p>This call will create a empty blob file for each given {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}, and a
 * {@link android.os.ParcelFileDescriptor} of that blob file will be returned in the {@link android.app.appsearch.OpenBlobForWriteResponse OpenBlobForWriteResponse}.
 *
 * <p>If the blob file is already stored in AppSearch and committed. A failed {@link android.app.appsearch.AppSearchResult AppSearchResult} with error code {@link android.app.appsearch.AppSearchResult#RESULT_ALREADY_EXISTS AppSearchResult.RESULT_ALREADY_EXISTS} will be
 * associated with the {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}.
 *
 * <p>If the blob file is already stored in AppSearch but not committed. A {@link
 * android.os.ParcelFileDescriptor} of that blob file will be returned for continue writing.
 *
 * <p>For given duplicate {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}, the same {@link
 * android.os.ParcelFileDescriptor} pointing to the same blob file will be returned.
 *
 * <p>Pending blob files won't be lost or auto-commit if {@link android.app.appsearch.AppSearchSession AppSearchSession} closed.
 * Pending blob files will be stored in disk rather than memory. You can re-open {@link android.app.appsearch.AppSearchSession AppSearchSession} and re-write the pending blob files.
 *
 * <p>A committed blob file will be considered as an orphan if no {@link android.app.appsearch.GenericDocument GenericDocument}
 * references it. Uncommitted pending blob files and orphan blobs files will be cleaned up if
 * they has been created for an extended period (default is 1 week).
 *
 * <p class="caution">The returned {@link android.app.appsearch.OpenBlobForWriteResponse OpenBlobForWriteResponse} must be closed after use to
 * avoid resource leaks. Failing to close it will result in system file descriptor exhaustion.
 *
 * @param handles The {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}s that identifies the blobs.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the {@link android.app.appsearch.OpenBlobForWriteResponse OpenBlobForWriteResponse}.
 * This value cannot be {@code null}.
 * @see android.app.appsearch.GenericDocument.Builder#setPropertyBlobHandle
 */

public void openBlobForWrite(@android.annotation.NonNull java.util.Set<android.app.appsearch.AppSearchBlobHandle> handles, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.OpenBlobForWriteResponse>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Indexes documents into the {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * <p>Each {@link android.app.appsearch.GenericDocument GenericDocument} object must have a {@code schemaType} field set to an {@link android.app.appsearch.AppSearchSchema AppSearchSchema} type that has been previously registered by calling the {@link #setSchema}
 * method.
 *
 * @param request containing documents to be indexed.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive pending result of performing this operation. The keys of
 *     the returned {@link android.app.appsearch.AppSearchBatchResult AppSearchBatchResult} are the IDs of the input documents. The values
 *     are either {@code null} if the corresponding document was successfully indexed, or a
 *     failed {@link android.app.appsearch.AppSearchResult AppSearchResult} otherwise. If an unexpected internal error occurs in the
 *     AppSearch service, {@link android.app.appsearch.BatchResultCallback#onSystemError BatchResultCallback.onSystemError} will be invoked with a
 *     {@link java.lang.Throwable Throwable}.
 */

public void put(@android.annotation.NonNull android.app.appsearch.PutDocumentsRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.app.appsearch.BatchResultCallback<java.lang.String,java.lang.Void> callback) { throw new RuntimeException("Stub!"); }

/**
 * Removes {@link android.app.appsearch.GenericDocument GenericDocument} objects by document IDs in a namespace from the {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * <p>Removed documents will no longer be surfaced by {@link #search} or {@link
 * #getByDocumentId} calls.
 *
 * <p>Once the database crosses the document count or byte usage threshold, removed documents
 * will be deleted from disk.
 *
 * @param request {@link android.app.appsearch.RemoveByDocumentIdRequest RemoveByDocumentIdRequest} with IDs in a namespace to remove from the
 *     index.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the pending result of performing this operation. The keys
 *     of the returned {@link android.app.appsearch.AppSearchBatchResult AppSearchBatchResult} represent the input IDs from the {@link android.app.appsearch.RemoveByDocumentIdRequest RemoveByDocumentIdRequest} object. The values are either {@code null} on success, or a
 *     failed {@link android.app.appsearch.AppSearchResult AppSearchResult} otherwise. IDs that are not found will return a failed
 *     {@link android.app.appsearch.AppSearchResult AppSearchResult} with a result code of {@link android.app.appsearch.AppSearchResult#RESULT_NOT_FOUND AppSearchResult.RESULT_NOT_FOUND}.
 *     If an unexpected internal error occurs in the AppSearch service, {@link android.app.appsearch.BatchResultCallback#onSystemError      } will be invoked with a {@link java.lang.Throwable Throwable}..
 */

public void remove(@android.annotation.NonNull android.app.appsearch.RemoveByDocumentIdRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.app.appsearch.BatchResultCallback<java.lang.String,java.lang.Void> callback) { throw new RuntimeException("Stub!"); }

/**
 * Removes {@link android.app.appsearch.GenericDocument GenericDocument}s from the index by Query. Documents will be removed if they
 * match the {@code queryExpression} in given namespaces and schemaTypes which is set via {@link android.app.appsearch.SearchSpec.Builder#addFilterNamespaces  } and {@link android.app.appsearch.SearchSpec.Builder#addFilterSchemas SearchSpec.Builder.addFilterSchemas}.
 *
 * <p>An empty {@code queryExpression} matches all documents.
 *
 * <p>An empty set of namespaces or schemaTypes matches all namespaces or schemaTypes in the
 * current database.
 *
 * @param queryExpression Query String to search.
 * This value cannot be {@code null}.
 * @param searchSpec Spec containing schemaTypes, namespaces and query expression indicates how
 *     document will be removed. All specific about how to scoring, ordering, snippeting and
 *     resulting will be ignored.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive errors resulting from removing the documents. If the
 *     operation succeeds, the callback will be invoked with {@code null}.
 * @throws java.lang.IllegalArgumentException if the {@link android.app.appsearch.SearchSpec SearchSpec} contains a {@link android.app.appsearch.JoinSpec JoinSpec}.
 *     {@link android.app.appsearch.JoinSpec JoinSpec} lets you join docs that are not owned by the caller, so the semantics of
 *     failures from this method would be complex.
 */

public void remove(@android.annotation.NonNull java.lang.String queryExpression, @android.annotation.NonNull android.app.appsearch.SearchSpec searchSpec, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<java.lang.Void>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Removes the blob data from AppSearch.
 *
 * <p>After this call, the blob data is removed immediately and cannot be recovered. It will not
 * accessible via {@link #openBlobForRead}. {@link #openBlobForWrite} could reopen and rewrite
 * it.
 *
 * <p>This API can be used to remove pending blob data and committed blob data.
 *
 * <p class="caution">Removing a committed blob data that is still referenced by documents will
 * leave those documents with no readable blob content. It is highly recommended to let
 * AppSearch control the blob data's life cycle. AppSearch automatically recycles orphaned and
 * pending blob data. The default time to recycle pending and orphan blob file is 1 week. A blob
 * file will be considered as an orphan if no {@link android.app.appsearch.GenericDocument GenericDocument} references it. If you want
 * to remove a committed blob data, you should remove the reference documents first.
 *
 * @param handles The {@link android.app.appsearch.AppSearchBlobHandle AppSearchBlobHandle}s that identifies the blobs.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the {@link android.app.appsearch.CommitBlobResponse CommitBlobResponse}.
 * This value cannot be {@code null}.
 * @see android.app.appsearch.GenericDocument.Builder#setPropertyBlobHandle
 */

public void removeBlob(@android.annotation.NonNull java.util.Set<android.app.appsearch.AppSearchBlobHandle> handles, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.RemoveBlobResponse>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Reports usage of a particular document by namespace and ID.
 *
 * <p>A usage report represents an event in which a user interacted with or viewed a document.
 *
 * <p>For each call to {@link #reportUsage}, AppSearch updates usage count and usage recency
 * metrics for that particular document. These metrics are used for ordering {@link #search}
 * results by the {@link android.app.appsearch.SearchSpec#RANKING_STRATEGY_USAGE_COUNT SearchSpec.RANKING_STRATEGY_USAGE_COUNT} and {@link android.app.appsearch.SearchSpec#RANKING_STRATEGY_USAGE_LAST_USED_TIMESTAMP  } ranking strategies.
 *
 * <p>Reporting usage of a document is optional.
 *
 * @param request The usage reporting request.
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive errors. If the operation succeeds, the callback will be
 *     invoked with {@code null}.
 */

public void reportUsage(@android.annotation.NonNull android.app.appsearch.ReportUsageRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<java.lang.Void>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Retrieves documents from the open {@link android.app.appsearch.AppSearchSession AppSearchSession} that match a given query string
 * and type of search provided.
 *
 * <p>Query strings can be empty, contain one term with no operators, or contain multiple terms
 * and operators.
 *
 * <p>For query strings that are empty, all documents that match the {@link android.app.appsearch.SearchSpec SearchSpec} will be
 * returned.
 *
 * <p>For query strings with a single term and no operators, documents that match the provided
 * query string and {@link android.app.appsearch.SearchSpec SearchSpec} will be returned.
 *
 * <p>The following operators are supported:
 *
 * <ul>
 *   <li>AND (implicit)
 *       <p>AND is an operator that matches documents that contain <i>all</i> provided terms.
 *       <p><b>NOTE:</b> A space between terms is treated as an "AND" operator. Explicitly
 *       including "AND" in a query string will treat "AND" as a term, returning documents that
 *       also contain "AND".
 *       <p>Example: "apple AND banana" matches documents that contain the terms "apple", "and",
 *       "banana".
 *       <p>Example: "apple banana" matches documents that contain both "apple" and "banana".
 *       <p>Example: "apple banana cherry" matches documents that contain "apple", "banana", and
 *       "cherry".
 *   <li>OR
 *       <p>OR is an operator that matches documents that contain <i>any</i> provided term.
 *       <p>Example: "apple OR banana" matches documents that contain either "apple" or
 *       "banana".
 *       <p>Example: "apple OR banana OR cherry" matches documents that contain any of "apple",
 *       "banana", or "cherry".
 *   <li>Exclusion (-)
 *       <p>Exclusion (-) is an operator that matches documents that <i>do not</i> contain the
 *       provided term.
 *       <p>Example: "-apple" matches documents that do not contain "apple".
 *   <li>Grouped Terms
 *       <p>For queries that require multiple operators and terms, terms can be grouped into
 *       subqueries. Subqueries are contained within an open "(" and close ")" parenthesis.
 *       <p>Example: "(donut OR bagel) (coffee OR tea)" matches documents that contain either
 *       "donut" or "bagel" and either "coffee" or "tea".
 *   <li>Property Restricts
 *       <p>For queries that require a term to match a specific {@link android.app.appsearch.AppSearchSchema AppSearchSchema} property
 *       of a document, a ":" must be included between the property name and the term.
 *       <p>Example: "subject:important" matches documents that contain the term "important" in
 *       the "subject" property.
 * </ul>
 *
 * <p>The above description covers the query operators that are supported on all versions of
 * AppSearch. Additional operators and their required features are described below.
 *
 * <p>LIST_FILTER_QUERY_LANGUAGE: This feature covers the expansion of the query language to
 * conform to the definition of the list filters language (https://aip.dev/160). This includes:
 *
 * <ul>
 *   <li>addition of explicit 'AND' and 'NOT' operators
 *   <li>property restricts are allowed with groupings (ex. "prop:(a OR b)")
 *   <li>addition of custom functions to control matching
 * </ul>
 *
 * <p>The newly added custom functions covered by this feature are:
 *
 * <ul>
 *   <li>createList(String...)
 *   <li>search(String, {@code List<String>})
 *   <li>propertyDefined(String)
 * </ul>
 *
 * <p>createList takes a variable number of strings and returns a list of strings. It is for use
 * with search.
 *
 * <p>search takes a query string that will be parsed according to the supported query language
 * and an optional list of strings that specify the properties to be restricted to. This exists
 * as a convenience for multiple property restricts. So, for example, the query `(subject:foo OR
 * body:foo) (subject:bar OR body:bar)` could be rewritten as `search("foo bar",
 * createList("subject", "body"))`.
 *
 * <p>propertyDefined takes a string specifying the property of interest and matches all
 * documents of any type that defines the specified property (ex.
 * `propertyDefined("sender.name")`). Note that propertyDefined will match so long as the
 * document's type defines the specified property. Unlike the "hasProperty" function below, this
 * function does NOT require that the document actually hold any values for this property.
 *
 * <p>NUMERIC_SEARCH: This feature covers numeric search expressions. In the query language, the
 * values of properties that have {@link android.app.appsearch.AppSearchSchema.LongPropertyConfig#INDEXING_TYPE_RANGE AppSearchSchema.LongPropertyConfig.INDEXING_TYPE_RANGE}
 * set can be matched with a numeric search expression (the property, a supported comparator and
 * an integer value). Supported comparators are <, <=, ==, >= and >.
 *
 * <p>Ex. `price < 10` will match all documents that has a numeric value in its price property
 * that is less than 10.
 *
 * <p>VERBATIM_SEARCH: This feature covers the verbatim string operator (quotation marks).
 *
 * <p>Ex. `"foo/bar" OR baz` will ensure that 'foo/bar' is treated as a single 'verbatim' token.
 *
 * <p>LIST_FILTER_HAS_PROPERTY_FUNCTION: This feature covers the "hasProperty" function in query
 * expressions, which takes a string specifying the property of interest and matches all
 * documents that hold values for this property. Not to be confused with the "propertyDefined"
 * function, which checks whether a document's schema has defined the property, instead of
 * whether a document itself has this property.
 *
 * <p>Ex. `foo hasProperty("sender.name")` will return all documents that have the term "foo"
 * AND have values in the property "sender.name". Consider two documents, documentA and
 * documentB, of the same schema with an optional property "sender.name". If documentA sets
 * "foo" in this property but documentB does not, then `hasProperty("sender.name")` will only
 * match documentA. However, `propertyDefined("sender.name")` will match both documentA and
 * documentB, regardless of whether a value is actually set.
 *
 * <p>LIST_FILTER_MATCH_SCORE_EXPRESSION_FUNCTION: This feature covers the
 * "matchScoreExpression" function in query expressions.
 *
 * <p>Usage: matchScoreExpression({score_expression}, {low}, {high})
 *
 * <ul>
 *   <li>matchScoreExpression matches all documents with scores falling within the specified
 *       range. These scores are calculated using the provided score expression, which adheres
 *       to the syntax defined in {@link android.app.appsearch.SearchSpec.Builder#setRankingStrategy(java.lang.String) SearchSpec.Builder.setRankingStrategy(String)}.
 *   <li>"score_expression" is a string value that specifies the score expression.
 *   <li>"low" and "high" are floating point numbers that specify the score range. The "high"
 *       parameter is optional; if not provided, it defaults to positive infinity.
 * </ul>
 *
 * <p>Ex. `matchScoreExpression("this.documentScore()", 3, 4)` will return all documents that
 * have document scores from 3 to 4.
 *
 * <p>SCHEMA_EMBEDDING_PROPERTY_CONFIG: This feature covers the "semanticSearch" and
 * "getEmbeddingParameter" functions in query expressions, which are used for semantic search.
 *
 * <p>Usage: semanticSearch(getEmbeddingParameter({embedding_index}), {low}, {high}, {metric})
 *
 * <ul>
 *   <li>semanticSearch matches all documents that have at least one embedding vector with a
 *       matching model signature (see {@link android.app.appsearch.EmbeddingVector#getModelSignature() EmbeddingVector.getModelSignature()}) and a
 *       similarity score within the range specified based on the provided metric.
 *   <li>getEmbeddingParameter({embedding_index}) retrieves the embedding search passed in
 *       {@link android.app.appsearch.SearchSpec.Builder#addEmbeddingParameters SearchSpec.Builder.addEmbeddingParameters} based on the index specified, which
 *       starts from 0.
 *   <li>"low" and "high" are floating point numbers that specify the similarity score range. If
 *       omitted, they default to negative and positive infinity, respectively.
 *   <li>"metric" is a string value that specifies how embedding similarities should be
 *       calculated. If omitted, it defaults to the metric specified in {@link android.app.appsearch.SearchSpec.Builder#setDefaultEmbeddingSearchMetricType(int)        }. Possible values:
 *       <ul>
 *         <li>"COSINE"
 *         <li>"DOT_PRODUCT"
 *         <li>"EUCLIDEAN"
 *       </ul>
 * </ul>
 *
 * <p>Examples:
 *
 * <ul>
 *   <li>Basic: semanticSearch(getEmbeddingParameter(0), 0.5, 1, "COSINE")
 *   <li>With a property restriction: property1:semanticSearch(getEmbeddingParameter(0), 0.5, 1)
 *   <li>Hybrid: foo OR semanticSearch(getEmbeddingParameter(0), 0.5, 1)
 *   <li>Complex: (foo OR semanticSearch(getEmbeddingParameter(0), 0.5, 1)) AND bar
 * </ul>
 *
 * <p>SEARCH_SPEC_SEARCH_STRING_PARAMETERS: This feature covers the "getSearchStringParameter"
 * function in query expressions, which substitutes the string provided at the same index in
 * {@link android.app.appsearch.SearchSpec.Builder#addSearchStringParameters SearchSpec.Builder.addSearchStringParameters} into the query as plain text. This
 * string is then segmented, normalized and stripped of punctuation-only segments. The remaining
 * tokens are then AND'd together. This function is useful for callers who wish to provide user
 * input, but want to ensure that that user input does not invoke any query operators.
 *
 * <p>Usage: getSearchStringParameter({search_parameter_strings_index})
 *
 * <p>Ex. `foo OR getSearchStringParameter(0)` with {@link android.app.appsearch.SearchSpec#getSearchStringParameters SearchSpec.getSearchStringParameters}
 * returning {"bar OR baz."}. The string "bar OR baz." will be segmented into "bar", "OR",
 * "baz", ".". Punctuation is removed and the segments are normalized to "bar", "or", "baz".
 * This query will be equivalent to `foo OR (bar AND or AND baz)`.
 *
 * <p>Additional search specifications, such as filtering by {@link android.app.appsearch.AppSearchSchema AppSearchSchema} type or
 * adding projection, can be set by calling the corresponding {@link android.app.appsearch.SearchSpec.Builder SearchSpec.Builder} setter.
 *
 * <p>This method is lightweight. The heavy work will be done in {@link android.app.appsearch.SearchResults#getNextPage  }.
 *
 * @param queryExpression query string to search.
 * This value cannot be {@code null}.
 * @param searchSpec spec for setting document filters, adding projection, setting term match
 *     type, etc.
 * This value cannot be {@code null}.
 * @return a {@link android.app.appsearch.SearchResults SearchResults} object for retrieved matched documents.
 
 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SearchResults search(@android.annotation.NonNull java.lang.String queryExpression, @android.annotation.NonNull android.app.appsearch.SearchSpec searchSpec) { throw new RuntimeException("Stub!"); }

/**
 * Retrieves suggested Strings that could be used as {@code queryExpression} in {@link
 * #search(java.lang.String,android.app.appsearch.SearchSpec)} API.
 *
 * <p>The {@code suggestionQueryExpression} can contain one term with no operators, or contain
 * multiple terms and operators. Operators will be considered as a normal term. Please see the
 * operator examples below. The {@code suggestionQueryExpression} must end with a valid term,
 * the suggestions are generated based on the last term. If the input {@code
 * suggestionQueryExpression} doesn't have a valid token, AppSearch will return an empty result
 * list. Please see the invalid examples below.
 *
 * <p>Example: if there are following documents with content stored in AppSearch.
 *
 * <ul>
 *   <li>document1: "term1"
 *   <li>document2: "term1 term2"
 *   <li>document3: "term1 term2 term3"
 *   <li>document4: "org"
 * </ul>
 *
 * <p>Search suggestions with the single term {@code suggestionQueryExpression} "t", the
 * suggested results are:
 *
 * <ul>
 *   <li>"term1" - Use it to be queryExpression in {@link #search} could get 3 {@link android.app.appsearch.SearchResult SearchResult}s, which contains document 1, 2 and 3.
 *   <li>"term2" - Use it to be queryExpression in {@link #search} could get 2 {@link android.app.appsearch.SearchResult SearchResult}s, which contains document 2 and 3.
 *   <li>"term3" - Use it to be queryExpression in {@link #search} could get 1 {@link android.app.appsearch.SearchResult SearchResult}, which contains document 3.
 * </ul>
 *
 * <p>Search suggestions with the multiple term {@code suggestionQueryExpression} "org t", the
 * suggested result will be "org term1" - The last token is completed by the suggested String.
 *
 * <p>Operators in {@link #search} are supported.
 *
 * <p><b>NOTE:</b> Exclusion and Grouped Terms in the last term is not supported.
 *
 * <p>example: "apple -f": This Api will throw an {@link
 * android.app.appsearch.exceptions.AppSearchException} with {@link android.app.appsearch.AppSearchResult#RESULT_INVALID_ARGUMENT  }.
 *
 * <p>example: "apple (f)": This Api will return an empty results.
 *
 * <p>Invalid example: All these input {@code suggestionQueryExpression} don't have a valid last
 * token, AppSearch will return an empty result list.
 *
 * <ul>
 *   <li>"" - Empty {@code suggestionQueryExpression}.
 *   <li>"(f)" - Ending in a closed brackets.
 *   <li>"f:" - Ending in an operator.
 *   <li>"f " - Ending in trailing space.
 * </ul>
 *
 * @param suggestionQueryExpression the non empty query string to search suggestions
 * This value cannot be {@code null}.
 * @param searchSuggestionSpec spec for setting document filters
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the pending result of performing this operation, which is
 *     a List of {@link android.app.appsearch.SearchSuggestionResult SearchSuggestionResult} on success. The returned suggestion Strings are
 *     ordered by the number of {@link android.app.appsearch.SearchResult SearchResult} you could get by using that suggestion in
 *     {@link #search}.
 * This value cannot be {@code null}.
 * @see #search(String, SearchSpec)
 */

public void searchSuggestion(@android.annotation.NonNull java.lang.String suggestionQueryExpression, @android.annotation.NonNull android.app.appsearch.SearchSuggestionSpec searchSuggestionSpec, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<java.util.List<android.app.appsearch.SearchSuggestionResult>>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Sets the visibility configuration for all blob namespaces within an appsearch database.
 *
 * <p>Blobs under the same namespace will share same visibility settings.
 *
 * <p>The default setting is blobs will be only visible to the owner package and System. To
 * configure other kinds of sharing, set {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig} via {@link android.app.appsearch.SetBlobVisibilityRequest SetBlobVisibilityRequest}.
 *
 * @param request The request holds visibility settings for all blob namespaces
 * This value cannot be {@code null}.
 * @param executor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the pending result of performing this operation which
 *     resolves to {@code null} on success.
 */

public void setBlobVisibility(@android.annotation.NonNull android.app.appsearch.SetBlobVisibilityRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<java.lang.Void>> callback) { throw new RuntimeException("Stub!"); }

/**
 * Sets the schema that represents the organizational structure of data within the AppSearch
 * database.
 *
 * <p>Upon creating an {@link android.app.appsearch.AppSearchSession AppSearchSession}, {@link #setSchema} should be called. If the
 * schema needs to be updated, or it has not been previously set, then the provided schema will
 * be saved and persisted to disk. Otherwise, {@link #setSchema} is handled efficiently as a
 * no-op call.
 *
 * @param request the schema to set or update the AppSearch database to.
 * This value cannot be {@code null}.
 * @param workExecutor Executor on which to schedule heavy client-side background work such as
 *     transforming documents.
 * This value cannot be {@code null}.
 * @param callbackExecutor Executor on which to invoke the callback.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback Callback to receive the result of setting the schema.

 * This value cannot be {@code null}.
 */

public void setSchema(@android.annotation.NonNull android.app.appsearch.SetSchemaRequest request, @android.annotation.NonNull java.util.concurrent.Executor workExecutor, @android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull java.util.function.Consumer<android.app.appsearch.AppSearchResult<android.app.appsearch.SetSchemaResponse>> callback) { throw new RuntimeException("Stub!"); }
}

