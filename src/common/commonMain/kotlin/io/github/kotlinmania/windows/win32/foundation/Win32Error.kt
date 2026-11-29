// port-lint: source extensions/Win32/Foundation/WIN32_ERROR.rs
package io.github.kotlinmania.windows.win32.foundation

import io.github.kotlinmania.windows.core.HRESULT
import io.github.kotlinmania.windows.core.WindowsResult
import io.github.kotlinmania.rustlang.core.result.Result as RustResult
import io.github.kotlinmania.windows.core.Error as WindowsError

/**
 * Returns true if this error code represents success.
 */
public fun Win32Error.isOk(): Boolean = value == 0u

/**
 * Returns true if this error code represents a failure.
 */
public fun Win32Error.isErr(): Boolean = !isOk()

/**
 * Converts this Win32 error code into a standard HRESULT integer value.
 */
public fun Win32Error.toHresult(): Int = HRESULT.fromWin32(value).value

/**
 * Converts this Win32 error code into a [HRESULT].
 */
public fun Win32Error.toWindowsHresult(): HRESULT = HRESULT.fromWin32(value)

/**
 * Extracts a [Win32Error] from an HRESULT integer if it has `FACILITY_WIN32`.
 */
public fun Win32Error.Companion.fromHresult(hresult: Int): Win32Error? {
    val facility = (hresult ushr 16) and 0x7FF
    return if (facility == 7) {
        Win32Error((hresult and 0xFFFF).toUInt())
    } else {
        null
    }
}

/**
 * Extracts a [Win32Error] from a [WindowsError] if it has Win32 facility `7`.
 */
public fun Win32Error.Companion.fromError(error: WindowsError): Win32Error? {
    val hresult = error.code().value.toUInt()
    return if (((hresult shr 16) and 0x7FFu) == 7u) {
        Win32Error(hresult and 0xFFFFu)
    } else {
        null
    }
}

/**
 * Converts this error code into a Kotlin [Result].
 */
public fun Win32Error.ok(): Result<Unit> =
    if (isOk()) {
        Result.success(Unit)
    } else {
        Result.failure(
            IllegalStateException("Win32 error: $value (HRESULT: 0x${toHresult().toUInt().toString(16).uppercase()})"),
        )
    }

/**
 * Converts this error code into a [WindowsResult].
 */
public fun Win32Error.toWindowsResult(): WindowsResult<Unit> =
    if (isOk()) {
        RustResult.Ok(Unit)
    } else {
        RustResult.Err(WindowsError.fromHresult(toWindowsHresult()))
    }

public fun HRESULT.Companion.from(value: Win32Error): HRESULT = value.toWindowsHresult()

public fun WindowsError.Companion.from(value: Win32Error): WindowsError =
    WindowsError.fromHresult(value.toWindowsHresult())

public fun fromError(value: Win32Error): WindowsError = WindowsError.from(value)
