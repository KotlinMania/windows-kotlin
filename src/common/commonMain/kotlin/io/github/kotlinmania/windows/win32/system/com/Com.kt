package io.github.kotlinmania.windows.win32.system.com

import io.github.kotlinmania.windows.core.GUID
import io.github.kotlinmania.windows.core.IUnknown

/**
 * COM concurrency initialization flags.
 */
public data class COINIT(
    public val value: Int = 0,
) {
    public infix fun or(other: COINIT): COINIT = COINIT(value or other.value)

    public infix fun and(other: COINIT): COINIT = COINIT(value and other.value)

    public fun contains(other: COINIT): Boolean = (value and other.value) == other.value
}

public val COINIT_MULTITHREADED: COINIT = COINIT(0)
public val COINIT_APARTMENTTHREADED: COINIT = COINIT(2)
public val COINIT_DISABLE_OLE1DDE: COINIT = COINIT(4)
public val COINIT_SPEED_OVER_MEMORY: COINIT = COINIT(8)

/**
 * COM class execution context flags.
 */
public data class CLSCTX(
    public val value: UInt = 0u,
) {
    public infix fun or(other: CLSCTX): CLSCTX = CLSCTX(value or other.value)

    public infix fun and(other: CLSCTX): CLSCTX = CLSCTX(value and other.value)

    public fun contains(other: CLSCTX): Boolean = (value and other.value) == other.value
}

public val CLSCTX_INPROC_SERVER: CLSCTX = CLSCTX(1u)
public val CLSCTX_INPROC_HANDLER: CLSCTX = CLSCTX(2u)
public val CLSCTX_LOCAL_SERVER: CLSCTX = CLSCTX(4u)
public val CLSCTX_REMOTE_SERVER: CLSCTX = CLSCTX(16u)
public val CLSCTX_ALL: CLSCTX = CLSCTX(23u)

/**
 * Structured storage open/create mode flags.
 */
public data class STGM(
    public val value: UInt = 0u,
) {
    public infix fun or(other: STGM): STGM = STGM(value or other.value)

    public infix fun and(other: STGM): STGM = STGM(value and other.value)

    public fun contains(other: STGM): Boolean = (value and other.value) == other.value
}

public val STGM_READ: STGM = STGM(0u)
public val STGM_WRITE: STGM = STGM(1u)
public val STGM_READWRITE: STGM = STGM(2u)

/**
 * COM Automation dispatch interface.
 */
public open class IDispatch(
    rawPtr: Long = 0L,
) : IUnknown(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0x00020400_0000_0000uL, 0xc000_000000000046uL)
    }
}
