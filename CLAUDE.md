# DSA Metrik

Kleine Android-App (ursprünglich 2012) für das Pen-&-Paper-Rollenspiel „Das Schwarze Auge" (DSA): rechnet aventurische Maßeinheiten in metrische um und zurück – Längen, Flächen, Volumen, Gewichte, Zeiten und Geldwerte (Münzen).

## Technik
- Sprache: **Kotlin**; Gradle (Kotlin DSL) mit Version Catalog `gradle/libs.versions.toml`
- Gradle-Wrapper 9.9.4, Android-Gradle-Plugin 9.5.x mit eingebauter Kotlin-Unterstützung (kein separates Kotlin-Plugin)
- `compileSdk`/`targetSdk` 37, `minSdk` 23, Java/JVM-Ziel 17
- Keine Laufzeit-Bibliotheken (reines Android-Framework, `android.app.Activity`, kein AndroidX); Tests mit JUnit 4
- `namespace` und `applicationId`: `de.joerg_ruedenauer.dsasuite.metrik` (daher `import de.joerg_ruedenauer.dsasuite.metrik.R`); Kotlin-Package: `de.joerg_ruedenauer.dsa.metrik`

## Struktur
- `app/src/main/kotlin/de/joerg_ruedenauer/dsa/metrik/`
  - `MainActivity` – komplette UI-Logik (Spinner, Eingabefeld, Umschalten zwischen den Metriken, Info-Dialog, Edge-to-Edge-Insets)
  - `IMetric.kt` – Interface `IMetric`, Basisklasse `FactorMetric`, `MeasureUnit` und Helfer `u(name, faktor)`
  - `Lengths`, `Areas`, `Volumes`, `Weights`, `Times`, `Moneys` – Einheitentabellen je Metrik (Kategorie → Liste von Einheiten mit Faktor zur Basiseinheit)
- `app/src/main/res/` – Layouts (`layout`, `-land`, `-xlarge`, `-xlarge-land`), Grafiken (`drawable-*`), Strings und Kategorie-Arrays in `values/strings.xml`
- Launcher-Icon (Abakus auf Messraster): Adaptive Icon `mipmap-anydpi-v26/ic_launcher.xml` mit Vektor-Ebenen `drawable-v26/ic_launcher_{background,foreground,monochrome}.xml` (Monochrom = Themed Icon ab Android 13), PNG-Fallback `mipmap-*/ic_launcher.png` für Android 6–7
  - Alles wird von `tools/icon/gen_icons.py` erzeugt: `python3 tools/icon/gen_icons.py app/src/main/res tools/icon` schreibt die drei Ebenen und die Vorlagen `tools/icon/ic_launcher_legacy.xml` (48 dp) und `ic_launcher_playstore.xml` (512 dp). Die PNGs (`mipmap-*`, `DSAMetrik_Icon.png`) entstehen aus diesen Vorlagen (z. B. Vektor-Rasterung des Android-Gradle-Plugins in einem Hilfsprojekt mit `minSdk < 21`, oder Image Asset Studio); nach Änderungen am Skript neu erzeugen. Die Icon-Dateien nicht von Hand bearbeiten.
  - Ebenen liegen in `drawable-v26`, weil sie nur das Adaptive Icon nutzt (Gradienten brauchen API 24). Abakus innerhalb der sicheren Zone (Radius 33 um die Mitte des 108er-Rasters) halten.
- `app/src/test/kotlin/…/MetricsTest.kt` – Unit-Tests der Umrechnungen
- `docs/datenschutzerklaerung.md` – Datenschutzerklärung (für den Play Store); bei Änderungen an Berechtigungen, Netzwerkzugriff, gespeicherten Daten oder `allowBackup` mitpflegen
- `app/lint.xml` – Lint-Konfiguration; `output/` – Screenshots; `DSAMetrik_Icon.png` – Store-Icon

## Build & Test
JDK: Das System-Java ist nur eine JRE (kein `javac`). Auf der Kommandozeile das JDK von Android Studio verwenden:
```bash
export JAVA_HOME=/snap/android-studio/current/jbr
```
- `./gradlew assembleDebug` – Debug-APK
- `./gradlew testDebugUnitTest` – Unit-Tests
- `./gradlew lintDebug` – Lint (Bericht: `app/build/reports/lint-results-debug.html`)
- `local.properties` (`sdk.dir=…`) ist lokal und nicht im Repo.

## Wichtige Hinweise
- Reihenfolge der Kategorien in den Metrik-Klassen muss zu den `*Cats`-Arrays in `strings.xml` passen (abgesichert durch `MetricsTest`).
- Die *_VIEW-Indizes in `MainActivity` gehören zusammen mit `TITLE_IDS`, `CAT_IDS` und `metrics`; zuletzt gewählte Ansicht wird in den Preferences (`LastView`) gespeichert.
- Ab Android 15 läuft die App immer edge-to-edge; die Framework-ActionBar überlagert den Inhalt. `applySystemBarInsets()` gibt der Wurzel-View die Insets als Padding; nicht entfernen.
- Kein Signing-Key im Repo; Keystores und `keystore.properties` sind per `.gitignore` ausgeschlossen. Keine Schlüssel oder Passwörter einchecken. Release-Signing: lokal `dsa_keystore.p12` (PKCS12, Alias `ares`, derselbe Schlüssel wie die Play-Store-Version; aus dem alten JKS `dsa_keystore` des Ares-Projekts übernommen, 1024-Bit-RSA) im Projektroot plus `keystore.properties` mit den Passwörtern (Format siehe Kommentar in `app/build.gradle.kts`); ohne diese Datei bleibt der Release-Build unsigniert. Passwörter trägt nur der User ein.
- Release für Google Play: `versionCode` erhöhen, `./gradlew bundleRelease assembleRelease` (AAB unter `app/build/outputs/bundle/release/`, APK unter `app/build/outputs/apk/release/`), Tag `v<versionName>`.
- Die Lint-Warnungen (vor allem `RtlHardcoded` in den Layouts) stammen aus den alten Layouts und sind bekannt.
- UI-Texte und Domänenbegriffe sind Deutsch; beibehalten.
