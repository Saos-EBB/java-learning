🇬🇧 English · [🇩🇪 Deutsch](README.de.md)

# java-learning

My Java learning path in one repo: from first console programs to hand-built data structures, a battle simulator and tested Maven exercises. Archived, kept as a record of how I learned.

> Status: archived. The original single repos were merged here with their commit history.

## Where to start

If you only have five minutes, look at these two:

1. **[custom-datastructures](custom-datastructures/)** – a generic doubly linked list and a queue on top of it, written without `java.util`, with JUnit 5 tests.
2. **[rpn-calculator](rpn-calculator/RPNRechner/)** – an interactive RPN calculator with its own stack and list (dynamic `double` arrays), including error handling that leaves the stack unchanged.

Then, for a bigger program: **[pkemn](pkemn/)**, a turn-based Pokémon battle simulator with three layers (UI, logic, data).

## The four lines

- **Why:** I wanted to understand what Java collections do underneath instead of only calling them, and to practise OOP on programs bigger than one file.
- **What I built:** Seven folders in order of growth: raw first steps, small games, hand-built list/stack/queue, an RPN calculator, a person-management module with custom exceptions and Streams, a battle simulator, and Maven exercises with JUnit.
- **The hard part:** Getting the data structures right at the edges. In `MyDoubleLinkedList`, `tail()` used to walk from the head instead of returning the tail pointer (fixed, commented in the code). In the RPN calculator, negative numbers were first parsed as unknown operators and division by zero broke the stack; both are fixed so the stack stays unchanged on error.
- **Next:** Not continued here. The later work builds on these basics: [YourBrand.Java](https://github.com/Saos-EBB/YourBrand.Java), [JoB.BoT](https://github.com/Saos-EBB/JoB.BoT), [ARTEXLight](https://github.com/Saos-EBB/ARTEXLight).

Built with Claude Code as a helper. I decide, review and test.

## Projects

| Folder | What it is |
|---|---|
| [first-steps-in-java](first-steps-in-java/README.md) | Raw archive of the very first console programs (games, sorting, ciphers, ANSI art). Kept unpolished on purpose. |
| [games](games/README.md) | Game of Life, MasterMind, Minesweeper V2 in the terminal. |
| [custom-datastructures](custom-datastructures/README.md) | Generic doubly linked list, queue, JUnit 5 tests. |
| [rpn-calculator](rpn-calculator/RPNRechner/README.md) | RPN calculator with own `MyStack` and `MyList`. |
| [personal-management](personal-management/README.md) | Person management with custom exceptions, regex name validation, Streams. |
| [pkemn](pkemn/README.md) | Turn-based battle simulator, data loaded from CSV, status effects. |
| [ausbildung-uebungen](ausbildung-uebungen/README.md) | Maven exercises from my training: PM, Shapes (inheritance), LinkedLists, with tests. |

Note: some programs appear several times (for example the games or `MyStack`). That is intentional; later versions are cleaned-up rewrites of the originals in `first-steps-in-java`.

## Features

- Linked list and queue with generics and index checks (`IndexOutOfBoundsException`)
- Stack and list as dynamic arrays, no `java.util` collections
- RPN operators: `+ - * /`, `sqrt`, `inv`, `fact`, `ln`, `yx`, `dup`, `swap`, `drop`, `pi`, `clear`
- Battle simulator with Burn, Poison, Freeze, Paralysis, Sleep, Confusion, Flinch and separate Physical/Special damage. Type effectiveness is loaded but not yet used (documented in its README).
- Custom exceptions and JUnit 5 tests in the person-management and Maven projects

## Tech stack

Java (21 or newer per the sub-READMEs), JUnit 5, Maven for `ausbildung-uebungen`. No other dependencies.

## Quick start

Most programs are plain `.java` files without a build tool. Commands as given in the sub-READMEs:

```bash
# data structures demo
cd custom-datastructures/datastructures
javac Main.java MyDoubleLinkedList.java MyQueue.java Node.java && java Main

# RPN calculator
cd rpn-calculator/RPNRechner
javac *.java && java TaschenRechnerV42Adv

# Maven exercises with tests
cd ausbildung-uebungen
mvn test
```

`pkemn` needs the data files relative to the working directory, see its [README](pkemn/README.md).

## Notes

- Code comments and some folder READMEs are in German, as I learned in a German-language training.
- `pkemn` contains Pokémon names and stats as plain-text learning data, put together by me from the official game stats. These are not mine and not covered by the code license. It is a non-commercial fan project, not affiliated with Nintendo, Game Freak, Creatures or The Pokémon Company.
- Since the repo is archived, it is read-only.

## License

MIT, see [LICENSE](LICENSE). Some folders carry their own copy of the same MIT license.
