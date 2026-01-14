# Battleship Game - Architecture Documentation

## Project Overview
A comprehensive Java implementation of the classic Battleship game featuring two-player local gameplay, ship placement, turn-based combat, and a bonus Connect Four mini-game.

---

## Domain Model (Domänenklassen)

### Core Classes (6 classes)
1. **Ship** - Represents individual ships with hit tracking and sinking logic
2. **Board** - 10x10 game grid managing ship placement and shot tracking
3. **Field** - Individual cell on the board (water, ship, hit, miss)
4. **Player** - Player entity with name, board, and statistics
5. **Game** - Game coordinator managing state, turns, and win conditions
6. **ConnectFour** - Separate mini-game implementation

### Supporting Classes
7. **Position** - Immutable coordinate class for board positions
8. **ShipType** - Enum defining all ship types (Carrier, Battleship, Cruiser, Submarine, Destroyer)
9. **GameEvent** - Event data container for Observer pattern

---

## Relationships (Beziehungen)

### 1:n (One-to-Many)
- `Board` → `Field[][]` (1 Board has many Fields)
- `Board` → `List<Ship>` (1 Board contains multiple Ships)
- `Player` → `Board` (1 Player has 1 Board, Board has many ships)
- `Game` → `Player` (1 Game has 2 Players)

### n:m (Many-to-Many)
- `Field` ← → `Ship` (Multiple Fields can reference one Ship, tracked via `Map<Ship, List<Position>>`)
- `Ship` → `Field` (One Ship occupies multiple Fields)

### n:1 (Many-to-One)
- Multiple `Field` objects → 1 `Ship` (when ship placed)
- Multiple `Position` objects → tracked in `Set<Position>` (shots)

---

## Design Patterns (3 Required)

### 1. Factory Pattern (Creational - Erzeugungsmuster)
**Class:** `ShipFactory`

**Purpose:** Centralizes ship creation logic, ensures consistent ship instantiation with proper attributes.

**Implementation:**
```java
Ship carrier = ShipFactory.getInstance().createShip(ShipType.CARRIER);
Ship[] fleet = ShipFactory.getInstance().createFleet();
```

**Benefits:**
- Singleton instance ensures single factory
- Tracks creation statistics
- Supports both typed and custom ship creation
- Encapsulates ship creation complexity

---

### 2. Observer Pattern (Behavioral - Verhaltensmuster)
**Interfaces:** `GameObserver`, `GameEvent`

**Purpose:** Decouples game logic from UI updates. Allows multiple listeners to react to game events without tight coupling.

**Implementation:**
```java
public interface GameObserver {
    void onShotFired(Player shooter, Position position, boolean hit, boolean sunk);
    void onTurnChanged(Player newCurrentPlayer);
    void onShipPlaced(Player player, Ship ship, Position position, boolean horizontal);
    void onGameStateChanged(Game.GameState oldState, Game.GameState newState);
    void onGameEnded(Player winner);
}
```

**Benefits:**
- UI can react to game events in real-time
- Multiple observers can listen simultaneously
- Game logic doesn't need UI references
- Easy to add logging, statistics, or new UI elements

---

### 3. Facade Pattern (Structural - Strukturmuster)
**Class:** `GameFacade`

**Purpose:** Provides simplified, unified interface to complex game subsystems. Hides complexity of Board, Player, Game, Ship interactions from UI layer.

**Implementation:**
```java
GameFacade facade = new GameFacade();
facade.initializeGame("Player 1", "Player 2");
facade.placeShip(player, ShipType.CARRIER, 0, 0, true);
facade.startGame();
int result = facade.fireShot(5, 5);
facade.nextTurn();
```

**Benefits:**
- Single entry point for game operations
- Automatically manages observers
- Coordinates complex multi-object interactions
- Simplifies error handling and validation

---

## Collections Usage (Datenstrukturen)

### List (java.util.List)
- `List<Ship>` in Board - tracks all placed ships
- `List<Position>` in Board - tracks positions of each ship
- `List<GameObserver>` in GameFacade - manages event listeners
- `List<PlacedShip>` in ShipPlacementPanel - UI ship tracking

