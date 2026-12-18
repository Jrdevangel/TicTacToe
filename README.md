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
- Prevent moves on occupied cells.
- Request new coordinates when a move is invalid.
- Generate random moves for the computer (`O`).
- Check whether the game board is full.
- Alternate turns between the player and the computer.
- Detect player and computer victories.
- Detect a draw when the board is full without a winner.
- End the game when a player wins or the game ends in a draw.
- Detect horizontal, vertical, and both diagonal winning combinations.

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

The `isBoardFull()` method has been tested with two scenarios:

- Empty board: returns `false`.
- Completely filled board: returns `true`.

The turn alternation has also been tested:

- The player and computer take turns making moves.
- Invalid player moves are rejected.
- The computer only moves when an empty cell is available.
- The game ends immediately when the player wins.
- The game ends immediately when the computer wins.
- Draw detection has been tested with a full board containing no winning combination.

The `checkWinner()` method has been implemented and tested:

- Horizontal winning combinations.
- Vertical winning combinations.
- Main diagonal winning combination.
- Secondary diagonal winning combination.

Winner detection and draw handling are integrated into the game loop.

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
- [ ] Implement basic computer intelligence (winning and blocking moves).
- [ ] Implement the Minimax algorithm for an unbeatable computer.

## Author

Developed as part of my Java programming practice.