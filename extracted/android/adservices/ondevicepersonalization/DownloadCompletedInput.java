/*
 * Copyright (C) 2022 The Android Open Source Project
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


package android.adservices.ondevicepersonalization;


/**
 * The input data for {@link android.adservices.ondevicepersonalization.IsolatedWorker#onDownloadCompleted(android.adservices.ondevicepersonalization.DownloadCompletedInput,android.os.OutcomeReceiver)  }.
 *
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class DownloadCompletedInput {

/** Creates a {@link android.adservices.ondevicepersonalization.DownloadCompletedInput DownloadCompletedInput}
 *
 * @param downloadedContents a {@link android.adservices.ondevicepersonalization.KeyValueStore KeyValueStore} that contains the downloaded contents.

 * This value cannot be {@code null}.
 */

public DownloadCompletedInput(@android.annotation.NonNull android.adservices.ondevicepersonalization.KeyValueStore downloadedContents) { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}

 * @param o This value may be {@code null}.
 */

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

/**
 * Map containing downloaded keys and values

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.adservices.ondevicepersonalization.KeyValueStore getDownloadedContents() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }
}

