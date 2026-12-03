# Aether Smart 2 – Traffic Fix

## Emergency

`app/src/main/java/dev/cluvex/zedsecure/core/ZedVpnService.kt` was accidentally replaced with a placeholder during a tool failure.

**Restore immediately from last good commit:**

```bash
git checkout 0fa735db1d2913e4205677ffee231843d1f2496d -- app/src/main/java/dev/cluvex/zedsecure/core/ZedVpnService.kt
git commit -m "restore ZedVpnService from 0fa735db"
git push origin GP
```

Or on GitHub: open that path at commit `0fa735db`, view raw, replace the file on GP.

## Root cause of no traffic

Smart 2 used an Xray sandwich:

`TUN → Xray :10808 → Aether SOCKS`

Aether 1 (working) uses:

`TUN → FrontCore → native Aether SOCKS` then `bridgeEngine`

Smart 2 could show connected after a long wait while real app traffic stayed at zero.

## Required code change in `startAether2`

1. Do **not** start Xray first with the complex template for the data plane.
2. Start native Aether on `LocalPorts.AETHER2_SOCKS` (picked free).
3. Verify with `TunnelReadiness.verifyAny(aetherPort, ...)` (direct on Aether).
4. Finish with `bridgeEngine(descriptor, readyPort, tunMtu, verifyTraffic = true)` — same as Aether 1.

Keep Smart 2 identity separate: protocol choice, AntiDpiStack, Iranian assets, fingerprint stay in `AetherSmart2Profile`.

## Speed

Prefer `scanMode = turbo` / `balanced` unless Dual-Attack is fully engaged (`thorough`).
