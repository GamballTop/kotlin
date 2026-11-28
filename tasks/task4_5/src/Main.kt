// Task 4.5: summing odd integers with a for loop

import kotlin.system.exitProcess

fun main(args: Array<String>) {
    // Add your code here
    val number = args[0].toInt()
    if (args.size != 1) {
        println("Error! Please enter the number again.")
        exitProcess(1)

    }
    else {
        if (args[0].toInt() < 1) {
            println("Please enter the integer.")
        }
        else {
            var sum = 0
            for (n in 1..number step 2) {
                sum += n
            }
            println("Sum = $sum")
        }
    }
}
