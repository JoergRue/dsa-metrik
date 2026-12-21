package de.joerg_ruedenauer.dsa.metrik;

import java.text.NumberFormat;

import de.joerg_ruedenauer.dsasuite.metrik.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences.Editor;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;

public class MainActivity extends Activity {
	
	private static final String LAST_VIEW = "LastView";
	private static final int ABOUT = 1;
	
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
        
        initMetrics();
        connectButtons();
        connectControls();
        
        int view = getPreferences(MODE_PRIVATE).getInt(LAST_VIEW, 0);
        if (!switchToView(view))
        	setCurrentState();
    }
    
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
    	menu.add(Menu.NONE, ABOUT, Menu.NONE, R.string.About);
    	return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(android.view.MenuItem menuItem) {
    	switch (menuItem.getItemId())
    	{
    	case ABOUT:
    		showDialog(ABOUT);
    		break;
    	}
    	return super.onOptionsItemSelected(menuItem);
    }
    
    protected Dialog onCreateDialog(int id) {
		final Dialog dialog = new Dialog(this);
		dialog.setContentView(R.layout.about);
		dialog.setTitle(R.string.app_name);
		Button okButton = (Button)dialog.findViewById(R.id.okButton);
		okButton.setOnClickListener(new OnClickListener() {
			public void onClick(View v) {
				dialog.dismiss();
			}
		});
		return dialog;    		
    }
    
    private boolean m_Listen = true;
    
    ///////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////////////////////
    
    private static final int NR_OF_METRICS = 6;
    
    private IMetric[] metrics = new IMetric[NR_OF_METRICS];
    
    private void initMetrics() {
    	metrics[LENGTH_VIEW] = new Lengths();
    	metrics[WEIGHT_VIEW] = new Weights();
    	metrics[TIME_VIEW] = new Times();
    	metrics[MONEY_VIEW] = new Moneys();
    	metrics[AREA_VIEW] = new Areas();
    	metrics[VOLUME_VIEW] = new Volumes();
    }
    
    private int[] cats1 = new int[NR_OF_METRICS];
    private int[] cats2 = new int[NR_OF_METRICS];
    private int[] items1 = new int[NR_OF_METRICS];
    private int[] items2 = new int[NR_OF_METRICS];
    private String[] texts = new String[NR_OF_METRICS];
    
    private static final String CAT1 = "Cat1";
    private static final String CAT2 = "Cat2";
    private static final String ITEM1 = "Item1";
    private static final String ITEM2 = "Item2";
    private static final String TEXT = "Text";
    
    protected void onSaveInstanceState(Bundle savedInstanceState) {
    	for (int i = 0; i < NR_OF_METRICS; ++i) {
    		savedInstanceState.putInt(CAT1 + i, cats1[i]);
    		savedInstanceState.putInt(CAT2 + i, cats2[i]);
    		savedInstanceState.putInt(ITEM1 + i, items1[i]);
    		savedInstanceState.putInt(ITEM2 + i, items2[i]);
    		savedInstanceState.putString(TEXT + i, texts[i]);
    	}
    }
    
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
    	m_Listen = false;
    	for (int i = 0; i < NR_OF_METRICS; ++i) {
    		cats1[i] = savedInstanceState.getInt(CAT1 + i, 0);
    		cats2[i] = savedInstanceState.getInt(CAT2 + i, 0);
    		items1[i] = savedInstanceState.getInt(ITEM1 + i, 0);
    		items2[i] = savedInstanceState.getInt(ITEM2 + i, 0);
    		texts[i] = savedInstanceState.getString(TEXT + i);
    	}
    	super.onRestoreInstanceState(savedInstanceState);
    	setCurrentState();
    	m_Listen = true;
    }


    private Spinner catSpinner1, catSpinner2, itemSpinner1, itemSpinner2;
    private TextView convertedText;
    private EditText sourceEdit;
    private TextView titleText;
    
    private void connectControls() {
    	titleText = (TextView)findViewById(R.id.titleText);
    	catSpinner1 = (Spinner)findViewById(R.id.lengthCatSpinner1);
    	itemSpinner1 = (Spinner)findViewById(R.id.lengthSpinner1);
    	catSpinner2 = (Spinner)findViewById(R.id.lengthCatSpinner2);
    	itemSpinner2 = (Spinner)findViewById(R.id.lengthSpinner2);
    	catSpinner1.setOnItemSelectedListener(new OnItemSelectedListener() {
			public void onItemSelected(AdapterView<?> arg0, View arg1,
					int position, long arg3) {
				if (!m_Listen)
					return;
				if (cats1[m_CurrentView] == position)
					return;
				cats1[m_CurrentView] = position;
				fillItemSpinner(itemSpinner1, position);
			}
			@Override
			public void onNothingSelected(AdapterView<?> arg0) {
			}
    	});
    	catSpinner2.setOnItemSelectedListener(new OnItemSelectedListener() {
			public void onItemSelected(AdapterView<?> arg0, View arg1,
					int position, long arg3) {
				if (!m_Listen)
					return;
				if (cats2[m_CurrentView] == position)
					return;
				cats2[m_CurrentView] = position;
				fillItemSpinner(itemSpinner2, position);
			}
			@Override
			public void onNothingSelected(AdapterView<?> arg0) {
			}
    	});
    	itemSpinner1.setOnItemSelectedListener(new OnItemSelectedListener() {
			public void onItemSelected(AdapterView<?> arg0, View arg1,
					int position, long arg3) {
				if (!m_Listen)
					return;
				items1[m_CurrentView] = position;
				recalcTargetValue();
			}
			@Override
			public void onNothingSelected(AdapterView<?> arg0) {
			}
    	});
    	itemSpinner2.setOnItemSelectedListener(new OnItemSelectedListener() {
			public void onItemSelected(AdapterView<?> arg0, View arg1,
					int position, long arg3) {
				if (!m_Listen)
					return;
				items2[m_CurrentView] = position;
				recalcTargetValue();
			}
			@Override
			public void onNothingSelected(AdapterView<?> arg0) {
			}
    	});
    	convertedText = (TextView)findViewById(R.id.lengthText);
    	sourceEdit = (EditText)findViewById(R.id.lengthField);
    	sourceEdit.addTextChangedListener(new TextWatcher() {
			public void afterTextChanged(Editable s) {
				if (!m_Listen)
					return;
				texts[m_CurrentView] = s.toString();
				recalcTargetValue();
			}
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count,
					int after) {
			}
			@Override
			public void onTextChanged(CharSequence s, int start, int before,
					int count) {
			}
        });
    	
    	setCurrentState();
    }
    
    private void switchMetrics() {
    	if (!m_Listen)
    		return;
    	m_Listen = false;
    	int cat1 = catSpinner1.getSelectedItemPosition();
    	int cat2 = catSpinner2.getSelectedItemPosition();
    	int item1 = itemSpinner1.getSelectedItemPosition();
    	int item2 = itemSpinner2.getSelectedItemPosition();
    	
    	catSpinner1.setSelection(cat2);
		cats1[m_CurrentView] = cat2;
		fillItemSpinner(itemSpinner1, cat2);
    	itemSpinner1.setSelection(item2);
		items1[m_CurrentView] = item2;
		
		catSpinner2.setSelection(cat1);
		cats2[m_CurrentView] = cat1;
		fillItemSpinner(itemSpinner2, cat1);
		itemSpinner2.setSelection(item1);
		items2[m_CurrentView] = item1;
		
		recalcTargetValue();
		
		m_Listen = true;
    }
    
    private void fillItemSpinner(Spinner spinner, int catIndex) {
    	String[] entries = metrics[m_CurrentView].getNames(catIndex);
    	ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, entries);
    	adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    	spinner.setAdapter(adapter);
    }
    
    private void recalcTargetValue() {
    	try {
    		double sourceValue = Double.parseDouble(sourceEdit.getText().toString());
    		int sourceCat = catSpinner1.getSelectedItemPosition();
    		int source = itemSpinner1.getSelectedItemPosition();
    		int targetCat = catSpinner2.getSelectedItemPosition();
    		int target = itemSpinner2.getSelectedItemPosition();
    		double targetValue = metrics[m_CurrentView].getConvertedValue(sourceCat, source, targetCat, target, sourceValue);
    		convertedText.setText(NumberFormat.getInstance().format(targetValue));
    	}
    	catch (Exception e) {
    		convertedText.setText("--");
    	}
    }
    
    private void setCurrentState() {
    	m_Listen = false;
    	catSpinner1.setSelection(cats1[m_CurrentView]);
    	catSpinner2.setSelection(cats2[m_CurrentView]);
    	fillItemSpinner(itemSpinner1, cats1[m_CurrentView]);
    	fillItemSpinner(itemSpinner2, cats2[m_CurrentView]);
    	itemSpinner1.setSelection(items1[m_CurrentView]);
    	itemSpinner2.setSelection(items2[m_CurrentView]);
    	String text = texts[m_CurrentView];
    	if (text == null || text.length() == 0)
    		text = "1";
    	sourceEdit.setText(text);
    	m_Listen = true;
    }
    
    ///////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////////////////////
    
    private ImageButton lengthButton, weightButton, moneyButton, calendarButton, areaButton, volumeButton, switchButton;
    
    private class ButtonListener implements OnClickListener {

    	private int m_ViewIndex;
    	
    	public ButtonListener(int viewIndex) {
    		m_ViewIndex = viewIndex;
    	}
    	
		@Override
		public void onClick(View v) {
			switchToView(m_ViewIndex);
		}
    }
    
    private static final int LENGTH_VIEW = 0;
    private static final int WEIGHT_VIEW = 1;
    private static final int MONEY_VIEW = 2;
    private static final int TIME_VIEW = 3;
    private static final int AREA_VIEW = 4;
    private static final int VOLUME_VIEW = 5;
    
    private void connectButtons() {
    	lengthButton = (ImageButton)findViewById(R.id.lengthButton);
    	lengthButton.setOnClickListener(new ButtonListener(LENGTH_VIEW));
    	weightButton = (ImageButton)findViewById(R.id.weightButton);
    	weightButton.setOnClickListener(new ButtonListener(WEIGHT_VIEW));
    	moneyButton = (ImageButton)findViewById(R.id.moneyButton);
    	moneyButton.setOnClickListener(new ButtonListener(MONEY_VIEW));
    	calendarButton = (ImageButton)findViewById(R.id.calendarButton);
    	calendarButton.setOnClickListener(new ButtonListener(TIME_VIEW));
    	areaButton = (ImageButton)findViewById(R.id.areaButton);
    	areaButton.setOnClickListener(new ButtonListener(AREA_VIEW));
    	volumeButton = (ImageButton)findViewById(R.id.volumeButton);
    	volumeButton.setOnClickListener(new ButtonListener(VOLUME_VIEW));
    	switchButton = (ImageButton)findViewById(R.id.switchButton);
    	switchButton.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				switchMetrics();
			}
    	});
    }
    
    private int m_CurrentView = 0;
    
    private static final int[] sTitleIds = 
    {
    	R.string.strecke,
    	R.string.weight,
    	R.string.money,
    	R.string.time,
    	R.string.area,
    	R.string.volume
    };
    
    private static final int[] sCatIDs = 
    {
    	R.array.lengthCats,
    	R.array.weightCats,
    	R.array.moneyCats,
    	R.array.timeCats,
    	R.array.areaCats,
    	R.array.volumeCats
    };
    
    private boolean switchToView(int index) {
    	if (m_CurrentView != index) {
    		m_CurrentView = index;
    		Editor editor = getPreferences(MODE_PRIVATE).edit();
    		editor.putInt(LAST_VIEW, m_CurrentView);
    		editor.commit();
    		titleText.setText(sTitleIds[index]);
        	String[] entries = this.getResources().getStringArray(sCatIDs[index]);
        	ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, entries);
        	adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
    		catSpinner1.setAdapter(adapter);
    		catSpinner2.setAdapter(adapter);
    		setCurrentState();
    		return true;
    	}
    	else 
    		return false;
    }
}