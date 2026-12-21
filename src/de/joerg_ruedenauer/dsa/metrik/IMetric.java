package de.joerg_ruedenauer.dsa.metrik;

public interface IMetric {

	String[] getNames(int index);
	double getConvertedValue(int sourceCat, int source, int targetCat, int target, double sourceValue);
}
