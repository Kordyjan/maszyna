package pro.kordyjan.maszyna.internal

import pro.kordyjan.maszyna.NondeterministicFSM
import pro.kordyjan.maszyna.DeterministicFSM

def makeDeterministic[Data](fsm: NondeterministicFSM[Data]): DeterministicFSM[Data] =
    val detTransitions = fsm.transitions.map { transitionsForState =>
        val grouped = transitionsForState.groupBy(_._1)
        grouped.foreach { case (event, dests) =>
            val uniqueTargets = dests.map(_._2).distinct
            if (uniqueTargets.size > 1) {
                throw new IllegalArgumentException(s"Transition conflict for event $event: multiple targets $uniqueTargets")
            }
        }
        grouped.map { case (event, dests) => event -> dests.head._2 }.toMap
    }
    DeterministicFSM(fsm.statesNumber, fsm.data, detTransitions)
