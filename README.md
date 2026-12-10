# Road to Learn Java

My main repository for learning Java. It has two parts:

1. **`Exercise_Repo/`**: exercises from the **University of Helsinki Java Programming MOOC**, solved in order. They are well designed: small, focused on one idea, and each one builds on the previous.
2. **`miniProject/`**: projects I build after finishing a topic (arrays, strings, classes, ...). Each project is defined as a spec, written by me, and then reviewed like a pull request.

---

## Repository structure

```
.
├── README.md
├── Exercise_Repo/
│   ├── series_1/
│   │   ├── a_exercise_0/ ... a_exercise_1/
│   │   └── exercise_0/ ... exercise_46/
│   ├── series_2/
│   │   └── exercise_1/ ... exercise_8/
│   ├── series_3/
│   │   └── 01-ex/ ... 14-ex/
│   └── series_4/
│       └── 01-ex/ ... 02-ex/
└── miniProject/
    ├── project_1/
    └── project_2/
```

Every exercise folder contains the exercise text (`.md` or `.txt`) and my solution (`Main.java`, plus extra classes when the exercise needs them).

---

## 1. Exercises (`Exercise_Repo/`)

The exercises are grouped into series, in the order I solved them.

| Series | Folders | What it covers |
|--------|---------|----------------|
| `series_1` | `a_exercise_0`, `a_exercise_1`, `exercise_0` – `exercise_46` | First round of practice: basics, conditions, loops, arrays, and some early class exercises. A few exercises are written in Persian. |
| `series_2` | `exercise_1` – `exercise_8` | Strings and reading input: repeating a string, comparing strings, login check, splitting by spaces, reading until an empty line, finding the oldest person, longest name and average birth year. |
| `series_3` | `01-ex` – `14-ex` | Classes and objects: `Whistle`, `DecreasingCounter`, `Debt`, `Song`, `Gauge`, `Agent` (`toString`), `Multiplier`, `Statistics`, `PaymentCard`, `Items`, `PersonalInformationCollection`, `TelevisionProgram`, `Book`. |
| `series_4` | `01-ex` – `02-ex` | Reading files: print the contents of a file chosen by the user, and read a guest list from a file. |

**How I work through them:**

- I solve each exercise myself first, then compare with other approaches.
- I run the sample output from the exercise text and check that mine matches exactly.
- The exercise text is saved next to the solution, exactly as given.

---

## 2. Projects (`miniProject/`)

After I finish a topic, I ask for a project that uses it. Each project has a `README.md` with the goal and the steps, and I write the code myself.

| Project | Folder | Practices |
|---------|--------|-----------|
| Student Grade Manager: a menu-driven console app to add, list, search and remove students and show grade statistics | `project_1` | loops, conditionals, arrays, `ArrayList` |
| Text Analyzer: a menu-driven console app with counts, reverse and palindrome check, word frequency, find and replace | `project_2` | Strings, loops, conditionals, `ArrayList` |

**Workflow:**

1. Finish a topic in the exercises.
2. Get a project spec for that topic.
3. Create `miniProject/project_N/` and put the spec in its `README.md`.
4. Build it in `Main.java` (and extra classes if needed).
5. Get a review, fix the feedback.

**Next:** a project for classes and objects, covering `series_3`.

---

## Tech

- Java, plain `javac` / VS Code, no frameworks at this stage

## Goal

Build a solid foundation in Java and object-oriented programming, then move on to backend development.
