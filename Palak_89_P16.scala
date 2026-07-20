import breeze.linalg._
import breeze.plot._
import com.github.tototoshi.csv._
import java.io.File

object Palak_89_P16 {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(new File("glass.csv"))
    val data = reader.allWithHeaders()
    reader.close()
    val sodiumData = data.take(150).flatMap { row =>
      try {
        Some(row("Na").toDouble)
      } catch {
        case _: Throwable => None
      }
    }
    val x = DenseVector((0 until sodiumData.length).map(_.toDouble).toArray)
    val y = DenseVector(sodiumData.toArray)
    val fig = Figure("Glass Dataset - Line + Scatter Plot")
    val plt = fig.subplot(0)
    plt += plot(x, y, name = "Sodium Line", colorcode = "b")
    plt += plot(x, y, '.', name = "Sodium Points", colorcode = "r")
    plt.xlabel = "Record Number"
    plt.ylabel = "Sodium (Na)"
    plt.title = "Sodium (Na) Vs Record Number"
    fig.refresh()
  }
}