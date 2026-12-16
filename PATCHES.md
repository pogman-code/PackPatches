# Patches

> Generated from `patches-list.json` — **v1.0.0-dev.3** (`dev`) · **3 patches** across **1 app** · back to [README](README.md)

---

## Deliveries (de.orrs.deliveries)

**Supported versions:** `6.0.2`

| Patch | Details |
|---|---|
| **Fix Amazon sign in** | Fixes the sign in of Amazon accounts, which Amazon changed to a two step sign in. |
| **Fix Amazon tracking** | Fixes the tracking of the packages of Amazon orders, whose tracking links no longer have an itemId. |
| **Fix settings lost on restart** | Saves settings to disk before the app restarts itself. Without this, a setting that restarts the app (such as developer logging) is lost when the restart confirmation dialog was dismissed with "Do not show again". |

---
