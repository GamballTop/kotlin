// Task 4.3: grade calculation using a when expression
import kotlin.system.exitProcess
fun main(args: Array<String>) {
    if (args.size != 3) {
        println("Error: Please enter the exam grades completely.")
        exitProcess(1)
    }

    var final_grade = (args[0].toInt() + args[1].toInt() + args[2].toInt())/3

    when(final_grade) {
        in 70..100 -> println("Distinction.")
        in 40..69 -> println("Pass.")
        in 0..39 -> println("Fail.")
    }
}