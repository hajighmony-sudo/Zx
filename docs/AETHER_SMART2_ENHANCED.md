# Aether Smart 2 – Supreme (Complete)

## Scope

All work is **isolated to Aether Smart 2**.  
No changes to Ghost, Aether Smart 1, Xray manual profiles, sing-box, Psiphon, Tor, OpenConnect, or other engines.

## Status: Complete

| Layer | Status |
|-------|--------|
| Traffic path (native Aether SOCKS + bridgeEngine) | Fixed |
| Xray as helper only (DNS/routing template) | Yes |
| Protocol choice (only manual field) + AUTOMATIC | Yes |
| Live probe (edge/API/UDP/TCP/TLS/DNS/OONI) | Yes |
| Iranian DNS + SNI assets (expanded) | Yes |
| Anti-DPI 11 methods + Dual-Attack (Bullet+Mortar) | Yes |
| Hostility score 0–100 + scanBias | Yes |
| UI dialog (score, Dual-Attack, techniques) | Yes |
| Scan parser + delay tester | Yes |

## Files (Smart 2 only)

| File | Role |
|------|------|
| `domain/config/AntiDpiStack.kt` | 11 techniques, Dual-Attack, hostility score, scanBias |
| `domain/config/IranianAssets.kt` | Iranian + global DNS/DoH/SNI, priority tiers |
| `domain/config/AetherSmart2Profile.kt` | Builder: probe → protocol/noize/fragment/ECH/scan/Xray template |
| `domain/config/AetherSmartProbe.kt` | Live network evidence |
| `domain/config/AetherSmartConfig.kt` | Shared evidence→profile helper (used by Smart 2 build) |
| `ui/servers/AetherSmart2Dialog.kt` | Only manual control = protocol; shows Supreme summary |
| `app/.../AetherSmart2ScanParser.kt` | Native endpoint selection parse |
| `app/.../AetherSmart2DelayTester.kt` | End-to-end RTT via SOCKS |
| `app/.../ZedVpnService.kt` `startAether2` | Native traffic path (same family as Aether 1) |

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

## Non-goals (untouched)

- Ghost MOD / GhostDpiDetector / GhostLayerProfiles  
- Aether Smart (v1) path  
- Core Xray / sing-box / Psiphon / Tor / OpenConnect engines  
- Desktop / iOS specific code beyond shared domain models  
- Manual Aether profile editor  

---

Branch: `GP` · Ready for rebuild and end-to-end test.
