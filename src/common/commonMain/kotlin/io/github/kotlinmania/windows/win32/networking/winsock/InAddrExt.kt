// port-lint: source extensions/Win32/Networking/WinSock/IN_ADDR.rs
package io.github.kotlinmania.windows.win32.networking.winsock

import io.github.kotlinmania.rustlang.core.num.fromBeUInt
import io.github.kotlinmania.rustlang.core.num.toBe

/**
 * Converts a host-order [Ipv4Addr] into a WinSock [InAddr] with network-byte-order `sAddr`.
 */
public fun from(addr: Ipv4Addr): InAddr = InAddr(sAddr = addr.toBits().toBe())

/**
 * Converts a WinSock [InAddr] with network-byte-order `sAddr` into a host-order [Ipv4Addr].
 */
public fun from(inAddr: InAddr): Ipv4Addr = Ipv4Addr.fromBits(fromBeUInt(inAddr.sAddr))

public fun Ipv4Addr.toInAddr(): InAddr = from(this)

public fun InAddr.toIpv4Addr(): Ipv4Addr = from(this)
