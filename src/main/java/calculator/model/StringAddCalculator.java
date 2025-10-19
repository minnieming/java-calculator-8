package calculator.model;

import java.util.regex.Pattern;

public class StringAddCalculator {

    public String[] splitNum(String body, String delimRegex) {
        return body.split(delimRegex, -1);
    }

    public void checkSum(String body, boolean customMode) {
        if (body.chars().anyMatch(ch -> ch == ' ' || ch == '\t')) {
            throw new IllegalArgumentException("error1: 문자열 중간에 공백이 포함되었습니다.");
        }

        if (!customMode) {
            if (Pattern.compile("[^0-9A-Za-z,:\\-]").matcher(body).find()) {
                throw new IllegalArgumentException("error1: 허용되지 않은 문자가 포함되었습니다.");
            }
        }
    }

}