# Pacman in Java

A Pacman game drawn entirely with text characters, written in Java with the [Lanterna](https://github.com/mabe02/lanterna) library. Eat every dot in the maze while four ghosts hunt you down.

![The game running](docs/game-demo.gif)

This is the group project of the Software Design and Testing Laboratory (LDTS), L.EIC, FEUP, 2024/25.

## Run it

You need a JDK, up to version 21. Gradle is downloaded by the wrapper.

```sh
./gradlew run     # play
./gradlew test    # run the unit tests
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

| Key | Action |
|---|---|
| Arrow keys | choose an option in the menu, change Pacman's direction in the game |
| Enter | confirm the option |

## Rules

- Pacman keeps moving in the last direction you chose until he hits a wall.
- Dots are placed at random and fill 30% of the area inside the border. Eating dots gives 10 points, and you win when none are left.
- The ghosts leave one at a time, 5, 10, 20 and 30 seconds after the start.
- You have three lives. Touching a ghost costs one, and everyone goes back to the start.

## How it works

The game loop in `Game` runs about ten times per second: draw the screen, move Pacman, move the ghosts, check for collisions. A second thread reads the keyboard, so the game never stops to wait for a key.

| Class | Job |
|---|---|
| `Game` | opens the window, runs the game loop and reads the keyboard |
| `Map` | builds the maze and applies the rules: movement, collisions, lives |
| `Pacman`, `Ghost` | the characters, each covering a 2 × 2 block (`MultiPositionElement`) |
| `CollectibleDots` | places the dots and removes the ones Pacman eats |
| `HomeScreen`, `GameOverScreen`, `GameWinScreen` | the screens outside the game (`Screen`) |

### How the ghosts chase you

Each ghost searches the maze for a path to Pacman every time it moves. The search always expands the most promising position first, using the Manhattan distance to the ghost and to Pacman, and avoids walls and the other ghosts. Positions the ghost has just been in get a penalty, so it doesn't keep walking back and forth. Ghosts move once for every five steps of Pacman.

## Tests

There are 53 unit tests, written with JUnit 5 and Mockito. They cover the characters, the map, the dots and the screens. Mockito replaces the terminal, so the tests run without opening a window.

## Known limits

- The three special items (`O`, `+` and `*`) are drawn on the map, and the code for their effects exists, but picking them up is not connected to the game yet.
- The ghosts all behave the same way and don't get faster as the game goes on.

## Authors

[gnclVZ1](https://github.com/gnclVZ1), [TomasrRodrigues](https://github.com/TomasrRodrigues) and [MigFOliv](https://github.com/MigFOliv).
