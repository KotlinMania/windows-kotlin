// port-lint: source extensions/Win32/Networking/WinSock/SOCKADDR_INET.rs
package io.github.kotlinmania.windows.win32.networking.winsock

/**
 * Converts a [SocketAddrV4] into a WinSock [SockaddrInet].
 */
public fun SockaddrInet.Companion.from(addr: SocketAddrV4): SockaddrInet = fromIpv4(addr.toSockaddrIn())

/**
 * Converts a [SocketAddrV6] into a WinSock [SockaddrInet].
 */
public fun SockaddrInet.Companion.from(addr: SocketAddrV6): SockaddrInet = fromIpv6(addr.toSockaddrIn6())

/**
 * Converts a polymorphic [SocketAddr] into a WinSock [SockaddrInet].
 */
public fun SockaddrInet.Companion.from(addr: SocketAddr): SockaddrInet =
    when (addr) {
        is SocketAddr.V4 -> SockaddrInet.from(addr.v0)
        is SocketAddr.V6 -> SockaddrInet.from(addr.v0)
    }

public fun SocketAddr.toSockaddrInet(): SockaddrInet = SockaddrInet.from(this)
