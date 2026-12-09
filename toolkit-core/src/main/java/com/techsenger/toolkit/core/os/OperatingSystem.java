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

import java.util.Locale;
import java.util.Objects;

/**
 * Describes an operating system platform: its name and the architecture of the JVM running on it.
 *
 * @author Pavel Castornii
 */
public final class OperatingSystem {

    private static final OperatingSystem CURRENT = new OperatingSystem(detectName(), detectArchitecture());

    /**
     * Returns the platform of the running JVM.
     *
     * @return the platform of the running JVM.
     */
    public static OperatingSystem getCurrent() {
        return CURRENT;
    }

    private static OperatingSystemName detectName() {
        var name = System.getProperty("os.name").toLowerCase(Locale.ROOT);
        if (name.contains("win")) {
            return OperatingSystemName.WINDOWS;
        } else if (name.contains("mac")) {
            return OperatingSystemName.MAC;
        } else if (name.contains("linux")) {
            return OperatingSystemName.LINUX;
        } else if (name.contains("free")) {
            return OperatingSystemName.FREEBSD;
        } else if (name.contains("sunos")) {
            return OperatingSystemName.SOLARIS;
        } else {
            return OperatingSystemName.UNKNOWN;
        }
    }

    private static OperatingSystemArchitecture detectArchitecture() {
        var arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
        switch (arch) {
            case "amd64":
            case "x86_64":
            case "x64":
                return OperatingSystemArchitecture.X64;
            case "x32":
                return OperatingSystemArchitecture.X32;
            case "x86":
            case "i386":
            case "i486":
            case "i586":
            case "i686":
                return OperatingSystemArchitecture.X86;
            case "ia64":
                return OperatingSystemArchitecture.IA64;
            case "alpha":
                return OperatingSystemArchitecture.ALPHA;
            case "aarch64":
            case "arm64":
                return OperatingSystemArchitecture.AARCH64;
            case "loongarch64":
                return OperatingSystemArchitecture.LOONGARCH64;
            case "m68k":
                return OperatingSystemArchitecture.M68K;
            case "mips":
                return OperatingSystemArchitecture.MIPS;
            case "mipsel":
                return OperatingSystemArchitecture.MIPSEL;
            case "mips64":
                return OperatingSystemArchitecture.MIPS64;
            case "mips64el":
                return OperatingSystemArchitecture.MIPS64EL;
            case "ppc":
                return OperatingSystemArchitecture.PPC;
            case "ppc64":
                return OperatingSystemArchitecture.PPC64;
            case "ppc64le":
                return OperatingSystemArchitecture.PPC64LE;
            case "riscv32":
                return OperatingSystemArchitecture.RISCV32;
            case "riscv64":
                return OperatingSystemArchitecture.RISCV64;
            case "s390":
                return OperatingSystemArchitecture.S390;
            case "s390x":
                return OperatingSystemArchitecture.S390X;
            case "sh":
                return OperatingSystemArchitecture.SH;
            case "sparc":
                return OperatingSystemArchitecture.SPARC;
            case "sparcv9":
            case "sparc64":
                return OperatingSystemArchitecture.SPARCV9;
            default:
                return arch.startsWith("arm") ? OperatingSystemArchitecture.ARM : OperatingSystemArchitecture.UNKNOWN;
        }
    }

    private final OperatingSystemName name;

    private final OperatingSystemArchitecture architecture;

    /**
     * Constructor.
     *
     * @param name the name of the operating system.
     * @param architecture the architecture.
     */
    public OperatingSystem(OperatingSystemName name, OperatingSystemArchitecture architecture) {
        this.name = Objects.requireNonNull(name);
        this.architecture = Objects.requireNonNull(architecture);
    }

    /**
     * Returns the name of the operating system.
     *
     * @return the name, never {@code null}; {@code UNKNOWN} if the system is not listed.
     */
    public OperatingSystemName getName() {
        return name;
    }

    /**
     * Returns the architecture.
     *
     * @return the architecture, never {@code null}; {@code UNKNOWN} if it is not listed.
     */
    public OperatingSystemArchitecture getArchitecture() {
        return architecture;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatingSystem)) {
            return false;
        }
        var other = (OperatingSystem) obj;
        return this.name == other.name && this.architecture == other.architecture;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, architecture);
    }

    @Override
    public String toString() {
        return name + "/" + architecture;
    }
}
