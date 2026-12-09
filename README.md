# Java Learning Journey

My main repository for learning Java: university-level exercises from the **Helsinki Java Programming MOOC**, plus hands-on projects built after each major topic.

The repository has two sections:

1. **Exercises**: the Helsinki MOOC exercises, solved in order.
2. **Projects**: small projects I build after finishing a topic (for example arrays or classes), each one reviewed like a code review at work.

---

## Repository structure

```
.
├── README.md
├── exercises/
│   ├── 01-<exercise-name>/
│   │   ├── README.md        # the exercise text
│   │   └── src/             # my solution
│   ├── 02-<exercise-name>/
│   └── ...
└── projects/
    ├── <project-name>/
    │   ├── README.md        # goal, requirements, status
    │   └── src/
    └── ...
```

---

## 1. Exercises

The exercises are taken from the Helsinki MOOC and solved **in the original order**. They are well designed: each one is small, focused on one idea, and builds on the previous ones.

**Rules I follow:**

- One folder per exercise, numbered in the order I solve them.
- The exercise text is saved as `README.md` inside its folder, exactly as given.
- The solution goes in `src/`.
- I solve the exercise myself first and only then compare with other approaches.
- I run the sample output from the exercise text and check that mine matches exactly.

### Progress

| # | Exercise | Status |
|---|----------|--------|
| 01 | Searching from an array | ☐ |
| 02 | Sum of an array | ☐ |
| 03 | Printing an array | ☐ |
| 04 | Printing stars | ☐ |
| ... | ... | ... |

Status: ☐ not started, ◐ in progress, ☑ done.

---

## 2. Projects

After I finish a topic (for example **arrays** or **classes**), I ask for a project that uses it. The project is defined as a short spec: goal, requirements, example input and output. I write it myself, then it gets reviewed the way a senior developer would review a pull request.

**Workflow:**

1. Finish a topic in the exercises.
2. Get a project spec for that topic.
3. Create `projects/<project-name>/` and write the spec into its `README.md`.
4. Build it in `src/`.
5. Get a review, fix the feedback, and mark it done below.

### Project list

| Project | Topic it practices | Status |
|---------|--------------------|--------|
| *(first project goes here)* | | ☐ |

---

## Tech

- Java (JDK version of my setup)
- Plain `javac` / IDE, no frameworks at this stage

## Goal

Build a solid foundation in Java and object-oriented programming, then move on to backend development.
