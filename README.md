# Turing Machine Simulator

A 2024 Java coursework project that loads a transition table, maintains a tape,
state, and head position, and writes a textual execution status to a file.

## Build and run

Requires JDK 8 or newer. From the repository root:

```sh
javac -d build src/TuringMachine.java
java -cp build TuringMachine examples/transitions.txt examples/tape.txt build/result.txt 10
```

Arguments: transition file, initial tape file, output file, and step/tape limit.
Each transition has five whitespace-separated fields:

```text
current_state read_symbol next_state write_symbol direction
q1 1 q1 1 S
```

The initial state is `q1`, and the head starts at index 1. `L` and `R` move the
head; other direction values leave it in place. The sample deliberately stays
on the same cell to demonstrate a bounded run without crossing the tape edge.

## Coursework limitations

The source is preserved as recovered. It allocates a fixed tape of the requested
size and executes at most `steps - 1` iterations. It does not implement explicit
accept/reject states or robust tape-boundary and argument validation. Only the
first tape cell is initialized to `b`; unused cells otherwise contain Java's
default null character.

The original output calls exhausting the iteration budget a "proper" halt,
and a missing transition an "improper" halt. These labels reflect the original
implementation; they are not a general definition of Turing-machine halting.
Use a limit larger than the input length and avoid head moves outside the tape.
See [source notes](SOURCE_NOTES.md) for provenance.
