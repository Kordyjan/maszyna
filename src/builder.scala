package pro.kordyjan.maszyna

import scala.quoted.*
import pro.kordyjan.maszyna.internal.buildFSMBody
import pro.kordyjan.maszyna.internal.makeDeterministic
import pro.kordyjan.maszyna.internal.generateModule

final abstract class BuilderScope[Data]

def node[Data](using BuilderScope[Data]): Unit = ???

def defaultData[Data](data: Any)(using BuilderScope[Data]): Unit = ???

transparent inline def buildFSM[Data](inline block: BuilderScope[Data] ?=> Unit): Any = ${
  buildFSMImpl[Data]('block)
}

private def buildFSMImpl[Data :Type](
  block: Expr[BuilderScope[Data] ?=> Unit],
)(using Quotes): Expr[Any] =
  val nfsm = buildFSMBody(block)
  val dfsm = makeDeterministic(nfsm)
  generateModule(dfsm)
  