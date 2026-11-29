// port-lint: source extensions/Win32/System/Rpc/RPC_STATUS.rs
package io.github.kotlinmania.windows.win32.system.rpc

import io.github.kotlinmania.windows.core.HRESULT
import io.github.kotlinmania.windows.core.WindowsResult
import io.github.kotlinmania.rustlang.core.result.Result as RustResult
import io.github.kotlinmania.windows.core.Error as WindowsError

/**
 * Returns true if this RPC status code represents success (RPC_S_OK).
 */
public fun RpcStatus.isOk(): Boolean = value == 0

/**
 * Returns true if this RPC status code represents an error.
 */
public fun RpcStatus.isErr(): Boolean = !isOk()

/**
 * Converts this RPC status code into a standard HRESULT integer value.
 */
public fun RpcStatus.toHresult(): Int = HRESULT.fromWin32(value.toUInt()).value

/**
 * Converts this RPC status code into a [HRESULT].
 */
public fun RpcStatus.toWindowsHresult(): HRESULT = HRESULT.fromWin32(value.toUInt())

/**
 * Converts this RPC status code into a Kotlin [Result].
 */
public fun RpcStatus.ok(): Result<Unit> =
    if (isOk()) {
        Result.success(Unit)
    } else {
        Result.failure(
            IllegalStateException("RPC error: $value (HRESULT: 0x${toHresult().toUInt().toString(16).uppercase()})"),
        )
    }

/**
 * Converts this RPC status code into a [WindowsResult].
 */
public fun RpcStatus.toWindowsResult(): WindowsResult<Unit> =
    if (isOk()) {
        RustResult.Ok(Unit)
    } else {
        RustResult.Err(WindowsError.fromHresult(toWindowsHresult()))
    }

public fun from(value: RpcStatus): HRESULT = value.toWindowsHresult()

public fun WindowsError.Companion.from(value: RpcStatus): WindowsError =
    WindowsError.fromHresult(value.toWindowsHresult())

public fun fromError(value: RpcStatus): WindowsError = WindowsError.from(value)
