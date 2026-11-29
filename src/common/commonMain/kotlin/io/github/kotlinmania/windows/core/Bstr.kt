package io.github.kotlinmania.windows.core

/**
 * A length-prefixed UTF-16 string used by COM Automation.
 */
public class BSTR private constructor(
    private val codeUnits: List<UShort>,
) {
    public constructor() : this(emptyList())

    public fun len(): Int = codeUnits.size

    public fun isEmpty(): Boolean = codeUnits.isEmpty()

    public fun asWide(): List<UShort> = codeUnits

    override fun equals(other: Any?): Boolean = other is BSTR && codeUnits == other.codeUnits

    override fun hashCode(): Int = codeUnits.hashCode()

    override fun toString(): String {
        val chars = CharArray(codeUnits.size) { idx -> codeUnits[idx].toInt().toChar() }
        return chars.concatToString()
    }

    public companion object {
        public fun new(): BSTR = BSTR()

        public fun from(value: String): BSTR {
            val units = List(value.length) { idx -> value[idx].code.toUShort() }
            return BSTR(units)
        }

        public fun fromWide(units: List<UShort>): BSTR = BSTR(units.toList())
    }
}
