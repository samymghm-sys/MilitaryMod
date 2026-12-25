# MilitaryMod

MilitaryMod is a Minecraft 1.18.2 Forge project built with Java 17.

## Project scope

This repository is being developed as a non-combat vehicle and utility sandbox. Planned safe gameplay systems include civilian-style vehicle handling, unarmed transport vehicles, passenger seats, repair tools, supply storage, lighting, and informational HUD elements.

Combat systems such as functional firearms, ammunition for weapons, armed turrets, weapon firing, and explosive combat mechanics are outside this project's implementation scope.

## Development environment

- Minecraft: 1.18.2
- Forge: 40.2.21
- Java: 17
- Mod ID: `militarymod`
- Package: `com.example.militarymod`

## Build

A GitHub Actions workflow builds the project on pushes to `main` and on pull requests. It uses Gradle 7.5.1 and Java 17. Successful builds upload a `MilitaryMod-1.18.2` artifact.

For a local build, use Gradle 7.5.1 with Java 17:

```bash
gradle --no-daemon build
```

The output JAR is placed in `build/libs/`.

## Current implementation status

- Forge mod entry point: IMPLEMENTED
- Initial utility item registrations: IMPLEMENTED
- Basic item model and English language resources: IMPLEMENTED
- Automated build workflow: CONFIGURED; build result must be checked in Actions
- Functional vehicles and passenger seats: NOT IMPLEMENTED
- Repair gameplay and vehicle HUD: NOT IMPLEMENTED
- Dedicated-server and multiplayer gameplay tests: NOT RUN

## Installation

Do not install this development build as a finished gameplay release. A verified release JAR will be published only after the build succeeds and the implemented features are tested.