### Map (java.util.Map)
- `Map<Ship, List<Position>>` in Board - links ships to their positions
- `Map<ShipType, Integer>` in ShipFactory - creation statistics

### Set (java.util.Set)
- `Set<Position>` in Board - tracks all shot positions (prevents duplicates)
- `Set<Position>` in Game - per-player shot history

### Arrays
- `Field[][]` in Board - 10x10 grid
- `JButton[][]` in UI - button grids for visual boards

---

## Exception Handling (Ausnahmebehandlung)

### Custom Exceptions (3)
1. **InvalidPlacementException**
   - Thrown when ship placement violates rules
   - Carries position, orientation, and ship length data
   
2. **InvalidShotException**
   - Thrown for invalid shot attempts (out of bounds, already shot)
   - Carries target position data
   
3. **GameStateException**
   - Thrown when actions occur in wrong game phase
   - Carries current state and attempted action

### Usage Example:
```java
try {
    facade.placeShip(player, ShipType.CARRIER, 8, 0, true);
} catch (InvalidPlacementException e) {
    System.err.println("Cannot place ship: " + e.getMessage());
    System.err.println("Position: " + e.getX() + "," + e.getY());
}
```

---

## Unit Tests (JUnit 5)

### Test Classes (7)
1. **ShipTest** - Ship creation, hit tracking, sinking
2. **FieldTest** - Field states, symbols, ship association
3. **BoardTest** - Placement, shooting, win conditions, collections
4. **GameTest** - Game state, turns, shot tracking
5. **ShipFactoryTest** - Factory singleton, ship creation, statistics
6. **PositionTest** - Coordinates, validation, equality
7. **ExceptionTest** - Exception creation and data

### Running Tests:
```bash
# Download JUnit 5 jars
wget https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar

# Run all tests
java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --scan-class-path
```

---

## Package Structure

```
Backend/
├── Board.java                    # Game board logic
├── Field.java                    # Individual cell
├── Ship.java                     # Ship entity
├── Player.java                   # Player entity
├── Game.java                     # Game coordinator
├── Position.java                 # Coordinate class
├── ShipType.java                 # Ship type enum
├── ShipFactory.java              # Factory pattern
├── GameFacade.java               # Facade pattern
├── GameObserver.java             # Observer interface
├── GameEvent.java                # Event data
├── InvalidPlacementException.java
├── InvalidShotException.java
├── GameStateException.java
└── ConnectFour.java              # Bonus game

Frontend/
├── UI.java                       # Main UI controller
├── ShipPlacementPanel.java       # Ship placement screen
└── ConnectFourPanel.java         # Connect Four UI

test/
├── ShipTest.java
├── FieldTest.java
├── BoardTest.java
├── GameTest.java
├── ShipFactoryTest.java
├── PositionTest.java
└── ExceptionTest.java
```

---

## Real-World Use Cases (Anwendungsfälle)

1. **Ship Placement Phase**
   - Players take turns placing 5 ships on their boards
   - UI validates placement using GameFacade
   - InvalidPlacementException prevents illegal moves

2. **Combat Phase**
   - Players alternate shooting at opponent's board
   - Observer pattern updates UI after each shot
   - Game tracks all shots in Set to prevent duplicates

3. **Win Detection**
   - After each shot, Game checks if all opponent ships sunk
   - Observer notifies UI to show victory screen
   - Game state transitions to FINISHED

4. **Statistics & Replay**
   - Collections (Map, Set, List) enable shot history
   - Factory tracks ship creation statistics
   - Position tracking enables game replay features

---

## Key Features

✅ **6 Domain Classes** (Ship, Board, Field, Player, Game, ConnectFour)  
✅ **3 Design Patterns** (Factory, Observer, Facade)  
✅ **Rich Collections** (List, Map, Set with real use cases)  
✅ **Custom Exceptions** (3 exception types with context)  
✅ **Comprehensive Tests** (7 test classes, 50+ test methods)  
✅ **Complex Relationships** (1:n, n:m demonstrated)  
✅ **Clean Architecture** (Backend/Frontend separation)  
✅ **Real Application** (Playable game with full UI)

---

## Authors
Pascal and Mike
