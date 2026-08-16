import breeze.linalg.{DenseVector, euclideanDistance}
object Palak_89_P7 {
  case class DataPoint(features: DenseVector[Double], label: String)
  def main(args: Array[String]): Unit = {
    val dataset = Seq(
      DataPoint(DenseVector(39.1, 18.7, 181.0, 3750.0), "Adelie"),
      DataPoint(DenseVector(39.5, 17.4, 186.0, 3800.0), "Adelie"),
      DataPoint(DenseVector(40.3, 18.0, 195.0, 3250.0), "Adelie"),
      DataPoint(DenseVector(46.5, 17.9, 192.0, 3500.0), "Chinstrap"),
      DataPoint(DenseVector(50.0, 19.5, 196.0, 3900.0), "Chinstrap"),
      DataPoint(DenseVector(50.0, 18.4, 195.0, 4000.0), "Chinstrap"),
      DataPoint(DenseVector(50.0, 15.2, 218.0, 5700.0), "Gentoo"),
      DataPoint(DenseVector(48.7, 14.1, 210.0, 4450.0), "Gentoo"),
      DataPoint(DenseVector(47.6, 14.5, 215.0, 5400.0), "Gentoo"),
    )
    println("Penguin Training Data:")
    dataset.foreach(p =>
      println(s"Features: ${p.features}, Species: ${p.label}")
    )
    val newPointFeatures = DenseVector(40.0, 18.5, 185.0, 3700.0)
    println(s"\nNew penguin sample to classify: $newPointFeatures")
    var minDistance = Double.MaxValue
    var predictedLabel = ""
    for (point <- dataset) {
      val dist = euclideanDistance(newPointFeatures, point.features)
      println(s"Distance to penguin with species '${point.label}': $dist")
      if (dist < minDistance) {
        minDistance = dist
        predictedLabel = point.label}}
    println("\nClassification Result:")
    println(s"The nearest penguin is at a distance of: $minDistance")
    println(s"The predicted penguin species is: $predictedLabel" )
  }
}