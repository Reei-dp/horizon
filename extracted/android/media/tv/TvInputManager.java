/*
 * Copyright (C) 2014 The Android Open Source Project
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


package android.media.tv;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TvInputManager {

TvInputManager() { throw new RuntimeException("Stub!"); }

public java.util.List<android.media.tv.TvContentRating> getBlockedRatings() { throw new RuntimeException("Stub!"); }

public int getInputState(@android.annotation.NonNull java.lang.String inputId) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.media.tv.TvInputInfo getTvInputInfo(@android.annotation.NonNull java.lang.String inputId) { throw new RuntimeException("Stub!"); }

public java.util.List<android.media.tv.TvInputInfo> getTvInputList() { throw new RuntimeException("Stub!"); }

public boolean isParentalControlsEnabled() { throw new RuntimeException("Stub!"); }

public boolean isRatingBlocked(@android.annotation.NonNull android.media.tv.TvContentRating rating) { throw new RuntimeException("Stub!"); }

public void registerCallback(@android.annotation.NonNull android.media.tv.TvInputManager.TvInputCallback callback, @android.annotation.NonNull android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void unregisterCallback(@android.annotation.NonNull android.media.tv.TvInputManager.TvInputCallback callback) { throw new RuntimeException("Stub!"); }

public void updateTvInputInfo(@android.annotation.NonNull android.media.tv.TvInputInfo inputInfo) { throw new RuntimeException("Stub!"); }

public static final java.lang.String ACTION_BLOCKED_RATINGS_CHANGED = "android.media.tv.action.BLOCKED_RATINGS_CHANGED";

public static final java.lang.String ACTION_PARENTAL_CONTROLS_ENABLED_CHANGED = "android.media.tv.action.PARENTAL_CONTROLS_ENABLED_CHANGED";

public static final java.lang.String ACTION_QUERY_CONTENT_RATING_SYSTEMS = "android.media.tv.action.QUERY_CONTENT_RATING_SYSTEMS";

public static final java.lang.String ACTION_SETUP_INPUTS = "android.media.tv.action.SETUP_INPUTS";

public static final java.lang.String ACTION_VIEW_RECORDING_SCHEDULES = "android.media.tv.action.VIEW_RECORDING_SCHEDULES";

public static final int BROADCAST_INFO_STREAM_EVENT = 5; // 0x5

public static final int BROADCAST_INFO_TYPE_COMMAND = 7; // 0x7

public static final int BROADCAST_INFO_TYPE_DSMCC = 6; // 0x6

public static final int BROADCAST_INFO_TYPE_PES = 4; // 0x4

public static final int BROADCAST_INFO_TYPE_SECTION = 3; // 0x3

public static final int BROADCAST_INFO_TYPE_TABLE = 2; // 0x2

public static final int BROADCAST_INFO_TYPE_TIMELINE = 8; // 0x8

public static final int BROADCAST_INFO_TYPE_TS = 1; // 0x1

public static final int INPUT_STATE_CONNECTED = 0; // 0x0

public static final int INPUT_STATE_CONNECTED_STANDBY = 1; // 0x1

public static final int INPUT_STATE_DISCONNECTED = 2; // 0x2

public static final java.lang.String META_DATA_CONTENT_RATING_SYSTEMS = "android.media.tv.metadata.CONTENT_RATING_SYSTEMS";

public static final int RECORDING_ERROR_INSUFFICIENT_SPACE = 1; // 0x1

public static final int RECORDING_ERROR_RESOURCE_BUSY = 2; // 0x2

public static final int RECORDING_ERROR_UNKNOWN = 0; // 0x0

public static final java.lang.String SESSION_DATA_KEY_AD_BUFFER = "ad_buffer";

public static final java.lang.String SESSION_DATA_KEY_AD_RESPONSE = "ad_response";

public static final java.lang.String SESSION_DATA_KEY_BROADCAST_INFO_RESPONSE = "broadcast_info_response";

public static final java.lang.String SESSION_DATA_KEY_CHANNEL_URI = "channel_uri";

public static final java.lang.String SESSION_DATA_KEY_TRACKS = "tracks";

public static final java.lang.String SESSION_DATA_KEY_TRACK_ID = "track_id";

public static final java.lang.String SESSION_DATA_KEY_TRACK_TYPE = "track_type";

public static final java.lang.String SESSION_DATA_KEY_TV_MESSAGE_TYPE = "tv_message_type";

public static final java.lang.String SESSION_DATA_KEY_VIDEO_UNAVAILABLE_REASON = "video_unavailable_reason";

public static final java.lang.String SESSION_DATA_TYPE_AD_BUFFER_CONSUMED = "ad_buffer_consumed";

public static final java.lang.String SESSION_DATA_TYPE_AD_RESPONSE = "ad_response";

public static final java.lang.String SESSION_DATA_TYPE_BROADCAST_INFO_RESPONSE = "broadcast_info_response";

public static final java.lang.String SESSION_DATA_TYPE_TRACKS_CHANGED = "tracks_changed";

public static final java.lang.String SESSION_DATA_TYPE_TRACK_SELECTED = "track_selected";

public static final java.lang.String SESSION_DATA_TYPE_TUNED = "tuned";

public static final java.lang.String SESSION_DATA_TYPE_TV_MESSAGE = "tv_message";

public static final java.lang.String SESSION_DATA_TYPE_VIDEO_AVAILABLE = "video_available";

public static final java.lang.String SESSION_DATA_TYPE_VIDEO_UNAVAILABLE = "video_unavailable";

public static final int SIGNAL_STRENGTH_LOST = 1; // 0x1

public static final int SIGNAL_STRENGTH_STRONG = 3; // 0x3

public static final int SIGNAL_STRENGTH_WEAK = 2; // 0x2

public static final long TIME_SHIFT_INVALID_TIME = -9223372036854775808L; // 0x8000000000000000L

public static final int TIME_SHIFT_MODE_AUTO = 4; // 0x4

public static final int TIME_SHIFT_MODE_LOCAL = 2; // 0x2

public static final int TIME_SHIFT_MODE_NETWORK = 3; // 0x3

public static final int TIME_SHIFT_MODE_OFF = 1; // 0x1

public static final int TIME_SHIFT_STATUS_AVAILABLE = 3; // 0x3

public static final int TIME_SHIFT_STATUS_UNAVAILABLE = 2; // 0x2

public static final int TIME_SHIFT_STATUS_UNKNOWN = 0; // 0x0

public static final int TIME_SHIFT_STATUS_UNSUPPORTED = 1; // 0x1

public static final long TV_MESSAGE_GROUP_ID_NONE = -1L; // 0xffffffffffffffffL

public static final java.lang.String TV_MESSAGE_KEY_GROUP_ID = "android.media.tv.TvInputManager.group_id";

public static final java.lang.String TV_MESSAGE_KEY_RAW_DATA = "android.media.tv.TvInputManager.raw_data";

public static final java.lang.String TV_MESSAGE_KEY_STREAM_ID = "android.media.tv.TvInputManager.stream_id";

public static final java.lang.String TV_MESSAGE_KEY_SUBTYPE = "android.media.tv.TvInputManager.subtype";

public static final java.lang.String TV_MESSAGE_SUBTYPE_CC_608E = "CTA 608-E";

public static final java.lang.String TV_MESSAGE_SUBTYPE_WATERMARKING_A335 = "ATSC A/335";

public static final int TV_MESSAGE_TYPE_CLOSED_CAPTION = 2; // 0x2

public static final int TV_MESSAGE_TYPE_OTHER = 1000; // 0x3e8

public static final int TV_MESSAGE_TYPE_WATERMARK = 1; // 0x1

public static final int VIDEO_UNAVAILABLE_REASON_AUDIO_ONLY = 4; // 0x4

public static final int VIDEO_UNAVAILABLE_REASON_BUFFERING = 3; // 0x3

public static final int VIDEO_UNAVAILABLE_REASON_CAS_BLACKOUT = 16; // 0x10

public static final int VIDEO_UNAVAILABLE_REASON_CAS_CARD_INVALID = 15; // 0xf

public static final int VIDEO_UNAVAILABLE_REASON_CAS_CARD_MUTE = 14; // 0xe

public static final int VIDEO_UNAVAILABLE_REASON_CAS_INSUFFICIENT_OUTPUT_PROTECTION = 7; // 0x7

public static final int VIDEO_UNAVAILABLE_REASON_CAS_LICENSE_EXPIRED = 10; // 0xa

public static final int VIDEO_UNAVAILABLE_REASON_CAS_NEED_ACTIVATION = 11; // 0xb

public static final int VIDEO_UNAVAILABLE_REASON_CAS_NEED_PAIRING = 12; // 0xc

public static final int VIDEO_UNAVAILABLE_REASON_CAS_NO_CARD = 13; // 0xd

public static final int VIDEO_UNAVAILABLE_REASON_CAS_PVR_RECORDING_NOT_ALLOWED = 8; // 0x8

public static final int VIDEO_UNAVAILABLE_REASON_CAS_REBOOTING = 17; // 0x11

public static final int VIDEO_UNAVAILABLE_REASON_CAS_UNKNOWN = 18; // 0x12

public static final int VIDEO_UNAVAILABLE_REASON_INSUFFICIENT_RESOURCE = 6; // 0x6

public static final int VIDEO_UNAVAILABLE_REASON_NOT_CONNECTED = 5; // 0x5

public static final int VIDEO_UNAVAILABLE_REASON_STOPPED = 19; // 0x13

public static final int VIDEO_UNAVAILABLE_REASON_TUNING = 1; // 0x1

public static final int VIDEO_UNAVAILABLE_REASON_UNKNOWN = 0; // 0x0

public static final int VIDEO_UNAVAILABLE_REASON_WEAK_SIGNAL = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class TvInputCallback {

public TvInputCallback() { throw new RuntimeException("Stub!"); }

public void onInputAdded(java.lang.String inputId) { throw new RuntimeException("Stub!"); }

public void onInputRemoved(java.lang.String inputId) { throw new RuntimeException("Stub!"); }

public void onInputStateChanged(java.lang.String inputId, int state) { throw new RuntimeException("Stub!"); }

public void onInputUpdated(java.lang.String inputId) { throw new RuntimeException("Stub!"); }

public void onTvInputInfoUpdated(android.media.tv.TvInputInfo inputInfo) { throw new RuntimeException("Stub!"); }
}

}

