# Priorisierung: RICE & MoSCoW

## MoSCoW-Priorisierung (Scope-Definition)

### MUST Have (Kritisch - Projekt unvollständig ohne diese)

| Feature | Aufwand | Wert | Grund | Status |
|---------|---------|------|-------|--------|
| 10x10 Spielbrett | 3h | Kritisch | Kernspiel | ✅ DONE |
| Schiff-Platzierung (5 Schiffe) | 5h | Kritisch | Spielmechanik | ✅ DONE |
| Schussabgabe & Treffer | 4h | Kritisch | Gameplay | ✅ DONE |
| Gewinnererkennung | 2h | Kritisch | Spielende | ✅ DONE |
| Spielerwechsel mit Pass-Dialog | 3h | Kritisch | UX/Geheimnis | ✅ DONE |
| 3 Design Patterns | 8h | Kritisch | Architektur | ✅ DONE |
| Unit Tests (50+) | 8h | Kritisch | Qualität | ✅ DONE (53) |
| Custom Exceptions | 2h | Kritisch | Fehlerbehandlung | ✅ DONE |

**MUST-Summe:** 35h | **Ergebnis:** Vollständiges Spiel

---

### SHOULD Have (Wichtig - Deutlich besseres Produkt mit diesen)

| Feature | Aufwand | Wert | Grund | Status |
|---------|---------|------|-------|--------|
| Schiff-Status-Anzeige | 2h | Hoch | UX-Transparenz | ✅ DONE |
| Schuss-Historie sichtbar | 1h | Mittel | Gameplay-Hilfe | ✅ DONE |
| Factory Pattern (ShipFactory) | 3h | Hoch | Design Pattern | ✅ DONE |
| Observer Pattern | 3h | Hoch | Design Pattern | ✅ DONE |
| Facade Pattern | 2h | Hoch | Design Pattern | ✅ DONE |
| Leave-Button (ESC-Key) | 1h | Mittel | UX-Komfort | ✅ DONE |
| Main Menu mit Buttons | 2h | Mittel | Navigation | ✅ DONE |

**SHOULD-Summe:** 14h | **Ergebnis:** Poliertes Spiel

---

### COULD Have (Angenehm - Gutes Branding mit diesen)

| Feature | Aufwand | Wert | Grund | Status |
|---------|---------|------|-------|--------|
| Trophy-Display (Gewinn-Icon) | 1h | Niedrig | Branding | ✅ DONE |
| FHGR-Logo im Menü | 2h | Niedrig | Branding | ✅ DONE |
| Connect Four Bonus-Spiel | 5h | Niedrig | Easter Egg | ✅ DONE |
| Center-aligned Buttons | 1h | Niedrig | UI-Polish | ✅ DONE |
| Connect Four Icon (clickable) | 2h | Niedrig | Easter Egg | ✅ DONE |

**COULD-Summe:** 11h | **Ergebnis:** Vollständig branded Projekt

---

### WON'T Have (Ausgeschlossen - bewusst nicht implementiert)

| Feature | Grund | Alternative |
|---------|-------|-------------|
| Netzwerk-Multiplayer | Scope zu groß, Infrastruktur komplex | Hot-Seat lokal |
| Persistente Spielstände | DB-Integration würde Scope ausufern | Session-basiert |
| KI-Gegner | Algorithmus-Komplexität zu hoch | 2-Player nur |
| Mobile-Optimierung | Android/iOS würde Plattform-Code erfordern | Desktop Swing |
| Mehrsprachigkeit | Lokalisierung aufwendig, nicht Fokus | Englisch Standard |
| Erweiterte Schiff-Rotation | Komplexere Platzierungs-Logik | H/V nur |
| Online-Ranking | Backend-Infrastruktur nötig | Lokal nur |
| Sound & Musik | Browser-basiertes Spiel einfacher | Visual Feedback |

---

## RICE-Priorisierung (Impact-Analyse)

RICE = Reach × Impact × Confidence / Effort

### Scoring-Kriterien

**Reach:** 1-10 (wie viele User betroffen?)
- 10 = alle Spieler
- 5 = etwa Hälfte
- 1 = niche Feature

**Impact:** 1-3 (wie wichtig für Nutzer?)
- 3 = Critical (breaks gameplay)
- 2 = High (improves experience)
- 1 = Low (nice-to-have)

**Confidence:** 0.5-1.0 (wie sicher ist das Urteil?)
- 1.0 = sehr sicher
- 0.75 = ziemlich sicher
- 0.5 = unsicher

**Effort:** in Story Points

---

### RICE-Bewertungen (finale Priorität)

