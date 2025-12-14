package com.expensetracker.enums;

/**
 *
 * @author richardnarh
 */
public enum TrackType implements EnumResolver{
    EXPENSE("EXPENSE", "Expense"), 
    REVENUE("REVENUE", "Revenue");
    
    private final String code;
    private final String label;

    private TrackType(String code, String label) {
        this.code = code;
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    @Override
    public String getCode() {
        return code;
    }
}
