# Aether Smart 2 – Supreme (Complete)

## Scope

All work is **isolated to Aether Smart 2**.  
No changes to Ghost, Aether Smart 1, Xray manual profiles, sing-box, Psiphon, Tor, OpenConnect, or other engines.

## Status: **COMPLETE**

| Layer | Status |
|-------|--------|
| Traffic path (native Aether SOCKS + bridgeEngine / FrontCore) | ✅ Fixed |
| Xray as helper only (DNS/routing template) | ✅ |
| Protocol choice (only manual field) + AUTOMATIC | ✅ |
| Live probe (edge/API/UDP/TCP/TLS/DNS/OONI) | ✅ |
| Iranian DNS + SNI assets (expanded + DoH + priority) | ✅ |
| Anti-DPI 11 methods + Dual-Attack (Bullet+Mortar) | ✅ |
| Hostility score 0–100 + scanBias (turbo/balanced/thorough) | ✅ |
| UI dialog (score, Dual-Attack, techniques, Persian labels) | ✅ |
| Scan parser + delay tester | ✅ |
| StartPlanner → KIND_AETHER2 | ✅ |
| Unit tests (round-trip, command args, Xray template) | ✅ |

## Files (Smart 2 only)

| File | Role |
|------|------|
| `domain/config/AntiDpiStack.kt` | 11 techniques, Dual-Attack, hostility score, scanBias |
| `domain/config/IranianAssets.kt` | Iranian + global DNS/DoH/SNI, priority tiers |
| `domain/config/AetherSmart2Profile.kt` | Builder: probe → protocol/noize/fragment/ECH/scan/Xray template |
| `domain/config/AetherSmartProbe.kt` | Live network evidence |
| `domain/config/AetherSmartConfig.kt` | Shared evidence→profile helper |
| `ui/servers/AetherSmart2Dialog.kt` | Only manual control = protocol; Supreme summary |
| `app/.../AetherSmart2ScanParser.kt` | Native endpoint selection parse |
| `app/.../AetherSmart2DelayTester.kt` | End-to-end RTT via SOCKS |
| `app/.../ZedVpnService.kt` `startAether2` | Native traffic path (same family as Aether 1) |
| `app/.../StartPlanner.kt` | Routes Smart 2 profiles to KIND_AETHER2 |

## Design rules

1. **Only manual control** = Protocol (خودکار / MASQUE H3 / H2 / WG / Gool / MASQUE×2 / Hybrid).
2. **Everything else** from live internet: DNS, SNI, Noize, Fragment, ECH, scan depth, Anti-DPI, API address.
3. **Iranian assets** preferred when country=IR or OONI elevated; else strong fallbacks.
4. **Dual-Attack**:
   - **Bullet** = Interactive Reality Punch (through the wall)
   - **Mortar** = newest methods over the wall; warhead = newest + oldest hybrid
5. **Data plane** = native Aether SOCKS + FrontCore/bridgeEngine. Xray is optional DNS/routing helper only.
6. Marker `ZX_AETHER_SMART_2` kept for backward compatibility.

## Anti-DPI – 11 methods

**Newest**  
1. Interactive Reality Punch  
2. ECH + Adaptive Padding  
3. Multi-Path MASQUE  
4. Statistical Traffic Shaping  
5. Live DPI Fingerprint Mutation  

**Proven**  
6. Noize (light → aggressive)  
7. ClientHello Fragmentation  
8. SNI Spoof / Domain Front (Iranian + global)  
9. TLS Record Padding  
10. UDP/TCP Hybrid Desync  

**Combined**  
11. Full Combo

Hostility ≥ ~70 or multi-signal hard filter → full Dual-Attack + thorough scan.  
Clean network → turbo + light stack.

## Behaviour matrix

| Network | Mode | Scan | Anti-DPI |
|---------|------|------|----------|
| Clean | Auto | turbo | light |
| Mild pressure | Bullet | turbo/balanced | medium |
| Hard / IR-style filter | Dual-Attack | thorough | maximum |

## How to verify

1. Build GP APK.
2. Create **Aether · Smart 2 · Supreme** from servers UI.
3. Confirm only protocol chips are manual; rest auto from scan.
4. Connect → traffic must flow (native path).
5. Log lines should show hostility, Dual-Attack/Bullet, and `native Aether primary engine ready`.

## Explicitly out of scope (untouched)

- Ghost MOD / GhostDpiDetector / GhostLayerProfiles  
- Aether Smart (v1) path  
- Core Xray / sing-box / Psiphon / Tor / OpenConnect engines  
- Desktop / iOS specific code beyond shared domain models  
- Manual Aether profile editor  
- Unrelated UI modules  

---

Branch: `GP` · **Smart 2 subsystem closed and ready for production test.**
