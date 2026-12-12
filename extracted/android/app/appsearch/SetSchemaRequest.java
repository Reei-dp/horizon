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

import java.util.Map;

/**
 * Encapsulates a request to update the schema of an {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * <p>The schema is composed of a collection of {@link android.app.appsearch.AppSearchSchema AppSearchSchema} objects, each of which
 * defines a unique type of data.
 *
 * <p>The first call to SetSchemaRequest will set the provided schema and store it within the {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * <p>Subsequent calls will compare the provided schema to the previously saved schema, to determine
 * how to treat existing documents.
 *
 * <p>The following types of schema modifications are always safe and are made without deleting any
 * existing documents:
 *
 * <ul>
 *   <li>Addition of new {@link android.app.appsearch.AppSearchSchema AppSearchSchema} types
 *   <li>Addition of new properties to an existing {@link android.app.appsearch.AppSearchSchema AppSearchSchema} type
 *   <li>Changing the cardinality of a property to be less restrictive
 * </ul>
 *
 * <p>The following types of schema changes are not backwards compatible:
 *
 * <ul>
 *   <li>Removal of an existing {@link android.app.appsearch.AppSearchSchema AppSearchSchema} type
 *   <li>Removal of a property from an existing {@link android.app.appsearch.AppSearchSchema AppSearchSchema} type
 *   <li>Changing the data type of an existing property
 *   <li>Changing the cardinality of a property to be more restrictive
 * </ul>
 *
 * <p>Providing a schema with incompatible changes, will throw an {@link
 * android.app.appsearch.exceptions.AppSearchException}, with a message describing the
 * incompatibility. As a result, the previously set schema will remain unchanged.
 *
 * <p>Backward incompatible changes can be made by :
 *
 * <ul>
 *   <li>setting {@link android.app.appsearch.SetSchemaRequest.Builder#setForceOverride SetSchemaRequest.Builder.setForceOverride} method to {@code true}. This
 *       deletes all documents that are incompatible with the new schema. The new schema is then
 *       saved and persisted to disk.
 *   <li>Add a {@link android.app.appsearch.Migrator Migrator} for each incompatible type and make no deletion. The migrator will
 *       migrate documents from its old schema version to the new version. Migrated types will be
 *       set into both {@link android.app.appsearch.SetSchemaResponse#getIncompatibleTypes() SetSchemaResponse.getIncompatibleTypes()} and {@link android.app.appsearch.SetSchemaResponse#getMigratedTypes()        }. See the migration section below.
 * </ul>
 *
 * @see android.app.appsearch.AppSearchSession#setSchema
 * @see android.app.appsearch.Migrator
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SetSchemaRequest {

SetSchemaRequest() { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}

 * @param other This value may be {@code null}.
 */

public boolean equals(@android.annotation.Nullable java.lang.Object other) { throw new RuntimeException("Stub!"); }

