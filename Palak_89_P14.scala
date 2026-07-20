import breeze.linalg._
import breeze.plot._
import com.github.tototoshi.csv._
import java.io.File
object Palak_89_P14 {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(new File("glass.csv"))
    val data = reader.allWithHeaders()
    reader.close()
    val sodium = DenseVector(
      data.map(_("Na").toDouble).toArray
    )
    val fig = Figure("Histogram of Sodium Values")
    val binSizes = List(5, 10, 20)
    for ((bins, idx) <- binSizes.zipWithIndex) {
      val plt = fig.subplot(1, binSizes.length, idx)
      plt += hist(sodium, bins)
      plt.title = s"Histogram with $bins bins"
      plt.xlabel = "Sodium (Na)"
      plt.ylabel = "Frequency"
    }
    fig.refresh()
  }
}