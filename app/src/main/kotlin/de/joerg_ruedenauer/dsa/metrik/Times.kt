package de.joerg_ruedenauer.dsa.metrik

/** Zeiten; Basiseinheit: Sekunde. */
class Times : FactorMetric(
    listOf(
        // Aventurisch
        listOf(
            u("Praioslauf", 86400.0),
            u("Mond", 2592000.0),
            u("Götterlauf", 31536000.0),
        ),
        // Regeltechnisch
        listOf(
            u("Aktion", 1.5),
            u("Kampfrunde", 3.0),
            u("Spielrunde", 300.0),
            u("Zeiteinheit", 7200.0),
        ),
        // Irdisch
        listOf(
            u("Sekunde", 1.0),
            u("Minute", 60.0),
            u("Stunde", 3600.0),
            u("Tag", 86400.0),
            u("Woche", 604800.0),
            u("Monat", 2592000.0),
            u("Jahr", 31536000.0),
        ),
    )
)
