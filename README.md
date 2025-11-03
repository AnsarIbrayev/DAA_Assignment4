# DAA Assignment 4 — Smart City Scheduling

## What is included
- `src/` Java source files:
  - `graph.scc` — SCC (Tarjan) + Condensation
  - `graph.topo` — Topological sort (Kahn)
  - `graph.dagsp` — Shortest & Longest path on DAG
  - `util` — Metrics and JSON loader
  - `Main.java` — runner that executes steps and prints outputs
- `data/` — 9 JSON datasets (small/medium/large)
- Add your `report.pdf` (analysis) before submission.

## How to use
1. Place your `report.pdf` in the project root (optional).
2. To compile (requires Java + org.json library):
   - If you have Maven, add org.json dependency to `pom.xml`.
   - Or compile manually: `javac -cp . -d out src/**/*.java`
3. To run:
   ```
   java -cp out Main data/small1.json
   ```
   If no argument passed, `data/small1.json` is used.

## Notes
- The code is structured for readability and for the assignment rubric.
- If you cannot run Java locally, submit the `src/` and `data/` folders and the `README.md` plus your `report.pdf`.
