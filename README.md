# LLD Playground

Low-level design katas in Java — modeling real systems with clean, extensible object design (SOLID, design patterns, and clear separation of policy from mechanism).

Each folder is a self-contained problem: the domain model, the behavioral policies, and a `Main` driver you can run.

| Kata | Problem | Design highlights |
|---|---|---|
| **[elevator](./elevator)** | Multi-car elevator controller | Pluggable `MotionPolicy` & `PickPolicy` (e.g. `ClosestFirst`, `QueueBased`), `ServiceMode` / `AlarmMode` states, controller orchestrating cabins |
| **[snakes-and-ladders](./snakes-and-ladders)** | Snakes & Ladders game engine | Factory pattern (`GameFactory`, `PlayerFactory`), strategy-based `RuleChecker` (`Easy`/`Hard`), pluggable snake/ladder generators |
| **[ticket-booking](./ticket-booking)** | Ticket booking core | Booking flow model (WIP) |

## Why this repo

Interview LLD rounds and real codebases reward the same instincts: name the entities, isolate what changes behind interfaces, and keep the driver dumb. These are my worked solutions to that, kept in one place instead of scattered across throwaway repos.

## Running a kata

Each kata is plain Java with a `Main` entry point:

```bash
cd elevator
javac *.java && java Main
```

## Roadmap

- [ ] Flesh out `ticket-booking` (seat locking, concurrency, payment state machine)
- [ ] Add: parking lot, rate limiter (see [RateLimiter](https://github.com/LAVYA255/RateLimiter)), LRU cache
- [ ] Unit tests per kata
