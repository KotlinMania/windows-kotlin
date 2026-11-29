package io.github.kotlinmania.windows

import io.github.kotlinmania.windows.win32.networking.winsock.AddressFamily
import io.github.kotlinmania.windows.win32.networking.winsock.In6Addr
import io.github.kotlinmania.windows.win32.networking.winsock.InAddr
import io.github.kotlinmania.windows.win32.networking.winsock.Ipv4Addr
import io.github.kotlinmania.windows.win32.networking.winsock.Ipv6Addr
import io.github.kotlinmania.windows.win32.networking.winsock.SockaddrIn
import io.github.kotlinmania.windows.win32.networking.winsock.SockaddrIn6
import io.github.kotlinmania.windows.win32.networking.winsock.SockaddrInet
import io.github.kotlinmania.windows.win32.networking.winsock.SocketAddr
import io.github.kotlinmania.windows.win32.networking.winsock.SocketAddrV4
import io.github.kotlinmania.windows.win32.networking.winsock.SocketAddrV6
import io.github.kotlinmania.windows.win32.networking.winsock.toIn6Addr
import io.github.kotlinmania.windows.win32.networking.winsock.toInAddr
import io.github.kotlinmania.windows.win32.networking.winsock.toIpv4Addr
import io.github.kotlinmania.windows.win32.networking.winsock.toIpv6Addr
import io.github.kotlinmania.windows.win32.networking.winsock.toSockaddrIn
import io.github.kotlinmania.windows.win32.networking.winsock.toSockaddrIn6
import io.github.kotlinmania.windows.win32.networking.winsock.toSockaddrInet
import io.github.kotlinmania.windows.win32.networking.winsock.toSocketAddrV4
import io.github.kotlinmania.windows.win32.networking.winsock.toSocketAddrV6
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WinSockTest {
    @Test
    fun testAddressFamilyConstants() {
        assertEquals(0u.toUShort(), AddressFamily.AF_UNSPEC.value)
        assertEquals(2u.toUShort(), AddressFamily.AF_INET.value)
        assertEquals(23u.toUShort(), AddressFamily.AF_INET6.value)
    }

    @Test
    fun testInAddrConversion() {
        val addr = InAddr.fromOctets(127u, 0u, 0u, 1u)
        val octets = addr.toOctets()
        assertEquals(listOf(127u.toUByte(), 0u.toUByte(), 0u.toUByte(), 1u.toUByte()), octets)
        assertEquals("127.0.0.1", addr.toIpString())

        val parsed = InAddr.fromIpString("192.168.1.1")
        assertEquals("192.168.1.1", parsed.toIpString())
    }

    @Test
    fun testIn6Addr() {
        val bytes = ByteArray(16) { it.toByte() }
        val in6 = In6Addr.fromBytes(bytes)
        assertEquals(16, in6.bytes.size)
        assertEquals(0u.toUByte(), in6.bytes[0])
        assertEquals(15u.toUByte(), in6.bytes[15])
    }

    @Test
    fun testSockAddrInet() {
        val v4 =
            SockaddrIn(
                sinFamily = AddressFamily.AF_INET,
                sinPort = 8080u,
                sinAddr = InAddr.fromIpString("127.0.0.1"),
            )
        val inet4 = SockaddrInet.fromIpv4(v4)
        assertEquals(AddressFamily.AF_INET, inet4.family)
        assertEquals(v4, inet4.ipv4)
        assertNull(inet4.ipv6)

        val v6 =
            SockaddrIn6(
                sin6Family = AddressFamily.AF_INET6,
                sin6Port = 443u,
                sin6Addr = In6Addr(),
            )
        val inet6 = SockaddrInet.fromIpv6(v6)
        assertEquals(AddressFamily.AF_INET6, inet6.family)
        assertEquals(v6, inet6.ipv6)
        assertNull(inet6.ipv4)
    }

    @Test
    fun testNetworkByteOrderSocketConversions() {
        val ipv4 = Ipv4Addr.new(127u, 0u, 0u, 1u)
        val inAddr = ipv4.toInAddr()
        assertEquals("127.0.0.1", inAddr.toIpString())
        assertEquals(ipv4, inAddr.toIpv4Addr())

        val saV4 = SocketAddrV4(ipv4, 8080u)
        val sockaddrIn = saV4.toSockaddrIn()
        assertEquals(0x901Fu.toUShort(), sockaddrIn.sinPort)
        assertEquals(saV4, sockaddrIn.toSocketAddrV4())

        val ipv6 = Ipv6Addr.fromOctets(List(16) { idx -> if (idx == 15) 1u else 0u })
        assertEquals(ipv6, ipv6.toIn6Addr().toIpv6Addr())

        val saV6 = SocketAddrV6(ipv6, 443u, flowinfo = 0x01020304u, scopeId = 7u)
        val sockaddrIn6 = saV6.toSockaddrIn6()
        assertEquals(0xBB01u.toUShort(), sockaddrIn6.sin6Port)
        assertEquals(0x04030201u, sockaddrIn6.sin6Flowinfo)
        assertEquals(7u, sockaddrIn6.sin6ScopeId)
        assertEquals(saV6, sockaddrIn6.toSocketAddrV6())

        val polyV4 = SocketAddr.V4(saV4).toSockaddrInet()
        assertEquals(AddressFamily.AF_INET, polyV4.family)
        assertEquals(sockaddrIn, polyV4.ipv4)

        val polyV6 = SocketAddr.V6(saV6).toSockaddrInet()
        assertEquals(AddressFamily.AF_INET6, polyV6.family)
        assertEquals(sockaddrIn6, polyV6.ipv6)
    }
}
