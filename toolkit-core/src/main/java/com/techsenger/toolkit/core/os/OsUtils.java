/*
 * Copyright 2016-2025 Pavel Castornii.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.techsenger.toolkit.core.os;

/**
 *
 * @author Pavel Castornii
 */
public final class OsUtils {

    public static boolean isWindows() {
        return OperatingSystem.getCurrent().getName() == OperatingSystemName.WINDOWS;
    }

    public static boolean isMac() {
        return OperatingSystem.getCurrent().getName() == OperatingSystemName.MAC;
    }

    public static boolean isLinux() {
        return OperatingSystem.getCurrent().getName() == OperatingSystemName.LINUX;
    }

    public static boolean isFreeBsd() {
        return OperatingSystem.getCurrent().getName() == OperatingSystemName.FREEBSD;
    }

    public static boolean isSolaris() {
        return OperatingSystem.getCurrent().getName() == OperatingSystemName.SOLARIS;
    }

    public static boolean isUnix() {
        var name = OperatingSystem.getCurrent().getName();
        return name == OperatingSystemName.LINUX || name == OperatingSystemName.FREEBSD
                || name == OperatingSystemName.MAC || name == OperatingSystemName.SOLARIS;
    }

    private OsUtils() {
        //empty
    }
}
