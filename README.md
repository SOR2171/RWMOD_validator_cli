# RWMOD Validator (`rwmod-validator`)

Standalone pure-JDK mod loader and specification validator extracted from **Rusted Warfare 1.15** (`com.corrodinggames.rts.*`), with no Android SDK, OpenGL/LWJGL, UI, or Steamworks runtime dependencies.

## Features

- **Container & Package Validation**: Supports `.rwmod` archives, `.zip` archives (with naming compliance warning), and unpacked mod folders; rejects directories falsely named `*.rwmod`/`*.zip`, corrupt/empty archives, and nested `mod-info.txt` wrappers (with nested-folder detection hints).
- **`mod-info.txt` & Distribution Checks**: Validates `[mod]title`, `[mod]description`, `[mod]minVersion` against the target RW game version (`--game-version`), `[mod]thumbnail` existence and image readability (`javax.imageio.ImageIO`), and `[music]sourceFolder` / `.ogg` track presence. Supports `--strict-workshop` for release/Workshop compliance.
- **INI Preprocessing & Inheritance**: Runs the extracted RW preprocessor including `all-units.template`, `copyFrom` (`CORE:` / `ROOT:` / relative + depth/loop protection + `..` traversal rejection), `@copyFromSection`, `@global`, `@define`, `${VAR}` evaluation, and `@memory`.
- **Full Unit & Cross-Reference Validation**: Runs unused/unknown INI key detection (`ab.b()`), repeated key / malformed line checks (`strictLevel`), `LogicBoolean` parsing & type checks, projectile/turret/effect/decal/resource/action checks, `stripIndex` effect strip lookup, sprite/sound asset loading & readability, and cross-unit reference resolution (`convertTo`, `builtFrom`, `canBuild`, `overrideAndReplace`).
- **Pure-JDK CLI & Java API**: Supports human-readable reports and structured `--json` output with clean process exit codes.

## Project Structure

- `src/com/corrodinggames/rts/validator/` — Standalone public API & CLI (`Main`, `RwModValidator`, `ValidationOptions`, `ValidationReport`).
- `src/com/corrodinggames/rts/gameFramework/` & `src/com/corrodinggames/rts/game/` — Extracted mod-loading, INI parsing, `LogicBoolean`, and unit validation classes alongside pure-JDK replacements/stubs for non-validation subsystems.
  - Note: Subpackages that collided with same-named classes under Java JLS 7.1 were suffixed with `_` (for example `gameFramework.f_`, `gameFramework.j_`, `game.units.custom.a_`, `b_`, `c_`, `d_`, `e_`, `f_`).
- `test/com/corrodinggames/rts/validator/ValidatorSelfTest.java` — Self-contained pure-JDK regression suite covering valid mods, Workshop rules, INI errors, asset errors, and CLI exit codes.

## Build & Run

From the `rwmod-validator/` directory:

```bash
mkdir -p out
find src -name "*.java" | sort > sources.txt
javac -J-Xmx768m -encoding UTF-8 -nowarn -d out @sources.txt
```

Validate one or more `.rwmod` archives or mod directories:

```bash
java -Xmx512m -cp out com.corrodinggames.rts.validator.Main [options] <mod-path...>
```

### CLI Options

| Option | Description |
| --- | --- |
| `--core-assets <dir>` | Path to extracted Rusted Warfare `assets/` directory containing `units/` (needed for mods referencing `CORE:` or vanilla units) |
| `--core-units <dir>` | Direct path to extracted Rusted Warfare `units/` directory |
| `--game-version <ver>` | Simulated RW version for `[mod]minVersion` checks (default: `1.15`) |
| `--strict-workshop` | Require root `mod-info.txt` and non-empty `[mod]title` |
| `--json` | Emit structured JSON report (`ValidationReport`) |
| `-v`, `--verbose` | Include detailed internal loader logs |
| `-h`, `--help` | Show CLI usage |

### Exit Codes

- `0` — All validated targets passed
- `1` — One or more targets failed validation (or target does not exist)
- `2` — Invalid CLI flags/arguments

### Java API Example

```java
ValidationOptions options = new ValidationOptions()
    .setCoreAssetsDir(new File("/path/to/extracted/assets"))
    .setGameVersion("1.15")
    .setStrictWorkshop(true);

ValidationReport report = RwModValidator.validate(new File("/path/to/my_mod.rwmod"), options);
if (!report.isValid()) {
    System.err.println(report.toHumanString(false));
}
```

## Running Tests

```bash
mkdir -p out test_out
javac -J-Xmx768m -encoding UTF-8 -nowarn -d out $(find src -name "*.java")
javac -encoding UTF-8 -cp out -d test_out test/com/corrodinggames/rts/validator/ValidatorSelfTest.java
java -Xmx512m -cp out:test_out com.corrodinggames.rts.validator.ValidatorSelfTest [optional-core-assets-dir]
```
