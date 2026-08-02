import com.github.tototoshi.csv._
import scala.io.Source
import scala.collection.mutable.ArrayBuffer
import org.knowm.xchart._
import org.knowm.xchart.style.markers.SeriesMarkers

object Palak_89_P1A {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(Source.fromResource("amazon.csv"))
    val data = reader.allWithHeaders()
    val prices = data.take(50).map { row =>
      row("discounted_price")
        .replace("₹", "")
        .replace(",", "")
        .trim
        .toDouble
    }
    val window = 5
    val sma = ArrayBuffer[Double]()
    for(i <- prices.indices){
      if(i < window-1)
        sma += prices(i)
      else{
        val avg = prices.slice(i-window+1,i+1).sum/window
        sma += avg
      }
    }
    val weights = List(1,2,3,4,5)
    val weightSum = weights.sum
    val wma = ArrayBuffer[Double]()
    for(i <- prices.indices){
      if(i < window-1)
        wma += prices(i)
      else{
        val values = prices.slice(i-window+1,i+1)
        val weighted =
          values.zip(weights)
            .map(x => x._1*x._2)
            .sum/weightSum
        wma += weighted
      }
    }
    val ema = ArrayBuffer[Double]()
    val alpha = 2.0/(window+1)
    ema += prices.head
    for(i <- 1 until prices.length){
      val value =
        alpha*prices(i) +
          (1-alpha)*ema.last
      ema += value

    }
    println("Price\tSMA\tWMA\tEMA")
    for(i <- prices.indices){
      println(
        prices(i)+"\t"+
          sma(i)+"\t"+
          wma(i)+"\t"+
          ema(i)
      )
    }
    val x = (1 to prices.length).map(_.toDouble).toArray
    val chart = new XYChartBuilder()
      .width(900)
      .height(600)
      .title("Moving Average Analysis")
      .xAxisTitle("Observation")
      .yAxisTitle("Price")
      .build()
    val s1 = chart.addSeries("Actual Price",x,prices.toArray)
    s1.setMarker(SeriesMarkers.NONE)
    val s2 = chart.addSeries("SMA",x,sma.toArray)
    s2.setMarker(SeriesMarkers.NONE)
    val s3 = chart.addSeries("WMA",x,wma.toArray)
    s3.setMarker(SeriesMarkers.NONE)
    val s4 = chart.addSeries("EMA",x,ema.toArray)
    s4.setMarker(SeriesMarkers.NONE)
    new SwingWrapper(chart).displayChart()
    reader.close()
  }
}