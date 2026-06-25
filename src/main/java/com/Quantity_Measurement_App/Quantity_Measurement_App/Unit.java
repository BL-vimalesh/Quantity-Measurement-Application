package com.Quantity_Measurement_App.Quantity_Measurement_App;
/**
 * Represents Unit.
 */
public interface Unit {
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
}
