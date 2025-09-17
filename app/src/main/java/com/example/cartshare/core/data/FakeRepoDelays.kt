package com.example.cartshare.core.data

object FakeRepoDelays {
    private const val BASE_DELAY = 100L

    const val SHORT_DELAY = BASE_DELAY * 3
    const val MEDIUM_DELAY = BASE_DELAY * 8
    const val LONG_DELAY = BASE_DELAY * 15
    const val FLOW_DELAY = (BASE_DELAY * 0.5).toLong()
}
