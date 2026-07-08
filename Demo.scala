import breeze.linalg._
import breeze.stats.distributions._
import breeze.stats.distributions.RandBasis

object Demo extends App {
  implicit val randBasis: RandBasis = RandBasis.mt0
  val matrix = DenseMatrix.rand[Double](3, 3, Uniform(0.0, 1.0))
  println("Random Matrix:")
  println(matrix)
  println("\nTranspose:")
  println(matrix.t)
  println("\nDeterminant:")
  println(det(matrix))
}
