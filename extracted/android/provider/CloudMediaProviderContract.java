/*
 * Copyright (C) 2021 The Android Open Source Project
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


package android.provider;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.UUID;

/**
 * Defines the contract between a cloud media provider and the OS.
 * <p>
 * To create a cloud media provider, extend {@link android.provider.CloudMediaProvider CloudMediaProvider}, which
 * provides a foundational implementation of this contract.
 *
 * @see android.provider.CloudMediaProvider
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class CloudMediaProviderContract {

CloudMediaProviderContract() { throw new RuntimeException("Stub!"); }

/**
 * Limits the query results to only media items matching the given album id.
 * <p>
 * If the provider handled the album filter, they must also add the {@link #EXTRA_ALBUM_ID}
 * key to the array of {@link android.content.ContentResolver#EXTRA_HONORED_ARGS ContentResolver.EXTRA_HONORED_ARGS} as part of the returned
 * {@link android.database.Cursor#setExtras Cursor.setExtras} {@link android.os.Bundle Bundle}.
 *
 * @see android.provider.CloudMediaProvider#onQueryMedia
 * <p>
 * Type: STRING
 */

public static final java.lang.String EXTRA_ALBUM_ID = "android.provider.extra.ALBUM_ID";

/**
 * Indicates whether to enable looping playback of media items.
 * <p>
 * In case this is not present, the default value should be false.
 *
 * @see CloudMediaProvider#onCreateCloudMediaSurfaceController
 * @see android.provider.CloudMediaProvider.CloudMediaSurfaceController#onConfigChange
 * <p>
 * Type: BOOLEAN
 * By default, the value is true
 */

public static final java.lang.String EXTRA_LOOPING_PLAYBACK_ENABLED = "android.provider.extra.LOOPING_PLAYBACK_ENABLED";

/**
 * {@link android.provider.CloudMediaProviderContract.MediaCollectionInfo#MEDIA_COLLECTION_ID MediaCollectionInfo.MEDIA_COLLECTION_ID} on which the media or album query occurred.
 *
 * <p>
 * Providers must set this token as part of the {@link android.database.Cursor#setExtras Cursor.setExtras}
 * {@link android.os.Bundle Bundle} returned from the cursors on query.
 * This allows the OS to verify that the returned results match the
 * {@link android.provider.CloudMediaProviderContract.MediaCollectionInfo#MEDIA_COLLECTION_ID MediaCollectionInfo.MEDIA_COLLECTION_ID} queried via
 * {@link android.provider.CloudMediaProvider#onGetMediaCollectionInfo CloudMediaProvider.onGetMediaCollectionInfo}. If the collection differs, the OS will
 * ignore the result and may try again.
 *
 * @see android.provider.CloudMediaProvider#onQueryMedia
 * @see android.provider.CloudMediaProvider#onQueryDeletedMedia
 * @see android.provider.CloudMediaProvider#onQueryAlbums
 * <p>
 * Type: STRING
 */

public static final java.lang.String EXTRA_MEDIA_COLLECTION_ID = "android.provider.extra.MEDIA_COLLECTION_ID";

/**
 * The maximum number of query results that should be included in a batch when syncing metadata
 * with cloud provider.
 *
 * This extra can be passed as a {@link android.os.Bundle Bundle} parameter to the media or album query methods.
 *
 * It is optional for the provider to honor this extra and return results at max page size.
 *
 * @see android.provider.CloudMediaProvider#onQueryMedia
 * @see android.provider.CloudMediaProvider#onQueryAlbums
 *
 * <p>
 * Type: INTEGER
 */

public static final java.lang.String EXTRA_PAGE_SIZE = "android.provider.extra.PAGE_SIZE";

/**
 * Opaque pagination token to retrieve the next page (cursor) from a media or album query.
 * <p>
 * Providers can optionally set this token as part of the {@link android.database.Cursor#setExtras Cursor.setExtras}
 * {@link android.os.Bundle Bundle}. If a token is set, the OS can pass it as a {@link android.os.Bundle Bundle} parameter when
 * querying for media or albums to fetch subsequent pages. The provider can keep returning
 * pagination tokens until the last page at which point it should not set a token on the
 * {@link android.database.Cursor Cursor}.
 * <p>
 * If the provider handled the page token as part of the query, they must add
 * the {@link #EXTRA_PAGE_TOKEN} key to the array of {@link android.content.ContentResolver#EXTRA_HONORED_ARGS ContentResolver.EXTRA_HONORED_ARGS}
 * as part of the returned {@link android.database.Cursor#setExtras Cursor.setExtras} {@link android.os.Bundle Bundle}.
 *
 * @see android.provider.CloudMediaProvider#onQueryMedia
 * @see android.provider.CloudMediaProvider#onQueryAlbums
 * <p>
 * Type: STRING
 */

