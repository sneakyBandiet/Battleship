# Test-Skizzen & Testfallplanung: Battleship

## Übersicht Test-Coverage

```
Backend/
├── Position.java (7 Tests) ✅
├── Ship.java (5 Tests) ✅
├── Field.java (8 Tests) ✅
├── Board.java (12 Tests) ✅
├── Game.java (9 Tests) ✅
├── ShipFactory.java (6 Tests) ✅
└── Exception Classes (6 Tests) ✅
─────────────────────────────────
Total: 53 Tests, 100% Pass Rate
```

---

## Test-Strategie: AAA (Arrange-Act-Assert)

### Arrange
Testhülle aufsetzen (Objekte, State, Fixtures)

### Act
Die Funktion unter Test ausführen

### Assert
Resultat überprüfen

---

## Detaillierte Test-Falltabellen

### Module: Position

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| POS-001 | Gültiges Feld | x=5, y=7 | isValid() | true | ✅ |
| POS-002 | x zu klein | x=-1, y=5 | isValid() | false | ✅ |
| POS-003 | y zu groß | x=5, y=11 | isValid() | false | ✅ |
| POS-004 | Grenzwert min | x=0, y=0 | isValid() | true | ✅ |
| POS-005 | Grenzwert max | x=9, y=9 | isValid() | true | ✅ |
| POS-006 | Gleichheit | pos1(3,4), pos2(3,4) | equals() | true | ✅ |
| POS-007 | Ungleichheit | pos1(3,4), pos2(4,3) | equals() | false | ✅ |

### Module: Ship

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| SHIP-001 | Neues Schiff | len=5 | isSunk() | false | ✅ |
| SHIP-002 | Treffer addieren | hits=2, len=5 | hit() | hits=3 | ✅ |
| SHIP-003 | Schiff versenkt | hits=4, len=5 | hit() then isSunk() | true | ✅ |
| SHIP-004 | Länge abrufen | ship len=3 | getLength() | 3 | ✅ |
| SHIP-005 | String-Repr | ship CARRIER | toString() | "CARRIER(5)" | ✅ |

### Module: Field

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| FIELD-001 | Neues Feld | no ship | getSymbol() | '-' | ✅ |
| FIELD-002 | Feld mit Schiff | ship placed | getSymbol() | 'S' | ✅ |
| FIELD-003 | Treffer | ship + shot | getSymbol() | 'X' | ✅ |
| FIELD-004 | Verfehlung | no ship + shot | getSymbol() | 'O' | ✅ |
| FIELD-005 | wasShot() false | field not shot | wasShot() | false | ✅ |
| FIELD-006 | wasShot() true | field shot | wasShot() | true | ✅ |
| FIELD-007 | Hit-Miss Unterscheid | same field | multiple shots | consistent result | ✅ |
| FIELD-008 | Schiff-Getter | ship placed | getShip() | returns ship | ✅ |

### Module: Board

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| BOARD-001 | Leeres Board | new Board | allShipsSunk() | false | ✅ |
| BOARD-002 | Schiff platzieren | empty board, valid pos | placeShip() | success | ✅ |
| BOARD-003 | Ungültige Platzierung | board, ship exists | placeShip overlap | exception | ✅ |
| BOARD-004 | Schuss auf Treffer | board, ship at (3,4) | shoot(3,4) | hit detected | ✅ |
| BOARD-005 | Schuss auf Wasser | board, no ship at (5,6) | shoot(5,6) | miss detected | ✅ |
| BOARD-006 | Doppel-Schuss | field (3,4) shot | shoot(3,4) again | exception | ✅ |
| BOARD-007 | Alle versenkt | all ships sunk | allShipsSunk() | true | ✅ |
| BOARD-008 | Teilweise versenkt | 2/5 ships sunk | allShipsSunk() | false | ✅ |
| BOARD-009 | Schiff-Positionierung | ship on (0,0)-(0,4) | shipPositions | contains positions | ✅ |
| BOARD-010 | Shot-Tracking | shots fired | shotPositions | contains all shots | ✅ |
| BOARD-011 | Board-Größe | standard board | 10x10 grid | 100 fields | ✅ |
| BOARD-012 | Schiff-Retrieval | ship placed | getShip(pos) | returns correct ship | ✅ |

