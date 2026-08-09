import scala.io.Source
import breeze.linalg._

object Palak_89_P6 {

  def sigmoid(z: Double): Double = {
    1.0 / (1.0 + math.exp(-z))
  }

  def main(args: Array[String]): Unit = {

    val file = "src/main/resources/aqi_india_38cols_knn_final.csv"

    val source = Source.fromFile(file)
    val lines = source.getLines().toList
    source.close()

    val header = lines.head.split(",", -1).map(_.trim)

    val pm25Index =
      header.indexWhere(_.equalsIgnoreCase("pm2_5_ugm3"))

    val aqiIndex =
      header.indexWhere(_.equalsIgnoreCase("us_aqi"))

    if (pm25Index == -1 || aqiIndex == -1) {
      println("Required columns not found.")
      return
    }

    val data = lines.tail.flatMap { line =>

      val columns = line.split(",", -1)

      if (columns.length > math.max(pm25Index, aqiIndex)) {

        try {

          val pm25 =
            columns(pm25Index).trim.toDouble

          val aqi =
            columns(aqiIndex).trim.toDouble

          val label =
            if (aqi >= 100) 1.0 else 0.0

          Some((pm25, label))

        } catch {
          case _: NumberFormatException => None
        }

      } else {
        None
      }

    }.take(10)

    println("Training Data")
    println("-----------------------------")

    data.foreach {
      case (pm25, label) =>
        println("PM2.5 = " + pm25 + "   Class = " + label)
    }

    if (data.length >= 2) {

      val x =
        DenseVector(data.map(_._1).toArray)

      val y =
        DenseVector(data.map(_._2).toArray)

      var weight = 0.0
      var bias = 0.0

      val learningRate = 0.001
      val iterations = 10000

      for (_ <- 0 until iterations) {

        var weightGradient = 0.0
        var biasGradient = 0.0

        for (i <- 0 until x.length) {

          val z =
            weight * x(i) + bias

          val prediction =
            sigmoid(z)

          val error =
            prediction - y(i)

          weightGradient += error * x(i)
          biasGradient += error
        }

        weight -=
          learningRate * weightGradient / x.length

        bias -=
          learningRate * biasGradient / x.length
      }

      println()
      println("Logistic Regression using Breeze")
      println("-----------------------------")

      println("Weight = " + weight)
      println("Bias = " + bias)

      val newPM25 = 100.0

      val probability =
        sigmoid(weight * newPM25 + bias)

      val predictedClass =
        if (probability >= 0.5) 1 else 0

      println()
      println("New PM2.5 = " + newPM25)
      println("Probability = " + probability)
      println("Predicted Class = " + predictedClass)

      if (predictedClass == 1) {
        println("Classification = High AQI")
      } else {
        println("Classification = Low AQI")
      }

    } else {

      println()
      println("Not enough valid data for classification.")
    }
  }
}