public static final java.lang.String EXTRA_PAGE_TOKEN = "android.provider.extra.PAGE_TOKEN";

/**
 * Forces the {@link android.provider.CloudMediaProvider#onOpenPreview CloudMediaProvider.onOpenPreview} file descriptor to return a thumbnail
 * image. This is only useful for videos where the OS can either request a video or image
 * for preview.
 *
 * @see android.provider.CloudMediaProvider#onOpenPreview
 * <p>
 * Type: BOOLEAN
 */

public static final java.lang.String EXTRA_PREVIEW_THUMBNAIL = "android.provider.extra.PREVIEW_THUMBNAIL";

/**
 * Extra used to specify the sorting behavior when querying from {@link android.provider.CloudMediaProvider CloudMediaProvider}.
 * The value associated with this extra should be one of the integer constants
 * defined in the {@link SortOrders}.
 * <p>
 * Type: INTEGER
 *
 * @see CloudMediaProvider#onSearchMedia
 */

public static final java.lang.String EXTRA_SORT_ORDER = "android.provider.extra.SORT_ORDER";

/**
 * Indicates whether to mute audio during preview of media items.
 *
 * @see CloudMediaProvider#onCreateCloudMediaSurfaceController
 * @see android.provider.CloudMediaProvider.CloudMediaSurfaceController#onConfigChange
 * <p>
 * Type: BOOLEAN
 * By default, the value is false
 */

public static final java.lang.String EXTRA_SURFACE_CONTROLLER_AUDIO_MUTE_ENABLED = "android.provider.extra.SURFACE_CONTROLLER_AUDIO_MUTE_ENABLED";

/**
 * Generation number to fetch the latest media or album metadata changes from the media
 * collection.
 * <p>
 * The provider should associate a monotonically increasing sync generation to each media
 * item change (insertion/deletion/update). This is useful to quickly identify exactly which
 * media items have changed since a previous point in time.
 * <p>
 * Providers should also associate a separate monotonically increasing sync generation
 * for album changes (insertion/deletion/update). This album sync generation, should record
 * both changes to the album metadata itself and changes to the media items contained in the
 * album. E.g. a direct change to an album's
 * {@link android.provider.CloudMediaProviderContract.AlbumColumns#DISPLAY_NAME CloudMediaProviderContract.AlbumColumns.DISPLAY_NAME} will increase the
 * album sync generation, likewise adding a photo to that album should also increase the
 * sync generation.
 * <p>
 * Note that multiple media (or album) items can share a sync generation as long as the entire
 * change appears atomic from the perspective of the query APIs. E.g. each item in a batch photo
 * sync from the cloud can have the same sync generation if they were all synced atomically into
 * the collection from the perspective of an external observer.
 * <p>
 * This extra can be passed as a {@link android.os.Bundle Bundle} parameter to the media or album query methods
 * and the provider should only return items with a sync generation that is strictly greater
 * than the one provided in the filter.
 * <p>
 * If the provider supports this filter, it must support the respective
 * {@link android.provider.CloudMediaProvider#onGetMediaCollectionInfo CloudMediaProvider.onGetMediaCollectionInfo} methods to return the {@code count} and
 * {@code max generation} for media or albums.
 * <p>
 * If the provider handled the generation, they must add the
 * {@link #EXTRA_SYNC_GENERATION} key to the array of {@link android.content.ContentResolver#EXTRA_HONORED_ARGS ContentResolver.EXTRA_HONORED_ARGS}
 * as part of the returned {@link android.database.Cursor#setExtras Cursor.setExtras} {@link android.os.Bundle Bundle}.
 *
 * @see android.provider.CloudMediaProviderContract.MediaCollectionInfo#LAST_MEDIA_SYNC_GENERATION
 * @see android.provider.CloudMediaProvider#onQueryMedia
 * @see android.provider.CloudMediaProvider#onQueryAlbums
 * @see android.provider.MediaStore.MediaColumns#GENERATION_MODIFIED
 * <p>
 * Type: LONG
 */

