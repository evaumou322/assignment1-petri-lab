# Petri Lab: Grow Your First Colony

## 1. Overview
Petri Lab is a Java console simulation of a microbial colony growing inside a Petri dish. The `Microbe` class models individual microorganisms that consume food, burn energy through metabolism, divide into new generations when their energy reaches at least 80, and die if their energy drops to zero. The `PetriDish` class manages a fixed-capacity array of microbes, advancing simulation time tick by tick and tracking population statistics. Strict encapsulation and input validation prevent invalid data from corrupting the state of either class.

## 2. How to Compile and Run
Open a terminal in the project root directory (`assignment1-petri-lab`) and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

### Main Simulation Output
![Main Output 4](docs/screenshots/task4.png)
![Main Output 3](docs/screenshots/task3.png)
![Main Output 2](docs/screenshots/task2.png)
![Main Output 1](docs/screenshots/task1.png)

### Unit Tests Output
![Tests Output](docs/screenshots/tests.png)

## 4. Reflection Questions

* **Why are there no setters for `species`, `energy`, and `generation`?**  
  To protect class invariants through encapsulation. A microbe's `species` is fixed at creation (`final`), its `generation` can only increase naturally through `divide()`, and its `energy` must only change via controlled biological actions (`eat()`, `live()`, and `divide()`) rather than arbitrary external modification.

* **Why does `tick()` save `before = count`, even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**  
  Saving `before = count` ensures that newly created daughter microbes are not processed during the same tick in which they are born. Without `before`, iterating up to `count` would cause newborn daughters to immediately run `live()` and lose energy in their birth tick, instead of starting their lifecycle on the next tick.

* **One bug encountered and how it was fixed:**  
  In `eat(int food)`, writing `energy + food > 100` caused an integer overflow when testing with `Integer.MAX_VALUE`, wrapping the sum into a negative number. I fixed this by rewriting the check as `food >= 100 - energy`, which safely caps energy at 100 without overflowing.

## 5. AI Use
Used Google Gemini to clarify assignment specifications, verify edge cases (such as integer overflow in `eat()` and array compaction in `removeDead()`), and review test coverage and documentation structure. IDE AI code completion was turned off, and all code was written, compiled, and tested manually.