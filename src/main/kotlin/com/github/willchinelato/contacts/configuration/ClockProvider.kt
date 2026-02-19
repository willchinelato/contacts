package com.github.willchinelato.contacts.configuration

import java.time.Clock
import java.time.Instant
import java.time.ZoneId

object ClockProvider {

  private var clock: Clock = Clock.systemDefaultZone()

  fun get(): Clock = clock

  fun set(clock: Clock) {
    this.clock = clock
  }

  fun setFixedNow(zone: ZoneId = ZoneId.systemDefault()) {
    set(Clock.fixed(Instant.now(), zone))
  }

  fun reset() {
    this.clock = Clock.systemDefaultZone()
  }

}
