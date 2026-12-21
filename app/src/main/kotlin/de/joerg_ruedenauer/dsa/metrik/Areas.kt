package de.joerg_ruedenauer.dsa.metrik

/** Flächen; Basiseinheit: Rechtschritt bzw. Quadratmeter. */
class Areas : FactorMetric(
    listOf(
        // Menschlich
        listOf(
            u("Rechtspann", 0.04),
            u("Rechtschritt", 1.0),
            u("Platz", 625.0),
            u("Acker", 10000.0),
            u("Rechtmeile", 1000000.0),
            u("Land", 4000000.0),
            u("Morgan", 3000.0),
        ),
        // Irdisch
        listOf(
            u("Quadratmeter", 1.0),
            u("Ar", 100.0),
            u("Hektar", 10000.0),
            u("Quadratkilometer", 1000000.0),
            u("Quadratzentimeter", 0.0001),
        ),
    )
)