public static final java.lang.String EXTRA_SYNC_GENERATION = "android.provider.extra.SYNC_GENERATION";

/**
 * Permission required to protect {@link android.provider.CloudMediaProvider CloudMediaProvider} instances. Providers should
 * require this in the {@code permission} attribute in their {@code <provider>} tag.
 * The OS will not connect to a provider without this protection.
 */

public static final java.lang.String MANAGE_CLOUD_MEDIA_PROVIDERS_PERMISSION = "com.android.providers.media.permission.MANAGE_CLOUD_MEDIA_PROVIDERS";

/**
 * Represents media category related to faces of people and pets.
 * @see android.provider.CloudMediaProviderContract.MediaCategoryColumns#MEDIA_CATEGORY_TYPE
 * Type: STRING
 */

public static final java.lang.String MEDIA_CATEGORY_TYPE_PEOPLE_AND_PETS = "com.android.providers.media.MEDIA_CATEGORY_TYPE_PEOPLE_AND_PETS";

/**
 * {@link android.content.Intent Intent} action used to identify {@link android.provider.CloudMediaProvider CloudMediaProvider} instances. This
 * is used in the {@code <intent-filter>} of the {@code <provider>}.
 */

public static final java.lang.String PROVIDER_INTERFACE = "android.content.action.CLOUD_MEDIA_PROVIDER";

/**
 * Suggestion based on user albums.
 * @see android.provider.CloudMediaProviderContract.SearchSuggestionColumns#TYPE
 * Type: STRING
 */

public static final java.lang.String SEARCH_SUGGESTION_ALBUM = "com.android.providers.media.SEARCH_SUGGESTION_ALBUM";

/**
 * Suggestion based on the date photos were taken.
 * @see android.provider.CloudMediaProviderContract.SearchSuggestionColumns#TYPE
 * Type: STRING
 */

public static final java.lang.String SEARCH_SUGGESTION_DATE = "com.android.providers.media.SEARCH_SUGGESTION_DATE";

/**
 * Suggestion based on faces detected in photos.
 * @see android.provider.CloudMediaProviderContract.SearchSuggestionColumns#TYPE
 * Type: STRING
 */

public static final java.lang.String SEARCH_SUGGESTION_FACE = "com.android.providers.media.SEARCH_SUGGESTION_FACE";

/**
 * Suggestion based on location data associated with photos.
 * @see android.provider.CloudMediaProviderContract.SearchSuggestionColumns#TYPE
 * Type: STRING
 */

public static final java.lang.String SEARCH_SUGGESTION_LOCATION = "com.android.providers.media.SEARCH_SUGGESTION_LOCATION";

/**
 * Represents a generic text search suggestion. This can be treated as a default when the type
 * of search suggestions is unknown.
 * @see android.provider.CloudMediaProviderContract.SearchSuggestionColumns#TYPE
 * Type: STRING
 */

public static final java.lang.String SEARCH_SUGGESTION_TEXT = "com.android.providers.media.SEARCH_SUGGESTION_TEXT";

/**
 * Sort items in descending order by the {@code DATE_TAKEN_MILLIS}.
 * <p>
 * This means the most recently taken photos or videos will appear first.
 * <p>
 * Type: INTEGER
 */

public static final int SORT_ORDER_DESC_DATE_TAKEN = 1; // 0x1
/** Constants related to an album item, including {@link android.database.Cursor Cursor} column names */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class AlbumColumns {

AlbumColumns() { throw new RuntimeException("Stub!"); }

/**
 * Timestamp of the most recently taken photo in an album, in milliseconds since
 * January 1, 1970 00:00:00.0 UTC.
 * <p>
 * Type: LONG
 *
 * @see android.provider.CloudMediaProviderContract.MediaColumns#DATE_TAKEN_MILLIS
 * @see java.lang.System#currentTimeMillis()
 */

public static final java.lang.String DATE_TAKEN_MILLIS = "date_taken_millis";

/**
 * Display name of a an album, used as the primary title displayed to a
 * user.
 * <p>
 * Type: STRING
 */

public static final java.lang.String DISPLAY_NAME = "display_name";

/**
 * Unique ID of an album. This ID is both provided by and interpreted
 * by a {@link android.provider.CloudMediaProvider CloudMediaProvider}.
 * <p>
 * Each album item must have a unique ID within a media collection.
 * <p>
 * A provider should return durable IDs, since they will be used to cache
 * album information in the OS.
 * <p>
 * Type: STRING
 */

public static final java.lang.String ID = "id";

/**
 * Total count of all media within the album, including photos and videos.
 * <p>
 * If this field is not provided, albums will be shown without a count in the Photo Picker.
 * <p>
 * Empty albums should be omitted from the {@link android.provider.CloudMediaProvider#onQueryAlbums CloudMediaProvider.onQueryAlbums} result,
 * i.e. zero is not a valid media count.
 * <p>
 * Type: LONG
 */

public static final java.lang.String MEDIA_COUNT = "album_media_count";

/**
 * Media id to use as the album cover photo.
 * <p>
 * If this field is not provided, albums will be shown in the Photo Picker without a cover
 * photo.
 * <p>
 * Type: LONG
 *
 * @see android.provider.CloudMediaProviderContract.MediaColumns#ID
 */

public static final java.lang.String MEDIA_COVER_ID = "album_media_cover_id";
}

