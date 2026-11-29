// port-lint: tests extensions/Win32/Foundation/VARIANT_BOOL.rs
package io.github.kotlinmania.windows

import io.github.kotlinmania.windows.win32.foundation.VariantBool
import io.github.kotlinmania.windows.win32.foundation.asBool
import io.github.kotlinmania.windows.win32.foundation.eq
import io.github.kotlinmania.windows.win32.foundation.expect
import io.github.kotlinmania.windows.win32.foundation.from
import io.github.kotlinmania.windows.win32.foundation.not
import io.github.kotlinmania.windows.win32.foundation.ok
import io.github.kotlinmania.windows.win32.foundation.toWindowsResult
import io.github.kotlinmania.windows.win32.foundation.unwrap
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class VariantBoolTest {
    @Test
    fun testVariantBoolExtensions() {
        val vTrue = VariantBool.VARIANT_TRUE
        val vFalse = VariantBool.VARIANT_FALSE

        assertTrue(vTrue.asBool())
        assertFalse(vFalse.asBool())

        assertTrue(vTrue.ok().isSuccess)
        assertTrue(vFalse.ok().isFailure)

        assertEquals(VariantBool.VARIANT_FALSE, !vTrue)
        assertEquals(VariantBool.VARIANT_TRUE, !vFalse)

        assertEquals(vTrue, VariantBool.fromBoolean(true))
        assertEquals(vFalse, VariantBool.fromBoolean(false))

        assertTrue(vTrue.toWindowsResult().isOk())
        assertTrue(vFalse.toWindowsResult().isErr())
        vTrue.unwrap()
        vTrue.expect("expected VARIANT_TRUE")
        assertTrue(from(vTrue))
        assertFalse(from(vFalse))
        assertEquals(vTrue, from(true))
        assertEquals(vFalse, from(false))
        assertTrue(vTrue.eq(true))
        assertTrue(true.eq(vTrue))
        assertTrue(vFalse.eq(false))
        assertTrue(false.eq(vFalse))
    }
}
