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

package com.techsenger.toolkit.fx.utils;

import java.util.Locale;

/**
 * Class contains utilities for working with OpenJFX artifacts, such as resolving their Maven classifier for the current
 * operating system and CPU architecture.
 * <p>
 * The class does not use JavaFX itself, so it can be called before JavaFX is available.
 *
 * @author Pavel Castornii
 */
public final class JfxUtils {

    /**
     * Resolves the classifier for the current platform.
     *
     * @return the classifier (for example, {@code win}, {@code mac-aarch64}, {@code linux}), or {@code null}
     *     if the operating system is not supported.
     */
    public static String resolveClassifier() {
        return resolveClassifier(System.getProperty("os.name", ""), System.getProperty("os.arch", ""));
    }

    /**
     * Resolves the classifier for the given platform.
     *
     * @param osName the value of the {@code os.name} property.
     * @param osArch the value of the {@code os.arch} property.
     * @return the classifier, or {@code null} if the operating system is not supported.
     */
    public static String resolveClassifier(String osName, String osArch) {
        var name = osName.toLowerCase(Locale.ROOT);
        var arch = osArch.toLowerCase(Locale.ROOT);
        var aarch64 = arch.equals("aarch64") || arch.equals("arm64");
        if (name.contains("win")) {
            return "win";
        } else if (name.contains("mac")) {
            return aarch64 ? "mac-aarch64" : "mac";
        } else if (name.contains("linux")) {
            return aarch64 ? "linux-aarch64" : "linux";
        } else {
            return null;
        }
    }

    private JfxUtils() {
        // empty
    }
}
