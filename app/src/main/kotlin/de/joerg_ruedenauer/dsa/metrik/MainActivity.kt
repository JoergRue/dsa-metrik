package de.joerg_ruedenauer.dsa.metrik

import android.app.Activity
import android.app.Dialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import de.joerg_ruedenauer.dsasuite.metrik.R
import java.text.NumberFormat

class MainActivity : Activity() {

    private companion object {
        const val LAST_VIEW = "LastView"
        const val ABOUT = 1
        const val PRIVACY = 2

        const val LENGTH_VIEW = 0
        const val WEIGHT_VIEW = 1
        const val MONEY_VIEW = 2
        const val TIME_VIEW = 3
        const val AREA_VIEW = 4
        const val VOLUME_VIEW = 5
        const val NR_OF_METRICS = 6

        const val CAT1 = "Cat1"
        const val CAT2 = "Cat2"
        const val ITEM1 = "Item1"
        const val ITEM2 = "Item2"
        const val TEXT = "Text"

        /** Titel je Ansicht, Index = *_VIEW-Konstante. */
        val TITLE_IDS = intArrayOf(
            R.string.strecke,
            R.string.weight,
            R.string.money,
            R.string.time,
            R.string.area,
            R.string.volume,
        )

        /** Kategorien je Ansicht, Index = *_VIEW-Konstante. */
        val CAT_IDS = intArrayOf(
            R.array.lengthCats,
            R.array.weightCats,
            R.array.moneyCats,
            R.array.timeCats,
            R.array.areaCats,
            R.array.volumeCats,
        )
    }

    /** Umrechnungen, Index = *_VIEW-Konstante. */
    private val metrics: Array<IMetric> = Array(NR_OF_METRICS) { view ->
        when (view) {
            LENGTH_VIEW -> Lengths()
            WEIGHT_VIEW -> Weights()
            MONEY_VIEW -> Moneys()
            TIME_VIEW -> Times()
            AREA_VIEW -> Areas()
            VOLUME_VIEW -> Volumes()
            else -> error("Unbekannte Ansicht $view")
        }
    }

    // Zustand je Ansicht
    private val cats1 = IntArray(NR_OF_METRICS)
    private val cats2 = IntArray(NR_OF_METRICS)
    private val items1 = IntArray(NR_OF_METRICS)
    private val items2 = IntArray(NR_OF_METRICS)
    private val texts = arrayOfNulls<String>(NR_OF_METRICS)

    private var currentView = 0

    /** false, solange Steuerelemente programmatisch gesetzt werden. */
    private var listen = true

