package de.joerg_ruedenauer.dsa.metrik

/** Längen; Basiseinheit: Schritt bzw. Meter (1 Schritt = 1 m). */
class Lengths : FactorMetric(
    listOf(
        // Menschlich
        listOf(
            u("Halbfinger", 0.01),
            u("Finger", 0.02),
            u("Spann", 0.2),
            u("Kaiserarm", 0.8),
            u("Schritt", 1.0),
            u("Lot", 10.0),
            u("Meile", 1000.0),
            u("Tagesreise", 12000.0),
            u("Baryd", 15000.0),
        ),
        // Zwergisch
        listOf(
            u("Rim", 0.004),
            u("Drom", 0.28),
            u("Drumod", 1.7),
            u("Drasch", 6.7),
            u("Dumad", 74.0),
            u("Dorgrosch", 1180.0),
            u("Pakasch", 25000.0),
        ),
        // Irdisch
        listOf(
            u("Meter", 1.0),
            u("Kilometer", 1000.0),
            u("Zentimeter", 0.01),
            u("Millimeter", 0.001),
            u("Zoll", 0.0254),
            u("Fuß", 0.3048),
            u("Schritt", 0.9144),
            // Im Java-Original stand versehentlich "1609,344" (zwei Werte statt 1609.344).
            u("Meile", 1609.344),
        ),
    )
)
