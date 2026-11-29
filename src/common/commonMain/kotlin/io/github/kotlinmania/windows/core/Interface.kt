package io.github.kotlinmania.windows.core

import io.github.kotlinmania.windowssys.core.IID_IInspectable as SysIidIInspectable
import io.github.kotlinmania.windowssys.core.IID_IUnknown as SysIidIUnknown

/**
 * Provides low-level access to a COM interface vtable and IID.
 */
public interface Interface {
    public val iid: GUID

    public fun asRaw(): Long
}

/**
 * Base COM interface.
 */
public open class IUnknown(
    private val rawPtr: Long = 0L,
) : Interface {
    override val iid: GUID
        get() = IID

    override fun asRaw(): Long = rawPtr

    public fun isNull(): Boolean = rawPtr == 0L

    override fun equals(other: Any?): Boolean = other is IUnknown && rawPtr == other.rawPtr

    override fun hashCode(): Int = rawPtr.hashCode()

    public companion object {
        public val IID: GUID = SysIidIUnknown.toWindows()
    }
}

/**
 * Base WinRT inspectable interface.
 */
public open class IInspectable(
    rawPtr: Long = 0L,
) : IUnknown(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = SysIidIInspectable.toWindows()
    }
}
