// port-lint: source extensions/Win32/Networking/WinSock/SOCKADDR_IN6.rs
package io.github.kotlinmania.windows.win32.networking.winsock

import io.github.kotlinmania.rustlang.core.num.fromBeUInt
import io.github.kotlinmania.rustlang.core.num.fromBeUShort
import io.github.kotlinmania.rustlang.core.num.toBe

/**
 * Converts a host-order [SocketAddrV6] into a WinSock [SockaddrIn6] with network-byte-order `sin6Port` and `sin6Flowinfo`.
 */
public fun from(addr: SocketAddrV6): SockaddrIn6 =
    SockaddrIn6(
        sin6Family = AddressFamily.AF_INET6,
        sin6Port = addr.port.toBe(),
        sin6Flowinfo = addr.flowinfo.toBe(),
        sin6Addr = from(addr.ip),
        sin6ScopeId = addr.scopeId,
    )

public fun SocketAddrV6.toSockaddrIn6(): SockaddrIn6 = from(this)

public fun SockaddrIn6.toSocketAddrV6(): SocketAddrV6 =
    SocketAddrV6(
        ip = from(sin6Addr),
        port = fromBeUShort(sin6Port),
        flowinfo = fromBeUInt(sin6Flowinfo),
        scopeId = sin6ScopeId,
    )
