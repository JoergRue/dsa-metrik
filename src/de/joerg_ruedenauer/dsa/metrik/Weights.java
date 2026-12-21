package de.joerg_ruedenauer.dsa.metrik;

public class Weights implements IMetric {

	private static String[][] sNames = 
	{
		{
			"Gran",
			"Karat",
			"Skrupel",
			"Unze",
			"Stein",
			"Sack",
			"Quader"
		},
		{
			"Brox",
			"Boruk",
			"Brok"
		},
		{
			"Zentner",
			"Tonne",
			"Kilogramm",
			"Gramm",
			"Pfund",
			"Milligramm"
		}
	};
	
	private static double[][] sFactors = 
	{
		{
			0.04,
			0.2,
			1,
			25,
			1000,
			100000,
			1000000
		},
		{
			10,
			125,
			6500
		},
		{
			50000,
			1000000,
			1000,
			1,
			500,
			0.001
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
