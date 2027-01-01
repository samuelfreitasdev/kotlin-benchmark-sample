package br.com.sf.sample

import org.junit.jupiter.api.Assertions.*
import kotlin.test.Test

class FibonacciTest {
    @Test
    fun testFib() {
        assertEquals(144, Fibonacci.memorization(12))
        assertEquals(144, Fibonacci.classic(12))
        assertEquals(144, Fibonacci.tail(12))
    }

    @Test
    fun smallValues() {
        listOf(0L, 1L, 1L, 2L).forEachIndexed { n, expected ->
            assertEquals(expected, Fibonacci.memorization(n), "memorization($n)")
            assertEquals(expected, Fibonacci.classic(n), "classic($n)")
            assertEquals(expected, Fibonacci.tail(n), "tail($n)")
        }
    }

    @Test
    fun valuesBeyondIntRange() {
        assertEquals(2_971_215_073L, Fibonacci.memorization(47))
        assertEquals(2_971_215_073L, Fibonacci.tail(47))
        assertEquals(12_586_269_025L, Fibonacci.tail(50))
    }
}
