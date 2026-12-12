/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.nfc;

import android.Manifest;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentFilter;
import android.nfc.tech.MifareClassic;
import android.nfc.tech.Ndef;
import android.nfc.tech.NfcA;
import android.nfc.tech.NfcF;
import android.os.Bundle;
import android.os.Handler;

/**
 * Represents the local NFC adapter.
 * <p>
 * Use the helper {@link #getDefaultAdapter(android.content.Context)} to get the default NFC
 * adapter for this Android device.
 *
 * <div class="special reference">
 * <h3>Developer Guides</h3>
 * <p>For more information about using NFC, read the
 * <a href="{@docRoot}guide/topics/nfc/index.html">Near Field Communication</a> developer guide.</p>
 * <p>To perform basic file sharing between devices, read
 * <a href="{@docRoot}training/beam-files/index.html">Sharing Files with NFC</a>.
 * </div>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class NfcAdapter {

NfcAdapter() { throw new RuntimeException("Stub!"); }

/**
 * Disable NFC hardware.
 *
 * <p>No NFC features will work after this call, and the hardware
 * will not perform or respond to any NFC communication.
 *
 * <p>This call is asynchronous. Listen for
 * {@link #ACTION_ADAPTER_STATE_CHANGED} broadcasts to find out when the
 * operation is complete.
 *
 * <p>This API is only allowed to be called by system apps
 * or apps which are Device Owner or Profile Owner.
 *
 * <p>If this returns true, then either NFC is already off, or
 * a {@link #ACTION_ADAPTER_STATE_CHANGED} broadcast will be sent
 * to indicate a state transition. If this returns false, then
 * there is some problem that prevents an attempt to turn
 * NFC off.
 *

 * <br>
 * Requires {@link android.Manifest.permission#WRITE_SECURE_SETTINGS}
 */

public boolean disable() { throw new RuntimeException("Stub!"); }

/**
 * Disable foreground dispatch to the given activity.
 *
 * <p>After calling {@link #enableForegroundDispatch}, an activity
 * must call this method before its {@link android.app.Activity#onPause Activity.onPause} callback
 * completes.
 *
 * <p>This method must be called from the main thread.
 *
 * <p class="note">Requires the {@link android.Manifest.permission#NFC} permission.
 *
 * @param activity the Activity to disable dispatch to
 * @throws java.lang.IllegalStateException if the Activity has already been paused
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 */

public void disableForegroundDispatch(android.app.Activity activity) { throw new RuntimeException("Stub!"); }

/**
 * Restore the NFC adapter to normal mode of operation: supporting
 * peer-to-peer (Android Beam), card emulation, and polling for
 * all supported tag technologies.
 *
 * @param activity the Activity that currently has reader mode enabled
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 */

public void disableReaderMode(android.app.Activity activity) { throw new RuntimeException("Stub!"); }

/**
 * Enable NFC hardware.
 *
 * <p>This call is asynchronous. Listen for
 * {@link #ACTION_ADAPTER_STATE_CHANGED} broadcasts to find out when the
 * operation is complete.
 *
 * <p>This API is only allowed to be called by system apps
 * or apps which are Device Owner or Profile Owner.
 *
 * <p>If this returns true, then either NFC is already on, or
 * a {@link #ACTION_ADAPTER_STATE_CHANGED} broadcast will be sent
 * to indicate a state transition. If this returns false, then
 * there is some problem that prevents an attempt to turn
 * NFC on (for example we are in airplane mode and NFC is not
 * toggleable in airplane mode on this platform).
 *

 * <br>
 * Requires {@link android.Manifest.permission#WRITE_SECURE_SETTINGS}
 */

public boolean enable() { throw new RuntimeException("Stub!"); }

