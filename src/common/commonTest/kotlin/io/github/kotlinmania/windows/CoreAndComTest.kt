package io.github.kotlinmania.windows

import io.github.kotlinmania.rustlang.core.U128
import io.github.kotlinmania.windows.core.BSTR
import io.github.kotlinmania.windows.core.GUID
import io.github.kotlinmania.windows.core.HRESULT
import io.github.kotlinmania.windows.core.IInspectable
import io.github.kotlinmania.windows.core.IUnknown
import io.github.kotlinmania.windows.core.toWindows
import io.github.kotlinmania.windows.win32.media.audio.IAudioRenderClient
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.INetFwPolicy2
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.INetFwRule3
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.INetFwRules
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NET_FW_ACTION_BLOCK
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NET_FW_IP_PROTOCOL_ANY
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NET_FW_IP_PROTOCOL_TCP
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NET_FW_IP_PROTOCOL_UDP
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NET_FW_PROFILE2_ALL
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NET_FW_RULE_DIR_OUT
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NetFwPolicy2
import io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall.NetFwRule
import io.github.kotlinmania.windows.win32.system.com.CLSCTX_INPROC_SERVER
import io.github.kotlinmania.windows.win32.system.com.COINIT_APARTMENTTHREADED
import io.github.kotlinmania.windows.win32.system.com.IDispatch
import io.github.kotlinmania.windows.win32.system.com.STGM_READ
import io.github.kotlinmania.windows.win32.system.variant.VT_BOOL
import io.github.kotlinmania.windows.win32.system.variant.VT_BSTR
import io.github.kotlinmania.windows.win32.system.variant.VT_EMPTY
import io.github.kotlinmania.windows.win32.system.variant.VT_LPWSTR
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import io.github.kotlinmania.rustlang.core.error.Error as RustCoreError
import io.github.kotlinmania.windows.core.Error as WindowsError

class CoreAndComTest {
    @Test
    fun testGuidRoundTripAndSysBridge() {
        val guid = GUID.fromU128(U128(0xe2b3c97f_6ae1_41acuL, 0x817a_f6f92166d7dduL))
        assertEquals("E2B3C97F-6AE1-41AC-817A-F6F92166D7DD", guid.toString())
        assertEquals(guid, NetFwPolicy2)
        assertEquals(guid, guid.toSys().toWindows())
        assertEquals(U128(0xe2b3c97f_6ae1_41acuL, 0x817a_f6f92166d7dduL), guid.toU128())
    }

    @Test
    fun testHresultAndRustCoreError() {
        assertTrue(HRESULT.S_OK.isOk())
        assertTrue(HRESULT.E_FAIL.isErr())
        assertTrue(HRESULT.S_OK.ok().isOk())
        assertTrue(HRESULT.E_INVALIDARG.ok().isErr())

        val win32Hr = HRESULT.fromWin32(5u)
        assertTrue(win32Hr.isErr())
        val err: RustCoreError = WindowsError.fromHresult(win32Hr)
        assertEquals(win32Hr.message(), err.description())
    }

    @Test
    fun testBstrConversions() {
        val empty = BSTR.new()
        assertTrue(empty.isEmpty())
        assertEquals(0, empty.len())

        val ruleName = BSTR.from("CodexSandboxBlock")
        assertFalse(ruleName.isEmpty())
        assertEquals(17, ruleName.len())
        assertEquals("CodexSandboxBlock", ruleName.toString())
        assertEquals(ruleName, BSTR.fromWide(ruleName.asWide()))
    }

    @Test
    fun testComVariantFirewallAndAudioTypes() {
        assertEquals("00000000-0000-0000-C000-000000000046", IUnknown.IID.toString())
        assertEquals("AF86E2E0-B12D-4C6A-9C5A-D7AA65101E90", IInspectable.IID.toString())
        assertEquals("00020400-0000-0000-C000-000000000046", IDispatch.IID.toString())
        assertEquals(2, COINIT_APARTMENTTHREADED.value)
        assertEquals(1u, CLSCTX_INPROC_SERVER.value)
        assertEquals(0u, STGM_READ.value)

        assertEquals(0u.toUShort(), VT_EMPTY.value)
        assertEquals(8u.toUShort(), VT_BSTR.value)
        assertEquals(11u.toUShort(), VT_BOOL.value)
        assertEquals(31u.toUShort(), VT_LPWSTR.value)

        assertEquals(0, NET_FW_ACTION_BLOCK.value)
        assertEquals(6, NET_FW_IP_PROTOCOL_TCP.value)
        assertEquals(17, NET_FW_IP_PROTOCOL_UDP.value)
        assertEquals(256, NET_FW_IP_PROTOCOL_ANY.value)
        assertEquals(2_147_483_647, NET_FW_PROFILE2_ALL.value)
        assertEquals(2, NET_FW_RULE_DIR_OUT.value)
        assertEquals("2C5BC43E-3369-4C33-AB0C-BE9469677AF4", NetFwRule.toString())

        val policy = INetFwPolicy2()
        assertTrue(policy.isNull())
        assertEquals("98325047-C671-4174-8D81-DEFCD3F03186", policy.iid.toString())
        assertEquals("9C4C6277-5027-441E-AFAE-CA1F542DA009", INetFwRules.IID.toString())
        assertEquals("B21563FF-D696-4222-AB46-4E89B73AB34A", INetFwRule3.IID.toString())
        assertEquals("F294ACFC-3146-4483-A7BF-ADDCA7C260E2", IAudioRenderClient.IID.toString())
    }
}
