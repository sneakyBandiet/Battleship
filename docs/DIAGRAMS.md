# Battleship - Class Diagrams & Architecture

## Domain Model Class Diagram

```
┌─────────────────────────────────────────────────────────────────┐
│                         Game                                     │
├─────────────────────────────────────────────────────────────────┤
│ - player1: Player                                               │
│ - player2: Player                                               │
│ - currentPlayer: Player                                         │
│ - state: GameState                                              │
│ - player1Shots: Set<Position>                                   │
│ - player2Shots: Set<Position>                                   │
├─────────────────────────────────────────────────────────────────┤
│ + startGame(): void                                             │
│ + switchTurn(): void                                            │
│ + recordShot(Position): void                                    │
│ + checkWinCondition(): boolean                                  │
└─────────────────────────────────────────────────────────────────┘
                    │ 1
                    │ contains
                    │ 2
                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                         Player                                   │
├─────────────────────────────────────────────────────────────────┤
│ - name: String                                                  │
│ - board: Board                                                  │
│ - playerNumber: int                                             │
├─────────────────────────────────────────────────────────────────┤
│ + hasLost(): boolean                                            │
│ + getRemainingShips(): int                                      │
└─────────────────────────────────────────────────────────────────┘
                    │ 1
                    │ owns
                    │ 1
                    ▼
┌─────────────────────────────────────────────────────────────────┐
│                         Board                                    │
├─────────────────────────────────────────────────────────────────┤
│ - fields: Field[10][10]                                         │
│ - ships: List<Ship>                                             │
│ - shipPositions: Map<Ship, List<Position>>                      │
│ - shotPositions: Set<Position>                                  │
├─────────────────────────────────────────────────────────────────┤
│ + placeShip(Ship, int, int, boolean): boolean                  │
│ + shoot(int, int): int                                          │
│ + allShipsSunk(): boolean                                       │
└─────────────────────────────────────────────────────────────────┘
         │ 1                    │ 1                │ *
         │ contains             │ tracks           │ contains
         │ 100                  │ *                │ *
         ▼                      ▼                  ▼
┌──────────────┐    ┌──────────────────┐   ┌──────────────┐
│    Field     │    │    Position      │   │     Ship     │
├──────────────┤    ├──────────────────┤   ├──────────────┤
│- ship: Ship  │    │- x: int          │   │- length: int │
│- isShot: bool│    │- y: int          │   │- hits: int   │
├──────────────┤    ├──────────────────┤   │- name: String│
│+ markAsShot()│    │+ isValid(): bool │   ├──────────────┤
│+ hasShip()   │    │+ offset(): Pos   │   │+ hit(): void │
│+ wasShot()   │    │+ equals(): bool  │   │+ isSunk()    │
└──────────────┘    └──────────────────┘   └──────────────┘
      │ n:1 references                             ▲
      └────────────────────────────────────────────┘


                    ┌──────────────────┐
                    │   <<enumeration>>│
                    │    ShipType      │
                    ├──────────────────┤
                    │ CARRIER          │
                    │ BATTLESHIP       │
                    │ CRUISER          │
                    │ SUBMARINE        │
                    │ DESTROYER        │
                    └──────────────────┘
```

## Design Patterns Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                     GameFacade (Facade Pattern)                  │
├─────────────────────────────────────────────────────────────────┤
│ - game: Game                                                    │
│ - observers: List<GameObserver>                                 │
│ - shipFactory: ShipFactory                                      │
├─────────────────────────────────────────────────────────────────┤
│ + initializeGame(String, String): void                          │
│ + placeShip(Player, ShipType, int, int, bool): void            │
│ + fireShot(int, int): int                                       │
│ + nextTurn(): void                                              │
│ + addObserver(GameObserver): void                               │
└─────────────────────────────────────────────────────────────────┘
             │                                      │
             │ uses                                 │ notifies
             ▼                                      ▼
┌─────────────────────────┐            ┌────────────────────────┐
│  ShipFactory (Singleton)│            │  <<interface>>         │
│  Factory Pattern        │            │   GameObserver         │
├─────────────────────────┤            │  Observer Pattern      │
│- instance: ShipFactory  │            ├────────────────────────┤
│- shipCounts: Map        │            │+ onShotFired()         │
├─────────────────────────┤            │+ onTurnChanged()       │
│+ getInstance()          │            │+ onShipPlaced()        │
│+ createShip(ShipType)   │            │+ onGameStateChanged()  │
│+ createFleet(): Ship[]  │            │+ onGameEnded()         │
└─────────────────────────┘            └────────────────────────┘
             │                                      ▲
             │ creates                              │ implements
             ▼                                      │
        ┌────────┐                         ┌───────────────┐
        │  Ship  │                         │  UI.java      │
        └────────┘                         │  (Frontend)   │
                                           └───────────────┘
