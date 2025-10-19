package calculator.model;

public class StringAddCalculator {

    public String[] splitNum(String body, String delimRegex) {
        return body.split(delimRegex, -1);
    }

}