### Module: Game

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| GAME-001 | Initiales Setup | new Game | gameState | SETUP | ✅ |
| GAME-002 | Spielstart | ships placed | nextTurn() | IN_PROGRESS | ✅ |
| GAME-003 | Spielwechsel | P1 shot | nextTurn() | currentPlayer=2 | ✅ |
| GAME-004 | Gewinn erkennen | P1 all ships sunk | checkWinCondition() | true | ✅ |
| GAME-005 | Noch nicht gewonnen | 1 ship left | checkWinCondition() | false | ✅ |
| GAME-006 | Spielende | win detected | gameState | FINISHED | ✅ |
| GAME-007 | Shot-Sammlung | multiple shots | player1Shots | contains all | ✅ |
| GAME-008 | Board-Abruf | game created | getBoard(player) | correct board | ✅ |
| GAME-009 | Observer-Integration | observer added | fireShot() | observer notified | ✅ |

### Module: ShipFactory

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| FACTORY-001 | Singleton | call getInstance() 2x | getInstance() | same instance | ✅ |
| FACTORY-002 | Schiff erstellen | factory | createShip(CARRIER) | len=5 | ✅ |
| FACTORY-003 | Flotte erstellen | factory | createFleet() | 5 ships | ✅ |
| FACTORY-004 | Flotte-Längen | fleet created | check lengths | [5,4,3,3,2] | ✅ |
| FACTORY-005 | Statistik-Zähler | createFleet 2x | getStatistics() | count=10 | ✅ |
| FACTORY-006 | Schiff-Typen | fleet | ShipType variety | all types present | ✅ |

### Module: Exceptions

| Test-ID | Testfall | Arrange | Act | Assert | Status |
|---------|----------|---------|-----|--------|--------|
| EXC-001 | InvalidPlacement | overlap | throw | exception message | ✅ |
| EXC-002 | InvalidShot | double shot | throw | exception message | ✅ |
| EXC-003 | GameState | invalid state | throw | exception message | ✅ |
| EXC-004 | Exception-Kontext | error scenario | getMessage() | detailed info | ✅ |
| EXC-005 | Stack-Trace | exception thrown | printStackTrace() | readable | ✅ |
| EXC-006 | Exception-Verkettung | nested | getCause() | root cause visible | ✅ |

---

## Edge Cases & Boundary Tests

### Position Grenzen
```
┌─────────────────┐
│ (0,0)    (0,9)  │
│                 │
│               │
│ (9,0)    (9,9)  │
└─────────────────┘

Tests: (-1,-1), (0,0), (5,5), (9,9), (10,10), etc.
```

### Board-Zustände

| Zustand | Beschreibung | Test-Szenario |
|---------|-------------|---------------|
| EMPTY | Keine Schiffe platziert | Schiff platzieren erlaubt |
| PARTIAL | 1-4 Schiffe platziert | Weitere platzierbar |
| COMPLETE | 5 Schiffe platziert | Spiel kann starten |
| DAMAGED | Einige Schiffe getroffen | Spiel läuft |
| DEFEATED | Alle Schiffe versenkt | Spiel vorbei |

### Shot-Sequenzen

```
Szenario: Optimale Schuss-Sequenz
Gegeben: Schiff auf (3,3)-(3,5)
Schüsse:
  (3,3) → Treffer
  (3,4) → Treffer
  (3,5) → Treffer (VERSENKT!)
  
Validierung: Schiff.isSunk() == true nach letztem Schuss
```

---

## Performance & Stress Tests

| Test | Setup | Load | Assert |
|------|-------|------|--------|
| Board-Größe | 10x10 | 100 Field-Zugriffe | < 10ms |
| Schiff-Platzierung | 5 Schiffe | 5 validate ops | < 50ms |
| Game-Loop | 10 Spielzüge | 20 shots | < 100ms |
| Memory | 1000 Games | full cycle | < 100MB |

---

## Test-Abdeckungs-Matrix

```
Klasse              Methoden    Tests   Coverage
─────────────────────────────────────────────────
Position            4           7       100%
Ship                4           5       100%
Field               5           8       100%
Board               7           12      100%
Game                6           9       100%
ShipFactory         3           6       100%
Exceptions          3           6       100%
─────────────────────────────────────────────────
TOTAL              32          53      100%
```

---

## Regression-Test Suite

Zu laufen vor jedem Release:

```bash
# Alle 53 Tests
./build.sh

# Spezifische Module
javac -cp .:junit-platform-console-standalone-1.10.1.jar test/PositionTest.java
javac -cp .:junit-platform-console-standalone-1.10.1.jar test/ShipTest.java
javac -cp .:junit-platform-console-standalone-1.10.1.jar test/BoardTest.java
```

**Erfolgskriterien:** 53/53 Tests bestanden ✅