/**
 * Information about what capabilities a CloudMediaProvider can support. This
 * will be used by the system to inform which APIs should be expected to return
 * data. This object is returned from {@link android.provider.CloudMediaProvider#onGetCapabilities CloudMediaProvider.onGetCapabilities}.
 *
 * This object enumerates which capabilities are provided by the
 * CloudMediaProvider implementation that supplied this object.
 *
 * @see android.provider.CloudMediaProvider#onGetCapabilities()
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Capabilities implements android.os.Parcelable {

Capabilities() { throw new RuntimeException("Stub!"); }

/**
 * Implemented for {@link android.os.Parcelable Parcelable}
 */

public int describeContents() { throw new RuntimeException("Stub!"); }

/**
 * If the CloudMediaProvider supports MediaCategories.
 *
 * In order for MediaCategories to be enabled the CloudMediaProvider needs to
 * implement the following APIs:
 *
 * @see android.provider.CloudMediaProvider#onQueryMediaCategories
 * @see android.provider.CloudMediaProvider#onQueryMediaSets
 *
 * This capability is disabled by default.
 *
 * @return true if media categories are enabled for this CloudMediaProvider.
 */

public boolean isMediaCategoriesEnabled() { throw new RuntimeException("Stub!"); }

/**
 * If the CloudMediaProvider supports Search functionality.
 *
 * In order for search to be enabled the CloudMediaProvider needs to
 * implement the following APIs:
 *
 * @see CloudMediaProvider#onSearchMedia
 * @see android.provider.CloudMediaProvider#onQuerySearchSuggestions
 *
 * This capability is disabled by default.
 *
 * @return true if search is enabled for this CloudMediaProvider.
 */

public boolean isSearchEnabled() { throw new RuntimeException("Stub!"); }

/**
 * @hide
 */

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/**
 * Implemented for {@link android.os.Parcelable Parcelable}

 * @param dest This value cannot be {@code null}.
 */

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

