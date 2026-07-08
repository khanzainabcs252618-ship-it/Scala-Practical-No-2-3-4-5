import breeze.linalg._
import breeze.stats._

object DenseVectorExample {
  def main(args: Array[String]): Unit = {
    // Create dense vectors
    val v1 = DenseVector(1.0, 2.0, 3.0, 4.0, 5.0)
    val v2 = DenseVector(5.0, 4.0, 3.0, 2.0, 1.0)
    // Calculate sum
    val vectorSum = sum(v1)
    // Calculate mean
    val vectorMean = mean(v1)
    // Calculate dot product
    val dotProduct = v1 dot v2
    // Display results
    println("Vector 1: " + v1)
    println("Vector 2: " + v2)
    println("Sum of Vector 1: " + vectorSum)
    println("Mean of Vector 1: " + vectorMean)
    println("Dot Product of Vector 1 and Vector 2: " + dotProduct)
  }
}
