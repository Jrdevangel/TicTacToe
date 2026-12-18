# Tic-Tac-Toe

## Description

This project implements a Tic-Tac-Toe game in Java, played through the console.

The goal is to develop a game where the player competes against the computer, applying fundamental Java programming concepts such as two-dimensional arrays, loops, conditional statements, methods, and decision-making algorithms.

## Current Features

- Initialize a 3x3 game board.
- Display the board in the console.
- Read player coordinates using `Scanner`.
- Place the player's symbol (`X`) on the selected position.
- Validate row and column boundaries.
- Reject non-numeric input for row and column coordinates.
- Prevent moves on occupied cells.
- Request new coordinates when a move is invalid.
- Generate random moves for the computer (`O`) when no immediate tactical move is available.
- Check whether the game board is full.
- Alternate turns between the player and the computer.
- Detect player and computer victories.
- Detect a draw when the board is full without a winner.
- End the game when a player wins or the game ends in a draw.
- Detect horizontal, vertical, and both diagonal winning combinations.
- Detect immediate winning moves for the computer.
- Block the player's immediate winning moves.
- Prioritize winning moves over blocking moves and random moves.

## Technologies

- Java
- IntelliJ IDEA

## Project Structure

```text
TicTacToe/
├── src/
│   └── Main.java
├── .gitignore
└── README.md
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run the `Main` class.
4. Enter the requested row and column (1-3) in the console.

## Testing

### Board and Game Logic

The `isBoardFull()` method has been tested with two scenarios:

- Empty board: returns `false`.
- Completely filled board: returns `true`.

The `checkWinner()` method has been implemented and tested with:

- Horizontal winning combinations.
- Vertical winning combinations.
- Main diagonal winning combination.
- Secondary diagonal winning combination.

The game loop has also been tested:

- The player and computer take turns making moves.
- The game ends immediately when the player wins.
- The game ends immediately when the computer wins.
- Draw detection works with a full board containing no winning combination.

### Player Input Validation

- Invalid row and column coordinates are rejected.
- Moves on occupied cells are rejected.
- Non-numeric input is rejected without terminating the game.
- The player is prompted to enter new coordinates after an invalid move.

### Basic Computer Intelligence

The `findWinningMove()` method has been tested to identify winning positions and return their coordinates without modifying the original board.

Basic computer intelligence has been implemented and tested:

- The computer takes an immediate winning move when available.
- The computer blocks an immediate winning move from the player.
- The computer makes a random move when neither a winning move nor a blocking move is available.
- Winning moves have priority over blocking moves.

## Development Roadmap

- [x] Initialize the 3x3 board.
- [x] Display the board in the console.
- [x] Implement player input.
- [x] Validate player moves.
- [x] Implement automatic retry for invalid moves.
- [x] Implement random computer moves.
- [x] Implement board-full detection.
- [x] Alternate turns between the player and the computer.
- [x] Implement horizontal winning combination detection.
- [x] Implement vertical winning combination detection.
- [x] Implement main diagonal winning combination detection.
- [x] Implement secondary diagonal winning combination detection.
- [x] Integrate winner detection into the game loop.
- [x] Detect a draw.
- [x] Implement non-numeric input validation.
- [x] Implement basic computer intelligence (winning and blocking moves).
- [ ] Implement the Minimax algorithm for an unbeatable computer.

## Author

Developed as part of my Java programming practice.