/*
 * Copyright (C) 2006 The Android Open Source Project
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

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class Contacts {

@Deprecated
Contacts() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String AUTHORITY = "contacts";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final int KIND_EMAIL = 1; // 0x1

@Deprecated public static final int KIND_IM = 3; // 0x3

@Deprecated public static final int KIND_ORGANIZATION = 4; // 0x4

@Deprecated public static final int KIND_PHONE = 5; // 0x5

@Deprecated public static final int KIND_POSTAL = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class ContactMethods implements android.provider.BaseColumns, android.provider.Contacts.ContactMethodsColumns, android.provider.Contacts.PeopleColumns {

@Deprecated
ContactMethods() { throw new RuntimeException("Stub!"); }

@Deprecated
public void addPostalLocation(android.content.Context context, long postalId, double latitude, double longitude) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.Object decodeImProtocol(java.lang.String encodedString) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String encodeCustomImProtocol(java.lang.String protocolString) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String encodePredefinedImProtocol(int protocol) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.CharSequence getDisplayLabel(android.content.Context context, int kind, int type, java.lang.CharSequence label) { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_EMAIL_ITEM_TYPE = "vnd.android.cursor.item/email";

@Deprecated public static final java.lang.String CONTENT_EMAIL_TYPE = "vnd.android.cursor.dir/email";

@Deprecated public static final android.net.Uri CONTENT_EMAIL_URI;
static { CONTENT_EMAIL_URI = null; }

@Deprecated public static final java.lang.String CONTENT_IM_ITEM_TYPE = "vnd.android.cursor.item/jabber-im";

@Deprecated public static final java.lang.String CONTENT_POSTAL_ITEM_TYPE = "vnd.android.cursor.item/postal-address";

@Deprecated public static final java.lang.String CONTENT_POSTAL_TYPE = "vnd.android.cursor.dir/postal-address";

@Deprecated public static final java.lang.String CONTENT_TYPE = "vnd.android.cursor.dir/contact-methods";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "name ASC";

@Deprecated public static final java.lang.String PERSON_ID = "person";

@Deprecated public static final java.lang.String POSTAL_LOCATION_LATITUDE = "data";

@Deprecated public static final java.lang.String POSTAL_LOCATION_LONGITUDE = "aux_data";

@Deprecated public static final int PROTOCOL_AIM = 0; // 0x0

@Deprecated public static final int PROTOCOL_GOOGLE_TALK = 5; // 0x5

@Deprecated public static final int PROTOCOL_ICQ = 6; // 0x6

@Deprecated public static final int PROTOCOL_JABBER = 7; // 0x7

@Deprecated public static final int PROTOCOL_MSN = 1; // 0x1

@Deprecated public static final int PROTOCOL_QQ = 4; // 0x4

@Deprecated public static final int PROTOCOL_SKYPE = 3; // 0x3

@Deprecated public static final int PROTOCOL_YAHOO = 2; // 0x2
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface ContactMethodsColumns {

@Deprecated public static final java.lang.String AUX_DATA = "aux_data";

@Deprecated public static final java.lang.String DATA = "data";

@Deprecated public static final java.lang.String ISPRIMARY = "isprimary";

@Deprecated public static final java.lang.String KIND = "kind";

@Deprecated public static final java.lang.String LABEL = "label";

@Deprecated public static final java.lang.String TYPE = "type";

@Deprecated public static final int TYPE_CUSTOM = 0; // 0x0

@Deprecated public static final int TYPE_HOME = 1; // 0x1

@Deprecated public static final int TYPE_OTHER = 3; // 0x3

@Deprecated public static final int TYPE_WORK = 2; // 0x2
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Extensions implements android.provider.BaseColumns, android.provider.Contacts.ExtensionsColumns {

@Deprecated
Extensions() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/contact_extensions";

@Deprecated public static final java.lang.String CONTENT_TYPE = "vnd.android.cursor.dir/contact_extensions";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "person, name ASC";

@Deprecated public static final java.lang.String PERSON_ID = "person";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface ExtensionsColumns {

@Deprecated public static final java.lang.String NAME = "name";

@Deprecated public static final java.lang.String VALUE = "value";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class GroupMembership implements android.provider.BaseColumns, android.provider.Contacts.GroupsColumns {

@Deprecated
GroupMembership() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "groupmembership";

@Deprecated public static final java.lang.String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/contactsgroupmembership";

@Deprecated public static final java.lang.String CONTENT_TYPE = "vnd.android.cursor.dir/contactsgroupmembership";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "group_id ASC";

@Deprecated public static final java.lang.String GROUP_ID = "group_id";

@Deprecated public static final java.lang.String GROUP_SYNC_ACCOUNT = "group_sync_account";

@Deprecated public static final java.lang.String GROUP_SYNC_ACCOUNT_TYPE = "group_sync_account_type";

@Deprecated public static final java.lang.String GROUP_SYNC_ID = "group_sync_id";

@Deprecated public static final java.lang.String PERSON_ID = "person";

@Deprecated public static final android.net.Uri RAW_CONTENT_URI;
static { RAW_CONTENT_URI = null; }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Groups implements android.provider.BaseColumns, android.provider.Contacts.GroupsColumns {

@Deprecated
Groups() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/contactsgroup";

@Deprecated public static final java.lang.String CONTENT_TYPE = "vnd.android.cursor.dir/contactsgroup";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "name ASC";

@Deprecated public static final android.net.Uri DELETED_CONTENT_URI;
static { DELETED_CONTENT_URI = null; }

@Deprecated public static final java.lang.String GROUP_ANDROID_STARRED = "Starred in Android";

@Deprecated public static final java.lang.String GROUP_MY_CONTACTS = "Contacts";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface GroupsColumns {

@Deprecated public static final java.lang.String NAME = "name";

@Deprecated public static final java.lang.String NOTES = "notes";

@Deprecated public static final java.lang.String SHOULD_SYNC = "should_sync";

@Deprecated public static final java.lang.String SYSTEM_ID = "system_id";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Intents {

@Deprecated
public Intents() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String ATTACH_IMAGE = "com.android.contacts.action.ATTACH_IMAGE";

@Deprecated public static final java.lang.String EXTRA_CREATE_DESCRIPTION = "com.android.contacts.action.CREATE_DESCRIPTION";

@Deprecated public static final java.lang.String EXTRA_FORCE_CREATE = "com.android.contacts.action.FORCE_CREATE";

@Deprecated public static final java.lang.String SEARCH_SUGGESTION_CLICKED = "android.provider.Contacts.SEARCH_SUGGESTION_CLICKED";

@Deprecated public static final java.lang.String SEARCH_SUGGESTION_CREATE_CONTACT_CLICKED = "android.provider.Contacts.SEARCH_SUGGESTION_CREATE_CONTACT_CLICKED";

@Deprecated public static final java.lang.String SEARCH_SUGGESTION_DIAL_NUMBER_CLICKED = "android.provider.Contacts.SEARCH_SUGGESTION_DIAL_NUMBER_CLICKED";

@Deprecated public static final java.lang.String SHOW_OR_CREATE_CONTACT = "com.android.contacts.action.SHOW_OR_CREATE_CONTACT";
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Insert {

@Deprecated
public Insert() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String ACTION = "android.intent.action.INSERT";

@Deprecated public static final java.lang.String COMPANY = "company";

@Deprecated public static final java.lang.String EMAIL = "email";

@Deprecated public static final java.lang.String EMAIL_ISPRIMARY = "email_isprimary";

@Deprecated public static final java.lang.String EMAIL_TYPE = "email_type";

@Deprecated public static final java.lang.String FULL_MODE = "full_mode";

@Deprecated public static final java.lang.String IM_HANDLE = "im_handle";

@Deprecated public static final java.lang.String IM_ISPRIMARY = "im_isprimary";

@Deprecated public static final java.lang.String IM_PROTOCOL = "im_protocol";

@Deprecated public static final java.lang.String JOB_TITLE = "job_title";

@Deprecated public static final java.lang.String NAME = "name";

@Deprecated public static final java.lang.String NOTES = "notes";

@Deprecated public static final java.lang.String PHONE = "phone";

@Deprecated public static final java.lang.String PHONETIC_NAME = "phonetic_name";

@Deprecated public static final java.lang.String PHONE_ISPRIMARY = "phone_isprimary";

@Deprecated public static final java.lang.String PHONE_TYPE = "phone_type";

@Deprecated public static final java.lang.String POSTAL = "postal";

@Deprecated public static final java.lang.String POSTAL_ISPRIMARY = "postal_isprimary";

@Deprecated public static final java.lang.String POSTAL_TYPE = "postal_type";

@Deprecated public static final java.lang.String SECONDARY_EMAIL = "secondary_email";

@Deprecated public static final java.lang.String SECONDARY_EMAIL_TYPE = "secondary_email_type";

@Deprecated public static final java.lang.String SECONDARY_PHONE = "secondary_phone";

@Deprecated public static final java.lang.String SECONDARY_PHONE_TYPE = "secondary_phone_type";

@Deprecated public static final java.lang.String TERTIARY_EMAIL = "tertiary_email";

@Deprecated public static final java.lang.String TERTIARY_EMAIL_TYPE = "tertiary_email_type";

@Deprecated public static final java.lang.String TERTIARY_PHONE = "tertiary_phone";

@Deprecated public static final java.lang.String TERTIARY_PHONE_TYPE = "tertiary_phone_type";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class UI {

@Deprecated
public UI() { throw new RuntimeException("Stub!"); }

@Deprecated @android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String FILTER_CONTACTS_ACTION = "com.android.contacts.action.FILTER_CONTACTS";

@Deprecated public static final java.lang.String FILTER_TEXT_EXTRA_KEY = "com.android.contacts.extra.FILTER_TEXT";

@Deprecated public static final java.lang.String GROUP_NAME_EXTRA_KEY = "com.android.contacts.extra.GROUP";

@Deprecated public static final java.lang.String LIST_ALL_CONTACTS_ACTION = "com.android.contacts.action.LIST_ALL_CONTACTS";

@Deprecated public static final java.lang.String LIST_CONTACTS_WITH_PHONES_ACTION = "com.android.contacts.action.LIST_CONTACTS_WITH_PHONES";

@Deprecated public static final java.lang.String LIST_DEFAULT = "com.android.contacts.action.LIST_DEFAULT";

@Deprecated public static final java.lang.String LIST_FREQUENT_ACTION = "com.android.contacts.action.LIST_FREQUENT";

@Deprecated public static final java.lang.String LIST_GROUP_ACTION = "com.android.contacts.action.LIST_GROUP";

@Deprecated public static final java.lang.String LIST_STARRED_ACTION = "com.android.contacts.action.LIST_STARRED";

@Deprecated public static final java.lang.String LIST_STREQUENT_ACTION = "com.android.contacts.action.LIST_STREQUENT";

@Deprecated public static final java.lang.String TITLE_EXTRA_KEY = "com.android.contacts.extra.TITLE_EXTRA";
}

}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OrganizationColumns {

@Deprecated public static final java.lang.String COMPANY = "company";

@Deprecated public static final java.lang.String ISPRIMARY = "isprimary";

@Deprecated public static final java.lang.String LABEL = "label";

@Deprecated public static final java.lang.String PERSON_ID = "person";

@Deprecated public static final java.lang.String TITLE = "title";

@Deprecated public static final java.lang.String TYPE = "type";

@Deprecated public static final int TYPE_CUSTOM = 0; // 0x0

@Deprecated public static final int TYPE_OTHER = 2; // 0x2

@Deprecated public static final int TYPE_WORK = 1; // 0x1
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Organizations implements android.provider.BaseColumns, android.provider.Contacts.OrganizationColumns {

@Deprecated
Organizations() { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.CharSequence getDisplayLabel(android.content.Context context, int type, java.lang.CharSequence label) { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "organizations";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "company, title, isprimary ASC";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class People implements android.provider.BaseColumns, android.provider.Contacts.PeopleColumns, android.provider.Contacts.PhonesColumns, android.provider.Contacts.PresenceColumns {

@Deprecated
People() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.Uri addToGroup(android.content.ContentResolver resolver, long personId, java.lang.String groupName) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.Uri addToGroup(android.content.ContentResolver resolver, long personId, long groupId) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.Uri addToMyContactsGroup(android.content.ContentResolver resolver, long personId) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.Uri createPersonInMyContactsGroup(android.content.ContentResolver resolver, android.content.ContentValues values) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.graphics.Bitmap loadContactPhoto(android.content.Context context, android.net.Uri person, int placeholderImageResource, android.graphics.BitmapFactory.Options options) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void markAsContacted(android.content.ContentResolver resolver, long personId) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.io.InputStream openContactPhotoInputStream(android.content.ContentResolver cr, android.net.Uri person) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.database.Cursor queryGroups(android.content.ContentResolver resolver, long person) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void setPhotoData(android.content.ContentResolver cr, android.net.Uri person, byte[] data) { throw new RuntimeException("Stub!"); }

@Deprecated public static final android.net.Uri CONTENT_FILTER_URI;
static { CONTENT_FILTER_URI = null; }

@Deprecated public static final java.lang.String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/person";

@Deprecated public static final java.lang.String CONTENT_TYPE = "vnd.android.cursor.dir/person";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "name ASC";

@Deprecated public static final android.net.Uri DELETED_CONTENT_URI;
static { DELETED_CONTENT_URI = null; }

@Deprecated public static final java.lang.String PRIMARY_EMAIL_ID = "primary_email";

@Deprecated public static final java.lang.String PRIMARY_ORGANIZATION_ID = "primary_organization";

@Deprecated public static final java.lang.String PRIMARY_PHONE_ID = "primary_phone";
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class ContactMethods implements android.provider.BaseColumns, android.provider.Contacts.ContactMethodsColumns, android.provider.Contacts.PeopleColumns {

@Deprecated
ContactMethods() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "contact_methods";

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "data ASC";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Extensions implements android.provider.BaseColumns, android.provider.Contacts.ExtensionsColumns {

@Deprecated
Extensions() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "extensions";

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "name ASC";

@Deprecated public static final java.lang.String PERSON_ID = "person";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Phones implements android.provider.BaseColumns, android.provider.Contacts.PeopleColumns, android.provider.Contacts.PhonesColumns {

@Deprecated
Phones() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "phones";

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "number ASC";
}

}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface PeopleColumns {

@Deprecated public static final java.lang.String CUSTOM_RINGTONE = "custom_ringtone";

@Deprecated public static final java.lang.String DISPLAY_NAME = "display_name";

@Deprecated public static final java.lang.String LAST_TIME_CONTACTED = "last_time_contacted";

@Deprecated public static final java.lang.String NAME = "name";

@Deprecated public static final java.lang.String NOTES = "notes";

@Deprecated public static final java.lang.String PHONETIC_NAME = "phonetic_name";

@Deprecated public static final java.lang.String PHOTO_VERSION = "photo_version";

@Deprecated public static final java.lang.String SEND_TO_VOICEMAIL = "send_to_voicemail";

@Deprecated public static final java.lang.String STARRED = "starred";

@Deprecated public static final java.lang.String TIMES_CONTACTED = "times_contacted";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Phones implements android.provider.BaseColumns, android.provider.Contacts.PeopleColumns, android.provider.Contacts.PhonesColumns {

@Deprecated
Phones() { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.CharSequence getDisplayLabel(android.content.Context context, int type, java.lang.CharSequence label) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.CharSequence getDisplayLabel(android.content.Context context, int type, java.lang.CharSequence label, java.lang.CharSequence[] labelArray) { throw new RuntimeException("Stub!"); }

@Deprecated public static final android.net.Uri CONTENT_FILTER_URL;
static { CONTENT_FILTER_URL = null; }

@Deprecated public static final java.lang.String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/phone";

@Deprecated public static final java.lang.String CONTENT_TYPE = "vnd.android.cursor.dir/phone";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "name ASC";

@Deprecated public static final java.lang.String PERSON_ID = "person";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface PhonesColumns {

@Deprecated public static final java.lang.String ISPRIMARY = "isprimary";

@Deprecated public static final java.lang.String LABEL = "label";

@Deprecated public static final java.lang.String NUMBER = "number";

@Deprecated public static final java.lang.String NUMBER_KEY = "number_key";

@Deprecated public static final java.lang.String TYPE = "type";

@Deprecated public static final int TYPE_CUSTOM = 0; // 0x0

@Deprecated public static final int TYPE_FAX_HOME = 5; // 0x5

@Deprecated public static final int TYPE_FAX_WORK = 4; // 0x4

@Deprecated public static final int TYPE_HOME = 1; // 0x1

@Deprecated public static final int TYPE_MOBILE = 2; // 0x2

@Deprecated public static final int TYPE_OTHER = 7; // 0x7

@Deprecated public static final int TYPE_PAGER = 6; // 0x6

@Deprecated public static final int TYPE_WORK = 3; // 0x3
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Photos implements android.provider.BaseColumns, android.provider.Contacts.PhotosColumns {

@Deprecated
Photos() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "photo";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "person ASC";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface PhotosColumns {

@Deprecated public static final java.lang.String DATA = "data";

@Deprecated public static final java.lang.String DOWNLOAD_REQUIRED = "download_required";

@Deprecated public static final java.lang.String EXISTS_ON_SERVER = "exists_on_server";

@Deprecated public static final java.lang.String LOCAL_VERSION = "local_version";

@Deprecated public static final java.lang.String PERSON_ID = "person";

@Deprecated public static final java.lang.String SYNC_ERROR = "sync_error";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface PresenceColumns {

@Deprecated public static final int AVAILABLE = 5; // 0x5

@Deprecated public static final int AWAY = 2; // 0x2

@Deprecated public static final int DO_NOT_DISTURB = 4; // 0x4

@Deprecated public static final int IDLE = 3; // 0x3

@Deprecated public static final java.lang.String IM_ACCOUNT = "im_account";

@Deprecated public static final java.lang.String IM_HANDLE = "im_handle";

@Deprecated public static final java.lang.String IM_PROTOCOL = "im_protocol";

@Deprecated public static final int INVISIBLE = 1; // 0x1

@Deprecated public static final int OFFLINE = 0; // 0x0

@Deprecated public static final java.lang.String PRESENCE_CUSTOM_STATUS = "status";

@Deprecated public static final java.lang.String PRESENCE_STATUS = "mode";

@Deprecated public static final java.lang.String PRIORITY = "priority";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Settings implements android.provider.BaseColumns, android.provider.Contacts.SettingsColumns {

@Deprecated
Settings() { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getSetting(android.content.ContentResolver cr, java.lang.String account, java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void setSetting(android.content.ContentResolver cr, java.lang.String account, java.lang.String key, java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CONTENT_DIRECTORY = "settings";

@Deprecated public static final android.net.Uri CONTENT_URI;
static { CONTENT_URI = null; }

@Deprecated public static final java.lang.String DEFAULT_SORT_ORDER = "key ASC";

@Deprecated public static final java.lang.String SYNC_EVERYTHING = "syncEverything";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface SettingsColumns {

@Deprecated public static final java.lang.String KEY = "key";

@Deprecated public static final java.lang.String VALUE = "value";

@Deprecated public static final java.lang.String _SYNC_ACCOUNT = "_sync_account";

@Deprecated public static final java.lang.String _SYNC_ACCOUNT_TYPE = "_sync_account_type";
}

}

