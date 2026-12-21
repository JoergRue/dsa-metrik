package de.joerg_ruedenauer.dsa.metrik

/** Volumen; Basiseinheit: Kubikzentimeter. */
class Volumes : FactorMetric(
    listOf(
        // Menschlich
        listOf(
            u("Flux", 8.0),
            u("Hohlfinger", 8.0),
            u("Schank", 200.0),
            u("Maß", 800.0),
            u("Urn", 8000.0),
            u("Hohlspann", 8000.0),
            u("Fass", 80000.0),
            u("Ox", 960000.0),
            u("Raumschritt", 1000000.0),
        ),
        // Zwergisch
        listOf(
            u("Baroscht", 800.0),
            u("Baroschtrom", 60800.0),
        ),
        // Irdisch
        listOf(
            u("Liter", 1000.0),
            u("Kubikzentimeter", 1.0),
            u("Kubikmeter", 1000000.0),
            u("Milliliter", 1.0),
            u("Ster", 1000000.0),
        ),
    )
)
