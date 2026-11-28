// Task 4.4: temperature conversion using a while loop

import kotlin.system.exitProcess

import com.github.ajalt.mordant.rendering.AnsiLevel
import com.github.ajalt.mordant.rendering.TextAlign
import com.github.ajalt.mordant.rendering.TextColors.*
import com.github.ajalt.mordant.table.table
import com.github.ajalt.mordant.terminal.Terminal

fun main(args: Array<String>) {
    // Add your code here
    var celsius = 0.0

    println("%10s %10s".format("Celsius", "Fahrenheit"))

    while (celsius <= 100.0) {
        val fahrenheit = celsius * 9.0 / 5.0 + 32.0

        println("%10.1f %10.1f".format(celsius, fahrenheit))

        celsius += 10.0
    }
}
