# Implementation notes

- The tape has a fixed size equal to the step-limit argument. Execution performs
  at most `steps - 1` transitions, and head movement must stay within the tape.
- Cell 0 starts as `b`; other cells beyond the input keep Java's default null character.
- There are no explicit accept/reject states in this version. Reaching the step
  budget produces the message "Machine halted properly within the maximum number
  of transitions." A missing rule produces "Halted Improperly". These messages
  describe the program's stopping conditions, rather than acceptance or rejection.
