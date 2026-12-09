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
 * Class contains utilities for working with OpenJFX artifacts, such as resolving their Maven classifier for the current
 * operating system and CPU architecture.
 *
 * @author Pavel Castornii
 */
public final class JfxUtils {

    /**
     * Resolves the classifier of OpenJFX artifacts for the current platform.
     *
     * @return the classifier, or {@code null} if the platform is not supported by OpenJFX.
     */
    public static String resolveClassifier() {
        return resolveClassifier(OperatingSystem.getCurrent());
    }

    /**
     * Resolves the classifier of OpenJFX artifacts for the given platform.
     *
     * @param os the platform.
     * @return the classifier (for example, {@code win}, {@code mac-aarch64}, {@code linux}), or {@code null}
     *     if the platform is not supported by OpenJFX.
     */
    public static String resolveClassifier(OperatingSystem os) {
        var name = os.getName();
        var arch = os.getArchitecture();
        var x64 = arch == OperatingSystemArchitecture.X64;
        var aarch64 = arch == OperatingSystemArchitecture.AARCH64;
        String classifier = null;
        switch (name) {
            case WINDOWS:
                if (x64) {
                    classifier = "win";
                }
                break;
            case MAC:
                if (x64) {
                    classifier = "mac";
                } else if (aarch64) {
                    classifier = "mac-aarch64";
                }
                break;
            case LINUX:
                if (x64) {
                    classifier = "linux";
                } else if (aarch64) {
                    classifier = "linux-aarch64";
                }
                break;
            default:
                break;
        }
        return classifier;
    }

    private JfxUtils() {
        // empty
    }
}
