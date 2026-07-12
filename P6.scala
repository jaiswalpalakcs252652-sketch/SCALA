import breeze.linalg._

object P6 {
  def main(args: Array[String]): Unit = {
    val patients = DenseMatrix(
      (20, 22, 18, 25),
      (15, 17, 16, 19),
      (30, 28, 27, 29),
      (12, 14, 13, 15)
    )
    println("Original Patient Matrix:\n" + patients)
    val subMatrix = patients(1 to 2, 1 to 3)
    println("\nSub-Matrix (Ward B & C, Tue-Thu):")
    println(subMatrix)
    val rowSums = sum(subMatrix(*, ::))
    val colSums = sum(subMatrix(::, *))
    println("\nRow Sums: " + rowSums)
    println("Column Sums: " + colSums)
  }

}
