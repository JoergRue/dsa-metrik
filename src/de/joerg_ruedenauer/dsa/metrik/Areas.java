package de.joerg_ruedenauer.dsa.metrik;

public class Areas implements IMetric {

	private static final String[][] sNames = 
	{
		{
			"Rechtspann",
			"Rechtschritt",
			"Platz",
			"Acker",
			"Rechtmeile",
			"Land",
			"Morgan"
		},
		{
			"Quadratmeter",
			"Ar",
			"Hektar",
			"Quadratkilometer",
			"Quadratzentimeter"
		}
	};
	
	private static final double[][] sFactors = 
	{
		{
			0.04,
			1,
			625,
			10000,
			1000000,
			4000000,
			3000
		},
		{
			1,
			100,
			10000,
			1000000,
			0.0001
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
