package com.example.cyclesdemo

import java.math.BigDecimal
import java.math.BigInteger
import java.math.RoundingMode
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sin

/**
 * Чистая логика лабораторной работы «Циклы»: все 10 вариантов задания.
 * Вычисления реализованы операторами циклов while / do-while / for.
 */
object CyclesLogic {

    const val DEFAULT_EPS = 1e-4

    fun format(value: Double): String =
        BigDecimal.valueOf(value)
            .setScale(6, RoundingMode.HALF_UP)
            .stripTrailingZeros()
            .toPlainString()

    private fun seriesReport(sum: Double, last: Double, count: Int): String =
        "Сумма = ${format(sum)}\nПоследнее слагаемое = ${format(last)}\nКоличество повторений цикла = $count"

    /**
     * Вариант 1. 1 + 1/4 + 1/9 + 1/16 + 1/25 + ... — сумма 1/k².
     * Вычисление прекращается, когда очередное слагаемое по модулю станет меньше eps.
     */
    fun variant1(eps: Double = DEFAULT_EPS): String {
        var sum = 0.0
        var last = 0.0
        var count = 0
        var k = 1
        while (true) {
            val term = 1.0 / (k * k)
            if (abs(term) < eps) break
            sum += term
            last = term
            count++
            k++
        }
        return seriesReport(sum, last, count)
    }

    /**
     * Вариант 2. 1/x - 1/(3x³) + 1/(5x⁵) - 1/(7x⁷) + 1/(9x⁹) - ...
     * Ряд сходится при |x| > 1. Слагаемые: (-1)^k / ((2k+1)·x^(2k+1)).
     */
    fun variant2(x: Double, eps: Double = DEFAULT_EPS): String {
        if (abs(x) <= 1.0) {
            return "Ошибка: ряд сходится только при |x| > 1"
        }
        var sum = 0.0
        var last = 0.0
        var count = 0
        var k = 0
        var sign = 1.0
        while (true) {
            val power = 2 * k + 1
            val term = sign / (power * x.pow(power.toDouble()))
            if (abs(term) < eps) break
            sum += term
            last = term
            count++
            k++
            sign = -sign
        }
        return seriesReport(sum, last, count)
    }

    /**
     * Вариант 3. 1/sin1 + 1/(sin1+sin2) + ... + 1/(sin1+...+sin n).
     */
    fun variant3(n: Int): String {
        if (n <= 0) return "Ошибка: n должно быть натуральным числом (n ≥ 1)"
        var sinSum = 0.0
        var sum = 0.0
        for (k in 1..n) {
            sinSum += sin(k.toDouble())
            sum += 1.0 / sinSum
        }
        return "Сумма = ${format(sum)}\nКоличество слагаемых = $n"
    }

    /**
     * Вариант 4. 1/a + 1/(a(a+1)) + ... + 1/(a(a+1)...(a+n)).
     */
    fun variant4(n: Int, a: Double): String {
        if (n <= 0) return "Ошибка: n должно быть натуральным числом (n ≥ 1)"
        if (a == 0.0) return "Ошибка: a не должно быть равно нулю"
        var product = a
        var sum = 1.0 / product
        for (k in 1..n) {
            product *= (a + k)
            if (product == 0.0) {
                return "Ошибка: при a = ${format(a)} один из множителей обращается в ноль"
            }
            sum += 1.0 / product
        }
        return "Сумма = ${format(sum)}\nКоличество слагаемых = ${n + 1}"
    }

    /**
     * Вариант 5. 1/1! + 1/2! + 1/3! + ... + 1/n!.
     */
    fun variant5(n: Int): String {
        if (n <= 0) return "Ошибка: n должно быть натуральным числом (n ≥ 1)"
        if (n > 170) return "Ошибка: n слишком велико для типа Double (n ≤ 170)"
        var fact = 1.0
        var sum = 0.0
        for (k in 1..n) {
            fact *= k
            sum += 1.0 / fact
        }
        return "Сумма = ${format(sum)}\nКоличество слагаемых = $n"
    }

