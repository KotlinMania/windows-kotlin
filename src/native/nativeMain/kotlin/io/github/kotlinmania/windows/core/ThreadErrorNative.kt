package io.github.kotlinmania.windows.core

import io.github.kotlinmania.windowssys.windows.win32.foundation.GetLastError

internal actual fun threadLastError(): UInt = GetLastError()
