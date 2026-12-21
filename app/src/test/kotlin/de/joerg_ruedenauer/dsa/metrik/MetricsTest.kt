package de.joerg_ruedenauer.dsa.metrik

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Test

class MetricsTest {

    private val delta = 1e-9

    @Test
    fun lengths_schrittIsOneMeter() {
        // Menschlich/Schritt (0/4) -> Irdisch/Meter (2/0)
        assertEquals(1.0, Lengths().getConvertedValue(0, 4, 2, 0, 1.0), delta)
    }

    @Test
    fun lengths_mileUsesCorrectFactor() {
        // Irdisch/Meile (2/7) -> Irdisch/Meter (2/0); im Java-Original war der Faktor 1609 statt 1609.344
        assertEquals(1609.344, Lengths().getConvertedValue(2, 7, 2, 0, 1.0), delta)
    }

    @Test
    fun lengths_dwarvenToHuman() {
        // Zwergisch/Drasch (1/3) -> Menschlich/Spann (0/2): 6.7 / 0.2
        assertEquals(33.5, Lengths().getConvertedValue(1, 3, 0, 2, 1.0), delta)
    }

    @Test
    fun weights_steinIsOneKilogram() {
        // Menschlich/Stein (0/4) -> Irdisch/Kilogramm (2/2)
        assertEquals(1.0, Weights().getConvertedValue(0, 4, 2, 2, 1.0), delta)
    }

    @Test
    fun moneys_dukatenIsTenSilbertaler() {
        assertEquals(10.0, Moneys().getConvertedValue(0, 3, 0, 2, 1.0), delta)
    }

    @Test
    fun moneys_crossRegion() {
        // Al'Anfa/Dublone (1/3) -> Mittelreich/Dukaten (0/3): 20 / 10
        assertEquals(2.0, Moneys().getConvertedValue(1, 3, 0, 3, 1.0), delta)
    }

    @Test
    fun times_goetterlaufIsYear() {
        assertEquals(1.0, Times().getConvertedValue(0, 2, 2, 6, 1.0), delta)
    }

    @Test
    fun times_spielrundeInKampfrunden() {
        assertEquals(100.0, Times().getConvertedValue(1, 2, 1, 1, 1.0), delta)
    }

    @Test
    fun areas_ackerIsHektar() {
        assertEquals(1.0, Areas().getConvertedValue(0, 3, 1, 2, 1.0), delta)
    }

    @Test
    fun volumes_raumschrittIsCubicMeter() {
        assertEquals(1.0, Volumes().getConvertedValue(0, 8, 2, 2, 1.0), delta)
    }

    @Test
    fun conversionIsLinearAndReversible() {
        val metric = Weights()
        val forward = metric.getConvertedValue(1, 2, 2, 4, 3.0)
        assertEquals(3.0, metric.getConvertedValue(2, 4, 1, 2, forward), delta)
    }

    @Test
    fun names_keepUmlauts() {
        assertArrayEquals(arrayOf("Praioslauf", "Mond", "Götterlauf"), Times().getNames(0))
        assertEquals("Fuß", Lengths().getNames(2)[5])
        assertEquals("Maß", Volumes().getNames(0)[3])
    }

    @Test
    fun categoryCountsMatchCategoryArrays() {
        // Anzahl der Einträge in res/values/strings.xml (lengthCats, weightCats, ...)
        assertEquals(3, Lengths().categoryCount)
        assertEquals(3, Weights().categoryCount)
        assertEquals(11, Moneys().categoryCount)
        assertEquals(3, Times().categoryCount)
        assertEquals(2, Areas().categoryCount)
        assertEquals(3, Volumes().categoryCount)
    }
}
