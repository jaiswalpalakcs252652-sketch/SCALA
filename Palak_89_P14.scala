import scala.util.Random

object Palak_89_P14 {

  def main(args: Array[String]): Unit = {
    val random = new Random(42)
    val salesData = (1 to 30).map { day =>
      val sales =
        if (day % 7 == 0) 180000 + random.nextInt(40000)
        else 120000 + random.nextInt(40000)
      (day, sales)
    }
    println("SHOPPING MALL - DAILY SALES")
    println("----------------------------")
    println("Day\tDaily Sales (₹)")
    salesData.foreach {
      case (day, sales) =>
        println(s"$day\t₹$sales")
    }
    val sales = salesData.map(_._2)
    val totalSales = sales.sum
    val averageSales = sales.sum.toDouble / sales.length
    val highestSales = sales.max
    val lowestSales = sales.min
    val highestDay = salesData.maxBy(_._2)._1
    val lowestDay = salesData.minBy(_._2)._1
    println("\nTIME SERIES ANALYSIS")
    println("--------------------")
    println(f"Total Sales       : ₹$totalSales")
    println(f"Average Sales     : ₹$averageSales%.2f")
    println(s"Highest Sales     : ₹$highestSales on Day $highestDay")
    println(s"Lowest Sales      : ₹$lowestSales on Day $lowestDay")
    val change = sales.last - sales.head
    println(s"Sales Change      : ₹$change")
    if (change > 0)
      println("Overall Trend     : Increasing")
    else if (change < 0)
      println("Overall Trend     : Decreasing")
    else
      println("Overall Trend     : Stable")

    println("\n7-DAY MOVING AVERAGE")
    println("--------------------")
    salesData.sliding(7).foreach { week =>
      val average = week.map(_._2).sum.toDouble / 7
      println(
        f"Days ${week.head._1}%2d-${week.last._1}%2d : ₹$average%.2f"
      )
    }
  }
}