# DSA Metrik

Kleine Android-App (2012) für das Pen-&-Paper-Rollenspiel „Das Schwarze Auge" (DSA): rechnet aventurische Maßeinheiten in metrische um und zurück – Längen, Flächen, Volumen, Gewichte, Zeiten und Geldwerte (Münzen).

## Stand der Technik (alt!)
- Sprache: **Java** (kein Kotlin), Package-Basis `de.joerg_ruedenauer.dsa.metrik`, Manifest-Package `de.joerg_ruedenauer.dsasuite.metrik` (daher `import de.joerg_ruedenauer.dsasuite.metrik.R`)
- Projekttyp: **Eclipse/ADT-Projekt** (`.project`, `.classpath`, `project.properties`, `target=android-15`), **kein Gradle-Build**
- minSdk 7, targetSdk 14, Version 0.3 (versionCode 3)
- Keine externen Bibliotheken
- Zum Weiterentwickeln in Android Studio muss das Projekt migriert werden (File → New → Import Project bzw. manuell `build.gradle` anlegen, `src/main/java` und `src/main/res` herstellen, AGP/compileSdk aktualisieren, Manifest-`package` → `namespace`).

## Struktur
- `src/de/joerg_ruedenauer/dsa/metrik/`
  - `MainActivity` – komplette UI-Logik (Spinner, Eingabefelder, Umschalten zwischen den Metriken, Info-Dialog)
  - `IMetric` – gemeinsames Interface der Umrechnungen
  - `Lengths`, `Areas`, `Volumes`, `Weights`, `Times`, `Moneys` – je eine Umrechnungsklasse
- `res/` – Layouts (`layout`, `-land`, `-xlarge`, `-v14`-Varianten), Icons (`drawable-*`), Strings/Arrays in `res/values`
- `output/` – Screenshots (APKs sind ignoriert); `DSAMetrik_Icon.png` – Haupt-Icon
- `lint.xml`, `proguard.cfg` – Lint- bzw. ProGuard-Konfiguration

## Wichtige Hinweise
- Generierte Verzeichnisse `bin/` und `gen/` (u. a. `R.java`) sowie APKs sind nicht im Repo.
- Ein Signing-Key liegt nicht im Projekt; Keystores sind per `.gitignore` ausgeschlossen. Keine Schlüssel oder Passwörter einchecken.
- Das Repo wurde aus einem Altbestand ohne Versionsverwaltung erstellt; die Historie beginnt mit dem initialen Commit.
- UI-Texte und Domänenbegriffe sind Deutsch; beibehalten.

## Build & Test
- Aktuell kein automatisierter Build im Repo. Nach Migration nach Gradle: `./gradlew assembleDebug`, `./gradlew lint`.
- Keine Tests vorhanden. Die Umrechnungsklassen sind reine Logik und gut mit JUnit testbar.
