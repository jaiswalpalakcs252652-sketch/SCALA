import breeze.linalg._

object P4 {

  def main(args: Array[String]): Unit = {

    val week1 = DenseVector(28.0, 35.0, 30.0, 40.0, 45.0, 50.0, 38.0)

    val week2 = DenseVector(30.0, 34.0, 32.0, 42.0, 47.0, 52.0, 40.0)

    val total = sum(week1)
    val mean = total / week1.length
    val dotProduct = week1 dot week2

    println("Week 1 Sales: " + week1)
    println("Week 2 Sales: " + week2)

    println("Sum = " + total)
    println("Mean = " + mean)
    println("Dot Product = " + dotProduct)
  }
}