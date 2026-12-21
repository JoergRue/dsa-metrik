package de.joerg_ruedenauer.dsa.metrik;

public class Times implements IMetric {

	private static final String[][] sNames = 
	{
		{
			"Praioslauf",
			"Mond",
			"Götterlauf"
		},
		{
			"Aktion",
			"Kampfrunde",
			"Spielrunde",
			"Zeiteinheit"
		},
		{
			"Sekunde",
			"Minute",
			"Stunde",
			"Tag",
			"Woche",
			"Monat",
			"Jahr"
		}
	};
	
	private static final double[][] sFactors =
	{
		{
			86400,
			2592000,
			31536000
		},
		{
			1.5,
			3,
			300,
			7200
		},
		{
			1,
			60,
			3600,
			86400,
			604800,
			2592000,
			31536000
		}
	};
	
	public String[] getNames(int index) {
		return sNames[index];
	}
	
	public double getConvertedValue(int sourceCat, int source, int targetCat, int target, double sourceValue) {
		double sourceFactor = sFactors[sourceCat][source];
		double targetFactor = sFactors[targetCat][target];
		return sourceValue * sourceFactor / targetFactor;
	}

}