    private lateinit var catSpinner1: Spinner
    private lateinit var catSpinner2: Spinner
    private lateinit var itemSpinner1: Spinner
    private lateinit var itemSpinner2: Spinner
    private lateinit var convertedText: TextView
    private lateinit var sourceEdit: EditText
    private lateinit var titleText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main)
        applySystemBarInsets()

        connectButtons()
        connectControls()

        val view = getPreferences(MODE_PRIVATE).getInt(LAST_VIEW, 0)
        if (!switchToView(view)) {
            setCurrentState()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menu.add(Menu.NONE, ABOUT, 1, R.string.About)
        menu.add(Menu.NONE, PRIVACY, 2, R.string.privacy)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            ABOUT -> showAboutDialog()
            PRIVACY -> openPrivacyPolicy()
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    /** Öffnet die Datenschutzerklärung im Browser. */
    private fun openPrivacyPolicy() {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.privacy_url)))
            .addCategory(Intent.CATEGORY_BROWSABLE)
        try {
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, R.string.no_browser, Toast.LENGTH_LONG).show()
        }
    }

    private fun showAboutDialog() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.about)
        dialog.setTitle(R.string.app_name)
        dialog.findViewById<Button>(R.id.okButton).setOnClickListener { dialog.dismiss() }
        dialog.show()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        for (i in 0 until NR_OF_METRICS) {
            outState.putInt(CAT1 + i, cats1[i])
            outState.putInt(CAT2 + i, cats2[i])
            outState.putInt(ITEM1 + i, items1[i])
            outState.putInt(ITEM2 + i, items2[i])
            outState.putString(TEXT + i, texts[i])
        }
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        listen = false
        for (i in 0 until NR_OF_METRICS) {
            cats1[i] = savedInstanceState.getInt(CAT1 + i, 0)
            cats2[i] = savedInstanceState.getInt(CAT2 + i, 0)
            items1[i] = savedInstanceState.getInt(ITEM1 + i, 0)
            items2[i] = savedInstanceState.getInt(ITEM2 + i, 0)
            texts[i] = savedInstanceState.getString(TEXT + i)
        }
        super.onRestoreInstanceState(savedInstanceState)
        setCurrentState()
        listen = true
    }

    /**
     * Ab Android 15 (targetSdk 35+) zeichnen Apps immer randlos (edge-to-edge); die Framework-ActionBar
     * überlagert dann den Inhalt. Die an die Wurzel-View gelieferten Insets enthalten Statusleiste
     * und ActionBar bereits, daher genügt es, sie vollständig als Innenabstand zu übernehmen.
     */
    private fun applySystemBarInsets() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) return
        val root = findViewById<ViewGroup>(android.R.id.content).getChildAt(0)
        root.setOnApplyWindowInsetsListener { view, insets ->
            val bars = insets.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
    }

    private fun onItemSelected(action: (position: Int) -> Unit) = object : AdapterView.OnItemSelectedListener {
        override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
            if (listen) action(position)
        }

        override fun onNothingSelected(parent: AdapterView<*>?) = Unit
    }

    private fun connectControls() {
        titleText = findViewById(R.id.titleText)
        catSpinner1 = findViewById(R.id.lengthCatSpinner1)
        itemSpinner1 = findViewById(R.id.lengthSpinner1)
        catSpinner2 = findViewById(R.id.lengthCatSpinner2)
        itemSpinner2 = findViewById(R.id.lengthSpinner2)
        convertedText = findViewById(R.id.lengthText)
        sourceEdit = findViewById(R.id.lengthField)

        catSpinner1.onItemSelectedListener = onItemSelected { position ->
            if (cats1[currentView] != position) {
                cats1[currentView] = position
                fillItemSpinner(itemSpinner1, position)
            }
        }
        catSpinner2.onItemSelectedListener = onItemSelected { position ->
            if (cats2[currentView] != position) {
                cats2[currentView] = position
                fillItemSpinner(itemSpinner2, position)
            }
        }
        itemSpinner1.onItemSelectedListener = onItemSelected { position ->
            items1[currentView] = position
            recalcTargetValue()
        }
        itemSpinner2.onItemSelectedListener = onItemSelected { position ->
            items2[currentView] = position
            recalcTargetValue()
        }
        sourceEdit.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable) {
                if (!listen) return
                texts[currentView] = s.toString()
                recalcTargetValue()
            }

            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) = Unit
        })

        setCurrentState()
    }

    private fun switchMetrics() {
        if (!listen) return
        listen = false
        val cat1 = catSpinner1.selectedItemPosition
        val cat2 = catSpinner2.selectedItemPosition
        val item1 = itemSpinner1.selectedItemPosition
        val item2 = itemSpinner2.selectedItemPosition

        catSpinner1.setSelection(cat2)
        cats1[currentView] = cat2
        fillItemSpinner(itemSpinner1, cat2)
        itemSpinner1.setSelection(item2)
        items1[currentView] = item2

        catSpinner2.setSelection(cat1)
        cats2[currentView] = cat1
        fillItemSpinner(itemSpinner2, cat1)
        itemSpinner2.setSelection(item1)
        items2[currentView] = item1

        recalcTargetValue()
        listen = true
    }

    private fun fillItemSpinner(spinner: Spinner, catIndex: Int) {
        spinner.adapter = spinnerAdapter(metrics[currentView].getNames(catIndex))
    }

    private fun spinnerAdapter(entries: Array<String>) =
        ArrayAdapter(this, android.R.layout.simple_spinner_item, entries).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

    private fun recalcTargetValue() {
        val sourceValue = sourceEdit.text.toString().toDoubleOrNull()
        val targetValue = sourceValue?.let {
            runCatching {
                metrics[currentView].getConvertedValue(
                    catSpinner1.selectedItemPosition,
                    itemSpinner1.selectedItemPosition,
                    catSpinner2.selectedItemPosition,
                    itemSpinner2.selectedItemPosition,
                    it,
                )
            }.getOrNull()
        }
        convertedText.text = targetValue?.let { NumberFormat.getInstance().format(it) } ?: "--"
    }

    private fun setCurrentState() {
        listen = false
        catSpinner1.setSelection(cats1[currentView])
        catSpinner2.setSelection(cats2[currentView])
        fillItemSpinner(itemSpinner1, cats1[currentView])
        fillItemSpinner(itemSpinner2, cats2[currentView])
        itemSpinner1.setSelection(items1[currentView])
        itemSpinner2.setSelection(items2[currentView])
        sourceEdit.setText(texts[currentView].takeUnless { it.isNullOrEmpty() } ?: "1")
        listen = true
    }

    private fun connectButtons() {
        fun connect(buttonId: Int, viewIndex: Int) {
            findViewById<ImageButton>(buttonId).setOnClickListener { switchToView(viewIndex) }
        }
        connect(R.id.lengthButton, LENGTH_VIEW)
        connect(R.id.weightButton, WEIGHT_VIEW)
        connect(R.id.moneyButton, MONEY_VIEW)
        connect(R.id.calendarButton, TIME_VIEW)
        connect(R.id.areaButton, AREA_VIEW)
        connect(R.id.volumeButton, VOLUME_VIEW)
        findViewById<ImageButton>(R.id.switchButton).setOnClickListener { switchMetrics() }
    }

    /** Wechselt zur Ansicht [index]; liefert false, wenn sie bereits aktiv ist. */
    private fun switchToView(index: Int): Boolean {
        if (currentView == index || index !in 0 until NR_OF_METRICS) return false
        currentView = index
        getPreferences(MODE_PRIVATE).edit().putInt(LAST_VIEW, currentView).apply()
        titleText.setText(TITLE_IDS[index])
        val adapter = spinnerAdapter(resources.getStringArray(CAT_IDS[index]))
        catSpinner1.adapter = adapter
        catSpinner2.adapter = adapter
        setCurrentState()
        return true
    }
}
