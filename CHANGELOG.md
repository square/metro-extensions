# Change Log

## [Unreleased]

### Added

### Changed

### Deprecated

### Removed

### Fixed

### Security

### Other Notes & Contributions


## [0.0.17] - 2026-12-07

### Changed

- Built against Kotlin `2.5.0` and Metro `1.6.0`. The compiler plugin requires Kotlin `2.5` compilers; it no longer works with Kotlin `2.4.x`.

### Fixed

- Fix `NoClassDefFoundError: org/jetbrains/kotlin/fir/types/impl/ConeClassLikeTypeImpl` on Kotlin `2.5`, where the class moved to `fir.types`.
- Fix a `LineNumberMapper.markLineNumber` assertion failure in the Kotlin daemon when a `@ContributesMultibindingScoped` class has a constructor parameter with a non-null default value.

## [0.0.16] - 2026-11-24

### Changed

- Built against Kotlin `2.4.21`. The compiler plugin supports Kotlin `2.4.10` and `2.4.2x` compilers.
- `ContributesServiceFir`, `ContributesFeatureFlagFir`, `ContributesRobotFir`, and `DevelopmentAppComponentFir` take Metro's `CompatContext` as a constructor parameter.

### Fixed

- Fix `NoSuchMethodError` crashes on Kotlin `2.4.20` and newer caused by FIR API changes to `FirResolvedQualifier`, `FirProvidedDeclarationsForMetadataService`, and `KtFakeSourceElementKind.PluginGenerated`.
- Generated `@ContributesRobot` provider names now include the robot's qualified class identity, so robots with the same simple name in different packages no longer collide.
- `@ContributesService` no longer generates IR whose `ServiceCreator.create` and `KClass.java` calls keep an unsubstituted type parameter as their type, which Kotlin `2.4.20` and newer reject during IR validation.

## [0.0.15] - 2026-11-03

### Changed

- Built against Metro `1.5.0`, retaining Kotlin `2.4.10`.

### Fixed

- Generated scoped bindings, constructor and service providers, feature flag providers, and development graph factory methods are now serialized into Kotlin metadata. Downstream modules can discover these declarations with Metro's `omit-redundant-mirrors` optimization enabled.

## [0.0.14] - 2026-10-23

### Changed

- Built against Kotlin `2.4.10` (was `2.3.21` in `0.0.13`), for consumers on Kotlin `2.4.x`. Kotlin `2.3.x` consumers should stay on `0.0.13`. The AutoService compiler plugin returns to `0.1.5`, which is built for Kotlin `2.4.x`.

## [0.0.13] - 2026-10-22

### Added

- Support for Metro 1.4 contribution hints: the FIR generators implement `MetroContributionHintExtension`, so graphs discover `@ContributesRobot`, `@ContributesService`, `@ContributesMultibindingScoped`, `@ContributesFeatureFlag` and `@DevelopmentAppComponent` contributions again.

### Changed

- Upgraded Metro to `1.4.5`.
- Built against Kotlin `2.3.21` (was `2.4.0` in `0.0.12`). The Kotlin compiler plugin API is not binary compatible across these versions: a build made with Kotlin `2.4.0` fails on Kotlin `2.3.21` with `NoSuchFieldError: CompilerConfigurationKey.Companion`. This release therefore targets Kotlin `2.3.x` consumers; Kotlin `2.4.x` consumers need a release built on Kotlin `2.4.x`.

## [0.0.12] - 2026-06-11

### Added

- Support for Kotlin `2.4.0`.

## [0.0.11] - 2026-05-14

### Changed

- Upgraded Metro to `1.1.1`.

### Fixed

- Fixed several bugs from the previous releases.

## [0.0.10] - 2026-05-13

### Fixed

- Fixed `@ContributesService` fake replacement providers failing to resolve constructor parameters whose types are function types or owner-nested classes.

## [0.0.9] - 2026-05-12

### Changed

