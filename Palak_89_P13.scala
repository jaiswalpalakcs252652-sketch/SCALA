import org.apache.spark.sql.SparkSession
import org.apache.spark.ml.Pipeline
import org.apache.spark.ml.classification.LogisticRegression
import org.apache.spark.ml.feature.VectorAssembler
import org.apache.spark.ml.feature.StringIndexer
import org.apache.spark.ml.evaluation.MulticlassClassificationEvaluator

object Palak_89_P13 {
  def main(args: Array[String]): Unit = {
    val spark = SparkSession.builder()
      .appName("Vehicle Classification")
      .master("local[*]")
      .getOrCreate()
    val data = spark.read
      .option("header", "true")
      .option("inferSchema", "true")
      .csv("src/main/resources/Vehicle.csv")
    val renamedData = data
      .withColumnRenamed("D.Circ", "D_Circ")
      .withColumnRenamed("Rad.Ra", "Rad_Ra")
      .withColumnRenamed("Pr.Axis.Ra", "Pr_Axis_Ra")
      .withColumnRenamed("Max.L.Ra", "Max_L_Ra")
    val selectedData = renamedData.select("Comp", "Circ", "D_Circ", "Rad_Ra", "Pr_Axis_Ra", "Max_L_Ra", "Class")
    println("===== VEHICLE DATASET =====")
    selectedData.show(10)
    println("===== DATASET STRUCTURE =====")
    selectedData.printSchema()
    val cleanData = selectedData.na.drop()
    val indexer = new StringIndexer()
      .setInputCol("Class")
      .setOutputCol("label")
    val assembler = new VectorAssembler()
      .setInputCols(Array("Comp", "Circ", "D_Circ", "Rad_Ra", "Pr_Axis_Ra", "Max_L_Ra"))
      .setOutputCol("features")
    val logisticRegression = new LogisticRegression().setFeaturesCol("features").setLabelCol("label").setMaxIter(10)
    val pipeline = new Pipeline()
      .setStages(Array(indexer, assembler, logisticRegression))
    val Array(trainingData, testingData) =
      cleanData.randomSplit(Array(0.8, 0.2), seed = 42)
    println("Training Data Count: " + trainingData.count())
    println("Testing Data Count: " + testingData.count())
    val model = pipeline.fit(trainingData)
    val predictions = model.transform(testingData)
    println("===== PREDICTIONS =====")
    predictions.select("Comp", "Circ", "D_Circ", "Rad_Ra", "Pr_Axis_Ra", "Max_L_Ra", "Class", "prediction").show(20)
    val evaluator = new MulticlassClassificationEvaluator()
      .setLabelCol("label")
      .setPredictionCol("prediction")
      .setMetricName("accuracy")
    val accuracy = evaluator.evaluate(predictions)
    println("======================================")
    println("VEHICLE CLASSIFICATION")
    println("======================================")
    println("Accuracy = " + accuracy)
    println("======================================")
    spark.stop()
  }
}