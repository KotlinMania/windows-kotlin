package io.github.kotlinmania.windows.win32.networkmanagement.windowsfirewall

import io.github.kotlinmania.windows.core.GUID
import io.github.kotlinmania.windows.win32.system.com.IDispatch

/**
 * Firewall rule action.
 */
public data class NetFwAction(
    public val value: Int = 0,
)

public val NET_FW_ACTION_BLOCK: NetFwAction = NetFwAction(0)
public val NET_FW_ACTION_ALLOW: NetFwAction = NetFwAction(1)

/**
 * Firewall IP protocol.
 */
public data class NetFwIpProtocol(
    public val value: Int = 0,
)

public val NET_FW_IP_PROTOCOL_TCP: NetFwIpProtocol = NetFwIpProtocol(6)
public val NET_FW_IP_PROTOCOL_UDP: NetFwIpProtocol = NetFwIpProtocol(17)
public val NET_FW_IP_PROTOCOL_ANY: NetFwIpProtocol = NetFwIpProtocol(256)

/**
 * Firewall profile bitmask.
 */
public data class NetFwProfileType2(
    public val value: Int = 0,
) {
    public infix fun or(other: NetFwProfileType2): NetFwProfileType2 = NetFwProfileType2(value or other.value)

    public infix fun and(other: NetFwProfileType2): NetFwProfileType2 = NetFwProfileType2(value and other.value)

    public fun contains(other: NetFwProfileType2): Boolean = (value and other.value) == other.value
}

public val NET_FW_PROFILE2_DOMAIN: NetFwProfileType2 = NetFwProfileType2(1)
public val NET_FW_PROFILE2_PRIVATE: NetFwProfileType2 = NetFwProfileType2(2)
public val NET_FW_PROFILE2_PUBLIC: NetFwProfileType2 = NetFwProfileType2(4)
public val NET_FW_PROFILE2_ALL: NetFwProfileType2 = NetFwProfileType2(2_147_483_647)

/**
 * Firewall rule traffic direction.
 */
public data class NetFwRuleDirection(
    public val value: Int = 0,
)

public val NET_FW_RULE_DIR_IN: NetFwRuleDirection = NetFwRuleDirection(1)
public val NET_FW_RULE_DIR_OUT: NetFwRuleDirection = NetFwRuleDirection(2)

public val NetFwPolicy2: GUID = GUID.fromParts(0xe2b3c97f_6ae1_41acuL, 0x817a_f6f92166d7dduL)
public val NetFwRule: GUID = GUID.fromParts(0x2c5bc43e_3369_4c33uL, 0xab0c_be9469677af4uL)

/**
 * Windows Firewall with Advanced Security policy COM interface (`INetFwPolicy2`).
 */
public open class INetFwPolicy2(
    rawPtr: Long = 0L,
) : IDispatch(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0x98325047_c671_4174uL, 0x8d81_defcd3f03186uL)
    }
}

/**
 * Windows Firewall rule collection COM interface (`INetFwRules`).
 */
public open class INetFwRules(
    rawPtr: Long = 0L,
) : IDispatch(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0x9c4c6277_5027_441euL, 0xafae_ca1f542da009uL)
    }
}

/**
 * Windows Firewall rule COM interface (`INetFwRule`).
 */
public open class INetFwRule(
    rawPtr: Long = 0L,
) : IDispatch(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0xaf230d27_baba_4e42uL, 0xaced_f524f22cfce2uL)
    }
}

/**
 * Windows Firewall rule v2 COM interface (`INetFwRule2`).
 */
public open class INetFwRule2(
    rawPtr: Long = 0L,
) : INetFwRule(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0x9c27c8da_189b_4ddeuL, 0x89f7_8b39a316782cuL)
    }
}

/**
 * Windows Firewall rule v3 COM interface (`INetFwRule3`).
 */
public open class INetFwRule3(
    rawPtr: Long = 0L,
) : INetFwRule2(rawPtr) {
    override val iid: GUID
        get() = IID

    public companion object {
        public val IID: GUID = GUID.fromParts(0xb21563ff_d696_4222uL, 0xab46_4e89b73ab34auL)
    }
}
