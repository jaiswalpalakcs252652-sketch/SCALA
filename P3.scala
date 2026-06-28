import breeze.linalg._
import breeze.stats._
object P3 {
  def main(args: Array[String]): Unit = {

    // Daily paint bucket sales
    val sales = DenseVector(45.0, 52.0, 48.0, 60.0, 55.0,
      50.0, 58.0, 47.0, 62.0, 53.0)

    val meanValue = mean(sales)

    // Population Variance
    val variance = sum((sales - meanValue).map(x => x * x)) / sales.length

    val stdDeviation = math.sqrt(variance)

    println("Paint Bucket Sales: " + sales)
    println("Mean = " + meanValue)
    println("Variance = " + variance)
    println("Standard Deviation = " + stdDeviation)
  }

}
