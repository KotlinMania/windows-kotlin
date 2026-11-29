// port-lint: source extensions/Win32/Networking/WinSock/SOCKADDR_IN.rs
package io.github.kotlinmania.windows.win32.networking.winsock

import io.github.kotlinmania.rustlang.core.num.fromBeUShort
import io.github.kotlinmania.rustlang.core.num.toBe

/**
 * Converts a host-order [SocketAddrV4] into a WinSock [SockaddrIn] with network-byte-order `sinPort`.
 */
public fun from(addr: SocketAddrV4): SockaddrIn =
    SockaddrIn(
        sinFamily = AddressFamily.AF_INET,
        sinPort = addr.port.toBe(),
        sinAddr = from(addr.ip),
    )

public fun SocketAddrV4.toSockaddrIn(): SockaddrIn = from(this)

public fun SockaddrIn.toSocketAddrV4(): SocketAddrV4 =
    SocketAddrV4(
        ip = from(sinAddr),
        port = fromBeUShort(sinPort),
    )
