# Fachliche Akzeptanzkriterien: Battleship

## Spielmechanik

### Feature: Schiff-Platzierung

**Given** ein leeres 10x10 Spielbrett
**When** Spieler versucht, Schiffe zu platzieren
**Then** folgende Validierungen erfolgen:

```gherkin
Szenario: Gültiges Schiff platzieren
  Given Spielfeld ist leer
  When Spieler platziert Schiff mit Länge 5 horizontal auf Felder (0,0)-(0,4)
  Then Schiff wird auf Board registriert
  And Felder sind nicht mehr verfügbar
  And Validierung erfolgreich

Szenario: Überlappung verhindern
  Given Schiff bereits auf (0,0)-(0,4) platziert
  When Spieler versucht, Schiff auf (0,3)-(0,6) zu platzieren
  Then Validierung fehlgeschlagen
  And Fehlermeldung angezeigt: "Invalid placement - overlaps existing ship"
  
Szenario: Alle 5 Schiffe platzieren
  Given alle 5 Schiffe nacheinander gültig platziert
  When Platzierungsphase abgeschlossen
  Then Spielstatus wechselt zu IN_PROGRESS
  And Opponent wird zum Platzieren aufgefordert
```

---

### Feature: Schussabgabe

```gherkin
Szenario: Treffer registrieren
  Given Spieler 1 hat Schiffe platziert
  And Spieler 2 hat Schiffe platziert
  And Spielzustand ist IN_PROGRESS
  When Spieler 1 schießt auf (3,4) wo gegnerisches Schiff ist
  Then Field(3,4) markiert als "hit" (X)
  And Schiff-Trefferzähler erhöht sich
  And Spielwechsel erfolgt

Szenario: Verfehlung registrieren
  Given Spieler hat auf leeres Feld gezielt
  When Schuss auf (5,5) ohne Schiff
  Then Field(5,5) markiert als "miss" (O)
  And Spielwechsel erfolgt

Szenario: Doppel-Schuss verhindern
  Given Field(3,4) bereits beschossen
  When Spieler versucht erneut auf (3,4) zu schießen
  Then InvalidShotException geworfen
  And Fehlermeldung: "Field already shot"
  And Spielzug ungültig

Szenario: Schiff versenken
  Given Schiff der Länge 3 hat bereits 2 Treffer
  When Spieler schießt dritten Treffer auf gleiche Schiff
  Then ship.isSunk() = true
  And Meldung angezeigt: "Ship destroyed!"
```

---

### Feature: Gewinnererkennung

```gherkin
Szenario: Alle gegnerischen Schiffe versenkt
  Given alle gegnerischen Schiffe haben Treffer = Länge
  When Spieler schießt letzten Treffer
  Then Game.checkWinCondition() = true
  And Spielstatus wechselt zu FINISHED
  And Gewinner-Dialog angezeigt
  And Trophy-Icon sichtbar

Szenario: Board.allShipsSunk() Logik
  Given Board mit 5 Schiffen
  When 4 Schiffe versenkt (hits == length)
  Then allShipsSunk() = false
  
  When 5. Schiff versenkt
  Then allShipsSunk() = true
```

---

## Domain-Modell Kriterien

### Position-Klasse

```gherkin
Szenario: Position Immutabilität
  Given Position(5, 7)
  When versucht, Werte zu ändern
  Then Position wirft UnmodifiableException
  And Position.getX() = 5, Position.getY() = 7 (unverändert)

Szenario: Position.isValid()
  Given x,y Koordinaten
  When x < 0 OR x > 9 OR y < 0 OR y > 9
  Then isValid() = false
  
  When 0 <= x <= 9 AND 0 <= y <= 9
  Then isValid() = true

Szenario: Position Gleichheit
  Given Position(3,4) und Position(3,4)
  When Vergleich mit equals()
  Then beide Positionen sind gleich
  And beide haben identischen hashCode()
  And können in Set<Position> verwendet werden
```

### Ship-Klasse

```gherkin
Szenario: Schiff-Status Tracking
  Given Schiff der Länge 5
  When hits = 0
  Then isSunk() = false
  
  When hits = 5
  Then isSunk() = true

Szenario: Treffer registrieren
  Given Schiff mit hits = 2
  When hit() aufgerufen
  Then hits = 3
```

### Board-Klasse

```gherkin
Szenario: Schiff platzieren mit Positionsscannai
  Given Board leer
  When placeShip(ship, position) mit gültige Position
  Then shipPositions.get(ship) = Set<Position> mit allen Positionen
  And alle Feldpositionen registriert

Szenario: Schuss mit Verfolgung
  Given Board mit 5 Schiffen
  When shoot(position) auf Schiff
  Then Position in shotPositions gespeichert
  And Board.getField(position).wasShot() = true
  And entsprechendes Schiff erhält hit()

Szenario: allShipsSunk() korrekt
  Given leeres Board (keine Schiffe)
  When allShipsSunk()
  Then return false (nicht alle versenkt, da keine existieren)
  
  Given Board mit sämtlichen versenkten Schiffen
  When allShipsSunk()
  Then return true
```

---

## Exception-Handling Kriterien

### InvalidPlacementException

```gherkin
Szenario: Ungültige Platzierung
  When Schiff außerhalb 0-9 Grenzen
  Or Schiff überlappt existierendes
  Or Schiff-Länge = 0
  Then InvalidPlacementException(position, reason)
  And Exception.getMessage() enthält Grund
```

### InvalidShotException

```gherkin
Szenario: Ungültiger Schuss
  When Feld bereits beschossen
  Or Position außerhalb Grenzen
  Then InvalidShotException(position)
```

### GameStateException

```gherkin
Szenario: Ungültiger Spielzustand
  When Aktion in falscher GameState
  Or Spieler versucht zwei Züge hintereinander
  Then GameStateException(currentState, expectedState)
```

---

## Integrations-Kriterien

### Factory Pattern (ShipFactory)

```gherkin
Szenario: Flotte erstellen
  Given ShipFactory.getInstance()
  When createFleet()
  Then Fleet mit 5 Schiffen (5,4,3,3,2)
  And Alle Schiffe valid initialisiert

Szenario: Singleton-Garantie
  When ShipFactory.getInstance() zweimal aufgerufen
  Then beide Instanzen identisch
  And statistics korrekt akumuliert
```

### Observer Pattern (GameObserver)

```gherkin
Szenario: Event Propagation
  Given GameObserver registriert
  When Schuss abgegeben
  Then onShotFired(position, isHit) aufgerufen
  And Observer erhält aktuelle Informationen

Szenario: Multiple Observer
  Given 2 Observer registriert
  When Spiel-Event
  Then beide Observer benachrichtigt
```

---

## Test-Spalten-Format

| TestID | Klasse | Methode | Input | Expected | Actual | Status |
|--------|--------|---------|-------|----------|--------|--------|
| T001 | Position | isValid() | (-1,5) | false | false | ✅ |
| T002 | Position | isValid() | (5,5) | true | true | ✅ |
| T003 | Ship | isSunk() | hits=2, len=5 | false | false | ✅ |
| T004 | Ship | isSunk() | hits=5, len=5 | true | true | ✅ |
| T005 | Board | allShipsSunk() | empty | false | false | ✅ |
| T006 | Board | allShipsSunk() | all sunk | true | true | ✅ |
| T007 | Board | placeShip | valid | Success | Success | ✅ |
| T008 | Board | placeShip | overlap | Exception | Exception | ✅ |
| T009 | Game | checkWinCondition() | one ship left | false | false | ✅ |
| T010 | Game | checkWinCondition() | all sunk | true | true | ✅ |