/**
 * Enable foreground dispatch to the given Activity.
 *
 * <p>This will give priority to the foreground activity when
 * dispatching a discovered {@link android.nfc.Tag Tag} to an application.
 *
 * <p>If any IntentFilters are provided to this method they are used to match dispatch Intents
 * for both the {@link android.nfc.NfcAdapter#ACTION_NDEF_DISCOVERED NfcAdapter.ACTION_NDEF_DISCOVERED} and
 * {@link android.nfc.NfcAdapter#ACTION_TAG_DISCOVERED NfcAdapter.ACTION_TAG_DISCOVERED}. Since {@link android.nfc.NfcAdapter#ACTION_TECH_DISCOVERED NfcAdapter.ACTION_TECH_DISCOVERED}
 * relies on meta data outside of the IntentFilter matching for that dispatch Intent is handled
 * by passing in the tech lists separately. Each first level entry in the tech list represents
 * an array of technologies that must all be present to match. If any of the first level sets
 * match then the dispatch is routed through the given PendingIntent. In other words, the second
 * level is ANDed together and the first level entries are ORed together.
 *
 * <p>If you pass {@code null} for both the {@code filters} and {@code techLists} parameters
 * that acts a wild card and will cause the foreground activity to receive all tags via the
 * {@link android.nfc.NfcAdapter#ACTION_TAG_DISCOVERED NfcAdapter.ACTION_TAG_DISCOVERED} intent.
 *
 * <p>This method must be called from the main thread, and only when the activity is in the
 * foreground (resumed). Also, activities must call {@link #disableForegroundDispatch} before
 * the completion of their {@link android.app.Activity#onPause Activity.onPause} callback to disable foreground dispatch
 * after it has been enabled.
 *
 * <p class="note">Requires the {@link android.Manifest.permission#NFC} permission.
 *
 * @param activity the Activity to dispatch to
 * @param intent the PendingIntent to start for the dispatch
 * @param filters the IntentFilters to override dispatching for, or null to always dispatch
 * @param techLists the tech lists used to perform matching for dispatching of the
 *      {@link android.nfc.NfcAdapter#ACTION_TECH_DISCOVERED NfcAdapter.ACTION_TECH_DISCOVERED} intent
 * @throws java.lang.IllegalStateException if the Activity is not currently in the foreground
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 */

public void enableForegroundDispatch(android.app.Activity activity, android.app.PendingIntent intent, android.content.IntentFilter[] filters, java.lang.String[][] techLists) { throw new RuntimeException("Stub!"); }

/**
 * Limit the NFC controller to reader mode while this Activity is in the foreground.
 *
 * <p>In this mode the NFC controller will only act as an NFC tag reader/writer,
 * thus disabling any peer-to-peer (Android Beam) and card-emulation modes of
 * the NFC adapter on this device.
 *
 * <p>Use {@link #FLAG_READER_SKIP_NDEF_CHECK} to prevent the platform from
 * performing any NDEF checks in reader mode. Note that this will prevent the
 * {@link android.nfc.tech.Ndef Ndef} tag technology from being enumerated on the tag, and that
 * NDEF-based tag dispatch will not be functional.
 *
 * <p>For interacting with tags that are emulated on another Android device
 * using Android's host-based card-emulation, the recommended flags are
 * {@link #FLAG_READER_NFC_A} and {@link #FLAG_READER_SKIP_NDEF_CHECK}.
 *
 * @param activity the Activity that requests the adapter to be in reader mode
 * @param callback the callback to be called when a tag is discovered
 * @param flags Flags indicating poll technologies and other optional parameters
 * @param extras Additional extras for configuring reader mode.
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 */

public void enableReaderMode(android.app.Activity activity, android.nfc.NfcAdapter.ReaderCallback callback, int flags, android.os.Bundle extras) { throw new RuntimeException("Stub!"); }

/**
 * Helper to get the default NFC Adapter.
 * <p>
 * Most Android devices will only have one NFC Adapter (NFC Controller).
 * <p>
 * This helper is the equivalent of:
 * <pre>
 * NfcManager manager = (NfcManager) context.getSystemService(Context.NFC_SERVICE);
 * NfcAdapter adapter = manager.getDefaultAdapter();</pre>
 * @param context the calling application's context
 *
 * @return the default NFC adapter, or null if no NFC adapter exists
 */

public static android.nfc.NfcAdapter getDefaultAdapter(android.content.Context context) { throw new RuntimeException("Stub!"); }

/**
 * Returns information regarding Nfc antennas on the device
 * such as their relative positioning on the device.
 *
 * @return Information on the nfc antenna(s) on the device.
 * This value may be {@code null}.
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC,
 * FEATURE_NFC_HOST_CARD_EMULATION, FEATURE_NFC_HOST_CARD_EMULATION_NFCF,
 * FEATURE_NFC_OFF_HOST_CARD_EMULATION_UICC and FEATURE_NFC_OFF_HOST_CARD_EMULATION_ESE
 * are unavailable
 */

@android.annotation.Nullable
public android.nfc.NfcAntennaInfo getNfcAntennaInfo() { throw new RuntimeException("Stub!"); }