/**
 * Implemented for {@link android.os.Parcelable Parcelable}
 */

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.provider.CloudMediaProviderContract.Capabilities> CREATOR;
static { CREATOR = null; }
/**
 * Builder for a {@link android.provider.CloudMediaProviderContract.Capabilities CloudMediaProviderContract.Capabilities} object.
 *
 * @see android.provider.CloudMediaProviderContract.Capabilities
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

/**
 * Create a new {@link android.provider.CloudMediaProviderContract.Capabilities CloudMediaProviderContract.Capabilities} object with the
 * current builder's Capabilities.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.provider.CloudMediaProviderContract.Capabilities build() { throw new RuntimeException("Stub!"); }

/**
 * The MediaCategories capability informs that category related APIs are
 * supported and can be invoked on this provider.
 *
 * @see android.provider.CloudMediaProvider#onQueryMediaCategories
 * @see android.provider.CloudMediaProvider#onQueryMediaSets
 *
 * @param enabled true if this capability is supported, the default value is false.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.provider.CloudMediaProviderContract.Capabilities.Builder setMediaCategoriesEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

/**
 * The SearchEnabled capability informs that search related APIs are supported
 * and can be invoked on this provider.
 *
 * @see CloudMediaProvider#onSearchMedia
 * @see android.provider.CloudMediaProvider#onQuerySearchSuggestions
 *
 * @param enabled true if this capability is supported, the default value is false.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.provider.CloudMediaProviderContract.Capabilities.Builder setSearchEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }
}

}

/**
 * MediaCategory represents a broader structure
 * that a {@link android.provider.CloudMediaProviderContract.MediaSetColumns MediaSetColumns} or another {@link android.provider.CloudMediaProviderContract.MediaCategoryColumns MediaCategoryColumns} belongs to.
 *
 * A MediaCategory in this context is represented by a set of columns present in
 * {@link android.provider.CloudMediaProviderContract.MediaCategoryColumns MediaCategoryColumns}
 *
 * A MediaCategory can have instances of other MediaCategories
 * to support a multilevel hierarchy.
 * Examples of MediaCategory:
 * <ul>
 *   <li>A MediaCategory of people and pet faces which contains instances of MediaSets
 *   for different faces</li>
 *   <li>A MediaCategory of locations which contains instances of MediaSets for
 *   different locations</li>
 * </ul>
 *
 * The currently supported MediaCategory in photo picker are
 * {@link #MEDIA_CATEGORY_TYPE_PEOPLE_AND_PETS}.
 *
 * These are the fields of MediaCategory.
 * @see android.provider.CloudMediaProvider#onQueryMediaCategories
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MediaCategoryColumns {

MediaCategoryColumns() { throw new RuntimeException("Stub!"); }

/**
 * The display name of the media category.
 * This display name provided should match the current devices locale settings.
 *
 * If there is no display name, pass {@code null} in this column.
 *
 * Type: STRING
 */

public static final java.lang.String DISPLAY_NAME = "display_name";

/**
 * The unique identifier of the media category.
 * This ID is both provided by and interpreted by the {@link android.provider.CloudMediaProvider CloudMediaProvider}.
 *
 * A provider should return IDs which are stable,
 * meaning it remains the same if nothing inside it changes,
 * since they will be used to cache information in the OS.
 *
 * Type: STRING
 */

public static final java.lang.String ID = "id";

/**
 * The type of the media category.
 * This must contain one of the values from the supported media category types.
 * Currently supported types are:
 *      {@link #MEDIA_CATEGORY_TYPE_PEOPLE_AND_PETS}
 *      {@link #MEDIA_CATEGORY_TYPE_USER_ALBUMS}
 *
 * Type: INTEGER
 */

public static final java.lang.String MEDIA_CATEGORY_TYPE = "media_category_type";

/**
 * The first cover media ID for displaying.
 * <p>
 * If none of the MEDIA_COVER_ID is provided,
 * media category will be shown in the Photo Picker with a default icon.
 * Otherwise, Photo Picker will show as many MEDIA_COVER_IDs as provided.
 * <p>
 * Type: STRING
 */

public static final java.lang.String MEDIA_COVER_ID1 = "media_cover_id1";

/**
 * The second cover media ID for displaying.
 * <p>
 * If none of the MEDIA_COVER_ID is provided,
 * media category will be shown in the Photo Picker with a default icon.
 * Otherwise, Photo Picker will show as many MEDIA_COVER_IDs as provided.
 * <p>
 * Type: STRING
 */

public static final java.lang.String MEDIA_COVER_ID2 = "media_cover_id2";

/**
 * The third cover media ID for displaying.
 * <p>
 * If none of the MEDIA_COVER_ID is provided,
 * media category will be shown in the Photo Picker with a default icon.
 * Otherwise, Photo Picker will show as many MEDIA_COVER_IDs as provided.
 * <p>
 * Type: STRING
 */

public static final java.lang.String MEDIA_COVER_ID3 = "media_cover_id3";

/**
 * The fourth cover media ID for displaying.
 * <p>
 * If none of the MEDIA_COVER_ID is provided,
 * media category will be shown in the Photo Picker with a default icon.
 * Otherwise, Photo Picker will show as many MEDIA_COVER_IDs as provided.
 * <p>
 * Type: STRING
 */

public static final java.lang.String MEDIA_COVER_ID4 = "media_cover_id4";
}