    /**
     * Вариант 6. (x-2)(x-4)(x-8)...(x-128) / ((x-1)(x-3)(x-7)...(x-127)).
     * Множители: (x - 2^i) и (x - (2^i - 1)) для i = 1..7.
     */
    fun variant6(x: Double): String {
        var numerator = 1.0
        var denominator = 1.0
        for (i in 1..7) {
            val twoPower = 1 shl i
            numerator *= (x - twoPower)
            denominator *= (x - (twoPower - 1))
        }
        if (denominator == 0.0) {
            return "Ошибка: знаменатель обращается в ноль при x = ${format(x)}"
        }
        val result = numerator / denominator
        return "Результат = ${format(result)}\nЧислитель = ${format(numerator)}\nЗнаменатель = ${format(denominator)}"
    }

    /**
     * Вариант 7. 1/1! + 1/3! + 1/5! + 1/7! + 1/9! + ...
     * Вычисление прекращается, когда очередное слагаемое станет меньше eps.
     */
    fun variant7(eps: Double = DEFAULT_EPS): String {
        var sum = 0.0
        var last = 0.0
        var count = 0
        var fact = 1.0
        var k = 1
        while (true) {
            if (k > 1) fact *= (k - 1) * k
            val term = 1.0 / fact
            if (abs(term) < eps) break
            sum += term
            last = term
            count++
            k += 2
            if (k > 33) break
        }
        return seriesReport(sum, last, count)
    }

    /**
     * Вариант 8. Найти среди 1; 1+1/2; 1+1/2+1/3; ... первое число, большее a.
     * По условию задания при a > 7 выводится сообщение, что результат не может быть получен.
     */
    fun variant8(a: Double): String {
        if (a > 7.0) {
            return "При a > 7 результат не может быть получен"
        }
        var harmonic = 0.0
        var n = 1
        while (n <= 10_000_000) {
            harmonic += 1.0 / n
            if (harmonic > a) {
                return "Первое число, большее ${format(a)}:\n1 + 1/2 + ... + 1/$n = ${format(harmonic)} (n = $n)"
            }
            n++
        }
        return "Результат не найден за 10 000 000 шагов"
    }

    /**
     * Вариант 9. Можно ли представить n! в виде произведения трёх последовательных чисел k(k+1)(k+2)?
     */
    fun variant9(n: Int): String {
        if (n <= 0) return "Ошибка: n должно быть натуральным числом (n ≥ 1)"
        if (n > 1000) return "Ошибка: n слишком велико (n ≤ 1000)"
        var factorial = BigInteger.ONE
        for (i in 2..n) {
            factorial *= BigInteger.valueOf(i.toLong())
        }
        if (factorial < BigInteger.valueOf(6)) {
            return "Нельзя: $n! = $factorial, а минимальное произведение 1·2·3 = 6"
        }

        fun triple(k: BigInteger): BigInteger =
            k * (k + BigInteger.ONE) * (k + BigInteger.TWO)

        var low = BigInteger.ONE
        var high = BigInteger.TWO
        while (triple(high) <= factorial) {
            high = high.shiftLeft(1)
        }
        while (low <= high) {
            val mid = (low + high).shiftRight(1)
            val value = triple(mid)
            when {
                value == factorial -> return "Можно: $n! = ${mid}·${mid + BigInteger.ONE}·${mid + BigInteger.TWO}"
                value < factorial -> low = mid + BigInteger.ONE
                else -> high = mid - BigInteger.ONE
            }
        }
        return "Нельзя: $n! нельзя представить в виде k·(k+1)·(k+2)"
    }

    /**
     * Вариант 0. x/(4¹+5³) + x/(4²+5⁴) + ... + x/(4ⁿ+5ⁿ⁺²).
     */
    fun variant0(x: Double, n: Int): String {
        if (n <= 0) return "Ошибка: n должно быть натуральным числом (n ≥ 1)"
        if (n > 300) return "Ошибка: n слишком велико (n ≤ 300)"
        var sum = 0.0
        for (i in 1..n) {
            sum += x / (4.0.pow(i) + 5.0.pow(i + 2))
        }
        return "Сумма = ${format(sum)}\nКоличество слагаемых = $n"
    }
}
