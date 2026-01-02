package linear
import scala.math


object LogisticRegression {

  def sigmoid(logit: Double): Double = math.exp(logit) / (1 + math.exp(logit))

  def calcLogit(input: Vector[Float], weights: Vector[Float]): Float =
    (input zip weights).map{ (i, w) => i * w}.sum
}
