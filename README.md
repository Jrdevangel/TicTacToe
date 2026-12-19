# Tic-Tac-Toe

## Description

This project implements a Tic-Tac-Toe game in Java, played through the console.

The goal is to develop a game where the player competes against the computer, applying fundamental Java programming concepts such as two-dimensional arrays, loops, conditional statements, methods, recursion, and decision-making algorithms.

## Current Features

- Initialize a 3x3 game board.
- Display the board in the console.
- Read player coordinates using `Scanner`.
- Place the player's symbol (`X`) on the selected position.
- Validate row and column boundaries.
- Reject non-numeric input for row and column coordinates.
- Prevent moves on occupied cells.
- Request new coordinates when a move is invalid.
- Check whether the game board is full.
- Alternate turns between the player and the computer.
- Detect player and computer victories.
- Detect a draw when the board is full without a winner.
- End the game when a player wins or the game ends in a draw.
- Detect horizontal, vertical, and both diagonal winning combinations.
- Implement the Minimax algorithm to evaluate possible future moves.
- Use MAX (`O`) to maximize the computer's score.
- Use MIN (`X`) to minimize the computer's score.
- Simulate possible moves recursively and restore the board after each simulation.
- Select the computer's move based on the best outcome found by Minimax.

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

### Minimax Algorithm

The Minimax algorithm has been implemented using recursive calls:

- Terminal states are evaluated as computer wins (`+10`), player wins (`-10`), or draws (`0`).
- The maximizing player (`O`) selects the highest available score.
- The minimizing player (`X`) selects the lowest available score.
- Possible moves are simulated and undone to preserve the original board.
- The computer selects its move based on the best score returned by Minimax.
- An initial game execution confirmed that the computer could win using the algorithm.

Further testing is required to verify optimal play across different game situations.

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
- [x] Implement the Minimax algorithm.
- [ ] Test Minimax against different player strategies.
- [ ] Verify that the computer never loses when playing optimally.

## Author

Developed as part of my Java programming practice.