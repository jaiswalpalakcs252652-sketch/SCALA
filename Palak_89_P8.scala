import breeze.linalg._
import breeze.stats.distributions.Rand

object Palak_89_P8 {
  def main(args: Array[String]): Unit = {
    val numSamples = 10
    val numFeatures = 4
    val k = 2
    val maxIterations = 100
    println("Loading Palmer Penguins dataset...")
    val data = DenseMatrix(
      (39.1, 18.7, 181.0, 3750.0),
      (39.5, 17.4, 186.0, 3800.0),
      (40.3, 18.0, 195.0, 3250.0),
      (38.9, 17.8, 181.0, 3625.0),
      (46.5, 17.9, 192.0, 3500.0),
      (50.0, 19.5, 196.0, 3900.0),
      (50.0, 18.4, 195.0, 4000.0),
      (50.0, 15.2, 218.0, 5700.0),
      (48.7, 14.1, 210.0, 4450.0),
      (47.6, 14.5, 215.0, 5400.0)
    )
    println(s"Loaded dataset with ${data.rows} samples and ${data.cols} features.")
    var centroids = DenseMatrix.zeros[Double](k, numFeatures)
    val randomIndices = (0 until data.rows)
      .sortBy(_ => Rand.uniform.get)
      .take(k)
    for (i <- 0 until k) {
      centroids(i, ::) := data(randomIndices(i), ::)
    }
    println(s"\nInitial centroids:\n$centroids")
    var assignments = DenseVector.zeros[Int](data.rows)
    var previousAssignments = DenseVector.fill[Int](data.rows)(-1)
    var iteration = 0
    var converged = false
    while (iteration < maxIterations && !converged) {
      println(s"\n--- Iteration ${iteration + 1} ---")
      for (i <- 0 until data.rows) {
        val point = data(i, ::).t
        var minDistance = Double.MaxValue
        var closestCentroidIndex = -1
        for (j <- 0 until k) {
          val centroid = centroids(j, ::).t
          val dist = euclideanDistance(point, centroid)
          if (dist < minDistance) {
            minDistance = dist
            closestCentroidIndex = j
          }
        }
        assignments(i) = closestCentroidIndex
      }
      if (assignments == previousAssignments) {converged = true
      } else {
        previousAssignments = assignments.copy
      }
      val newCentroids = DenseMatrix.zeros[Double](k, numFeatures)
      val clusterCounts = DenseVector.zeros[Int](k)
      for (i <- 0 until data.rows) {
        val clusterId = assignments(i)
        val point = data(i, ::).t
        val currentCentroid = newCentroids(clusterId, ::).t
        newCentroids(clusterId, ::) :=
          (currentCentroid + point).t
        clusterCounts(clusterId) += 1
      }
      for (i <- 0 until k) {
        if (clusterCounts(i) > 0) {
          val centroid = newCentroids(i, ::).t
          newCentroids(i, ::) :=
            (centroid / clusterCounts(i).toDouble).t
        }
      }
      centroids = newCentroids
      println(s"Updated centroids:\n$centroids")
      iteration += 1
    }
    println("\n--- Final Results ---")
    println(s"K-means algorithm converged in $iteration iterations.")
    println(s"Final centroids:\n$centroids")
    println(s"Final cluster assignments:\n$assignments")
  }
}