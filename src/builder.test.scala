package pro.kordyjan.maszyna

import munit.FunSuite

class BuilderSuite extends FunSuite {
  test("builder with a single node yields a machine with a single state") {
    val module = buildFSM:
      defaultData(0)
      node
    
    val machine = module.newMachine

    assertEquals(machine.statesNumber, 1)
    assertEquals(machine.currentState, 0)
    assertEquals(machine.currentData, 0)
    assertEquals(machine.process(0), false)
  }

  test("multiple defaultData calls should fail to compile") {
    val errors = compileErrors("""
      buildFSM:
        defaultData(0)
        defaultData(1)
        node
    """)
    assert(errors.contains("defaultData can only be called once"))
  }

  test("builder without node should fail to compile") {
    val errors = compileErrors("""
      buildFSM:
        defaultData(0)
    """)
    assert(errors.nonEmpty)
  }

  test("empty builder should fail to compile") {
    val errors = compileErrors("""
      buildFSM {}
    """)
    assert(errors.nonEmpty)
  }

  test("machine with two not connected states") {
    val module = buildFSM:
      defaultData(0)
      node
      node
    
    val machine = module.newMachine

    assertEquals(machine.statesNumber, 2)
    assertEquals(machine.currentState, 0)
    assertEquals(machine.currentData, 0)
    assertEquals(machine.process(0), false)
  }
}
