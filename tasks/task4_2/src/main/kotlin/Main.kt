// Task 4.2: use of if and ranges

fun main() {
    // Add your code here
    println("PIZZA MENU")
    println("(a) Margherita\n" +
            "(b) Quattro Stagioni\n" +
            "(c) Seafood\n" +
            "(d) Hawaiian")
    val menu = 'a'..'d'
    println("choose your pizza(a-d):")
    val choice = readln().lowercase()
    if (choice.length == 1 && choice[0] in menu) {
        println("Order accepted")
    }
    else {
        print("Invalid choice!")
    }
}
