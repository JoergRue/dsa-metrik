package de.joerg_ruedenauer.dsa.metrik

/**
 * Währungen; Basiseinheit: mittelreichischer Silbertaler.
 * Mit * markierte Münzen sind historisch oder selten.
 */
class Moneys : FactorMetric(
    listOf(
        // Mittelreich
        listOf(
            u("Kreuzer", 0.01),
            u("Heller", 0.1),
            u("Silbertaler", 1.0),
            u("Dukaten", 10.0),
            u("Balihoer Rad*", 100.0),
            u("Puniner Dublone*", 8.0),
            u("Nickel*", 0.02),
            u("Eslamo*", 100.0),
        ),
        // Al'Anfa
        listOf(
            u("Dirham", 0.01),
            u("Kleiner Oreal", 0.5),
            u("Oreal / Schilling", 1.0),
            u("Dublone", 20.0),
        ),
        // Aranien
        listOf(
            u("Rosenkreuzer", 0.01),
            u("Hallah", 0.1),
            u("Schekel", 1.0),
            u("Dinar", 10.0),
        ),
        // Brabak
        listOf(
            u("Kreuzer", 0.01),
            u("Krone", 10.0),
            u("Krone (außerhalb)", 5.0),
        ),
        // Bornland
        listOf(
            u("Deut", 0.1),
            u("Groschen", 1.0),
            u("Batzen", 10.0),
        ),
        // Kalifat
        listOf(
            u("Muwlat", 0.05),
            u("Zechine", 2.0),
            u("Marawedi", 20.0),
            u("Shekel*", 0.05),
            u("Denar*", 2.0),
            u("Piaster*", 20.0),
        ),
        // Schwarze Lande
        listOf(
            u("Gulden", 5.0),
            u("Splitter", 0.14),
            u("Zholvari", 1.0),
            u("Borbaradstaler", 7.0),
        ),
        // Horasreich
        listOf(
            u("Kusliker Rad", 200.0),
            u("Krone*", 10.0),
            u("Zehnt*", 1.0),
            u("Schilling*", 0.1),
            u("Silberdukat*", 5.0),
        ),
        // Zwerge
        listOf(
            u("Atebrox", 0.2),
            u("Arganbrox", 2.0),
            u("Auromox", 12.0),
        ),
        // Mengbilla
        listOf(
            u("Ikossar", 0.05),
            u("Tesar", 0.25),
            u("Telar", 1.0),
            u("Dekat", 10.0),
            u("Unze*", 10.0),
        ),
        // Weitere
        listOf(
            u("Nostrische Krone", 5.0),
            u("Andertaler", 5.0),
            u("Amazonenkrone", 12.0),
            u("Piaster", 50.0),
            u("Alastren", 5000.0),
            u("Gulden (Paavi)", 5.0),
            u("Chorhoper Heller", 0.1),
            u("Syllaner Taler", 1.0),
        ),
    )
)
