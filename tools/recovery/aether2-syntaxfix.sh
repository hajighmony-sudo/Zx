#!/bin/bash
set -e
FILE=app/src/main/java/dev/cluvex/zedsecure/core/ZedVpnService.kt
# Fix the broken one-liner from previous sed
sed -i 's/bridgeEngine(descriptor, aetherPort, tunMtu, verifyTraffic = true) return@launch/if (!bridgeEngine(descriptor, aetherPort, tunMtu, verifyTraffic = true)) return@launch/' "$FILE"
# Ensure activeSocksPort uses aetherPort
sed -i 's/VpnManager.activeSocksPort = socksPort/VpnManager.activeSocksPort = aetherPort/' "$FILE"
# Alive
sed -i 's/KIND_AETHER2 -> aetherEngine?.isAlive() == true \&\& XrayController.isRunning/KIND_AETHER2 -> aetherEngine?.isAlive() == true \&\& FrontCore.isRunning/' "$FILE"
# Traffic group
sed -i 's/VpnManager.KIND_XRAY, VpnManager.KIND_SNISPOOF, VpnManager.KIND_AETHER2 -> XrayController.readTrafficDelta()/VpnManager.KIND_XRAY, VpnManager.KIND_SNISPOOF -> XrayController.readTrafficDelta()/' "$FILE"
echo fixed
grep -n 'bridgeEngine(descriptor, aetherPort\|activeSocksPort = aetherPort\|KIND_AETHER2 -> aetherEngine' "$FILE" | head -8
wc -c "$FILE"