/**
 * Returns the map of {@link android.app.appsearch.Migrator Migrator}, the key will be the schema type of the {@link android.app.appsearch.Migrator Migrator}
 * associated with.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Map<java.lang.String,android.app.appsearch.Migrator> getMigrators() { throw new RuntimeException("Stub!"); }

/**
 * Returns a mapping of publicly visible schemas to the {@link android.app.appsearch.PackageIdentifier PackageIdentifier} specifying the
 * package the schemas are from.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Map<java.lang.String,android.app.appsearch.PackageIdentifier> getPubliclyVisibleSchemas() { throw new RuntimeException("Stub!"); }

/**
 * Returns a mapping of schema types to the Map of {@link android.Manifest.permission}
 * combinations that querier must hold to access that schema type.
 *
 * <p>The querier could read the {@link android.app.appsearch.GenericDocument GenericDocument} objects under the {@code schemaType} if
 * they holds ALL required permissions of ANY of the individual value sets.
 *
 * <p>For example, if the Map contains {@code {% verbatim %}{{permissionA, PermissionB},
 * {PermissionC, PermissionD}, {PermissionE}}{% endverbatim %}}.
 *
 * <ul>
 *   <li>A querier holds both PermissionA and PermissionB has access.
 *   <li>A querier holds both PermissionC and PermissionD has access.
 *   <li>A querier holds only PermissionE has access.
 *   <li>A querier holds both PermissionA and PermissionE has access.
 *   <li>A querier holds only PermissionA doesn't have access.
 *   <li>A querier holds both PermissionA and PermissionC doesn't have access.
 * </ul>
 *
 * <p>It’s inefficient to call this method repeatedly.
 *
 * @return The map contains schema type and all combinations of required permission for querier
 *     to access it. The supported Permission are {@link android.app.appsearch.SetSchemaRequest#READ_SMS SetSchemaRequest.READ_SMS}, {@link android.app.appsearch.SetSchemaRequest#READ_CALENDAR      }, {@link android.app.appsearch.SetSchemaRequest#READ_CONTACTS SetSchemaRequest.READ_CONTACTS}, {@link android.app.appsearch.SetSchemaRequest#READ_EXTERNAL_STORAGE      }, {@link android.app.appsearch.SetSchemaRequest#READ_HOME_APP_SEARCH_DATA      } and {@link android.app.appsearch.SetSchemaRequest#READ_ASSISTANT_APP_SEARCH_DATA      }.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Map<java.lang.String,java.util.Set<java.util.Set<java.lang.Integer>>> getRequiredPermissionsForSchemaTypeVisibility() { throw new RuntimeException("Stub!"); }

/**
 * Returns the {@link android.app.appsearch.AppSearchSchema AppSearchSchema} types that are part of this request.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Set<android.app.appsearch.AppSearchSchema> getSchemas() { throw new RuntimeException("Stub!"); }

/**
 * Returns all the schema types that are opted out of being displayed and visible on any system
 * UI surface.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Set<java.lang.String> getSchemasNotDisplayedBySystem() { throw new RuntimeException("Stub!"); }

/**
 * Returns a mapping of schema types to the set of {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig} that have
 * access to that schema type.
 *
 * <p>It’s inefficient to call this method repeatedly.
 *
 * @see android.app.appsearch.SetSchemaRequest.Builder#addSchemaTypeVisibleToConfig

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Map<java.lang.String,java.util.Set<android.app.appsearch.SchemaVisibilityConfig>> getSchemasVisibleToConfigs() { throw new RuntimeException("Stub!"); }

/**
 * Returns a mapping of schema types to the set of packages that have access to that schema
 * type.
 *
 * <p>It’s inefficient to call this method repeatedly.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Map<java.lang.String,java.util.Set<android.app.appsearch.PackageIdentifier>> getSchemasVisibleToPackages() { throw new RuntimeException("Stub!"); }

/**
 * Returns the database overall schema version.
 * @return Value is 1 or greater
 */

public int getVersion() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

/** Returns whether this request will force the schema to be overridden. */

public boolean isForceOverride() { throw new RuntimeException("Stub!"); }

/**
 * The {@link android.Manifest.permission#READ_ASSISTANT_APP_SEARCH_DATA} AppSearch supported in
 * {@link android.app.appsearch.SetSchemaRequest.Builder#addRequiredPermissionsForSchemaTypeVisibility SetSchemaRequest.Builder.addRequiredPermissionsForSchemaTypeVisibility}
 */

public static final int READ_ASSISTANT_APP_SEARCH_DATA = 6; // 0x6

/**
 * The {@link android.Manifest.permission#READ_CALENDAR} AppSearch supported in {@link android.app.appsearch.SetSchemaRequest.Builder#addRequiredPermissionsForSchemaTypeVisibility  }
 */

public static final int READ_CALENDAR = 2; // 0x2

/**
 * The {@link android.Manifest.permission#READ_CONTACTS} AppSearch supported in {@link android.app.appsearch.SetSchemaRequest.Builder#addRequiredPermissionsForSchemaTypeVisibility  }
 */

public static final int READ_CONTACTS = 3; // 0x3

/**
 * The {@link android.Manifest.permission#READ_EXTERNAL_STORAGE} AppSearch supported in {@link android.app.appsearch.SetSchemaRequest.Builder#addRequiredPermissionsForSchemaTypeVisibility  }
 */

public static final int READ_EXTERNAL_STORAGE = 4; // 0x4

