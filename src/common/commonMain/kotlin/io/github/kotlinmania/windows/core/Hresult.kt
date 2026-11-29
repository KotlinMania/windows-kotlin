package io.github.kotlinmania.windows.core

import io.github.kotlinmania.rustlang.core.result.Result as RustResult

/**
 * A 32-bit Windows/COM status and error code.
 */
public data class HRESULT(
    public val value: Int = 0,
) {
    public fun isOk(): Boolean = value >= 0

    public fun isErr(): Boolean = value < 0

    public fun ok(): RustResult<Unit, Error> =
        if (isOk()) {
            RustResult.Ok(Unit)
        } else {
            RustResult.Err(Error.fromHresult(this))
        }

    public fun unwrap() {
        check(isOk()) { "HRESULT 0x${value.toUInt().toString(16).padStart(8, '0').uppercase()}" }
    }

    public fun message(): String = "0x${value.toUInt().toString(16).padStart(8, '0').uppercase()}"

    override fun toString(): String = "HRESULT(${message()})"

    public companion object {
        public val S_OK: HRESULT = HRESULT(0)
        public val S_FALSE: HRESULT = HRESULT(1)
        public val E_NOTIMPL: HRESULT = HRESULT(0x80004001u.toInt())
        public val E_NOINTERFACE: HRESULT = HRESULT(0x80004002u.toInt())
        public val E_POINTER: HRESULT = HRESULT(0x80004003u.toInt())
        public val E_FAIL: HRESULT = HRESULT(0x80004005u.toInt())
        public val E_OUTOFMEMORY: HRESULT = HRESULT(0x8007000Eu.toInt())
        public val E_INVALIDARG: HRESULT = HRESULT(0x80070057u.toInt())

        public fun fromWin32(error: UInt): HRESULT =
            if (error == 0u) {
                S_OK
            } else {
                HRESULT(((error and 0xFFFFu) or (7u shl 16) or (1u shl 31)).toInt())
            }

        public fun fromNt(error: Int): HRESULT =
            if (error >= 0) {
                HRESULT(error)
            } else {
                HRESULT(error or 0x10000000)
            }
    }
}
