package de.joerg_ruedenauer.dsa.metrik;

public class Volumes implements IMetric {

	private static final String[][] sNames = 
	{
		{
			"Flux",
			"Hohlfinger",
			"Schank",
			"Maﬂ",
			"Urn",
			"Hohlspann",
			"Fass",
			"Ox",
			"Raumschritt"
		},
		{
			"Baroscht",
			"Baroschtrom"
		},
		{
			"Liter",
			"Kubikzentimeter",
			"Kubikmeter",
			"Milliliter",
			"Ster"
		}
	};
	
	private static final double[][] sFactors = 
	{
		{
			8,
			8,
			200,
			800,
			8000,
			8000,
			80000,
			960000,
			1000000
		},
		{
			800,
			60800
		},
		{
			1000,
			1,
			1000000,
			1,
			1000000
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
