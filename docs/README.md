# Battleship Game Project

A comprehensive Java implementation of the classic Battleship game with design patterns, unit tests, and modern architecture.

## Features

- ✅ **Full Battleship gameplay** - Ship placement, turn-based combat, win detection
- ✅ **Bonus Connect Four game** - Extra mini-game
- ✅ **3 Design Patterns** - Factory, Observer, Facade
- ✅ **6 Domain Classes** - Ship, Board, Field, Player, Game, ConnectFour
- ✅ **Custom Exceptions** - Proper error handling with context
- ✅ **53 Unit Tests** - Comprehensive JUnit test suite
- ✅ **Rich Collections** - List, Map, Set with real applications
- ✅ **Clean Architecture** - Backend/Frontend separation

## Quick Start

### Build & Run

```bash
# Build everything and run tests
./build.sh

# Run the game
java Frontend.UI
```

#### What build.sh Does

The `build.sh` script automates the entire build and test process:

1. **[1/4] Compiles Backend Classes** 
   - Compiles all Java files in `Backend/` folder
   - Validates domain models, game logic, and patterns
   - Stops if compilation fails

2. **[2/4] Compiles Frontend Classes**
   - Compiles all Java files in `Frontend/` folder
   - Validates UI and Swing components
   - Stops if compilation fails

3. **[3/4] Compiles Test Classes**
   - Downloads JUnit (if needed): `junit-platform-console-standalone-1.10.1.jar`
   - Compiles all 53 tests in `test/` folder
   - Stops if compilation fails

4. **[4/4] Runs Unit Tests**
   - Executes all 53 JUnit tests automatically
   - Reports success/failure for each test class
   - Shows final summary: "53 tests successful, 0 tests failed" ✅

**Result:** One command to verify everything works!

### Run Tests Only
```bash
java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --scan-class-path
```

### Manual Compilation (Alternative)
If you prefer not to use build.sh:
```bash
# Compile Backend
javac Backend/*.java

# Compile Frontend
javac Frontend/*.java

# Run game
java Frontend.UI

# Run tests (requires JUnit JAR)
javac -cp .:junit-platform-console-standalone-1.10.1.jar test/*.java
java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --scan-class-path
```

## Architecture

See [ARCHITECTURE.md](ARCHITECTURE.md) for detailed documentation including:
- Domain model with 6 classes
- Relationships (1:n, n:m)
- Design pattern implementations
- Collections usage
- Exception handling strategy
- Unit test coverage

## Project Structure

```
Backend/
├── Ship.java                     # Ship entity with hit tracking
├── Board.java                    # 10x10 game board
├── Field.java                    # Individual cell
├── Player.java                   # Player entity
├── Game.java                     # Game coordinator
├── Position.java                 # Coordinate class
├── ShipType.java                 # Ship types enum
├── ShipFactory.java              # Factory pattern
├── GameFacade.java               # Facade pattern
├── GameObserver.java             # Observer interface
├── GameEvent.java                # Event data
├── InvalidPlacementException.java
├── InvalidShotException.java
├── GameStateException.java
└── ConnectFour.java              # Bonus mini-game

Frontend/
├── UI.java                       # Main UI controller
├── ShipPlacementPanel.java       # Ship placement screen
└── ConnectFourPanel.java         # Connect Four UI

test/
├── ShipTest.java                 # 5 tests
├── FieldTest.java                # 8 tests
├── BoardTest.java                # 12 tests
├── GameTest.java                 # 9 tests
├── ShipFactoryTest.java          # 6 tests
├── PositionTest.java             # 7 tests
└── ExceptionTest.java            # 6 tests
```

## Design Patterns

### Factory Pattern (Creational)
`ShipFactory` centralizes ship creation with type-safe instantiation.

```java
Ship carrier = ShipFactory.getInstance().createShip(ShipType.CARRIER);
Ship[] fleet = ShipFactory.getInstance().createFleet();
```

### Observer Pattern (Behavioral)
`GameObserver` enables event-driven architecture for UI updates.

```java
facade.addObserver(new GameObserver() {
    void onShotFired(Player shooter, Position pos, boolean hit, boolean sunk) {
        updateUI();
    }
});
```

### Facade Pattern (Structural)
`GameFacade` simplifies complex game operations.

```java
facade.initializeGame("Player 1", "Player 2");
facade.placeShip(player, ShipType.CARRIER, 0, 0, true);
facade.fireShot(5, 5);
```

## Domain Model

### Core Relationships
- `Board` → `Field[][]` (1:n composition)
- `Board` → `List<Ship>` (1:n aggregation)
- `Field` ↔ `Ship` (n:1 association)
- `Game` → `Player` (1:2 composition)

### Collections Usage
- **List**: Ship tracking, position lists, observer lists
- **Map**: Ship-to-positions mapping, factory statistics
- **Set**: Shot position tracking (prevents duplicates)

## Testing

### Running Tests
```bash
# All tests
java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --scan-class-path

# Specific test class
java -jar junit-platform-console-standalone-1.10.1.jar --class-path . --select-class test.BoardTest
```

### Test Coverage
- ✅ 53 tests total
- ✅ All core classes tested
- ✅ Design patterns tested
- ✅ Exception handling tested
- ✅ Edge cases covered

## Requirements Met

✅ **Domain Classes**: 6 non-trivial classes (Ship, Board, Field, Player, Game, ConnectFour)  
✅ **Relationships**: 1:n (Board→Ship), n:m (Field↔Ship), demonstrated with collections  
✅ **Package Structure**: Clean Backend/Frontend separation  
✅ **Collections**: List, Map, Set with real use cases  
✅ **Exceptions**: 3 custom exceptions with context  
✅ **Unit Tests**: 53 tests covering core logic  
✅ **Design Patterns**:
   - Factory (Creational) - ShipFactory
   - Observer (Behavioral) - GameObserver
   - Facade (Structural) - GameFacade

## Authors

Pascal Schieman and Mike Obrietan
## License

Educational project for Softwaretechnik I (aise-207)
