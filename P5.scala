import breeze.linalg._
import scala.util.Random

object P5 {
  def main(args: Array[String]): Unit = {

    val rows = 3
    val cols = 3

    // Generate random 3x3 matrix
    val randData = Array.fill(rows * cols)(Random.nextInt(10) + 1)
    val randMatrix = new DenseMatrix(rows, cols, randData)

    println("Random Mall Customer Matrix:")
    println(randMatrix)

    // Transpose
    val transposed = randMatrix.t
    println("\nTranspose Matrix:")
    println(transposed)

    // Determinant
    val doubleMatrix = randMatrix.map(_.toDouble)
    val determinant = det(doubleMatrix)

    println(f"\nDeterminant: $determinant%.2f")
  }

}
