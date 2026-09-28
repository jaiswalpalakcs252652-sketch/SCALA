import scala.io.Source

object Palak_89_P15 {
  def main(args: Array[String]): Unit = {
    val file = "C:\\PALAK\\SCALA\\M2\\PRACTICAL 15\\Palak_89_P15\\src\\main\\resources\\winequality-red.csv"
    val lines = Source.fromFile(file).getLines().toList
    val delimiter = if (lines.head.contains(";")) ";" else ","
    val header = lines.head.split(delimiter).map(_.trim)
    val alcoholIndex = header.indexOf("alcohol")
    println("Alcohol Column Index: " + alcoholIndex)
    val alcoholData = lines.tail.map { line =>
      val values = line.split(delimiter).map(_.trim)
      values(alcoholIndex).toDouble
    }
    println()
    println("Red Wine Dataset - Polynomial Features")
    println("---------------------------------------")
    println("Alcohol\tX^2\tX^3")
    alcoholData.take(10).foreach { x =>
      val x2 = x * x
      val x3 = x * x * x
      println(f"$x%.2f\t$x2%.2f\t$x3%.2f")
    }
  }
}