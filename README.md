# Turing Machine Simulator

A Java program that reads transition rules from a file and simulates changes
to a Turing machine's state, tape, and head position over a limited number of steps.

Built in 2024.

## How it works

- Loads transition rules into a hash table keyed by state and tape symbol.
- Reads the initial tape contents from a text file.
- Starts in state `q1` with the head at index 1.
- Updates the state, writes a symbol, and moves the head for each matching rule.
- Writes the execution status to an output file.

## Build and run

Requires JDK 8 or newer.

```sh
javac -d build src/TuringMachine.java
java -cp build TuringMachine examples/transitions.txt examples/tape.txt build/result.txt 10
```

The four arguments are the transition file, tape input file, output file, and
step limit. The limit also determines the allocated tape size.

## Transition format

Each line contains five whitespace-separated fields:

```text
current_state read_symbol next_state write_symbol direction
```

For example:

```text
q1 1 q1 1 S
```

This rule keeps the machine in `q1`, writes `1`, and leaves the head in place.
Use `L` to move left and `R` to move right.

Choose a tape size larger than the input and keep head movements within its
bounds. See [implementation notes](SOURCE_NOTES.md) for how stopping conditions
and output messages are handled.

## Sample result

The included stay-in-place rule runs until the step budget is reached and
writes this message to `build/result.txt`:

```text
Machine halted properly within the maximum number of transitions.
```

The message reports the step-budget stopping condition used by this version.
