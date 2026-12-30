# Java Console Games

Ten small, standalone console games for Java 21. Each game has its own main method and uses the shared Console helper.

## Run

Install a JDK (21 or newer), then open a terminal in this folder.

```sh
mkdir out
javac -d out src/*.java
java -cp out NumberGuess
```

Replace NumberGuess with any class below. In VS Code, open this folder and use the Run button above a main method after installing the Java extension pack.

| Class | How to play |
| --- | --- |
| NumberGuess | Find a number from 1 to 100 in seven tries. |
| RockPaperScissors | Play against the computer to three wins. |
| TicTacToe | Two players share the keyboard and choose numbered squares. |
| Hangman | Guess one letter at a time before six misses. |
| NimGame | Take one to three stones and aim for the last stone. |
| MemorySequence | Memorize and repeat a growing number sequence. |
| DiceDuel | Roll against the computer for five rounds. |
| MathSprint | Answer ten arithmetic questions. |
| WordScramble | Unscramble six words. |
| MazeEscape | Use W, A, S, D to reach the exit. Q quits. |

Compiled files go in `out/`, which is excluded from Git.
