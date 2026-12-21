package de.joerg_ruedenauer.dsa.metrik;

public class Lengths implements IMetric {

	private static String[][] sNames = 
	{
		{
			"Halbfinger",
			"Finger",
			"Spann",
			"Kaiserarm",
			"Schritt",
			"Lot",
			"Meile",
			"Tagesreise",
			"Baryd"
		},
		{
			"Rim",
			"Drom",
			"Drumod",
			"Drasch",
			"Dumad",
			"Dorgrosch",
			"Pakasch"
		},
		{
			"Meter",
			"Kilometer",
			"Zentimeter",
			"Millimeter",
			"Zoll",
			"Fuﬂ",
			"Schritt",
			"Meile"
		}
	};
	
	private static double[][] sFactors = 
	{
		{
			0.01,
			0.02,
			0.2,
			0.8,
			1,
			10,
			1000,
			12000,
			15000
		},
		{
			0.004,
			0.28,
			1.7,
			6.7,
			74,
			1180,
			25000
		},
		{
			1,
			1000,
			0.01,
			0.001,
			0.0254,
			0.3048,
			0.9144,
			1609,344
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
