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
- `assets/` — Bundled core unit assets (`assets/units/`) from **Rusted Warfare 1.15**, used as the fallback `--core-assets` directory.
- `test/com/corrodinggames/rts/validator/ValidatorSelfTest.java` — Self-contained pure-JDK regression suite covering valid mods, Workshop rules, INI errors, asset errors, and CLI exit codes.

## Build & Run

### Quick Wrapper Scripts (`rwmod-validator.bat` / `rwmod-validator.sh`)

Thin shortcuts that invoke Gradle's `validate` task. When invoked with no arguments (or double-clicked), they run `gradlew -q validate` directly with no parameters, which defaults the target mod to the parent directory (`..`) and uses the repository's bundled `assets/` (Rusted Warfare 1.15) as fallback core-assets.

> **Note:** When this repository is placed inside a mod directory and used to validate `..`, `assets/units/` is also scanned as a required part of loading, so `Units Loaded` includes a fixed baseline of Rusted Warfare 1.15 core units (`122` loaded units) on top of the mod's own units.

```powershell
# Windows (PowerShell / CMD, or drag-and-drop a .rwmod/folder onto rwmod-validator.bat)
.\rwmod-validator.bat "path\to\your\mod\folder"

# Validate the parent directory (..\) using Gradle's no-arg defaults
.\rwmod-validator.bat
```

```bash
# Linux / macOS / Git Bash
./rwmod-validator.sh "/path/to/my_mod.rwmod"

# Validate the parent directory (../) using Gradle's no-arg defaults
./rwmod-validator.sh
```

For extra flags (`-PcoreAssets`, `-PcoreUnits`, `-PgameVersion`, `-PstrictWorkshop`, `-Pjson`, `-Pverbose`), invoke `./gradlew` / `.\gradlew.bat` directly as shown below.

### Gradle (Recommended)

Validate a `.rwmod` archive or mod root directory (`-Pmod` or `-Ptarget`, defaulting to `..` when omitted). Gradle compiles automatically and resolves `--core-assets` in order: `-PcoreAssets`, `RW_CORE_ASSETS`, walking up ancestor directories for `assets/units`, and finally the repository's bundled `assets/` directory (Rusted Warfare 1.15):

```powershell
# Validate parent directory (..\) with bundled assets/ fallback:
.\gradlew.bat -q validate

# Or specify a custom mod path:
.\gradlew.bat -q validate -Pmod="path\to\your\mod\folder"
```

Optional properties for `validate`:
- `-PcoreAssets="<dir>"` — Override extracted game `assets/` directory
- `-PcoreUnits="<dir>"` — Override extracted game `units/` directory directly
- `-PgameVersion="1.15"` — Simulated RW version for `[mod]minVersion` checks
- `-PstrictWorkshop=true` — Require root `mod-info.txt` and `[mod]title`
- `-Pjson=true` — Emit structured JSON report
- `-Pverbose=true` — Include detailed internal loader logs

Build an executable JAR (`build/libs/rwmod-validator-1.0.0.jar`) and run it directly:

```powershell
.\gradlew.bat jar
java -Xmx512m -jar build\libs\rwmod-validator-1.0.0.jar --core-assets "path\to\Rusted Warfare\assets" "path\to\your\mod\folder"
```

### Manual `javac` / `java`

```bash
mkdir -p out
find src -name "*.java" | sort > sources.txt
javac -J-Xmx768m -encoding UTF-8 -nowarn -d out @sources.txt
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

With Gradle:

```powershell
.\gradlew.bat check
# Or include real game core-assets tests:
.\gradlew.bat check -PcoreAssets="path\to\Rusted Warfare\assets"
```

Or manually with `javac`:

```bash
mkdir -p out test_out
javac -J-Xmx768m -encoding UTF-8 -nowarn -d out $(find src -name "*.java")
javac -encoding UTF-8 -cp out -d test_out test/com/corrodinggames/rts/validator/ValidatorSelfTest.java
java -Xmx512m -cp out:test_out com.corrodinggames.rts.validator.ValidatorSelfTest [optional-core-assets-dir]
```
