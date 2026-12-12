/*
 * Copyright (C) 2019 The Android Open Source Project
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


package android.service.controls.templates;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TemperatureControlTemplate extends android.service.controls.templates.ControlTemplate {

public TemperatureControlTemplate(@android.annotation.NonNull java.lang.String templateId, @android.annotation.NonNull android.service.controls.templates.ControlTemplate controlTemplate, int currentMode, int currentActiveMode, int modesFlag) { throw new RuntimeException("Stub!"); }

public int getCurrentActiveMode() { throw new RuntimeException("Stub!"); }

public int getCurrentMode() { throw new RuntimeException("Stub!"); }

public int getModes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.controls.templates.ControlTemplate getTemplate() { throw new RuntimeException("Stub!"); }

public int getTemplateType() { throw new RuntimeException("Stub!"); }

public static final int FLAG_MODE_COOL = 8; // 0x8

public static final int FLAG_MODE_ECO = 32; // 0x20

public static final int FLAG_MODE_HEAT = 4; // 0x4

public static final int FLAG_MODE_HEAT_COOL = 16; // 0x10

public static final int FLAG_MODE_OFF = 2; // 0x2

public static final int MODE_COOL = 3; // 0x3

public static final int MODE_ECO = 5; // 0x5

public static final int MODE_HEAT = 2; // 0x2

public static final int MODE_HEAT_COOL = 4; // 0x4

public static final int MODE_OFF = 1; // 0x1

public static final int MODE_UNKNOWN = 0; // 0x0
}