/** Constants related to a media collection */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MediaCollectionInfo {

MediaCollectionInfo() { throw new RuntimeException("Stub!"); }

/**
 * {@link android.content.Intent Intent} Intent to launch an {@link android.app.Activity Activity} to allow users configure their media
 * collection account information like the account name.
 * <p>
 * Type: PARCELABLE
 *
 * @see android.provider.CloudMediaProvider#onGetMediaCollectionInfo
 */

public static final java.lang.String ACCOUNT_CONFIGURATION_INTENT = "account_configuration_intent";

/**
 * Name of the account that owns the media collection.
 * <p>
 * Type: STRING
 *
 * @see android.provider.CloudMediaProvider#onGetMediaCollectionInfo
 */

public static final java.lang.String ACCOUNT_NAME = "account_name";

/**
 * Last {@link android.provider.CloudMediaProviderContract.MediaColumns#SYNC_GENERATION CloudMediaProviderContract.MediaColumns.SYNC_GENERATION} in the media
 * collection including deleted media items.
 * <p>
 * Providers should associate a monotonically increasing sync generation to each
 * media item change (insertion/deletion/update). This is useful for the OS to quickly
 * identify exactly which media items have changed since a previous point in time.
 * <p>
 * Type: LONG
 *
 * @see android.provider.CloudMediaProviderContract#EXTRA_SYNC_GENERATION
 * @see android.provider.CloudMediaProvider#onGetMediaCollectionInfo
 * @see android.provider.CloudMediaProviderContract.MediaColumns#SYNC_GENERATION
 */

public static final java.lang.String LAST_MEDIA_SYNC_GENERATION = "last_media_sync_generation";

/**
 * Media collection identifier
 * <p>
 * The only requirement on the collection ID is uniqueness on a device.
 * <p>
 * This value will not be interpreted by the OS, however it will be used to check the
 * validity of cached data and URI grants to client apps. Anytime the media or album ids
 * get re-indexed, a new collection with a new and unique id should be created so that the
 * OS can clear its cache and more importantly, revoke any URI grants to apps.
 * <p>
 * Apps are recommended to generate unique collection ids with, {@link java.util.UUID#randomUUID UUID.randomUUID}.
 * This is preferred to using a simple monotonic sequence because the provider data could
 * get cleared and it might have to re-index media items on the device without any history
 * of its last ID. With random UUIDs, if data gets cleared, a new one can easily be
 * generated safely.
 * <p>
 * Type: STRING
 *
 * @see android.provider.CloudMediaProvider#onGetMediaCollectionInfo
 */

public static final java.lang.String MEDIA_COLLECTION_ID = "media_collection_id";
}

