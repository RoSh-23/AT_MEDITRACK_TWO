package main.java.com.airtribe.meditrack.entity;

import main.java.com.airtribe.meditrack.constants.Constants;

public class LabTestItem  extends BillItem{
    private final String testName;
    private final double testFee;

    public LabTestItem(String itemDescription, String testName, double testFee) {
        super(itemDescription);
        this.testName = testName;
        this.testFee = testFee;
    }

    public String getTestName() {
        return testName;
    }

    public double getTestFee() {
        return testFee;
    }

    @Override
    public double calculateItemCost() {
        Double tax = (testFee * Constants.LAB_TEST_TAX) / 100.0;
        return testFee + tax;
    }

}
