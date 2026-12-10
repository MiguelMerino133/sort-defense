# Sort Defense

A tower defense game in Java (Swing) where the four sorting algorithms seen in class
(Bubble, Selection, Insertion and Shell Sort) work **inside the game code**.

Algorithms course - Universidad Central del Ecuador.
Team: Camila Narváez, Erick Oña, Daniel Riofrio, Miguel Merino.

## Requirements

- JDK 21 or newer
- IntelliJ IDEA (Community edition is enough)

## How to run

1. Open the project in IntelliJ IDEA. It is a Maven project: if IntelliJ does not detect it,
   right-click `pom.xml` and choose **Add as Maven Project**.
2. Run `ec.edu.uce.sortdefense.Main`.
3. Press **ENTER** to start.

If IntelliJ shows *"not supported at language level 5"*, the Maven project was not loaded:
reload `pom.xml` and check that **File → Project Structure → SDK** is JDK 21 or newer.

## How to play

Enemies walk along the path toward the castle. Build towers next to the path to stop them.

- You start with **150 coins** and **20 lives**.
- Each defeated enemy gives coins; each enemy that reaches the castle takes one life.
- Survive **5 waves** to win. Enemies get stronger in every wave.
- Your final score is saved in the high scores table (`highscores.txt`).

| Tower | Cost | Range | Damage | Best for |
|---|---|---|---|---|
| Archer | 50 | Short | Low, fast shots | Cheap early defense |
| Sniper | 90 | Very long | Medium | Covering long parts of the path |
| Cannon | 120 | Medium | High, slow shots | Tank enemies |

| Enemy | Speed | Health |
|---|---|---|
| Normal | Medium | Medium |
| Fast | High (overtakes slower enemies) | Low |
| Tank | Low | High |

## Controls

| Key / action | What it does |
|---|---|
| ENTER | Start the game / play again |
| Click a shop button | Select a tower |
| Click on grass | Build the selected tower |
| R | Show tower ranges (on the game over screen: play again) |
| F3 | Sorting debug mode (comparisons and movements of every system) |
| 1 / 2 / 3 / 4 | Change the render sort to Bubble / Selection / Insertion / Shell (compare live in F3) |

The top bar also shows the number of **overtakes** (Bubble Sort swaps) and, between waves,
a countdown to the next wave.

## Where each algorithm is used

| Algorithm | Where | Why there |
|---|---|---|
| Insertion Sort | `core/GamePanel.updateRenderOrder()` – enemies sorted by Y every frame | The list barely changes between frames: almost sorted, the best case of Insertion |
| Selection Sort (one pass) | `towers/Tower.update()` – nearest enemy in range | Only the minimum is needed, not the whole list sorted |
| Bubble Sort (one pass) | `enemies/EnemyManager.update()` – fast enemies overtake slow ones | Overtaking is a swap between neighbors |
| Shell Sort | `game/WaveManager.startNextWave()` – wave sorted by spawn time | Big random list sorted only once |
| Insertion Sort | `game/Shop` (towers by price) and `game/HighScores` (new score) | Small list / insert one new element into a sorted list |

All algorithms are in `sorting/SortingAlgorithms.java` and count comparisons and movements
with the same criterion as our report (a swap counts as 3 movements).

### Live demo with F3

Press **F3** during a wave with many enemies on screen, then press **1** (Bubble) and
**3** (Insertion). The render list is almost sorted, so Insertion does much less work than
Bubble with the same enemies.

## Project structure

```
src/main/java/ec/edu/uce/sortdefense/
├── Main.java      Entry point
├── core/          GameWindow, GameLoop, GamePanel
├── sorting/       SortingAlgorithms, SortStats, Algorithm, DebugOverlay
├── map/           GameMap, Path
├── enemies/       Enemy, EnemyType, EnemyManager
├── towers/        Tower, TowerType, Projectile, TowerManager
└── game/          WaveManager, Economy, Shop, Hud, MenuScreen,
                   GameOverScreen, HighScores
```

## Team rules

- Always **pull** before **push**.
- All code, comments and commit messages in English.