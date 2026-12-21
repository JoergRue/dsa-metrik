package de.joerg_ruedenauer.dsa.metrik

/** Gewichte; Basiseinheit: Skrupel bzw. Gramm. */
class Weights : FactorMetric(
    listOf(
        // Menschlich
        listOf(
            u("Gran", 0.04),
            u("Karat", 0.2),
            u("Skrupel", 1.0),
            u("Unze", 25.0),
            u("Stein", 1000.0),
            u("Sack", 100000.0),
            u("Quader", 1000000.0),
        ),
        // Zwergisch
        listOf(
            u("Brox", 10.0),
            u("Boruk", 125.0),
            u("Brok", 6500.0),
        ),
        // Irdisch
        listOf(
            u("Zentner", 50000.0),
            u("Tonne", 1000000.0),
            u("Kilogramm", 1000.0),
            u("Gramm", 1.0),
            u("Pfund", 500.0),
            u("Milligramm", 0.001),
        ),
    )
)
