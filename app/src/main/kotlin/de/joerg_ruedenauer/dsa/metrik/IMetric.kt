package de.joerg_ruedenauer.dsa.metrik

/** Eine Umrechnung zwischen Maßeinheiten, gruppiert in Kategorien (z. B. menschlich, zwergisch, irdisch). */
interface IMetric {
    /** Namen der Einheiten in der Kategorie [index]. */
    fun getNames(index: Int): Array<String>

    /** Rechnet [sourceValue] von Einheit [source] der Kategorie [sourceCat] in Einheit [target] der Kategorie [targetCat] um. */
    fun getConvertedValue(sourceCat: Int, source: Int, targetCat: Int, target: Int, sourceValue: Double): Double
}

/** Eine Maßeinheit mit ihrem Faktor relativ zur gemeinsamen Basiseinheit der Metrik. */
data class MeasureUnit(val name: String, val factor: Double)

/**
 * Metrik, bei der jede Einheit über einen festen Faktor zu einer gemeinsamen Basiseinheit umgerechnet wird.
 * [categories] enthält je Kategorie die Liste ihrer Einheiten.
 */
abstract class FactorMetric(private val categories: List<List<MeasureUnit>>) : IMetric {

    val categoryCount: Int get() = categories.size

    override fun getNames(index: Int): Array<String> =
        categories[index].map { it.name }.toTypedArray()

    override fun getConvertedValue(sourceCat: Int, source: Int, targetCat: Int, target: Int, sourceValue: Double): Double {
        val sourceFactor = categories[sourceCat][source].factor
        val targetFactor = categories[targetCat][target].factor
        return sourceValue * sourceFactor / targetFactor
    }
}

/** Kurzschreibweise für die Einheitentabellen. */
internal fun u(name: String, factor: Double) = MeasureUnit(name, factor)
