# Sort Defense

A tower defense game in Java (Swing) where the four sorting algorithms seen in class
(Bubble, Selection, Insertion and Shell Sort) work **inside the game code**.

Algorithms course - Universidad Central del Ecuador.
Team: Camila Narváez, Erick Oña, Daniel Riofrio, Miguel Merino.

## How to run

1. Open the project in IntelliJ IDEA (it is a Maven project).
2. Run `ec.edu.uce.sortdefense.Main`.
3. Press **ENTER** to start.

## Controls

| Key / action | What it does |
|---|---|
| Click a shop button | Select a tower |
| Click on grass | Build the selected tower |
| R | Show tower ranges |
| F3 | Sorting debug mode (comparisons and movements of every system) |
| 1 / 2 / 3 / 4 | Change the render sort to Bubble / Selection / Insertion / Shell (compare live in F3) |

## Where each algorithm is used

| Algorithm | Where | Why there | Owner |
|---|---|---|---|
| Insertion Sort | `core/GamePanel.updateRenderOrder()` – enemies sorted by Y every frame | The list barely changes between frames: almost sorted, the best case of Insertion | Miguel |
| Selection Sort (one pass) | `towers/Tower.update()` – nearest enemy in range | Only the minimum is needed, not the whole list sorted | Daniel |
| Bubble Sort (one pass) | `enemies/EnemyManager.update()` – fast enemies overtake slow ones | Overtaking is a swap between neighbors | Erick |
| Shell Sort | `game/WaveManager.startNextWave()` – wave sorted by spawn time | Big random list sorted only once | Camila |
| Insertion Sort | `game/Shop` (towers by price) and `game/HighScores` (new score) | Small list / insert one new element into a sorted list | Camila |

All algorithms are in `sorting/SortingAlgorithms.java` and count comparisons and movements
with the same criterion as our report (a swap counts as 3 movements).

## Project structure

```
src/main/java/ec/edu/uce/sortdefense/
├── Main.java                  Miguel
├── core/      GameWindow, GameLoop, GamePanel                       Miguel
├── sorting/   SortingAlgorithms, SortStats, Algorithm, DebugOverlay  Miguel
├── map/       GameMap, Path                                          Erick
├── enemies/   Enemy, EnemyType, EnemyManager                         Erick
├── towers/    Tower, TowerType, Projectile, TowerManager             Daniel
└── game/      WaveManager, Economy, Shop, Hud, MenuScreen,
               GameOverScreen, HighScores                             Camila
```

## Team rules

- Each member only edits their own files.
- Always **pull** before **push**.
- All code, comments and commit messages in English.
