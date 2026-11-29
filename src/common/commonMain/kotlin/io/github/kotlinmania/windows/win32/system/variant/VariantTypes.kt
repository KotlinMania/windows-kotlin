package io.github.kotlinmania.windows.win32.system.variant

/**
 * Variant type discriminant.
 */
public data class VARENUM(
    public val value: UShort = 0u,
)

public val VT_EMPTY: VARENUM = VARENUM(0u)
public val VT_NULL: VARENUM = VARENUM(1u)
public val VT_I2: VARENUM = VARENUM(2u)
public val VT_I4: VARENUM = VARENUM(3u)
public val VT_R4: VARENUM = VARENUM(4u)
public val VT_R8: VARENUM = VARENUM(5u)
public val VT_CY: VARENUM = VARENUM(6u)
public val VT_DATE: VARENUM = VARENUM(7u)
public val VT_BSTR: VARENUM = VARENUM(8u)
public val VT_DISPATCH: VARENUM = VARENUM(9u)
public val VT_ERROR: VARENUM = VARENUM(10u)
public val VT_BOOL: VARENUM = VARENUM(11u)
public val VT_VARIANT: VARENUM = VARENUM(12u)
public val VT_UNKNOWN: VARENUM = VARENUM(13u)
public val VT_DECIMAL: VARENUM = VARENUM(14u)
public val VT_I1: VARENUM = VARENUM(16u)
public val VT_UI1: VARENUM = VARENUM(17u)
public val VT_UI2: VARENUM = VARENUM(18u)
public val VT_UI4: VARENUM = VARENUM(19u)
public val VT_I8: VARENUM = VARENUM(20u)
public val VT_UI8: VARENUM = VARENUM(21u)
public val VT_INT: VARENUM = VARENUM(22u)
public val VT_UINT: VARENUM = VARENUM(23u)
public val VT_VOID: VARENUM = VARENUM(24u)
public val VT_HRESULT: VARENUM = VARENUM(25u)
public val VT_PTR: VARENUM = VARENUM(26u)
public val VT_LPSTR: VARENUM = VARENUM(30u)
public val VT_LPWSTR: VARENUM = VARENUM(31u)
