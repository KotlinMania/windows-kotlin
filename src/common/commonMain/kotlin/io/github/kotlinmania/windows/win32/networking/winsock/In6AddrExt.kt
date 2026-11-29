// port-lint: source extensions/Win32/Networking/WinSock/IN6_ADDR.rs
package io.github.kotlinmania.windows.win32.networking.winsock

/**
 * Converts an [Ipv6Addr] into a WinSock [In6Addr].
 */
public fun from(addr: Ipv6Addr): In6Addr = In6Addr(bytes = addr.octets)

/**
 * Converts a WinSock [In6Addr] into an [Ipv6Addr].
 */
public fun from(in6Addr: In6Addr): Ipv6Addr = Ipv6Addr.fromOctets(in6Addr.bytes)

public fun Ipv6Addr.toIn6Addr(): In6Addr = from(this)

public fun In6Addr.toIpv6Addr(): Ipv6Addr = from(this)
