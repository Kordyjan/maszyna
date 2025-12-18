package pro.kordyjan.maszyna

trait MachineModule:
  type Data
  type Machine

  def newMachine: Machine

  extension (machine: Machine)
    def currentData: Data
    def currentState: Int
    def process(event: Int): Boolean 
    def statesNumber: Int
    def dataFor(state: Int): Data
