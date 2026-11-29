package io.github.kotlinmania.windows.win32.media.audio

import io.github.kotlinmania.windows.core.GUID
import io.github.kotlinmania.windows.core.IUnknown

/**
 * WASAPI audio render client COM interface.
 */
public open class IAudioRenderClient(
    rawPtr: Long = 0L,
) : IUnknown(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0xf294acfc_3146_4483uL, 0xa7bf_addca7c260e2uL)
    }
}
