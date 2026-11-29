// port-lint: source extensions/Foundation/TimeSpan.rs
package io.github.kotlinmania.windows.foundation

import io.github.kotlinmania.rustlang.core.U128
import kotlin.time.Duration
import kotlin.time.Duration.Companion.nanoseconds
import io.github.kotlinmania.rustlang.core.time.Duration as RustDuration

/**
 * Converts a `rust-lang-kotlin` [RustDuration] into a [TimeSpan].
 */
public fun from(value: RustDuration): TimeSpan {
    val hundredNanos = value.asNanos() / U128.fromULong(100uL)
    return TimeSpan(duration = hundredNanos.toLong())
}

/**
 * Converts a [TimeSpan] into a `rust-lang-kotlin` [RustDuration].
 */
public fun from(value: TimeSpan): RustDuration = RustDuration.fromNanos((value.duration * 100L).toULong())

/**
 * Converts a [TimeSpan] into a `rust-lang-kotlin` [RustDuration].
 */
public fun TimeSpan.toRustDuration(): RustDuration = from(this)

/**
 * Converts a `rust-lang-kotlin` [RustDuration] into a [TimeSpan].
 */
public fun RustDuration.toTimeSpan(): TimeSpan = from(this)

/**
 * Converts a [TimeSpan] into a Kotlin standard library [Duration].
 */
public fun TimeSpan.toDuration(): Duration = (duration * 100).nanoseconds

/**
 * Converts a Kotlin standard library [Duration] into a [TimeSpan].
 */
public fun Duration.toTimeSpan(): TimeSpan = TimeSpan(inWholeNanoseconds / 100)
