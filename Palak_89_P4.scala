import scala.io.Source

object Palak_89_P4 {
  def main(args: Array[String]): Unit = {
    val file = "src/main/resources/aqi_india_38cols_knn_final.csv"
    val lines = Source.fromFile(file).getLines().toList
    val header = lines.head.split(",").map(_.trim)
    val pm25Index = header.indexOf("pm2_5_ugm3")
    val data = lines.tail.flatMap { line =>
      val columns = line.split(",", -1)
      if (columns.length > pm25Index) {
        try {
          Some((columns, columns(pm25Index).trim.toDouble))
        } catch {
          case _: NumberFormatException => None
        }
      } else {
        None
      }
    }
    val top5 = data.sortBy(-_._2).take(1)
    println("Top 5 Rows Based on PM2.5")
    println("----------------------------------------")
    top5.foreach { case (columns, pm25) =>
      println(s"PM2.5 = $pm25")
      println(columns.mkString(", "))
      println("----------------------------------------")
    }
    Source.fromFile(file).close()
  }
}