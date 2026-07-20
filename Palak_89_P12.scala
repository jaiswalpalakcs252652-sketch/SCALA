import com.github.tototoshi.csv._
import java.io.File
object Palak_89_P12 {
  def main(args: Array[String]): Unit = {
    val reader = CSVReader.open(new File("glass.csv"))
    val data = reader.allWithHeaders()
    reader.close()
    val categories = data.map(_("Type")).distinct.sorted
    val newData = data.map { row =>
      val glassType = row("Type")
      val oneHot = categories.map { category =>
        ("Type_" + category) -> (if (category == glassType) "1" else "0")
      }.toMap
      (row - "Type") ++ oneHot
    }
    val headers = newData.head.keys.toList
    println(headers.mkString(", "))
    newData.foreach { row =>
      println(headers.map(row).mkString(", "))
    }
    val writer = CSVWriter.open(new File("glass_encoded.csv"))
    writer.writeRow(headers)
    newData.foreach(row => writer.writeRow(headers.map(row)))
    writer.close()
    println("One-hot encoded file written to glass_encoded.csv")
  }
}