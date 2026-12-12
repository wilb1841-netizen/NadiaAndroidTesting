package com.example.nadiaadroidtesting

import org.junit.Test

class CalculatorTest {
    @Test
    fun testAdd() {
      val calculator = Calculator()
      val result = calculator.add(2, 3)
      assert(result == 5)
    }
    @Test
    fun testSubtraction() {
        val calculator = Calculator()
        val result = calculator.subtraction(5, 3)
        assert(result == 2)
    }
    @Test
    fun testMultiplication() {
        val calculator = Calculator()
        val result = calculator.multiplication(2, 3)
        assert(result == 6)
    }
    @Test
    fun testDivision() {
        val calculator = Calculator()
        val result = calculator.division(6, 3)
        assert(result == 2)
    }
}



