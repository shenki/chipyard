package chipyard

import org.chipsalliance.cde.config.{Config}
import freechips.rocketchip.devices.tilelink.{BootROMLocated}
import freechips.rocketchip.util.{ResourceFileName}

class WithCustomBootROM extends Config((site, here, up) => {
  case BootROMLocated(x) => up(BootROMLocated(x), site)
    .map(_.copy(contentFileName = ResourceFileName(s"generators/boom/src/main/resources/bootrom/bootrom.rv64.img")))
})

// ---------------------
// Bobcat Configs
// ---------------------
class SmallBobcatConfig extends Config(
  new boom.v3.common.WithVector(1) ++
  new boom.v3.common.WithBoomDebugHarness ++                        // Enable debug harness
  new WithCustomBootROM ++                                       // Use custom BootROM to enable COSIM
  new boom.v3.common.WithNSmallBooms(1) ++                          // small boom config
  new chipyard.config.AbstractConfig)

class MediumBobcatConfig extends Config(
  new boom.v3.common.WithVector(2) ++
  new boom.v3.common.WithBoomDebugHarness ++                        // Enable debug harness
  new WithCustomBootROM ++                                       // Use custom BootROM to enable COSIM
  new boom.v3.common.WithNMediumBooms(1) ++                          // small boom config
  new chipyard.config.AbstractConfig)

class LargeBobcatConfig extends Config(
  new boom.v3.common.WithVector(3) ++
  new boom.v3.common.WithBoomDebugHarness ++                        // Enable debug harness
  new WithCustomBootROM ++                                       // Use custom BootROM to enable COSIM
  new boom.v3.common.WithNLargeBooms(1) ++                          // small boom config
  new chipyard.config.AbstractConfig)

class MegaBobcatConfig extends Config(
  new boom.v3.common.WithVector(4) ++
  new boom.v3.common.WithBoomDebugHarness ++                        // Enable debug harness
  new WithCustomBootROM ++                                       // Use custom BootROM to enable COSIM
  new boom.v3.common.WithNMegaBooms(1) ++                          // small boom config
  new chipyard.config.AbstractConfig)

