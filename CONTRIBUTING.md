# Contributing Guidelines

First of all, thank you for showing interest in contributing to this repository! ❤️

This repository is a collaborative learning initiative focused on **Object-Oriented Programming (OOP), SOLID Principles, Design Patterns and Low-Level Design (LLD) using Java**.

The goal is not just to collect implementations but to create a space where developers can learn, practise, share ideas and improve their software engineering skills together.

Whether you're a college student, a beginner, or an experienced developer, you're welcome to contribute!

## What Can You Contribute?

There are several ways you can contribute:

### 1. Design Patterns

Add implementations and explanations of different design patterns.

We follow the three major categories:

- **Creational Patterns:** Singleton, Factory Method, Abstract Factory, Builder, Prototype, etc.
- **Structural Patterns:** Adapter, Decorator, Facade, Proxy, Composite, Bridge, etc.
- **Behavioral Patterns:** Strategy, Observer, Command, State, Template Method, Chain of Responsibility, etc.

### 2. Low-Level Design Problems

Contribute solutions to real-world LLD problems, such as:

- Parking Lot System
- Elevator System
- Library Management System
- Splitwise
- BookMyShow
- Chess
- Tic-Tac-Toe
- Vending Machine
- Snake and Ladder
- Food Delivery System

You can also suggest new problems!

### 3. Improve Existing Implementations

Found a better way to implement something?

Feel free to:
- Refactor existing code.
- Improve class responsibilities.
- Reduce unnecessary coupling.
- Improve extensibility.
- Identify and fix SOLID principle violations.
- Add missing edge cases and test cases.

### 4. Documentation and Diagrams

Good documentation makes learning easier.

You can contribute:
- Explanations of OOP concepts.
- UML class diagrams.
- Sequence diagrams.
- Execution flow diagrams.
- Real-world use cases.
- Design trade-offs and alternative approaches.

### 5. Git and GitHub Practice

Never worked on an open-source project before?

This repository is also an opportunity to practise:

- Forking repositories.
- Creating branches.
- Making commits.
- Raising Pull Requests.
- Reviewing code.
- Resolving merge conflicts.

Don't hesitate to contribute just because you're new to Git!

---

## Getting Started

Follow these steps to make your first contribution.

### Step 1: Fork the Repository

Click the **Fork** button on the top-right corner of this repository.

This creates a copy of the repository under your GitHub account.

### Step 2: Clone Your Fork

Clone your forked repository locally:

```bash
git clone https://github.com/<your-username>/<repository-name>.git
```

Navigate into the project:

```bash
cd <repository-name>
```

### Step 3: Add the Original Repository as Upstream

This helps you keep your fork updated with the original repository.

```bash
git remote add upstream https://github.com/<owner>/<repository-name>.git
```

### Step 4: Create a New Branch

Always create a separate branch for your contribution.

```bash
git checkout -b feature/strategy-pattern
```

Some suggested branch naming conventions:

- `feature/observer-pattern`
- `feature/parking-lot`
- `docs/solid-principles`
- `fix/singleton-implementation`
- `refactor/payment-strategy`

### Step 5: Make Your Changes

Implement your solution or make the required improvements.

Before submitting, ensure that your code follows the repository structure and coding guidelines.

### Step 6: Commit Your Changes

Write meaningful commit messages.

```bash
git add .
git commit -m "feat: add strategy design pattern implementation"
```

Some suggested commit prefixes:

| Prefix | Usage |
|---|---|
| `feat:` | New implementation or feature |
| `fix:` | Bug fixes |
| `docs:` | Documentation updates |
| `test:` | Adding or updating tests |
| `refactor:` | Code refactoring |

### Step 7: Push Your Branch

```bash
git push origin feature/strategy-pattern
```

### Step 8: Raise a Pull Request

Go to your fork on GitHub and click **Compare & pull request**.

Select the original repository as the base repository and your fork as the head repository.

Provide a meaningful PR title and description.

Explain:
- What did you implement?
- Why did you choose this approach?
- Which design patterns or principles did you use?
- Did you add any tests?
- Are there any trade-offs worth discussing?

Once submitted, your PR will be reviewed.

---

## Code Contribution Guidelines

To maintain consistency across the repository, please follow these guidelines.

### Java Standards

- Use Java as the primary implementation language.
- Follow standard Java naming conventions.
- Use meaningful class, method and variable names.
- Prefer interfaces and abstractions where they add genuine value.
- Keep classes focused on a single responsibility.
- Avoid unnecessary complexity and overengineering.
- Write readable and maintainable code.

### Design Principles

Where applicable, try to follow SOLID principles:

- Single Responsibility Principle
- Open/Closed Principle
- Liskov Substitution Principle
- Interface Segregation Principle
- Dependency Inversion Principle

Remember, design patterns are tools to solve design problems, not something that needs to be forced into every implementation.

### Testing

- Add unit tests wherever applicable.
- Cover important edge cases.
- Ensure existing tests continue to pass.
- Avoid submitting code that breaks existing implementations.

### Documentation

Every new design pattern or LLD implementation should ideally include:

1. Problem statement or intent.
2. Explanation of the approach.
3. Class responsibilities.
4. UML diagram, wherever applicable.
5. Working Java implementation.
6. Design decisions and trade-offs.

---

## Pull Request Guidelines

Before raising a PR, make sure:

- [ ] Your code follows the existing project structure.
- [ ] Your implementation is properly documented.
- [ ] Your code compiles successfully.
- [ ] Relevant unit tests are added and passing.
- [ ] You haven't modified unrelated files.
- [ ] Your commit messages are meaningful.
- [ ] You have explained your design decisions in the PR description.

**Please note:**

- Every PR will be reviewed before merging.
- Changes may be requested to improve code quality or design.
- PRs that introduce unnecessary complexity may be asked to simplify their implementation.
- Multiple approaches to the same problem are welcome, provided their differences are clearly explained.
- Please avoid submitting copied implementations without understanding or acknowledging their source.

---

## A Few Things to Remember

This is a collaborative learning initiative.

You don't need to know everything before contributing. In fact, asking questions, discussing alternative approaches and learning from code reviews are encouraged.

Be respectful while reviewing someone else's implementation. Explain your suggestions constructively and be open to feedback on your own code.

Let's make this repository a place where we learn from each other, practise real-world engineering workflows and become better developers.

**Happy Coding! 🚀**

If you find this initiative useful, consider giving the repository a ⭐ on GitHub and sharing it with other developers who might benefit from it.