/**
 * Signals that you are no longer interested in communicating with an NFC tag
 * for as long as it remains in range.
 *
 * All future attempted communication to this tag will fail with {@link IOException}.
 * The NFC controller will be put in a low-power polling mode, allowing the device
 * to save power in cases where it's "attached" to a tag all the time (e.g. a tag in
 * car dock).
 *
 * Additionally the debounceMs parameter allows you to specify for how long the tag needs
 * to have gone out of range, before it will be dispatched again.
 *
 * Note: the NFC controller typically polls at a pretty slow interval (100 - 500 ms).
 * This means that if the tag repeatedly goes in and out of range (for example, in
 * case of a flaky connection), and the controller happens to poll every time the
 * tag is out of range, it *will* re-dispatch the tag after debounceMs, despite the tag
 * having been "in range" during the interval.
 *
 * Note 2: if a tag with another UID is detected after this API is called, its effect
 * will be cancelled; if this tag shows up before the amount of time specified in
 * debounceMs, it will be dispatched again.
 *
 * Note 3: some tags have a random UID, in which case this API won't work reliably.
 *
 * @param tag        the {@link android.nfc.Tag Tag} to ignore.
 * @param debounceMs minimum amount of time the tag needs to be out of range before being
 *                   dispatched again.
 * @param tagRemovedListener listener to be called when the tag is removed from the field.
 *                           Note that this will only be called if the tag has been out of range
 *                           for at least debounceMs, or if another tag came into range before
 *                           debounceMs. May be null in case you don't want a callback.
 * @param handler the {@link android.os.Handler Handler} that will be used for delivering
 *                the callback. if the handler is null, then the thread used for delivering
 *                the callback is unspecified.
 * @return false if the tag couldn't be found (or has already gone out of range), true otherwise
 */

