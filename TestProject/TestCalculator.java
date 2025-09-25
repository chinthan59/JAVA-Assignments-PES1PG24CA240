import TestProject.mathut.Calculator;

public class TestCalculator {
    public static void main(String[] args) {
        // Create an instance of the Calculator
        Calculator myCalc = new Calculator();

        int sum = myCalc.add(10, 5);
        int difference = myCalc.subtract(10, 5);

        System.out.println("Using the 'mathut' package:");
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
    }
}