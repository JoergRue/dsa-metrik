package de.joerg_ruedenauer.dsa.metrik;

public class Moneys implements IMetric {

	public static final String[][] sNames = 
	{
		{
			"Kreuzer",
			"Heller",
			"Silbertaler",
			"Dukaten",
			"Balihoer Rad*",
			"Puniner Dublone*",
			"Nickel*",
			"Eslamo*"
		},
		{
			"Dirham",
			"Kleiner Oreal",
			"Oreal / Schilling",
			"Dublone"
		},
		{
			"Rosenkreuzer",
			"Hallah",
			"Schekel",
			"Dinar"
		},
		{
			"Kreuzer",
			"Krone",
			"Krone (auﬂerhalb)"
		},
		{
			"Deut",
			"Groschen",
			"Batzen"
		},
		{
			"Muwlat",
			"Zechine",
			"Marawedi",
			"Shekel*",
			"Denar*",
			"Piaster*"
		},
		{
			"Gulden",
			"Splitter",
			"Zholvari",
			"Borbaradstaler"
		},
		{
			"Kusliker Rad",
			"Krone*",
			"Zehnt*",
			"Schilling*",
			"Silberdukat*"
		},
		{
			"Atebrox",
			"Arganbrox",
			"Auromox"
		},
		{
			"Ikossar",
			"Tesar",
			"Telar",
			"Dekat",
			"Unze*"
		},
		{
			"Nostrische Krone",
			"Andertaler",
			"Amazonenkrone",
			"Piaster",
			"Alastren",
			"Gulden (Paavi)",
			"Chorhoper Heller",
			"Syllaner Taler"
		}
	};
	
	private static final double[][] sFactors = 
	{
		{
			0.01,
			0.1,
			1,
			10,
			100,
			8,
			0.02,
			100
		},
		{
			0.01,
			0.5,
			1,
			20
		},
		{
			0.01,
			0.1,
			1,
			10
		},
		{
			0.01,
			10,
			5
		},
		{
			0.1,
			1,
			10
		},
		{
			0.05,
			2,
			20,
			0.05,
			2,
			20
		},
		{
			5,
			0.14,
			1,
			7
		},
		{
			200,
			10,
			1,
			0.1,
			5
		},
		{
			0.2,
			2,
			12
		},
		{
			0.05,
			0.25,
			1,
			10,
			10
		},
		{
			5,
			5,
			12,
			50,
			5000,
			5,
			0.1,
			1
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
