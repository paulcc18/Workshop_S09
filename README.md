# Workshop_S09

Java implementation comparing **Sequential Search** and **Binary Search** algorithms over a sorted integer dataset.

## Project Structure

```text
Workshop_S09/
├── src/
│   ├── dataset/
│   │   └── Dataset.java
│   ├── Main/
│   │   └── main.java
│   └── Quests/
│       ├── SearchBinary.java
│       └── Sequential.java
└── README.md
```

## Algorithms & Complexity

| Algorithm | Class | Best Case | Average / Worst Case | Space Complexity | Requirement |
| :--- | :--- | :---: | :---: | :---: | :--- |
| **Sequential Search** | `Quests.Sequential` | $O(1)$ | $O(n)$ | $O(1)$ | Works on any array |
| **Binary Search** | `Quests.SearchBinary` | $O(1)$ | $O(\log n)$ | $O(1)$ | Array must be sorted |

## How to Run

### Using VS Code
1. Open the `Workshop_S09` folder in VS Code (with the **Extension Pack for Java** installed).
2. Open `src/Main/main.java`.
3. Click **Run** above `public static void main(String[] args)`.

### Using the Terminal
From the root directory of the project:

```bash
javac -d bin src/dataset/Dataset.java src/Quests/Sequential.java src/Quests/SearchBinary.java src/Main/main.java
java -cp bin Main.main
```

## Example Output

Searching for `target = 40` in `{5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55}`:

```text
SEQUENTIAL SEARCH
Review: 5
Review: 10
Review: 15
Review: 20
Review: 25
Review: 30
Review: 35
Review: 40
Found at index: 7

BINARY SEARCH
Review: 30
Review: 45
Review: 35
Review: 40
Found at index: 7
```

## Authors
* `CriistianEspinosa`
* `paulcc18`
* `CarlosJoels`
* `Gaby`
