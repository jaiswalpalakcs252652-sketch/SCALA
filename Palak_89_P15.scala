import breeze.linalg._
import breeze.plot._
import com.github.tototoshi.csv._
import java.io.File

object Palak_89_P15 {

  def main(args: Array[String]): Unit = {

    val reader = CSVReader.open(new File("glass.csv"))
    val data = reader.allWithHeaders()
    reader.close()

    val x = DenseVector(
      data.map(_("Na").toDouble).toArray
    )

    val y = DenseVector(
      data.map(_("Ca").toDouble).toArray
    )

    val fig = Figure("Glass Dataset - Line Plot")
    val plt = fig.subplot(0)

    plt += plot(x, y, name = "Calcium", colorcode = "b")

    plt.xlabel = "Sodium (Na)"
    plt.ylabel = "Calcium (Ca)"
    plt.title = "Calcium vs Sodium"

    fig.refresh()
  }
}