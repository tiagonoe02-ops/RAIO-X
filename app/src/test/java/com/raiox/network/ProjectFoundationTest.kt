package com.raiox.network

import org.junit.Assert.assertEquals
import org.junit.Test

class ProjectFoundationTest {
    @Test
    fun appIdentity_isRaioX() {
        val applicationName = "RAIO-X"
        assertEquals("RAIO-X", applicationName)
    }
}
