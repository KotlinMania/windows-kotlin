// port-lint: source extensions/Win32/Foundation/VARIANT_BOOL.rs
package io.github.kotlinmania.windows.win32.foundation

import io.github.kotlinmania.windows.core.WindowsResult
import io.github.kotlinmania.rustlang.core.result.Result as RustResult
import io.github.kotlinmania.windows.core.Error as WindowsError

public typealias Output = VariantBool

/**
 * Returns true if this [VariantBool] is non-zero (VARIANT_TRUE).
 */
public fun VariantBool.asBool(): Boolean = value != 0.toShort()

/**
 * Converts this [VariantBool] into a Kotlin [Result].
 */
public fun VariantBool.ok(): Result<Unit> =
    if (asBool()) {
        Result.success(Unit)
    } else {
        Result.failure(IllegalStateException("Operation failed (VARIANT_FALSE)"))
    }

/**
 * Converts this [VariantBool] into a [WindowsResult].
 */
public fun VariantBool.toWindowsResult(): WindowsResult<Unit> =
    if (asBool()) {
        RustResult.Ok(Unit)
    } else {
        RustResult.Err(WindowsError.fromThread())
    }

/**
 * Panics if this [VariantBool] is `VARIANT_FALSE`.
 */
public fun VariantBool.unwrap() {
    toWindowsResult().unwrap()
}

/**
 * Panics with [msg] if this [VariantBool] is `VARIANT_FALSE`.
 */
public fun VariantBool.expect(msg: String) {
    toWindowsResult().expect(msg)
}

public fun from(value: VariantBool): Boolean = value.asBool()

public fun Boolean.Companion.from(value: VariantBool): Boolean = value.asBool()

public fun from(value: Boolean): VariantBool =
    if (value) {
        VariantBool.VARIANT_TRUE
    } else {
        VariantBool.VARIANT_FALSE
    }

public fun VariantBool.Companion.from(value: Boolean): VariantBool = from(value)

public fun VariantBool.eq(other: Boolean): Boolean = asBool() == other

public fun Boolean.eq(other: VariantBool): Boolean = this == other.asBool()

/**
 * Logical NOT operator for [VariantBool].
 */
public operator fun VariantBool.not(): VariantBool =
    if (asBool()) VariantBool.VARIANT_FALSE else VariantBool.VARIANT_TRUE
