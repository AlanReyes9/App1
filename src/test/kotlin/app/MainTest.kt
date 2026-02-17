package app

import kotlin.test.Test
import kotlin.test.assertEquals

class MainTest {
    @Test
    fun `greet returns expected message`() {
        assertEquals("Hola, Kotlin!", greet())
        assertEquals("Hola, Mundo!", greet("Mundo"))
    }
}
