// port-lint: source extensions/Win32/Foundation/NTSTATUS.rs
package io.github.kotlinmania.windows.win32.foundation

import io.github.kotlinmania.windows.core.HRESULT
import io.github.kotlinmania.windows.core.WindowsResult
import io.github.kotlinmania.rustlang.core.result.Result as RustResult
import io.github.kotlinmania.windows.core.Error as WindowsError

/**
 * Returns true if this NTSTATUS code represents success or informational status (non-negative).
 */
public fun NTSTATUS.isOk(): Boolean = value >= 0

/**
 * Returns true if this NTSTATUS code represents a warning or error.
 */
public fun NTSTATUS.isErr(): Boolean = !isOk()

/**
 * Converts this NTSTATUS code into a standard HRESULT integer value by setting the NT facility bit.
 */
public fun NTSTATUS.toHresult(): Int = HRESULT.fromNt(value).value

/**
 * Converts this NTSTATUS code into a [HRESULT].
 */
public fun NTSTATUS.toWindowsHresult(): HRESULT = HRESULT.fromNt(value)

/**
 * Panics if this NTSTATUS represents an error.
 */
public fun NTSTATUS.unwrap() {
    check(isOk()) { "NTSTATUS 0x${value.toUInt().toString(16).uppercase()}" }
}

/**
 * Converts this NTSTATUS into a Kotlin [Result].
 */
public fun NTSTATUS.ok(): Result<Unit> =
    if (isOk()) {
        Result.success(Unit)
    } else {
        Result.failure(IllegalStateException("NTSTATUS error: 0x${value.toUInt().toString(16).uppercase()}"))
    }

/**
 * Converts this NTSTATUS into a [WindowsResult].
 */
public fun NTSTATUS.toWindowsResult(): WindowsResult<Unit> =
    if (isOk()) {
        RustResult.Ok(Unit)
    } else {
        RustResult.Err(WindowsError.fromHresult(toWindowsHresult()))
    }

public fun HRESULT.Companion.from(value: NTSTATUS): HRESULT = value.toWindowsHresult()

public fun WindowsError.Companion.from(value: NTSTATUS): WindowsError =
    WindowsError.fromHresult(value.toWindowsHresult())

public fun fromError(value: NTSTATUS): WindowsError = WindowsError.from(value)
