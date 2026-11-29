package io.github.kotlinmania.windows.core

import io.github.kotlinmania.rustlang.core.U128
import io.github.kotlinmania.windowssys.core.GUID as SysGUID

/**
 * A globally unique 128-bit identifier used for COM interfaces and classes.
 */
public data class GUID(
    public val data1: UInt = 0u,
    public val data2: UShort = 0u,
    public val data3: UShort = 0u,
    public val data4: List<UByte> = List(8) { 0u },
) {
    init {
        require(data4.size == 8) { "GUID.data4 requires 8 bytes" }
    }

    override fun toString(): String {
        val d1 = data1.toString(16).padStart(8, '0').uppercase()
        val d2 = data2.toString(16).padStart(4, '0').uppercase()
        val d3 = data3.toString(16).padStart(4, '0').uppercase()
        val d4a =
            buildString(4) {
                for (i in 0 until 2) {
                    append(data4[i].toString(16).padStart(2, '0').uppercase())
                }
            }
        val d4b =
            buildString(12) {
                for (i in 2 until 8) {
                    append(data4[i].toString(16).padStart(2, '0').uppercase())
                }
            }
        return "$d1-$d2-$d3-$d4a-$d4b"
    }

    public fun toU128(): U128 {
        val high =
            (data1.toULong() shl 32) or
                (data2.toULong() shl 16) or
                data3.toULong()
        var low = 0uL
        for (i in 0 until 8) {
            low = (low shl 8) or data4[i].toULong()
        }
        return U128(high, low)
    }

    public fun toSys(): SysGUID {
        val raw = UByteArray(8) { idx -> data4[idx] }
        return SysGUID(data1, data2, data3, raw)
    }

    public companion object {
        public fun zeroed(): GUID = GUID()

        public fun fromValues(
            data1: UInt,
            data2: UShort,
            data3: UShort,
            data4: List<UByte>,
        ): GUID = GUID(data1, data2, data3, data4)

        public fun fromU128(uuid: U128): GUID = fromParts(uuid.high, uuid.low)

        public fun fromParts(high: ULong, low: ULong): GUID {
            val d1 = (high shr 32).toUInt()
            val d2 = ((high shr 16) and 0xFFFFuL).toUShort()
            val d3 = (high and 0xFFFFuL).toUShort()
            val d4 =
                List(8) { idx ->
                    val shift = (7 - idx) * 8
                    ((low shr shift) and 0xFFuL).toUByte()
                }
            return GUID(d1, d2, d3, d4)
        }
    }
}

/**
 * Converts a `windows-sys-kotlin` [SysGUID] into a `windows-kotlin` [GUID].
 */
public fun SysGUID.toWindows(): GUID =
    GUID(
        data1 = data1,
        data2 = data2,
        data3 = data3,
        data4 = List(8) { idx -> data4[idx] },
    )
