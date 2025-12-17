package pro.kordyjan.maszyna

case class NonDeterministicMachine[Data, Event](
    stateNumber: Int,
    data: Array[Data]
)
