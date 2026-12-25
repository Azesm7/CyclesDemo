package com.example.cyclesdemo

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun VariantsScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Лабораторная работа «Циклы»",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Все 10 вариантов задания. Для рядов заранее заданная точность ε = ${CyclesLogic.DEFAULT_EPS}.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        item { Variant1Card() }
        item { Variant2Card() }
        item { Variant3Card() }
        item { Variant4Card() }
        item { Variant5Card() }
        item { Variant6Card() }
        item { Variant7Card() }
        item { Variant8Card() }
        item { Variant9Card() }
        item { Variant0Card() }
    }
}

@Composable
private fun TaskCard(
    title: String,
    description: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
private fun ResultText(text: String) {
    if (text.isNotBlank()) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    allowNegative: Boolean = false,
    integerOnly: Boolean = false
) {
    val pattern = when {
        integerOnly && allowNegative -> Regex("^-?\\d*$")
        integerOnly -> Regex("^\\d*$")
        allowNegative -> Regex("^-?\\d*[.,]?\\d*$")
        else -> Regex("^\\d*[.,]?\\d*$")
    }
    OutlinedTextField(
        value = value,
        onValueChange = { newValue -> if (newValue.matches(pattern)) onValueChange(newValue) },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (integerOnly) KeyboardType.Number else KeyboardType.Decimal
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

private fun String.toDoubleInput(): Double? = replace(',', '.').toDoubleOrNull()

@Composable
private fun Variant1Card() {
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 1. Сумма 1/k²",
        description = "1 + 1/4 + 1/9 + 1/16 + 1/25 + ... Вычисление прекращается, когда очередное слагаемое по модулю меньше ε = 1e-4. Выводятся сумма, последнее слагаемое и количество повторений."
    ) {
        Button(onClick = { result = CyclesLogic.variant1() }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant2Card() {
    var x by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 2. Знакочередующийся ряд",
        description = "1/x − 1/(3x³) + 1/(5x⁵) − 1/(7x⁷) + 1/(9x⁹) − ... Ряд сходится при |x| > 1. Вычисление прекращается при |слагаемое| < ε."
    ) {
        NumberField(value = x, onValueChange = { x = it }, label = "Действительное x (|x| > 1)", allowNegative = true)
        Button(onClick = {
            val value = x.toDoubleInput()
            result = if (value == null) "Введите число x" else CyclesLogic.variant2(value)
        }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant3Card() {
    var n by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 3. Сумма с синусами",
        description = "1/sin1 + 1/(sin1+sin2) + 1/(sin1+sin2+sin3) + ... + 1/(sin1+...+sin n), дано натуральное n."
    ) {
        NumberField(value = n, onValueChange = { n = it }, label = "Натуральное n", integerOnly = true)
        Button(onClick = {
            val value = n.toIntOrNull()
            result = if (value == null) "Введите натуральное n" else CyclesLogic.variant3(value)
        }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant4Card() {
    var n by remember { mutableStateOf("") }
    var a by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 4. Вложенные произведения",
        description = "1/a + 1/(a(a+1)) + 1/(a(a+1)(a+2)) + ... + 1/(a(a+1)(a+2)...(a+n)), даны натуральное n и действительное a."
    ) {
        NumberField(value = n, onValueChange = { n = it }, label = "Натуральное n", integerOnly = true)
        NumberField(value = a, onValueChange = { a = it }, label = "Действительное a (a ≠ 0)", allowNegative = true)
        Button(onClick = {
            val nValue = n.toIntOrNull()
            val aValue = a.toDoubleInput()
            result = when {
                nValue == null -> "Введите натуральное n"
                aValue == null -> "Введите число a"
                else -> CyclesLogic.variant4(nValue, aValue)
            }
        }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant5Card() {
    var n by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 5. Сумма обратных факториалов",
        description = "1/1! + 1/2! + 1/3! + 1/4! + 1/5! + ... + 1/n!, где n! = 1·2·3·...·n."
    ) {
        NumberField(value = n, onValueChange = { n = it }, label = "Натуральное n (n ≤ 170)", integerOnly = true)
        Button(onClick = {
            val value = n.toIntOrNull()
            result = if (value == null) "Введите натуральное n" else CyclesLogic.variant5(value)
        }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant6Card() {
    var x by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 6. Произведение с отрицательными степенями двойки",
        description = "(x−2)(x−4)(x−8)(x−16)...(x−128) / ((x−1)(x−3)(x−7)(x−15)...(x−127))."
    ) {
        NumberField(value = x, onValueChange = { x = it }, label = "Действительное x", allowNegative = true)
        Button(onClick = {
            val value = x.toDoubleInput()
            result = if (value == null) "Введите число x" else CyclesLogic.variant6(value)
        }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant7Card() {
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 7. Сумма обратных нечётных факториалов",
        description = "1/1! + 1/3! + 1/5! + 1/7! + 1/9! + ... Вычисление прекращается, когда очередное слагаемое по модулю меньше ε = 1e-4."
    ) {
        Button(onClick = { result = CyclesLogic.variant7() }) { Text("Вычислить") }
        ResultText(result)
    }
}

@Composable
private fun Variant8Card() {
    var a by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 8. Первое число, большее a",
        description = "Среди чисел 1; 1+1/2; 1+1/2+1/3; 1+1/2+1/3+1/4; ... найти первое, большее a. При a > 7 по условию выводится сообщение, что результат не может быть получен."
    ) {
        NumberField(value = a, onValueChange = { a = it }, label = "Действительное a", allowNegative = true)
        Button(onClick = {
            val value = a.toDoubleInput()
            result = if (value == null) "Введите число a" else CyclesLogic.variant8(value)
        }) { Text("Найти число") }
        ResultText(result)
    }
}

@Composable
private fun Variant9Card() {
    var n by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 9. Факториал и три последовательных числа",
        description = "Выяснить, можно ли представить n! в виде произведения трёх последовательных чисел k·(k+1)·(k+2)."
    ) {
        NumberField(value = n, onValueChange = { n = it }, label = "Натуральное n (n ≤ 1000)", integerOnly = true)
        Button(onClick = {
            val value = n.toIntOrNull()
            result = if (value == null) "Введите натуральное n" else CyclesLogic.variant9(value)
        }) { Text("Проверить") }
        ResultText(result)
    }
}

@Composable
private fun Variant0Card() {
    var x by remember { mutableStateOf("") }
    var n by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    TaskCard(
        title = "Вариант 0. Сумма дробей со степенями",
        description = "x/(4¹+5³) + x/(4²+5⁴) + ... + x/(4ⁿ+5ⁿ⁺²), даны действительное x и натуральное n."
    ) {
        NumberField(value = x, onValueChange = { x = it }, label = "Действительное x", allowNegative = true)
        NumberField(value = n, onValueChange = { n = it }, label = "Натуральное n", integerOnly = true)
        Button(onClick = {
            val xValue = x.toDoubleInput()
            val nValue = n.toIntOrNull()
            result = when {
                xValue == null -> "Введите число x"
                nValue == null -> "Введите натуральное n"
                else -> CyclesLogic.variant0(xValue, nValue)
            }
        }) { Text("Вычислить") }
        ResultText(result)
    }
}
