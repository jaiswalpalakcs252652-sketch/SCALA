import scala.io.Source
import breeze.linalg._
import breeze.stats.regression._
import breeze.plot._

object Palak_89_P5 {

  def main(args: Array[String]): Unit = {

    val file = "src/main/resources/aqi_india_38cols_knn_final.csv"

    val source = Source.fromFile(file)
    val lines = source.getLines().toList
    source.close()

    val header = lines.head.split(",", -1).map(_.trim)

    val pm25Index =
      header.indexWhere(_.equalsIgnoreCase("pm2_5_ugm3"))

    val pm10Index =
      header.indexWhere(_.equalsIgnoreCase("pm10_ugm3"))

    if (pm25Index == -1 || pm10Index == -1) {
      println("Required columns not found.")
      return
    }

    val data = lines.tail.flatMap { line =>

      val columns = line.split(",", -1)

      if (columns.length > math.max(pm25Index, pm10Index)) {

        try {
          val pm25 = columns(pm25Index).trim.toDouble
          val pm10 = columns(pm10Index).trim.toDouble

          Some((pm25, pm10))

        } catch {
          case _: NumberFormatException => None
        }

      } else {
        None
      }

    }.take(10)

    println("Original Data:")
    println("-------------")

    data.foreach {
      case (pm25, pm10) =>
        println("PM2.5 = " + pm25 + "   PM10 = " + pm10)
    }

    if (data.length >= 2) {

      val x =
        DenseVector(data.map(_._1).toArray)

      val y =
        DenseVector(data.map(_._2).toArray)

      val ones =
        DenseVector.ones[Double](x.length)

      val X =
        DenseMatrix.horzcat(
          ones.asDenseMatrix.t,
          x.asDenseMatrix.t
        )

      val regressionResult =
        leastSquares(X, y)

      val coefficients =
        regressionResult.coefficients

      println()
      println("Linear Regression using Breeze")
      println("-----------------------------")

      println("Intercept = " + coefficients(0))
      println("Slope = " + coefficients(1))

      println()
      println("Regression Equation:")
      println(
        "PM10 = " +
          coefficients(0) +
          " + " +
          coefficients(1) +
          " * PM2.5"
      )

      val newPM25 = 100.0

      val predictedPM10 =
        coefficients(0) +
          coefficients(1) * newPM25

      println()
      println("Predicting PM10 for PM2.5 = " + newPM25)
      println("Predicted PM10 = " + predictedPM10)

      println()
      println(
        "Model R-squared = " +
          regressionResult.rSquared
      )

      val predictedY =
        x.map(value =>
          coefficients(0) +
            coefficients(1) * value
        )

      val figure =
        Figure("PM2.5 vs PM10")

      val p =
        figure.subplot(0)

      p += breeze.plot.plot(x, y, '.')
      p += breeze.plot.plot(x, predictedY, '-')

      p.xlabel = "PM2.5 (ug/m3)"
      p.ylabel = "PM10 (ug/m3)"
      p.title = "Linear Regression: PM2.5 vs PM10"

      figure.refresh()

    } else {

      println()
      println("Not enough valid data for regression.")
    }
  }
}