- `@ContributesRobot` no longer requires `@Inject`; non-injectable robot classes now get a generated `@Provides` constructor provider, while existing `@Inject` robots keep using Metro's normal injection path.
- `@ContributesFeatureFlag` and `@ContributesDynamicConfigurationFlag` now generate `@BindingContainer` objects instead of interfaces for their `@Provides @IntoSet` bindings.
- `@ContributesService` now generates `@BindingContainer` objects instead of interfaces for its service provider bindings.
- `@ContributesService` fake services no longer require `@Inject`; non-injectable fake services now get a generated `@Provides` constructor provider, while `@Inject` fake services keep using Metro's normal injection path.
- `@ContributesMultibindingScoped` no longer requires `@Inject`; non-injectable scoped classes now get a generated `@Provides` constructor provider, while `@Inject` scoped classes keep using Metro's normal injection path.
- `@ContributesMultibindingScoped` now annotates its generated contribution interface with `@BindingContainer` and emits constructor `@Provides` functions in the generated companion object.

## [0.0.8] - 2026-05-02

### Changed

- Use Metro's built-in `AppScope`, `ForScope`, and `SingleIn` annotations instead of local stubs.

## [0.0.7] - 2026-04-23

### Changed

- Upgrade Metro to `1.0.0-RC3` .
- Upgrade Kotlin to `2.3.21` .

## [0.0.6] - 2026-04-05

### Changed

- Upgrade Metro to `0.13.0` and adapt to Metro's updated compiler extension SPI.

## [0.0.5] - 2026-03-25

### Changed

- Upgrade Metro to 0.12.0.

### Fixed

- Fixed `@ContributesService` fake replacements so the generated fake/real switcher keeps both branches lazy and does not instantiate the fake service when `@FakeMode` is false.

## [0.0.4] - 2026-03-18

### Fixed

- Fix scope resolution failing when the scope class is in the same package as the annotated class but a different module.


## [0.0.3] - 2026-03-16

### Changed

- Upgraded Kotlin to `2.3.20`.


## [0.0.2] - 2026-03-16

### Added

- Support for `@ContributesFeatureFlag`.
- Support for `@ContributesService`.
- Experimental support for `@DevelopmentAppComponent`.
- A DSL to determine what release builds are to change the shape of generated code.

### Fixed

- Many bugfixes in existing generators.


## [0.0.1] - 2026-02-23

- Initial release.
- This version is compatible with Metro `0.10.4` and above.

### Added

- Support for `@ContributesMultibindingScoped`.
- Support for `@ContributesRobot`.


[Unreleased]: https://github.com/square/metro-extensions/compare/0.0.17...HEAD
[0.0.17]: https://github.com/square/metro-extensions/compare/0.0.17
[0.0.16]: https://github.com/square/metro-extensions/compare/0.0.16
[0.0.15]: https://github.com/square/metro-extensions/compare/0.0.15
[0.0.14]: https://github.com/square/metro-extensions/compare/0.0.14
[0.0.13]: https://github.com/square/metro-extensions/compare/0.0.13
[0.0.12]: https://github.com/square/metro-extensions/compare/0.0.12
[0.0.11]: https://github.com/square/metro-extensions/compare/0.0.11
[0.0.10]: https://github.com/square/metro-extensions/compare/0.0.10
[0.0.9]: https://github.com/square/metro-extensions/compare/0.0.9
[0.0.8]: https://github.com/square/metro-extensions/compare/0.0.8
[0.0.7]: https://github.com/square/metro-extensions/compare/0.0.7
[0.0.6]: https://github.com/square/metro-extensions/compare/0.0.6
[0.0.5]: https://github.com/square/metro-extensions/compare/0.0.5
[0.0.4]: https://github.com/square/metro-extensions/compare/0.0.4
[0.0.3]: https://github.com/square/metro-extensions/compare/0.0.3
[0.0.2]: https://github.com/square/metro-extensions/compare/0.0.2
[0.0.1]: https://github.com/square/metro-extensions/compare/0.0.1