/**
 * The {@link android.Manifest.permission#READ_HOME_APP_SEARCH_DATA} AppSearch supported in
 * {@link android.app.appsearch.SetSchemaRequest.Builder#addRequiredPermissionsForSchemaTypeVisibility SetSchemaRequest.Builder.addRequiredPermissionsForSchemaTypeVisibility}
 */

public static final int READ_HOME_APP_SEARCH_DATA = 5; // 0x5

/**
 * The {@link android.Manifest.permission#READ_SMS} AppSearch supported in {@link android.app.appsearch.SetSchemaRequest.Builder#addRequiredPermissionsForSchemaTypeVisibility  }
 */

public static final int READ_SMS = 1; // 0x1
/** Builder for {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest} objects. */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

/** Creates a new {@link android.app.appsearch.SetSchemaRequest.Builder SetSchemaRequest.Builder}. */

public Builder() { throw new RuntimeException("Stub!"); }

/**
 * Creates a {@link android.app.appsearch.SetSchemaRequest.Builder SetSchemaRequest.Builder} from the given {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest}.
 * @param request This value cannot be {@code null}.
 */

public Builder(@android.annotation.NonNull android.app.appsearch.SetSchemaRequest request) { throw new RuntimeException("Stub!"); }

/**
 * Adds a set of required Android {@link android.Manifest.permission} combination to the
 * given schema type.
 *
 * <p>If the querier holds ALL of the required permissions in this combination, they will
 * have access to read {@link android.app.appsearch.GenericDocument GenericDocument} objects of the given schema type.
 *
 * <p>You can call this method to add multiple permission combinations, and the querier will
 * have access if they holds ANY of the combinations.
 *
 * <p>The supported Permissions are {@link #READ_SMS}, {@link #READ_CALENDAR}, {@link
 * #READ_CONTACTS}, {@link #READ_EXTERNAL_STORAGE}, {@link #READ_HOME_APP_SEARCH_DATA} and
 * {@link #READ_ASSISTANT_APP_SEARCH_DATA}.
 *
 * <p>The relationship between permissions added in this method and package visibility
 * setting {@link #setSchemaTypeVisibilityForPackage} is "OR". The caller could access the
 * schema if they match ANY requirements. If you want to set "AND" requirements like a
 * caller must hold required permissions AND it is a specified package, please use {@link
 * #addSchemaTypeVisibleToConfig}.
 *
 * @see android.Manifest.permission#READ_SMS
 * @see android.Manifest.permission#READ_CALENDAR
 * @see android.Manifest.permission#READ_CONTACTS
 * @see android.Manifest.permission#READ_EXTERNAL_STORAGE
 * @see android.Manifest.permission#READ_HOME_APP_SEARCH_DATA
 * @see android.Manifest.permission#READ_ASSISTANT_APP_SEARCH_DATA
 * @param schemaType The schema type to set visibility on.
 * This value cannot be {@code null}.
 * @param permissions A set of required Android permissions the caller need to hold to
 *     access {@link android.app.appsearch.GenericDocument GenericDocument} objects that under the given schema.
 * Value is {@link android.app.appsearch.SetSchemaRequest#READ_SMS}, {@link android.app.appsearch.SetSchemaRequest#READ_CALENDAR}, {@link android.app.appsearch.SetSchemaRequest#READ_CONTACTS}, {@link android.app.appsearch.SetSchemaRequest#READ_EXTERNAL_STORAGE}, {@link android.app.appsearch.SetSchemaRequest#READ_HOME_APP_SEARCH_DATA}, {@link android.app.appsearch.SetSchemaRequest#READ_ASSISTANT_APP_SEARCH_DATA}, android.app.appsearch.SetSchemaRequest.ENTERPRISE_ACCESS, android.app.appsearch.SetSchemaRequest.MANAGED_PROFILE_CONTACTS_ACCESS, android.app.appsearch.SetSchemaRequest.EXECUTE_APP_FUNCTIONS, or android.app.appsearch.SetSchemaRequest.PACKAGE_USAGE_STATS
 * This value cannot be {@code null}.
 * @throws java.lang.IllegalArgumentException – if input unsupported permission.
 
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder addRequiredPermissionsForSchemaTypeVisibility(@android.annotation.NonNull java.lang.String schemaType, @android.annotation.NonNull java.util.Set<java.lang.Integer> permissions) { throw new RuntimeException("Stub!"); }

/**
 * Sets the documents from the provided {@code schemaType} can be read by the caller if they
 * match the ALL visibility requirements set in {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig}.
 *
 * <p>The requirements in a {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig} is "AND" relationship. A caller
 * must match ALL requirements to access the schema. For example, a caller must hold
 * required permissions AND it is a specified package.
 *
 * <p>You can call this method repeatedly to add multiple {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig}s,
 * and the querier will have access if they match ANY of the {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig}.
 *
 * @param schemaType The schema type to set visibility on.
 * This value cannot be {@code null}.
 * @param schemaVisibilityConfig The {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig} holds all requirements
 *     that a call must to match to access the schema.
 
 * This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder addSchemaTypeVisibleToConfig(@android.annotation.NonNull java.lang.String schemaType, @android.annotation.NonNull android.app.appsearch.SchemaVisibilityConfig schemaVisibilityConfig) { throw new RuntimeException("Stub!"); }

/**
 * Adds one or more {@link android.app.appsearch.AppSearchSchema AppSearchSchema} types to the schema.
 *
 * <p>An {@link android.app.appsearch.AppSearchSchema AppSearchSchema} object represents one type of structured data.
 *
 * <p>Any documents of these types will be displayed on system UI surfaces by default.
 
 * @param schemas This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder addSchemas(@android.annotation.NonNull android.app.appsearch.AppSearchSchema... schemas) { throw new RuntimeException("Stub!"); }

/**
 * Adds a collection of {@link android.app.appsearch.AppSearchSchema AppSearchSchema} objects to the schema.
 *
 * <p>An {@link android.app.appsearch.AppSearchSchema AppSearchSchema} object represents one type of structured data.
 
 * @param schemas This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder addSchemas(@android.annotation.NonNull java.util.Collection<android.app.appsearch.AppSearchSchema> schemas) { throw new RuntimeException("Stub!"); }

/**
 * Builds a new {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest} object.
 *
 * @throws java.lang.IllegalArgumentException if schema types were referenced, but the corresponding
 *     {@link android.app.appsearch.AppSearchSchema AppSearchSchema} type was never added.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest build() { throw new RuntimeException("Stub!"); }

/**
 * Clears all {@link android.app.appsearch.Migrator Migrator}s.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder clearMigrators() { throw new RuntimeException("Stub!"); }

/**
 * Clears all required permissions combinations for the given schema type.
 * @param schemaType This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder clearRequiredPermissionsForSchemaTypeVisibility(@android.annotation.NonNull java.lang.String schemaType) { throw new RuntimeException("Stub!"); }

/**
 * Clears all visible to {@link android.app.appsearch.SchemaVisibilityConfig SchemaVisibilityConfig} for the given schema type.
 * @param schemaType This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder clearSchemaTypeVisibleToConfigs(@android.annotation.NonNull java.lang.String schemaType) { throw new RuntimeException("Stub!"); }

/**
 * Clears all {@link android.app.appsearch.AppSearchSchema AppSearchSchema}s from the list of schemas.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder clearSchemas() { throw new RuntimeException("Stub!"); }

/**
 * Sets whether or not to override the current schema in the {@link android.app.appsearch.AppSearchSession AppSearchSession}
 * database.
 *
 * <p>Call this method whenever backward incompatible changes need to be made by setting
 * {@code forceOverride} to {@code true}. As a result, during execution of the setSchema
 * operation, all documents that are incompatible with the new schema will be deleted and
 * the new schema will be saved and persisted.
 *
 * <p>By default, this is {@code false}.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setForceOverride(boolean forceOverride) { throw new RuntimeException("Stub!"); }

/**
 * Sets the {@link android.app.appsearch.Migrator Migrator} associated with the given SchemaType.
 *
 * <p>The {@link android.app.appsearch.Migrator Migrator} migrates all {@link android.app.appsearch.GenericDocument GenericDocument}s under given schema type
 * from the current version number stored in AppSearch to the final version set via {@link
 * #setVersion}.
 *
 * <p>A {@link android.app.appsearch.Migrator Migrator} will be invoked if the current version number stored in AppSearch
 * is different from the final version set via {@link #setVersion} and {@link android.app.appsearch.Migrator#shouldMigrate  } returns {@code true}.
 *
 * <p>The target schema type of the output {@link android.app.appsearch.GenericDocument GenericDocument} of {@link android.app.appsearch.Migrator#onUpgrade  } or {@link android.app.appsearch.Migrator#onDowngrade Migrator.onDowngrade} must exist in this {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest}.
 *
 * @param schemaType The schema type to set migrator on.
 * This value cannot be {@code null}.
 * @param migrator The migrator translates a document from its current version to the final
 *     version set via {@link #setVersion}.
 * This value cannot be {@code null}.
 * @see android.app.appsearch.SetSchemaRequest.Builder#setVersion
 * @see SetSchemaRequest.Builder#addSchemas
 * @see android.app.appsearch.AppSearchSession#setSchema
 
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setMigrator(@android.annotation.NonNull java.lang.String schemaType, @android.annotation.NonNull android.app.appsearch.Migrator migrator) { throw new RuntimeException("Stub!"); }

/**
 * Sets a Map of {@link android.app.appsearch.Migrator Migrator}s.
 *
 * <p>The key of the map is the schema type that the {@link android.app.appsearch.Migrator Migrator} value applies to.
 *
 * <p>The {@link android.app.appsearch.Migrator Migrator} migrates all {@link android.app.appsearch.GenericDocument GenericDocument}s under given schema type
 * from the current version number stored in AppSearch to the final version set via {@link
 * #setVersion}.
 *
 * <p>A {@link android.app.appsearch.Migrator Migrator} will be invoked if the current version number stored in AppSearch
 * is different from the final version set via {@link #setVersion} and {@link android.app.appsearch.Migrator#shouldMigrate  } returns {@code true}.
 *
 * <p>The target schema type of the output {@link android.app.appsearch.GenericDocument GenericDocument} of {@link android.app.appsearch.Migrator#onUpgrade  } or {@link android.app.appsearch.Migrator#onDowngrade Migrator.onDowngrade} must exist in this {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest}.
 *
 * @param migrators A {@link java.util.Map Map} of migrators that translate a document from its current
 *     version to the final version set via {@link #setVersion}. The key of the map is the
 *     schema type that the {@link android.app.appsearch.Migrator Migrator} value applies to.
 * This value cannot be {@code null}.
 * @see android.app.appsearch.SetSchemaRequest.Builder#setVersion
 * @see SetSchemaRequest.Builder#addSchemas
 * @see android.app.appsearch.AppSearchSession#setSchema
 
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setMigrators(@android.annotation.NonNull java.util.Map<java.lang.String,android.app.appsearch.Migrator> migrators) { throw new RuntimeException("Stub!"); }

/**
 * Specify that the schema should be publicly available, to packages which already have
 * visibility to {@code packageIdentifier}. This visibility is determined by the result of
 * {@link android.content.pm.PackageManager#canPackageQuery}.
 *
 * <p>It is possible for the packageIdentifier parameter to be different from the package
 * performing the indexing. This might happen in the case of an on-device indexer processing
 * information about various packages. The visibility will be the same regardless of which
 * package indexes the document, as the visibility is based on the packageIdentifier
 * parameter.
 *
 * <p>If this is called repeatedly with the same schema, the {@link android.app.appsearch.PackageIdentifier PackageIdentifier} in
 * the last call will be used as the "from" package for that schema.
 *
 * <p>Calling this with packageIdentifier set to null is valid, and will remove public
 * visibility for the schema.
 *
 * @param schema the schema to make publicly accessible.
 * This value cannot be {@code null}.
 * @param packageIdentifier if an app can see this package via
 *     PackageManager#canPackageQuery, it will be able to see the documents of type {@code
 *     schema}.

 * This value may be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setPubliclyVisibleSchema(@android.annotation.NonNull java.lang.String schema, @android.annotation.Nullable android.app.appsearch.PackageIdentifier packageIdentifier) { throw new RuntimeException("Stub!"); }

/**
 * Sets whether or not documents from the provided {@code schemaType} will be displayed and
 * visible on any system UI surface.
 *
 * <p>This setting applies to the provided {@code schemaType} only, and does not persist
 * across {@link android.app.appsearch.AppSearchSession#setSchema AppSearchSession.setSchema} calls.
 *
 * <p>The default behavior, if this method is not called, is to allow types to be displayed
 * on system UI surfaces.
 *
 * @param schemaType The name of an {@link android.app.appsearch.AppSearchSchema AppSearchSchema} within the same {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest}, which will be configured.
 * This value cannot be {@code null}.
 * @param displayed Whether documents of this type will be displayed on system UI surfaces.
 
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setSchemaTypeDisplayedBySystem(@android.annotation.NonNull java.lang.String schemaType, boolean displayed) { throw new RuntimeException("Stub!"); }

/**
 * Sets whether or not documents from the provided {@code schemaType} can be read by the
 * specified package.
 *
 * <p>Each package is represented by a {@link android.app.appsearch.PackageIdentifier PackageIdentifier}, containing a package name
 * and a byte array of type {@link android.content.pm.PackageManager#CERT_INPUT_SHA256}.
 *
 * <p>To opt into one-way data sharing with another application, the developer will need to
 * explicitly grant the other application’s package name and certificate Read access to its
 * data.
 *
 * <p>For two-way data sharing, both applications need to explicitly grant Read access to
 * one another.
 *
 * <p>By default, data sharing between applications is disabled.
 *
 * <p>The relationship between permissions added in this method and package visibility
 * setting {@link #setSchemaTypeVisibilityForPackage} is "OR". The caller could access the
 * schema if they match ANY requirements. If you want to set "AND" requirements like a
 * caller must hold required permissions AND it is a specified package, please use {@link
 * #addSchemaTypeVisibleToConfig}.
 *
 * @param schemaType The schema type to set visibility on.
 * This value cannot be {@code null}.
 * @param visible Whether the {@code schemaType} will be visible or not.
 * @param packageIdentifier Represents the package that will be granted visibility.
 
 * This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setSchemaTypeVisibilityForPackage(@android.annotation.NonNull java.lang.String schemaType, boolean visible, @android.annotation.NonNull android.app.appsearch.PackageIdentifier packageIdentifier) { throw new RuntimeException("Stub!"); }

/**
 * Sets the version number of the overall {@link android.app.appsearch.AppSearchSchema AppSearchSchema} in the database.
 *
 * <p>The {@link android.app.appsearch.AppSearchSession AppSearchSession} database can only ever hold documents for one version at
 * a time.
 *
 * <p>Setting a version number that is different from the version number currently stored in
 * AppSearch will result in AppSearch calling the {@link android.app.appsearch.Migrator Migrator}s provided to {@link android.app.appsearch.AppSearchSession#setSchema  } to migrate the documents already in AppSearch from the
 * previous version to the one set in this request. The version number can be updated
 * without any other changes to the set of schemas.
 *
 * <p>The version number can stay the same, increase, or decrease relative to the current
 * version number that is already stored in the {@link android.app.appsearch.AppSearchSession AppSearchSession} database.
 *
 * <p>The version of an empty database will always be 0. You cannot set version to the
 * {@link android.app.appsearch.SetSchemaRequest SetSchemaRequest}, if it doesn't contains any {@link android.app.appsearch.AppSearchSchema AppSearchSchema}.
 *
 * @param version A positive integer representing the version of the entire set of schemas
 *     represents the version of the whole schema in the {@link android.app.appsearch.AppSearchSession AppSearchSession} database,
 *     default version is 1.
 * Value is 1 or greater
 * @throws java.lang.IllegalArgumentException if the version is negative.
 * @see android.app.appsearch.AppSearchSession#setSchema
 * @see android.app.appsearch.Migrator
 * @see android.app.appsearch.SetSchemaRequest.Builder#setMigrator
 
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.app.appsearch.SetSchemaRequest.Builder setVersion(int version) { throw new RuntimeException("Stub!"); }
}

}

