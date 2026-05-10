# MDPrefix

Minecraft/Paper plugin for managing prefixes and related commands on a Paper server.

## Preview
No screenshots are currently stored in this repository.

## Stack
- Java 17
- Gradle
- Paperweight userdev
- Paper/Spigot 1.20.1

## Commands
- `/mdprefix`
- `/mdprefixs`
- `/mdprefixah`

## Dependencies
- PlaceholderAPI (soft dependency)
- Additional local jars from `libs/`

## Build
```bash
gradlew build
```

## Notes Before Publishing
- `settings.gradle` still uses the old project name `BossFightMD`; that should be corrected later.
- If `libs/` contains third-party binaries, document them or replace them with repository dependencies.
