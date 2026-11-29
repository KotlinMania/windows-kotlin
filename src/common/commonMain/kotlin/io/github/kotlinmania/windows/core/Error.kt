package io.github.kotlinmania.windows.core

import io.github.kotlinmania.rustlang.core.error.Error as RustCoreError
import io.github.kotlinmania.rustlang.core.result.Result as RustResult

internal expect fun threadLastError(): UInt

/**
 * Windows/COM error value carrying an [HRESULT].
 */
public class Error(
    private val hresult: HRESULT,
    private val detailMessage: String = "",
) : RustCoreError {
    public fun code(): HRESULT = hresult

    public fun message(): String =
        if (detailMessage.isNotEmpty()) {
            detailMessage
        } else {
            hresult.message()
        }

    override fun description(): String = message()

    override fun equals(other: Any?): Boolean = other is Error && hresult == other.hresult

    override fun hashCode(): Int = hresult.hashCode()

    override fun toString(): String = "Error { code: ${hresult.message()}, message: \"${message()}\" }"

    public companion object {
        public fun empty(): Error = Error(HRESULT.S_OK)

        public fun new(code: HRESULT, message: String = ""): Error = Error(code, message)

        public fun fromHresult(code: HRESULT): Error = Error(code)

        public fun fromWin32(error: UInt): Error = Error(HRESULT.fromWin32(error))

        public fun fromThread(): Error {
            val raw = threadLastError()
            return if (raw == 0u) {
                empty()
            } else {
                fromWin32(raw)
            }
        }
    }
}

/**
 * Result alias parameterized by [Error].
 */
public typealias WindowsResult<T> = RustResult<T, Error>
