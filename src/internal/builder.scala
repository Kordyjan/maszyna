package pro.kordyjan.maszyna.internal

import scala.quoted.*
import pro.kordyjan.maszyna.BuilderScope
import scala.util.matching.Regex.MatchData
import pro.kordyjan.maszyna.NondeterministicFSM
import pro.kordyjan.maszyna.DeterministicFSM
import pro.kordyjan.maszyna.MachineModule

private[maszyna] def buildFSMBody[Data](
    block: Expr[BuilderScope[Data] ?=> Unit]
)(using Quotes): NondeterministicFSM[Data] =
  import quotes.reflect.*

  val statesNumber = 0
  val data = Vector.empty[Expr[Data]]
  val transitions = Vector.empty[Vector[(Int, Int)]]

  NondeterministicFSM(statesNumber, data, transitions)

private[maszyna] def generateModule[DataP: Type](fsm: DeterministicFSM[DataP])(using
    Quotes
): Expr[MachineModule] = 
  import quotes.reflect.*

  def dataForState(state: Symbol): Expr[DataP] =
    val cases = fsm.data.toList.zipWithIndex.map: (data, index) => 
      CaseDef(Literal(IntConstant(index)), None, data.asTerm)
    Match(Ref(state), cases).asExprOf[DataP]

  '{
    new MachineModule:
      type Data = DataP
      opaque type Machine = Int

      def newMachine: Machine = 0

      extension (machine: Machine)
        def currentData: Data = dataFor(machine)
        def currentState: Int = machine
        def process(event: Int): Boolean = false
        def statesNumber: Int = ${Expr(fsm.statesNumber)}
        def dataFor(state: Int): Data = ${ dataForState('{state}.asTerm.symbol) }
  }
