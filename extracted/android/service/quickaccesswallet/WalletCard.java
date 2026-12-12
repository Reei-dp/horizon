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


package android.service.quickaccesswallet;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class WalletCard implements android.os.Parcelable {

WalletCard() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.drawable.Icon getCardIcon() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getCardId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.drawable.Icon getCardImage() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getCardLabel() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.location.Location> getCardLocations() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int getCardType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.CharSequence getContentDescription() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.drawable.Icon getNonPaymentCardSecondaryImage() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PendingIntent getPendingIntent() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int CARD_TYPE_NON_PAYMENT = 2; // 0x2

public static final int CARD_TYPE_PAYMENT = 1; // 0x1

public static final int CARD_TYPE_UNKNOWN = 0; // 0x0

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.quickaccesswallet.WalletCard> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull java.lang.String cardId, @android.annotation.NonNull android.graphics.drawable.Icon cardImage, @android.annotation.NonNull java.lang.CharSequence contentDescription, @android.annotation.NonNull android.app.PendingIntent pendingIntent) { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull java.lang.String cardId, @android.annotation.NonNull int cardType, @android.annotation.NonNull android.graphics.drawable.Icon cardImage, @android.annotation.NonNull java.lang.CharSequence contentDescription, @android.annotation.NonNull android.app.PendingIntent pendingIntent) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.quickaccesswallet.WalletCard build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.quickaccesswallet.WalletCard.Builder setCardIcon(@android.annotation.Nullable android.graphics.drawable.Icon cardIcon) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.quickaccesswallet.WalletCard.Builder setCardLabel(@android.annotation.Nullable java.lang.CharSequence cardLabel) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.quickaccesswallet.WalletCard.Builder setCardLocations(@android.annotation.NonNull java.util.List<android.location.Location> cardLocations) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.quickaccesswallet.WalletCard.Builder setNonPaymentCardSecondaryImage(@android.annotation.Nullable android.graphics.drawable.Icon nonPaymentCardSecondaryImage) { throw new RuntimeException("Stub!"); }
}

}

