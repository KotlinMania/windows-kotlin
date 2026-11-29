package io.github.kotlinmania.windows.core

import io.github.kotlinmania.windowssys.windows.win32.foundation.GetLastError

internal actual fun threadLastError(): UInt {
    val osName = System.getProperty("os.name").orEmpty()
    return if (osName.startsWith("Windows", ignoreCase = true)) {
        GetLastError()
    } else {
        0u
    }
}