/** Constants related to a media item, including {@link android.database.Cursor Cursor} column names */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MediaColumns {

MediaColumns() { throw new RuntimeException("Stub!"); }

/**
 * Timestamp when a media item was capture, in milliseconds since
 * January 1, 1970 00:00:00.0 UTC.
 * <p>
 * Implementations should extract this data from the metadata embedded in the media
 * file. If this information is not available, a reasonable heuristic can be used, e.g.
 * the time the media file was added to the media collection.
 * <p>
 * Type: LONG
 *
 * @see android.provider.CloudMediaProviderContract.AlbumColumns#DATE_TAKEN_MILLIS
 * @see java.lang.System#currentTimeMillis()
 */

public static final java.lang.String DATE_TAKEN_MILLIS = "date_taken_millis";

/**
 * Duration of a video file in ms. If the file is an image for which duration is not
 * applicable, this field can be left empty or set to {@code zero}.
 * <p>
 * Type: LONG
 */

public static final java.lang.String DURATION_MILLIS = "duration_millis";

/**
 * This column contains the height of the image or video.
 */

public static final java.lang.String HEIGHT = "height";

/**
 * Unique ID of a media item. This ID is both provided by and interpreted
 * by a {@link android.provider.CloudMediaProvider CloudMediaProvider}, and should be treated as an opaque
 * value by client applications.
 *
 * <p>
 * Each media item must have a unique ID within a provider.
 *
 * <p>
 * A provider must always return stable IDs, since they will be used to
 * issue long-term URI permission grants when an application interacts
 * with {@link android.provider.MediaStore#ACTION_PICK_IMAGES MediaStore.ACTION_PICK_IMAGES}.
 * <p>
 * Type: STRING
 */

public static final java.lang.String ID = "id";

/**
 * Whether the item has been favourited in the media collection. If {@code non-zero}, this
 * media item will appear in the favourites category in the Photo Picker.
 * <p>
 * Type: INTEGER
 */

public static final java.lang.String IS_FAVORITE = "is_favorite";

/**
 * {@link android.provider.MediaStore MediaStore} URI of a media file if the file is available locally on the device.
 * <p>
 * If it's a cloud-only media file, this field should not be set.
 * Any of the following URIs can be used: {@link android.provider.MediaStore.Files MediaStore.Files},
 * {@link android.provider.MediaStore.Images MediaStore.Images} or {@link android.provider.MediaStore.Video MediaStore.Video} e.g.
 * {@code content://media/file/45}.
 * <p>
 * Implementations don't need to handle the {@link android.provider.MediaStore MediaStore} URI becoming invalid after
 * the local item has been deleted or modified. If the URI becomes invalid or the
 * local and cloud file content diverges, the OS will treat the cloud media item as a
 * cloud-only item.
 * <p>
 * Type: STRING
 */

public static final java.lang.String MEDIA_STORE_URI = "media_store_uri";

/**
 * Concrete MIME type of a media file. For example, "image/png" or
 * "video/mp4".
 * <p>
 * Type: STRING
 */

public static final java.lang.String MIME_TYPE = "mime_type";

/**
 * This column contains the orientation, if available.
 * <p>
 * For consistency the indexed value is expressed in degrees, such as 0,
 * 90, 180, or 270.
 */

public static final java.lang.String ORIENTATION = "orientation";

/**
 * Size of a media file, in bytes.
 * <p>
 * Type: LONG
 */

public static final java.lang.String SIZE_BYTES = "size_bytes";

/**
 * Mime-type extension representing special format for a media item.
 *
 * Photo Picker requires special format tagging for media items.
 * This is essential as media items can have various formats like
 * Motion Photos, GIFs etc, which are not identifiable by
 * {@link #MIME_TYPE}.
 * <p>
 * Type: INTEGER
 */

public static final java.lang.String STANDARD_MIME_TYPE_EXTENSION = "standard_mime_type_extension";

/**
 * Constant for the {@link #STANDARD_MIME_TYPE_EXTENSION} column indicating
 * that the media item is an Animated Webp.
 */

public static final int STANDARD_MIME_TYPE_EXTENSION_ANIMATED_WEBP = 3; // 0x3

/**
 * Constant for the {@link #STANDARD_MIME_TYPE_EXTENSION} column indicating
 * that the media item is a GIF.
 */

public static final int STANDARD_MIME_TYPE_EXTENSION_GIF = 1; // 0x1

/**
 * Constant for the {@link #STANDARD_MIME_TYPE_EXTENSION} column indicating
 * that the media item is a Motion Photo.
 */

public static final int STANDARD_MIME_TYPE_EXTENSION_MOTION_PHOTO = 2; // 0x2

/**
 * Constant for the {@link #STANDARD_MIME_TYPE_EXTENSION} column indicating
 * that the media item doesn't have any special format associated with it.
 */

public static final int STANDARD_MIME_TYPE_EXTENSION_NONE = 0; // 0x0

/**
 * Non-negative number associated with a media item indicating what generation or batch the
 * media item was synced into the media collection.
 * <p>
 * Providers should associate a monotonically increasing sync generation number to each
 * media item which is expected to increase for each atomic modification on the media item.
 * This is useful for the OS to quickly identify that a media item has changed since a
 * previous point in time. Note that this does not need to be unique across all media items,
 * i.e. multiple media items can have the same SYNC_GENERATION value. However, the
 * modification of a media item should increase the
 * {@link android.provider.CloudMediaProviderContract.MediaCollectionInfo#LAST_MEDIA_SYNC_GENERATION MediaCollectionInfo.LAST_MEDIA_SYNC_GENERATION}.
 * <p>
 * Type: LONG
 *
 * @see android.provider.CloudMediaProviderContract.MediaCollectionInfo#LAST_MEDIA_SYNC_GENERATION
 */

public static final java.lang.String SYNC_GENERATION = "sync_generation";

/**
 * This column contains the width of the image or video.
 */

public static final java.lang.String WIDTH = "width";
}

