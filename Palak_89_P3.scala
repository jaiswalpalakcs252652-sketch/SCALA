import scala.io.Source

object Palak_89_P3 {

  def main(args: Array[String]): Unit = {

    val file = "src/main/resources/aqi_india_38cols_knn_final.csv"

    val lines = Source.fromFile(file).getLines().toList

    val header = lines.head.split(",").map(_.trim)

    val pm25Index = header.indexOf("pm2_5_ugm3")

    val values = lines.tail.flatMap { line =>
      val columns = line.split(",", -1)

      if (columns.length > pm25Index) {
        try {
          Some(columns(pm25Index).trim.toDouble)
        } catch {
          case _: NumberFormatException => None
        }
      } else {
        None
      }
    }

    val intervals = List(
      (0.0, 20.0),
      (20.0, 40.0),
      (40.0, 60.0),
      (60.0, 80.0),
      (80.0, 100.0),
      (100.0, 120.0),
      (120.0, 140.0),
      (140.0, 160.0),
      (160.0, Double.MaxValue)
    )

    var cumulativeFrequency = 0

    println("Frequency Distribution of PM2.5")
    println("---------------------------------------------")
    println("Class Interval\tFrequency\tCumulative Frequency")
    println("---------------------------------------------")

    intervals.foreach { case (lower, upper) =>

      val frequency =
        if (upper == Double.MaxValue)
          values.count(x => x >= lower)
        else
          values.count(x => x >= lower && x < upper)

      cumulativeFrequency += frequency

      val interval =
        if (upper == Double.MaxValue)
          s"$lower+"
        else
          s"$lower - $upper"

      println(s"$interval\t\t$frequency\t\t$cumulativeFrequency")
    }

    println("---------------------------------------------")
    println(s"Total Values = ${values.length}")
  }
}