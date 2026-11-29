#!/bin/bash
set -e
FILE=app/src/main/java/dev/cluvex/zedsecure/core/ZedVpnService.kt
# Ensure aetherPort is defined at start of startAether2 body
if ! grep -q 'val aetherPort = LocalPorts.AETHER2_SOCKS' "$FILE"; then
  sed -i '/advance(VpnNotifications.Stage.Engine)/a\        val aetherPort = LocalPorts.AETHER2_SOCKS' "$FILE"
fi
# Force bridge to readyPort / aetherPort and not socksPort for Smart2
sed -i 's/if (!bridge(descriptor, socksPort, tunMtu, pipeline = true, verifyTraffic = true))/bridgeEngine(descriptor, aetherPort, tunMtu, verifyTraffic = true)/' "$FILE"
sed -i 's/VpnManager.activeSocksPort = socksPort/VpnManager.activeSocksPort = aetherPort/' "$FILE"
# Alive check
sed -i 's/KIND_AETHER2 -> aetherEngine?.isAlive() == true \&\& XrayController.isRunning/KIND_AETHER2 -> aetherEngine?.isAlive() == true \&\& FrontCore.isRunning/' "$FILE"
# Traffic
sed -i 's/VpnManager.KIND_XRAY, VpnManager.KIND_SNISPOOF, VpnManager.KIND_AETHER2 -> XrayController.readTrafficDelta()/VpnManager.KIND_XRAY, VpnManager.KIND_SNISPOOF -> XrayController.readTrafficDelta()/' "$FILE"
echo "minifix applied"
wc -c "$FILE"
grep -n 'val aetherPort\|bridgeEngine(descriptor, aetherPort\|KIND_AETHER2 ->' "$FILE" | head -10