/**
 * MediaSet represents a cohesive collection of related unique media items,
 * sharing a common meaningful context or theme.
 * This is the basic and fundamental unit for organizing related media items.
 *
 * MediaSet in this context is represented
 * by a set of columns present in {@link android.provider.CloudMediaProviderContract.MediaSetColumns MediaSetColumns}
 *
 * Examples of media sets include:
 * <ul>
 *   <li>Faces of the same person</li>
 *   <li>Photos of a specific location</li>
 *   <li>All media as a search result to mountains</li>
 * </ul>
 *
 *  Note: {@link android.provider.CloudMediaProviderContract.AlbumColumns AlbumColumns} which denotes an album can also be represented
 *  using {@link android.provider.CloudMediaProviderContract.MediaSetColumns MediaSetColumns}. But, it is recommended to keep using {@link android.provider.CloudMediaProviderContract.AlbumColumns AlbumColumns}
 *  for existing user albums and use MediaSet only for supported MediaCategories .
 *
 * The currently supported MediaCategory in photo picker are
 * {@link #MEDIA_CATEGORY_TYPE_PEOPLE_AND_PETS}.
 *
 * These are the fields of a MediaSet.
 *
 * @see android.provider.CloudMediaProviderContract.MediaCategoryColumns
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MediaSetColumns {

MediaSetColumns() { throw new RuntimeException("Stub!"); }

/**
 * Display name of the media set.
 * This display name provided should match the current devices locale settings.
 * If there is no display name, pass {@code null} in this column.
 *
 * Type: STRING
 */

public static final java.lang.String DISPLAY_NAME = "display_name";

/**
 * Unique ID of the media set. This ID is both provided by and interpreted
 * by the {@link android.provider.CloudMediaProvider CloudMediaProvider}.
 *
 * Each media set must have a unique ID.
 *
 * A provider should return IDs which are stable,
 * meaning it remains the same if nothing inside it changes,
 * since they will be used to cache media set information in the OS.
 *
 * Type: STRING
 */

public static final java.lang.String ID = "id";

/**
 * Total count of all media within the media set, including photos and videos.
 *
 * If this field is not provided,
 * media sets will be shown without a count in the Photo Picker.
 *
 * Type: LONG
 */

public static final java.lang.String MEDIA_COUNT = "media_count";

/**
 * Media ID to use as the media set cover photo.
 *
 * If this field is not provided,
 * media sets will be shown in the Photo Picker with a default icon.
 *
 * Type: STRING
 *
 * @see android.provider.CloudMediaProviderContract.MediaColumns#ID
 */

public static final java.lang.String MEDIA_COVER_ID = "media_cover_id";
}

/**
 * Represents a search suggestion provided by the {@link android.provider.CloudMediaProvider CloudMediaProvider}.
 * This is based on the user entered query.
 * When the input query is empty (zero state), the provider can still return suggestions.
 * Photo picker will show these zero state suggestions to the user,
 * when nothing has been typed for search.
 *
 * This class contains the fields of SearchSuggestion.
 *
 * @see android.provider.CloudMediaProvider#onQuerySearchSuggestions
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class SearchSuggestionColumns {

SearchSuggestionColumns() { throw new RuntimeException("Stub!"); }

/**
 * The display text for the search suggestion.
 * <p>
 * This is the text shown to the user as a suggestion.
 * Display text provided should match the current devices locale settings.
 *
 * If no display text, pass {@code null} in this column.
 *
 * <p>
 * Type: STRING
 */

public static final java.lang.String DISPLAY_TEXT = "display_text";

/**
 * Media ID to use as the cover image for the search suggestion.
 * <p>
 * If this field is not provided,
 * the search suggestion will be shown with a default cover.
 * <p>
 * Type: LONG
 */

public static final java.lang.String MEDIA_COVER_ID = "media_cover_id";

/**
 * The unique identifier of the media set associated with the search suggestion.
 * This will be used to query media items if user clicked on this suggestion.
 *
 * <p>
 * Type: STRING
 *
 * @see android.provider.CloudMediaProviderContract.MediaSetColumns#ID
 */

public static final java.lang.String MEDIA_SET_ID = "media_set_id";

/**
 * The type of the search suggestion.
 * <p>
 * This must contain one of the values from various supported search suggestion types.
 * These are: {@link #SEARCH_SUGGESTION_TEXT},  {@link #SEARCH_SUGGESTION_FACE},
 *  {@link #SEARCH_SUGGESTION_DATE},  {@link #SEARCH_SUGGESTION_LOCATION},
 *  {@link #SEARCH_SUGGESTION_ALBUM}
 * <p>
 * This will be used to display to user different suggestions in different way.
 * As examples: for Location type, a thumbnail of location will be used.
 * For faces, face cover id (if provided) will be used.
 * Type: INTEGER
 */

public static final java.lang.String TYPE = "type";
}

}

