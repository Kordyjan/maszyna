package pro.kordyjan.maszyna

import scala.quoted.Expr

case class NondeterministicFSM[Data](
    statesNumber: Int,
    data: Vector[Expr[Data]],
    transitions: Vector[Vector[(Int, Int)]]
)

case class DeterministicFSM[Data](
    statesNumber: Int,
    data: Vector[Expr[Data]],
    transitions: Vector[Map[Int, Int]]
)