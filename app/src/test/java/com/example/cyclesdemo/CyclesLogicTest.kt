package com.example.cyclesdemo

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CyclesLogicTest {

    @Test
    fun variant1_sumsReciprocalSquaresUntilEpsilon() {
        val result = CyclesLogic.variant1(1e-4)
        assertTrue(result.contains("Сумма = 1.634984"))
        assertTrue(result.contains("Последнее слагаемое = 0.0001"))
        assertTrue(result.contains("Количество повторений цикла = 100"))
    }

    @Test
    fun variant2_alternatingSeriesAndConvergenceCheck() {
        val result = CyclesLogic.variant2(2.0, 1e-4)
        assertTrue(result.contains("Сумма = 0.463684"))
        assertTrue(result.contains("Количество повторений цикла = 5"))
        assertTrue(CyclesLogic.variant2(1.0).startsWith("Ошибка"))
        assertTrue(CyclesLogic.variant2(-1.0).startsWith("Ошибка"))
    }

    @Test
    fun variant3_sinePartialSums() {
        val result = CyclesLogic.variant3(3)
        assertTrue(result.contains("Сумма = 2.288145"))
        assertTrue(result.contains("Количество слагаемых = 3"))
        assertTrue(CyclesLogic.variant3(0).startsWith("Ошибка"))
    }

    @Test
    fun variant4_productSeries() {
        val result = CyclesLogic.variant4(3, 2.0)
        assertTrue(result.contains("Сумма = 0.716667"))
        assertTrue(result.contains("Количество слагаемых = 4"))
        assertTrue(CyclesLogic.variant4(2, 0.0).startsWith("Ошибка"))
    }

    @Test
    fun variant5_inverseFactorials() {
        assertTrue(CyclesLogic.variant5(1).contains("Сумма = 1"))
        assertTrue(CyclesLogic.variant5(5).contains("Сумма = 1.716667"))
        assertTrue(CyclesLogic.variant5(0).startsWith("Ошибка"))
    }

    @Test
    fun variant6_powerProducts() {
        val result = CyclesLogic.variant6(0.0)
        assertTrue(result.contains("Результат = 3.435764"))
        assertTrue(CyclesLogic.variant6(1.0).startsWith("Ошибка"))
        assertTrue(CyclesLogic.variant6(2.0).contains("Результат = 0"))
    }

    @Test
    fun variant7_oddFactorials() {
        val result = CyclesLogic.variant7(1e-4)
        assertTrue(result.contains("Сумма = 1.175198"))
        assertTrue(result.contains("Количество повторений цикла = 4"))
    }

    @Test
    fun variant8_firstHarmonicGreaterThanA() {
        val result = CyclesLogic.variant8(1.5)
        assertTrue(result.contains("1/3 = 1.833333"))
        assertTrue(result.contains("n = 3"))
        assertEquals("При a > 7 результат не может быть получен", CyclesLogic.variant8(7.1))
    }

    @Test
    fun variant9_factorialAsThreeConsecutiveNumbers() {
        assertTrue(CyclesLogic.variant9(3).contains("1·2·3"))
        assertTrue(CyclesLogic.variant9(4).contains("2·3·4"))
        assertTrue(CyclesLogic.variant9(5).contains("4·5·6"))
        assertTrue(CyclesLogic.variant9(6).contains("8·9·10"))
        assertTrue(CyclesLogic.variant9(7).startsWith("Нельзя"))
        assertTrue(CyclesLogic.variant9(2).startsWith("Нельзя"))
    }

    @Test
    fun variant0_denominatorPowers() {
        val result = CyclesLogic.variant0(1.0, 2)
        assertTrue(result.contains("Сумма = 0.009312"))
        assertTrue(result.contains("Количество слагаемых = 2"))
        assertTrue(CyclesLogic.variant0(1.0, 0).startsWith("Ошибка"))
    }
}
