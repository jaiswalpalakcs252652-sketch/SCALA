import com.github.tototoshi.csv._
import java.io.File

object Palak_S089_P10 {

  def main(args: Array[String]): Unit = {

    // Open the CSV file
    val reader = CSVReader.open(new File("diabetes.csv"))

    val data = reader.allWithHeaders()
    reader.close()

    val columnName = "BMI"
    val threshold = 30.0

    // Filter rows where BMI > 30
    val filteredRows = data.filter { row =>
      row.get(columnName).exists(value =>
        value.toDoubleOption.exists(_ > threshold)
      )
    }

    println(s"\nRows where $columnName > $threshold")
    println(s"Total Rows: ${filteredRows.length}\n")

    // Print all filtered rows
    filteredRows.foreach { row =>
      println(row.values.mkString(", "))
    }
  }
}