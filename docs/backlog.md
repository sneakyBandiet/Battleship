# Produkt-Backlog: Battleship Game

## Vertical Slice 1: Kernspiel - Battleship

### User Story 1.1 (MUST)
**Titel:** Spielbrett Setup und Schiff-Platzierung
**Beschreibung:** Als Spieler möchte ich meine Schiffe auf dem 10x10 Gitter platzieren, damit das Spiel beginnen kann.

**Akzeptanzkriterien (INVEST):**
- [ ] Gültiges Platzieren von 5 Schiffen (Länge: 5,4,3,3,2)
- [ ] Validierung: Keine Überlappung, innerhalb Grenzen
- [ ] Visuelle Rückmeldung bei ungültiger Platzierung
- [ ] ESC-Taste zum Spiel verlassen

**Story Points:** 5
**Priority:** Must-Have (MoSCoW)
**Sprint:** 1

**Test-Ideen:**
- Gültiger Schiff: horizontal/vertikal platziert
- Ungültiger Schiff: überlappt, außerhalb Grenzen
- Alle 5 Schiffe platziert → Spiel startet

---

### User Story 1.2 (MUST)
**Titel:** Schussabgabe und Treffererkennung
**Beschreibung:** Als Spieler möchte ich auf gegnerische Felder schießen und sehen, ob ich getroffen/verfehlt habe.

**Akzeptanzkriterien:**
- [ ] Schuss auf unbekanntes Feld → Treffer oder Verfehlung anzeigen
- [ ] Bereits beschossene Felder sperren
- [ ] 'X' für Treffer, 'O' für Verfehlung
- [ ] Spielerwechsel nach Schuss

**Story Points:** 5
**Priority:** Must-Have

**Testfälle:**
| Aktion | Erwartet | Resultat |
|--------|----------|----------|
| Schuss auf Schiff | Treffer (X) | ✓ |
| Schuss auf leeres Feld | Verfehlung (O) | ✓ |
| Doppel-Schuss auf gleiches Feld | Ablehnung | ✓ |

---

### User Story 1.3 (MUST)
**Titel:** Spielende und Gewinnererkennung
**Beschreibung:** Als Spieler möchte ich wissen, wenn alle meine Schiffe versenkt sind oder ich gewonnen habe.

**Akzeptanzkriterien:**
- [ ] Schiff-Versenken ermitteln (Treffer-Zähler ≥ Länge)
- [ ] Alle Schiffe versenkt → Spiel vorbei
- [ ] Gewinner-Dialog anzeigen mit Trophy-Icon
- [ ] Zurück zu Hauptmenü-Möglichkeit

**Story Points:** 3
**Priority:** Must-Have

---

## Vertical Slice 2: Qualität & Architektur

### User Story 2.1 (MUST)
**Titel:** Design Patterns implementieren
**Beschreibung:** Architektur mit 3 Design Patterns (Creational, Behavioral, Structural) strukturieren.

**Implementierung:**
- Factory Pattern (ShipFactory) - Schiff-Erstellung
- Observer Pattern (GameObserver) - Event-System
- Facade Pattern (GameFacade) - Vereinheitlichte API

**Story Points:** 8
**Priority:** Must-Have

---

### User Story 2.2 (MUST)
**Titel:** Unit Tests schreiben
**Beschreibung:** Umfassende Testabdeckung mit JUnit 5 für Geschäftslogik.

**Akzeptanzkriterien:**
- [ ] Minimum 50 Tests
- [ ] Tests für: Position, Ship, Board, Game, Factory
- [ ] AAA-Pattern (Arrange-Act-Assert)
- [ ] Alle Tests bestanden

**Story Points:** 8
**Priority:** Must-Have

---

### User Story 2.3 (SHOULD)
**Titel:** Custom Exceptions für Fehlerbehandlung
**Beschreibung:** Spezifische Exceptions für verschiedene Fehlersituationen.

**Exceptions:**
- InvalidPlacementException - ungültige Schiff-Platzierung
- InvalidShotException - ungültiger Schuss
- GameStateException - ungültiger Spielzustand

**Story Points:** 3
**Priority:** Should-Have

---

## Vertical Slice 3: UI & Experience (NICE-TO-HAVE)

### User Story 3.1 (SHOULD)
**Titel:** Pass-Dialog für Spielerwechsel
**Beschreibung:** Dialog bei Spielerwechsel, um Board zu verbergen.

**Story Points:** 3
**Priority:** Should-Have

---

### User Story 3.2 (SHOULD)
**Titel:** Schiff-Status anzeigen
**Beschreibung:** Anzeige welche Schiffe noch alive/versenkt sind.

**Story Points:** 2
**Priority:** Should-Have

---

### User Story 3.3 (NICE)
**Titel:** Easter Egg - Connect Four
**Beschreibung:** Bonus-Spiel als verstecktes Ei via clickbares Icon.

**Story Points:** 5
**Priority:** Nice-to-Have

---

### User Story 3.4 (NICE)
**Titel:** FHGR-Logo in Menü
**Beschreibung:** Branding mit Hochschul-Logo.

**Story Points:** 1
**Priority:** Nice-to-Have

---

## INVEST-Qualitätscheck

| Kriterium | Status | Notizen |
|-----------|--------|---------|
| **I**ndependent | ✅ | User Stories unabhängig implementierbar |
| **N**egotiable | ✅ | Details mit Stakeholder diskutierbar |
| **V**aluable | ✅ | Jede Story liefert Wert |
| **E**stimable | ✅ | Story Points vergeben |
| **S**mall | ✅ | Passt in 1-2 Sprints |
| **T**estable | ✅ | Akzeptanzkriterien klar |

---

## SPIDR-Analyse

- **S**ecurity: N/A (lokales Spiel)
- **P**erformance: Swing-GUI responsiv auf allen Feldern
- **I**ntegration: Backend vollständig decoupled
- **D**ata: State Management in Player/Game-Klassen
- **R**ecovery: Stateless → kein Crash-Recovery nötig