public boolean ignore(android.nfc.Tag tag, int debounceMs, android.nfc.NfcAdapter.OnTagRemovedListener tagRemovedListener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

/**
 * Return true if this NFC Adapter has any features enabled.
 *
 * <p>If this method returns false, the NFC hardware is guaranteed not to
 * generate or respond to any NFC communication over its NFC radio.
 * <p>Applications can use this to check if NFC is enabled. Applications
 * can request Settings UI allowing the user to toggle NFC using:
 * <p><pre>startActivity(new Intent(Settings.ACTION_NFC_SETTINGS))</pre>
 *
 * @see android.provider.Settings#ACTION_NFC_SETTINGS
 * @return true if this NFC Adapter has any features enabled
 */

public boolean isEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Returns whether Observe Mode is currently enabled or not.
 *
 * @return true if observe mode is enabled, false otherwise.
 */

public boolean isObserveModeEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Returns whether the device supports observe mode or not. When observe mode is enabled, the
 * NFC hardware will listen to NFC readers, but not respond to them. While enabled, observed
 * polling frames will be sent to the APDU service (see {@link #setObserveModeEnabled(boolean)}.
 * When observe mode is disabled (or if it's not supported), the NFC hardware will automatically
 * respond to the reader and proceed with the transaction.
 * @return true if the mode is supported, false otherwise.
 */

public boolean isObserveModeSupported() { throw new RuntimeException("Stub!"); }

/**
 * Checks NFC Reader option feature is enabled.
 *
 * @return True if NFC Reader option  is enabled, false otherwise
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 * @throws java.lang.UnsupportedOperationException if device doesn't support
 *         NFC Reader option functionality. {@link #isReaderOptionSupported}
 */

public boolean isReaderOptionEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Checks if the device supports NFC Reader option functionality.
 *
 * @return True if device supports NFC Reader option, false otherwise
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 */

public boolean isReaderOptionSupported() { throw new RuntimeException("Stub!"); }

/**
 * Checks Secure NFC feature is enabled.
 *
 * @return True if Secure NFC is enabled, false otherwise
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC,
 * FEATURE_NFC_HOST_CARD_EMULATION, FEATURE_NFC_HOST_CARD_EMULATION_NFCF,
 * FEATURE_NFC_OFF_HOST_CARD_EMULATION_UICC and FEATURE_NFC_OFF_HOST_CARD_EMULATION_ESE
 * are unavailable
 * @throws java.lang.UnsupportedOperationException if device doesn't support
 *         Secure NFC functionality. {@link #isSecureNfcSupported}
 */

public boolean isSecureNfcEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Checks if the device supports Secure NFC functionality.
 *
 * @return True if device supports Secure NFC, false otherwise
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC,
 * FEATURE_NFC_HOST_CARD_EMULATION, FEATURE_NFC_HOST_CARD_EMULATION_NFCF,
 * FEATURE_NFC_OFF_HOST_CARD_EMULATION_UICC and FEATURE_NFC_OFF_HOST_CARD_EMULATION_ESE
 * are unavailable
 */

public boolean isSecureNfcSupported() { throw new RuntimeException("Stub!"); }

/**
 * Checks whether the user has disabled the calling app from receiving NFC tag intents.
 *
 * <p>This method checks whether the caller package name is either not present in the user
 * disabled list or is explicitly allowed by the user.
 *
 * @return {@code true} if an app is either not present in the list or is added to the list
 * with the flag set to {@code true}. Otherwise, it returns {@code false}.
 * It also returns {@code true} if {@link isTagIntentAppPreferenceSupported} returns
 * {@code false}.
 *
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable.
 */

public boolean isTagIntentAllowed() { throw new RuntimeException("Stub!"); }

/**
 * Checks if the device supports Tag Intent App Preference functionality.
 *
 * When supported, {@link #ACTION_NDEF_DISCOVERED}, {@link #ACTION_TECH_DISCOVERED} or
 * {@link #ACTION_TAG_DISCOVERED} will not be dispatched to an Activity if
 * {@link isTagIntentAllowed} returns {@code false}.
 *
 * @return {@code true} if the device supports Tag application preference, {@code false}
 * otherwise
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC is unavailable
 */

public boolean isTagIntentAppPreferenceSupported() { throw new RuntimeException("Stub!"); }

/**
 * Restore the poll/listen technologies of NFC controller to its default state,
 * which were changed by {@link #setDiscoveryTechnology(android.app.Activity,int,int)}
 *
 * @param activity The Activity that requested to change technologies.

 * This value cannot be {@code null}.
 */

public void resetDiscoveryTechnology(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

/**
 * Set the NFC controller to enable specific poll/listen technologies,
 * as specified in parameters, while this Activity is in the foreground.
 *
 * Use {@link #FLAG_READER_KEEP} to keep current polling technology.
 * Use {@link #FLAG_LISTEN_KEEP} to keep current listenig technology.
 * (if the _KEEP flag is specified the other technology flags shouldn't be set
 * and are quietly ignored otherwise).
 * Use {@link #FLAG_READER_DISABLE} to disable polling.
 * Use {@link #FLAG_LISTEN_DISABLE} to disable listening.
 * Also refer to {@link #resetDiscoveryTechnology(android.app.Activity)} to restore these changes.
 * </p>
 * The pollTechnology, listenTechnology parameters can be one or several of below list.
 * <pre>
 *                    Poll                    Listen
 *  Passive A         0x01   (NFC_A)           0x01  (NFC_PASSIVE_A)
 *  Passive B         0x02   (NFC_B)           0x02  (NFC_PASSIVE_B)
 *  Passive F         0x04   (NFC_F)           0x04  (NFC_PASSIVE_F)
 *  ISO 15693         0x08   (NFC_V)             -
 *  Kovio             0x10   (NFC_BARCODE)       -
 * </pre>
 * <p>Example usage in an Activity that requires to disable poll,
 * keep current listen technologies:
 * <pre>
 * protected void onResume() {
 *     mNfcAdapter = NfcAdapter.getDefaultAdapter(getApplicationContext());
 *     mNfcAdapter.setDiscoveryTechnology(this,
 *         NfcAdapter.FLAG_READER_DISABLE, NfcAdapter.FLAG_LISTEN_KEEP);
 * }</pre></p>
 * @param activity The Activity that requests NFC controller to enable specific technologies.
 * This value cannot be {@code null}.
 * @param pollTechnology Flags indicating poll technologies.
 * Value is either <code>0</code> or a combination of android.nfc.NfcAdapter.FLAG_SET_DEFAULT_TECH, {@link android.nfc.NfcAdapter#FLAG_READER_KEEP}, {@link android.nfc.NfcAdapter#FLAG_READER_DISABLE}, {@link android.nfc.NfcAdapter#FLAG_READER_NFC_A}, {@link android.nfc.NfcAdapter#FLAG_READER_NFC_B}, {@link android.nfc.NfcAdapter#FLAG_READER_NFC_F}, {@link android.nfc.NfcAdapter#FLAG_READER_NFC_V}, and {@link android.nfc.NfcAdapter#FLAG_READER_NFC_BARCODE}
 * @param listenTechnology Flags indicating listen technologies.
 * Value is either <code>0</code> or a combination of android.nfc.NfcAdapter.FLAG_SET_DEFAULT_TECH, {@link android.nfc.NfcAdapter#FLAG_LISTEN_KEEP}, {@link android.nfc.NfcAdapter#FLAG_LISTEN_DISABLE}, {@link android.nfc.NfcAdapter#FLAG_LISTEN_NFC_PASSIVE_A}, {@link android.nfc.NfcAdapter#FLAG_LISTEN_NFC_PASSIVE_B}, and {@link android.nfc.NfcAdapter#FLAG_LISTEN_NFC_PASSIVE_F}
 * @throws java.lang.UnsupportedOperationException if FEATURE_NFC,
 * FEATURE_NFC_HOST_CARD_EMULATION, FEATURE_NFC_HOST_CARD_EMULATION_NFCF are unavailable.
 *
 * NOTE: This API overrides all technology flags regardless of the current device state,
 *       it is incompatible with enableReaderMode() API and the others that either update
 *       or assume any techlology flag set by the OS.
 *       Please use with care.
 */

public void setDiscoveryTechnology(@android.annotation.NonNull android.app.Activity activity, int pollTechnology, int listenTechnology) { throw new RuntimeException("Stub!"); }

/**
 * Controls whether the NFC adapter will allow transactions to proceed or be in observe mode
 * and simply observe and notify the APDU service of polling loop frames. See
 * {@link #isObserveModeSupported()} for a description of observe mode. Only the package of the
 * currently preferred service (the service set as preferred by the current foreground
 * application via {@link android.nfc.cardemulation.CardEmulation#setPreferredService(Activity,
 * android.content.ComponentName)} or the current Default Wallet Role Holder
 * {@link android.app.role.RoleManager#ROLE_WALLET}), otherwise a call to this method will fail
 * and return false.
 *
 * @param enabled false disables observe mode to allow the transaction to proceed while true
 *                enables observe mode and does not allow transactions to proceed.
 *
 * @return boolean indicating success or failure.
 */

public boolean setObserveModeEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

/**
 * Broadcast Action: The state of the local NFC adapter has been
 * changed.
 * <p>For example, NFC has been turned on or off.
 * <p>Always contains the extra field {@link #EXTRA_ADAPTER_STATE}
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_ADAPTER_STATE_CHANGED = "android.nfc.action.ADAPTER_STATE_CHANGED";

/**
 * Activity action: Bring up the settings page that allows the user to enable or disable tag
 * intent reception for apps.
 *
 * <p>This will direct user to the settings page shows a list that asks users whether
 * they want to allow or disallow the package to start an activity when a tag is discovered.
 *
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_CHANGE_TAG_INTENT_PREFERENCE = "android.nfc.action.CHANGE_TAG_INTENT_PREFERENCE";

/**
 * Intent to start an activity when a tag with NDEF payload is discovered.
 *
 * <p>The system inspects the first {@link android.nfc.NdefRecord NdefRecord} in the first {@link android.nfc.NdefMessage NdefMessage} and
 * looks for a URI, SmartPoster, or MIME record. If a URI or SmartPoster record is found the
 * intent will contain the URI in its data field. If a MIME record is found the intent will
 * contain the MIME type in its type field. This allows activities to register
 * {@link android.content.IntentFilter IntentFilter}s targeting specific content on tags. Activities should register the
 * most specific intent filters possible to avoid the activity chooser dialog, which can
 * disrupt the interaction with the tag as the user interacts with the screen.
 *
 * <p>If the tag has an NDEF payload this intent is started before
 * {@link #ACTION_TECH_DISCOVERED}. If any activities respond to this intent neither
 * {@link #ACTION_TECH_DISCOVERED} or {@link #ACTION_TAG_DISCOVERED} will be started.
 *
 * <p>The MIME type or data URI of this intent are normalized before dispatch -
 * so that MIME, URI scheme and URI host are always lower-case.
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_NDEF_DISCOVERED = "android.nfc.action.NDEF_DISCOVERED";

/**
 * Broadcast Action: Intent to notify if the preferred payment service changed.
 *
 * <p>This intent will only be sent to the application has requested permission for
 * {@link android.Manifest.permission#NFC_PREFERRED_PAYMENT_INFO} and if the application
 * has the necessary access to Secure Element which witnessed the particular event.

 * <br>
 * Requires {@link android.Manifest.permission#NFC_PREFERRED_PAYMENT_INFO}
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_PREFERRED_PAYMENT_CHANGED = "android.nfc.action.PREFERRED_PAYMENT_CHANGED";

/**
 * Intent to start an activity when a tag is discovered.
 *
 * <p>This intent will not be started when a tag is discovered if any activities respond to
 * {@link #ACTION_NDEF_DISCOVERED} or {@link #ACTION_TECH_DISCOVERED} for the current tag.
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_TAG_DISCOVERED = "android.nfc.action.TAG_DISCOVERED";

/**
 * Intent to start an activity when a tag is discovered and activities are registered for the
 * specific technologies on the tag.
 *
 * <p>To receive this intent an activity must include an intent filter
 * for this action and specify the desired tech types in a
 * manifest <code>meta-data</code> entry. Here is an example manfiest entry:
 * <pre>
 * &lt;activity android:name=".nfc.TechFilter" android:label="NFC/TechFilter"&gt;
 *     &lt;!-- Add a technology filter --&gt;
 *     &lt;intent-filter&gt;
 *         &lt;action android:name="android.nfc.action.TECH_DISCOVERED" /&gt;
 *     &lt;/intent-filter&gt;
 *
 *     &lt;meta-data android:name="android.nfc.action.TECH_DISCOVERED"
 *         android:resource="@xml/filter_nfc"
 *     /&gt;
 * &lt;/activity&gt;</pre>
 *
 * <p>The meta-data XML file should contain one or more <code>tech-list</code> entries
 * each consisting or one or more <code>tech</code> entries. The <code>tech</code> entries refer
 * to the qualified class name implementing the technology, for example "android.nfc.tech.NfcA".
 *
 * <p>A tag matches if any of the
 * <code>tech-list</code> sets is a subset of {@link android.nfc.Tag#getTechList() Tag.getTechList()}. Each
 * of the <code>tech-list</code>s is considered independently and the
 * activity is considered a match is any single <code>tech-list</code> matches the tag that was
 * discovered. This provides AND and OR semantics for filtering desired techs. Here is an
 * example that will match any tag using {@link android.nfc.tech.NfcF NfcF} or any tag using {@link android.nfc.tech.NfcA NfcA},
 * {@link android.nfc.tech.MifareClassic MifareClassic}, and {@link android.nfc.tech.Ndef Ndef}:
 *
 * <pre>
 * &lt;resources xmlns:xliff="urn:oasis:names:tc:xliff:document:1.2"&gt;
 *     &lt;!-- capture anything using NfcF --&gt;
 *     &lt;tech-list&gt;
 *         &lt;tech&gt;android.nfc.tech.NfcF&lt;/tech&gt;
 *     &lt;/tech-list&gt;
 *
 *     &lt;!-- OR --&gt;
 *
 *     &lt;!-- capture all MIFARE Classics with NDEF payloads --&gt;
 *     &lt;tech-list&gt;
 *         &lt;tech&gt;android.nfc.tech.NfcA&lt;/tech&gt;
 *         &lt;tech&gt;android.nfc.tech.MifareClassic&lt;/tech&gt;
 *         &lt;tech&gt;android.nfc.tech.Ndef&lt;/tech&gt;
 *     &lt;/tech-list&gt;
 * &lt;/resources&gt;</pre>
 *
 * <p>This intent is started after {@link #ACTION_NDEF_DISCOVERED} and before
 * {@link #ACTION_TAG_DISCOVERED}. If any activities respond to {@link #ACTION_NDEF_DISCOVERED}
 * this intent will not be started. If any activities respond to this intent
 * {@link #ACTION_TAG_DISCOVERED} will not be started.
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_TECH_DISCOVERED = "android.nfc.action.TECH_DISCOVERED";

/**
 * Broadcast Action: Intent to notify an application that a transaction event has occurred
 * on the Secure Element.
 *
 * <p>This intent will only be sent if the application has requested permission for
 * {@link android.Manifest.permission#NFC_TRANSACTION_EVENT} and if the application has the
 * necessary access to Secure Element which witnessed the particular event.

 * <br>
 * Requires {@link android.Manifest.permission#NFC_TRANSACTION_EVENT}
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_TRANSACTION_DETECTED = "android.nfc.action.TRANSACTION_DETECTED";

/**
 * Used as an int extra field in {@link #ACTION_ADAPTER_STATE_CHANGED}
 * intents to request the current power state. Possible values are:
 * {@link #STATE_OFF},
 * {@link #STATE_TURNING_ON},
 * {@link #STATE_ON},
 * {@link #STATE_TURNING_OFF},
 */

public static final java.lang.String EXTRA_ADAPTER_STATE = "android.nfc.extra.ADAPTER_STATE";

/**
 * Mandatory byte[] extra field in {@link #ACTION_TRANSACTION_DETECTED}
 */

public static final java.lang.String EXTRA_AID = "android.nfc.extra.AID";

/**
 * Optional byte[] extra field in {@link #ACTION_TRANSACTION_DETECTED}
 */

public static final java.lang.String EXTRA_DATA = "android.nfc.extra.DATA";

/**
 * Optional extra containing a byte array containing the ID of the discovered tag for
 * the {@link #ACTION_NDEF_DISCOVERED}, {@link #ACTION_TECH_DISCOVERED}, and
 * {@link #ACTION_TAG_DISCOVERED} intents.
 */

public static final java.lang.String EXTRA_ID = "android.nfc.extra.ID";

/**
 * Extra containing an array of {@link android.nfc.NdefMessage NdefMessage} present on the discovered tag.<p>
 * This extra is mandatory for {@link #ACTION_NDEF_DISCOVERED} intents,
 * and optional for {@link #ACTION_TECH_DISCOVERED}, and
 * {@link #ACTION_TAG_DISCOVERED} intents.<p>
 * When this extra is present there will always be at least one
 * {@link android.nfc.NdefMessage NdefMessage} element. Most NDEF tags have only one NDEF message,
 * but we use an array for future compatibility.
 */

public static final java.lang.String EXTRA_NDEF_MESSAGES = "android.nfc.extra.NDEF_MESSAGES";

/**
 * Mandatory String extra field in {@link #ACTION_PREFERRED_PAYMENT_CHANGED}
 * Indicates the condition when trigger this event. Possible values are:
 * {@link #PREFERRED_PAYMENT_LOADED},
 * {@link #PREFERRED_PAYMENT_CHANGED},
 * {@link #PREFERRED_PAYMENT_UPDATED},
 */

public static final java.lang.String EXTRA_PREFERRED_PAYMENT_CHANGED_REASON = "android.nfc.extra.PREFERRED_PAYMENT_CHANGED_REASON";

/**
 * Int Extra for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this integer extra allows the calling application to specify
 * the delay that the platform will use for performing presence checks
 * on any discovered tag.
 */

public static final java.lang.String EXTRA_READER_PRESENCE_CHECK_DELAY = "presence";

/**
 * Mandatory String extra field in {@link #ACTION_TRANSACTION_DETECTED}
 * Indicates the Secure Element on which the transaction occurred.
 * eSE1...eSEn for Embedded Secure Elements, SIM1...SIMn for UICC/EUICC, etc.
 */

public static final java.lang.String EXTRA_SECURE_ELEMENT_NAME = "android.nfc.extra.SECURE_ELEMENT_NAME";

/**
 * Mandatory extra containing the {@link android.nfc.Tag Tag} that was discovered for the
 * {@link #ACTION_NDEF_DISCOVERED}, {@link #ACTION_TECH_DISCOVERED}, and
 * {@link #ACTION_TAG_DISCOVERED} intents.
 */

public static final java.lang.String EXTRA_TAG = "android.nfc.extra.TAG";

/**
 * Flags for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag disables listening.
 */

public static final int FLAG_LISTEN_DISABLE = 0; // 0x0

/**
 * Flags for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag makes listening to be set to the current stored default technology
 * configuration.
 */

public static final int FLAG_LISTEN_KEEP = -2147483648; // 0x80000000

/**
 * Flag for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag enables listening for Nfc-A technology.
 */

public static final int FLAG_LISTEN_NFC_PASSIVE_A = 1; // 0x1

/**
 * Flag for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag enables listening for Nfc-B technology.
 */

public static final int FLAG_LISTEN_NFC_PASSIVE_B = 2; // 0x2

/**
 * Flag for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag enables listening for Nfc-F technology.
 */

public static final int FLAG_LISTEN_NFC_PASSIVE_F = 4; // 0x4

/**
 * Flags for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag disables polling.
 */

public static final int FLAG_READER_DISABLE = 0; // 0x0

/**
 * Flags for use with {@link #setDiscoveryTechnology(android.app.Activity,int,int)}.
 * <p>
 * Setting this flag makes polling to be set to the current stored default technology
 * configuration.
 */

public static final int FLAG_READER_KEEP = -2147483648; // 0x80000000

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag enables polling for Nfc-A technology.
 */

public static final int FLAG_READER_NFC_A = 1; // 0x1

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag enables polling for Nfc-B technology.
 */

public static final int FLAG_READER_NFC_B = 2; // 0x2

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag enables polling for NfcBarcode technology.
 */

public static final int FLAG_READER_NFC_BARCODE = 16; // 0x10

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag enables polling for Nfc-F technology.
 */

public static final int FLAG_READER_NFC_F = 4; // 0x4

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag enables polling for Nfc-V (ISO15693) technology.
 */

public static final int FLAG_READER_NFC_V = 8; // 0x8

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag allows the caller to prevent the
 * platform from playing sounds when it discovers a tag.
 */

public static final int FLAG_READER_NO_PLATFORM_SOUNDS = 256; // 0x100

/**
 * Flag for use with {@link #enableReaderMode(android.app.Activity,android.nfc.NfcAdapter.ReaderCallback,int,android.os.Bundle)}.
 * <p>
 * Setting this flag allows the caller to prevent the
 * platform from performing an NDEF check on the tags it
 * finds.
 */

public static final int FLAG_READER_SKIP_NDEF_CHECK = 128; // 0x80

/**
 * User selected another payment application as the preferred payment.
 */

public static final int PREFERRED_PAYMENT_CHANGED = 2; // 0x2

/**
 * Nfc is enabled and the preferred payment aids are registered.
 */

public static final int PREFERRED_PAYMENT_LOADED = 1; // 0x1

/**
 * Current preferred payment has issued an update (registered/unregistered new aids or has been
 * updated itself).
 */

public static final int PREFERRED_PAYMENT_UPDATED = 3; // 0x3

public static final int STATE_OFF = 1; // 0x1

public static final int STATE_ON = 3; // 0x3

public static final int STATE_TURNING_OFF = 4; // 0x4

public static final int STATE_TURNING_ON = 2; // 0x2
/**
 * @deprecated this feature is removed. File sharing can work using other technology like
 * Bluetooth.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface CreateBeamUrisCallback {

@Deprecated
public android.net.Uri[] createBeamUris(android.nfc.NfcEvent event);
}

/**
 * A callback to be invoked when another NFC device capable of NDEF push (Android Beam)
 * is within range.
 * <p>Implement this interface and pass it to {@code
 * NfcAdapter#setNdefPushMessageCallback setNdefPushMessageCallback()} in order to create an
 * {@link android.nfc.NdefMessage NdefMessage} at the moment that another device is within range for NFC. Using this
 * callback allows you to create a message with data that might vary based on the
 * content currently visible to the user. Alternatively, you can call {@code
 * #setNdefPushMessage setNdefPushMessage()} if the {@link android.nfc.NdefMessage NdefMessage} always contains the
 * same data.
 * @deprecated this feature is removed. File sharing can work using other technology like
 * Bluetooth.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface CreateNdefMessageCallback {

/**
 * Called to provide a {@link android.nfc.NdefMessage NdefMessage} to push.
 *
 * <p>This callback is usually made on a binder thread (not the UI thread).
 *
 * <p>Called when this device is in range of another device
 * that might support NDEF push. It allows the application to
 * create the NDEF message only when it is required.
 *
 * <p>NDEF push cannot occur until this method returns, so do not
 * block for too long.
 *
 * <p>The Android operating system will usually show a system UI
 * on top of your activity during this time, so do not try to request
 * input from the user to complete the callback, or provide custom NDEF
 * push UI. The user probably will not see it.
 *
 * @param event {@link android.nfc.NfcEvent NfcEvent} with the {@link android.nfc.NfcEvent#nfcAdapter NfcEvent.nfcAdapter} field set
 * @return NDEF message to push, or null to not provide a message
 */

@Deprecated
public android.nfc.NdefMessage createNdefMessage(android.nfc.NfcEvent event);
}

/**
 * A callback to be invoked when the system successfully delivers your {@link android.nfc.NdefMessage NdefMessage}
 * to another device.
 * @deprecated this feature is removed. File sharing can work using other technology like
 * Bluetooth.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnNdefPushCompleteCallback {

/**
 * Called on successful NDEF push.
 *
 * <p>This callback is usually made on a binder thread (not the UI thread).
 *
 * @param event {@link android.nfc.NfcEvent NfcEvent} with the {@link android.nfc.NfcEvent#nfcAdapter NfcEvent.nfcAdapter} field set
 */

@Deprecated
public void onNdefPushComplete(android.nfc.NfcEvent event);
}

/**
 * A callback that is invoked when a tag is removed from the field.
 * @see android.nfc.NfcAdapter#ignore
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnTagRemovedListener {

public void onTagRemoved();
}

/**
 * A callback to be invoked when the system finds a tag while the foreground activity is
 * operating in reader mode.
 * <p>Register your {@code ReaderCallback} implementation with {@link android.nfc.NfcAdapter#enableReaderMode  } and disable it with {@link android.nfc.NfcAdapter#disableReaderMode  }.
 * @see android.nfc.NfcAdapter#enableReaderMode
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface ReaderCallback {

public void onTagDiscovered(android.nfc.Tag tag);
}

}

