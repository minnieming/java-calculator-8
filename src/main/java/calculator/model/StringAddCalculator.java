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

    public int sumNum(String[] tokens) {
        long sum = 0;
        for (String t : tokens) {
            if (t.isEmpty()) {
                continue;
            }

            if (Pattern.compile("[A-Za-z]").matcher(t).find()) {
                throw new IllegalArgumentException("error4: 숫자 토큰에 문자가 섞였습니다.");
            }

            if (t.startsWith("-")) {
                if (t.matches("-\\d+")) {
                    throw new IllegalArgumentException("error6: 음수는 허용되지 않습니다.");
                } else {
                    throw new IllegalArgumentException("error6: 음수 혹은 잘못된 숫자 형식입니다.");
                }
            }

            if (!t.matches("\\d+")) {
                throw new IllegalArgumentException("error1: 잘못된 토큰 형식입니다.");
            }

            sum += Integer.parseInt(t);
        }
        return (int) sum;
    }

    public String outputData(int result) {
        return "결과 : " + result;
    }
}