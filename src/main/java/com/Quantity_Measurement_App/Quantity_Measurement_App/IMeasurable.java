package com.Quantity_Measurement_App.Quantity_Measurement_App;
/**
 * Represents IMeasurable.
 */
public interface IMeasurable {
    double getConversionFactor();
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
    String getUnitName();
}