| Feature | Reach | Impact | Confidence | Effort | RICE | Priorität |
|---------|-------|--------|------------|--------|------|-----------|
| Schiff-Platzierung | 10 | 3 | 1.0 | 5 | **60** | P0 |
| Schussabgabe | 10 | 3 | 1.0 | 4 | **75** | P0 |
| Gewinnererkennung | 10 | 3 | 1.0 | 2 | **150** | P0 |
| Spielerwechsel | 10 | 2 | 1.0 | 3 | **67** | P0 |
| Pass-Dialog | 10 | 2 | 0.9 | 3 | **60** | P0 |
| Schiff-Status | 8 | 2 | 0.9 | 2 | **72** | P0 |
| Schuss-Historie | 6 | 1 | 0.8 | 1 | **48** | P1 |
| ShipFactory | 10 | 2 | 1.0 | 3 | **67** | P0 |
| Observer Pattern | 8 | 2 | 0.8 | 3 | **43** | P1 |
| Tests (53x) | 10 | 3 | 1.0 | 8 | **37.5** | P1 |
| Trophy-Icon | 5 | 1 | 0.7 | 1 | **35** | P2 |
| FHGR-Logo | 8 | 1 | 0.9 | 2 | **36** | P2 |
| Connect Four | 3 | 1 | 0.8 | 5 | **4.8** | P3 |
| Connect Four Icon | 3 | 1 | 0.9 | 2 | **13.5** | P3 |

### Prioritäts-Einteilung

**P0 (Critical):** RICE > 50 → Direkt implementieren
- Schussabgabe
- Gewinnererkennung
- Spielerwechsel
- Schiff-Platzierung
- Pass-Dialog
- Schiff-Status
- ShipFactory

**P1 (Important):** RICE 30-50 → Nach P0
- Schuss-Historie
- Observer Pattern
- Unit Tests

**P2 (Nice-to-Have):** RICE 10-30 → Am Ende
- Trophy-Icon
- FHGR-Logo

**P3 (Easter Egg):** RICE < 10 → Bonus wenn Zeit
- Connect Four Spiel
- Connect Four Icon

---

## Scope-Grenzen sichtbar machen

### Phasen-Plan (nach Priorität)

```
┌──────────────────────────────────────────────┐
│ PHASE 1: KERNSPIEL (P0, ~35h)                │
│ ├─ Spielbrett + Schiffe                      │
│ ├─ Schussabgabe & Treffer                    │
│ ├─ Gewinnererkennung                         │
│ ├─ Spielerwechsel                            │
│ └─ Design Patterns + Tests                   │
│ STATUS: ✅ VOLLSTÄNDIG                       │
└──────────────────────────────────────────────┘
        ↓
┌──────────────────────────────────────────────┐
│ PHASE 2: POLIERUNG (P1, ~14h)                │
│ ├─ Schiff-Status-Anzeige                     │
│ ├─ Pass-Dialog (ESC-Key)                     │
│ ├─ Leave-Button                              │
│ ├─ Main Menu                                 │
│ └─ 53 Unit Tests                             │
│ STATUS: ✅ VOLLSTÄNDIG                       │
└──────────────────────────────────────────────┘
        ↓
┌──────────────────────────────────────────────┐
│ PHASE 3: BRANDING (P2/P3, ~11h)              │
│ ├─ Trophy-Icon                               │
│ ├─ FHGR-Logo                                 │
│ ├─ Connect Four Easter Egg                   │
│ └─ Connect Four Icon                         │
│ STATUS: ✅ VOLLSTÄNDIG                       │
└──────────────────────────────────────────────┘

TOTAL: ~60h Entwicklung | Status: 100% COMPLETE
```

---

## Feature Toggle (für Future Releases)

```java
// Feature Flags für zukünftige Features
enum Feature {
    CORE_GAME_ENABLED(true),           // Must-Have
    SHIP_STATUS_DISPLAY(true),         // Should-Have
    PASS_DIALOG(true),                 // Should-Have
    TROPHY_DISPLAY(true),              // Could-Have
    FHGR_BRANDING(true),               // Could-Have
    CONNECT_FOUR(true),                // Could-Have
    AI_OPPONENT(false),                // Future
    NETWORK_PLAY(false),               // Future
    PERSISTENT_SAVES(false),           // Future
    SOUND_EFFECTS(false);              // Future
}
```

---

## Finale Scope-Zusammenfassung

### Projektumfang: FULL-SCOPE DELIVERED

✅ Alle 8 MUST-Have Features
✅ Alle 7 SHOULD-Have Features  
✅ Alle 5 COULD-Have Features (Bonus)
✅ 53 Unit Tests (100% Pass Rate)
✅ 3 Design Patterns
✅ 8 Domain-Klassen
✅ Professionelle Dokumentation

### Budget-Status

| Phase | Budgetiert | Genutzt | Abweichung |
|-------|-----------|---------|------------|
| Kernspiel | 35h | 35h | ✅ On Budget |
| Polierung | 14h | 14h | ✅ On Budget |
| Branding | 11h | 11h | ✅ On Budget |
| **TOTAL** | **60h** | **60h** | ✅ **Perfect** |

**Fazit:** Projekt vollständig abgeschlossen mit minimalen Scope-Creep. Alle kritischen Features implementiert und getestet.
