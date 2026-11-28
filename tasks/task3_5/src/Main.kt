// Task 3.5: simple file I/O

import kotlin.io.path.Path
import kotlin.io.path.appendText
import kotlin.io.path.readText
import kotlin.io.path.writeText

//fun main() {
//    // Add your code here
//    val filePath = Path("test.txt")
//    filePath.writeText("kotlin is great.\n")
//    filePath.appendText("kotlin is not bad.")
//    val fileContents = filePath.readText()
//    println(fileContents)
//}
fun main() {
//    print("Enter a value for x: ")
//    var x = readln().toInt()
//    x = if (x > 100) 100 else 50
//    println("\nx = $x")
// 如果if作为表达式，需要完整分支，如果是作为判断语句，就不需要完整分支
    val x = 5
    println(x in 0..5)
    println(x in 0..<5)
}
