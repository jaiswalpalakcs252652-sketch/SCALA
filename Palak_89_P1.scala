import com.github.tototoshi.csv._
import scala.io.Source
import scala.math._

object Palak_89_P1 {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(Source.fromResource("amazon.csv"))
    val rows = reader.allWithHeaders()
    reader.close()
    var actualPrice = List[Double]()
    var discountedPrice = List[Double]()
    for (row <- rows) {
      try {
        val actual = row("actual_price")
          .replace("₹", "")
          .replace(",", "")
          .trim
          .toDouble
        val discount = row("discounted_price")
          .replace("₹", "")
          .replace(",", "")
          .trim
          .toDouble
        actualPrice = actualPrice :+ actual
        discountedPrice = discountedPrice :+ discount
      } catch {
        case _: Exception =>
      }
    }
    val n = actualPrice.length
    println("Number of Records = " + n)
    val sumX = actualPrice.sum
    val sumY = discountedPrice.sum
    val sumXY = actualPrice.zip(discountedPrice).map {
      case (x, y) => x * y
    }.sum
    val sumX2 = actualPrice.map(x => x * x).sum
    val sumY2 = discountedPrice.map(y => y * y).sum
    val numerator = n * sumXY - sumX * sumY
    val denominator =
      sqrt((n * sumX2 - sumX * sumX) *
        (n * sumY2 - sumY * sumY))
    val r = numerator / denominator
    println("\nPearson Correlation Coefficient = " + r)
    if (r > 0)
      println("Relationship : Positive Correlation")
    else if (r < 0)
      println("Relationship : Negative Correlation")
    else
      println("No Correlation")
    val t = r * sqrt(n - 2) / sqrt(1 - r * r)
    println("\nt-value = " + t)
    if (math.abs(t) > 1.96)
      println("Result : Statistically Significant")
    else
      println("Result : Not Statistically Significant")
  }
}


