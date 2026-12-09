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
 * CPU architecture as reported by the JVM through the {@code os.arch} system property, so it describes the running
 * JVM, which may differ from the hardware (for example, an x64 JVM on Apple Silicon reports {@link #X64}).
 * {@link #UNKNOWN} stands for a value that is not listed here.
 *
 * @author Pavel Castornii
 */
public enum OperatingSystemArchitecture {

    X86,

    X64,

    X32,

    IA64,

    ALPHA,

    ARM,

    AARCH64,

    LOONGARCH64,

    M68K,

    MIPS,

    MIPSEL,

    MIPS64,

    MIPS64EL,

    PPC,

    PPC64,

    PPC64LE,

    RISCV32,

    RISCV64,

    S390,

    S390X,

    SH,

    SPARC,

    SPARCV9,

    UNKNOWN
}
