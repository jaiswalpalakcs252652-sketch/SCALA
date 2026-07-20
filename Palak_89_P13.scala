import breeze.linalg._
import breeze.plot._
import com.github.tototoshi.csv._
import java.io.File
object Palak_89_P13 {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(new File("glass.csv"))
    val data = reader.allWithHeaders()
    reader.close()
    val type1 = data.filter(_("Type") == "1").take(50)
    val type2 = data.filter(_("Type") == "2").take(50)
    def extractXY(rows: List[Map[String, String]]) = {
      val x = DenseVector(rows.map(_("Na").toDouble).toArray)
      val y = DenseVector(rows.map(_("Ca").toDouble).toArray)
      (x, y)
    }
    val (xType1, yType1) = extractXY(type1)
    val (xType2, yType2) = extractXY(type2)
    val fig = Figure("Glass Scatter Plot")
    val plt = fig.subplot(0)
    plt.title = "Sodium (Na) vs Calcium (Ca)"
    plt.xlabel = "Sodium (Na)"
    plt.ylabel = "Calcium (Ca)"
    plt += plot(xType1, yType1, '.', name = "Type 1", colorcode = "b")
    plt += plot(xType2, yType2, '.', name = "Type 2", colorcode = "r")
    fig.refresh()
  }
}