```

## Package Dependencies

```
┌─────────────────────────────────────────────────────────────┐
│                        Frontend                              │
│                                                              │
│  ┌────────────┐  ┌──────────────────┐  ┌────────────────┐  │
│  │  UI.java   │  │ShipPlacementPanel│  │ConnectFourPanel│  │
│  └────────────┘  └──────────────────┘  └────────────────┘  │
└─────────────────────────────────────────────────────────────┘
         │ uses                     │ uses                │ uses
         ▼                          ▼                     ▼
┌─────────────────────────────────────────────────────────────┐
│                        Backend                               │
│                                                              │
│  Domain Classes:                                             │
│  ┌────────┐ ┌────────┐ ┌────────┐ ┌────────┐ ┌────────┐   │
│  │ Game   │ │ Player │ │ Board  │ │ Ship   │ │ Field  │   │
│  └────────┘ └────────┘ └────────┘ └────────┘ └────────┘   │
│                                                              │
│  Support Classes:                                            │
│  ┌──────────┐ ┌──────────┐                                  │
│  │ Position │ │ ShipType │                                  │
│  └──────────┘ └──────────┘                                  │
│                                                              │
│  Design Patterns:                                            │
│  ┌─────────────┐ ┌─────────────┐ ┌──────────────┐          │
│  │ GameFacade  │ │ ShipFactory │ │ GameObserver │          │
│  └─────────────┘ └─────────────┘ └──────────────┘          │
│                                                              │
│  Exceptions:                                                 │
│  ┌───────────────────────┐ ┌───────────────────┐            │
│  │InvalidPlacementExcept │ │InvalidShotExcept  │            │
│  └───────────────────────┘ └───────────────────┘            │
│  ┌───────────────────┐                                      │
│  │GameStateException │                                      │
│  └───────────────────┘                                      │
│                                                              │
│  Bonus:                                                      │
│  ┌──────────────┐                                           │
│  │ ConnectFour  │                                           │
│  └──────────────┘                                           │
└─────────────────────────────────────────────────────────────┘
```

## Collection Usage Map

```
Board:
  - List<Ship> ships                      → Maintains insertion order of placed ships
  - Map<Ship, List<Position>> shipPos     → Maps each ship to its board positions
  - Set<Position> shotPositions           → Prevents duplicate shots
  - Field[][] fields                      → 2D grid structure

Game:
  - Set<Position> player1Shots            → Track all P1 shots (no duplicates)
  - Set<Position> player2Shots            → Track all P2 shots (no duplicates)

ShipFactory:
  - Map<ShipType, Integer> shipCounts     → Statistics tracking

GameFacade:
  - List<GameObserver> observers          → Notify all registered listeners
```

## Sequence Diagram - Fire Shot

```
UI          GameFacade      Game        Board       Ship      Observers
│               │            │            │           │           │
├─fireShot()───>│            │            │           │           │
│               ├─getCurrentPlayer()─────>│           │           │
│               │<───Player───────────────┤           │           │
│               │            │            │           │           │
│               ├─getOpponent()──────────>│           │           │
│               │<───Player───────────────┤           │           │
│               │            │            │           │           │
│               ├─shoot(x,y)──────────────┼──────────>│           │
│               │            │            ├─getField()->          │
│               │            │            ├─markAsShot()          │
│               │            │            ├─hasShip()?─┼────────>│
│               │            │            │            ├─hit()    │
│               │            │            │            ├─isSunk() │
│               │            │            │<───result──┤          │
│               │<───result───────────────┤            │          │
│               │            │            │            │          │
│               ├─recordShot(pos)────────>│            │          │
│               │            │            │            │          │
│               ├─checkWinCondition()────>│            │          │
│               │<───bool──────────────────            │          │
│               │            │            │            │          │
│               ├─notifyShotFired()───────┼────────────┼─────────>│
│               │            │            │            │          │
│<──result──────┤            │            │            │          │
```

## Exception Hierarchy

```
Exception (java.lang)
    │
    ├─ InvalidPlacementException
    │    - x: int
    │    - y: int
    │    - horizontal: boolean
    │    - shipLength: int
    │
    ├─ InvalidShotException
    │    - x: int
    │    - y: int
    │
    └─ GameStateException
         - currentState: String
         - attemptedAction: String
```

## State Machine - Game States

```
        ┌────────┐
        │ SETUP  │ ← Initial state
        └────┬───┘
             │
             │ startGame()
             ▼
     ┌────────────┐
     │IN_PROGRESS │ ← Active gameplay
     └────┬───────┘
          │
          │ checkWinCondition() → true
          ▼
     ┌──────────┐
     │ FINISHED │ ← Terminal state
     └──────────┘
```
