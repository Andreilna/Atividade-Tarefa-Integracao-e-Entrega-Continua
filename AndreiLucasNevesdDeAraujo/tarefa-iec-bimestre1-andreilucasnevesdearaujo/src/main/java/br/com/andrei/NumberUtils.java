package br.com.andrei;

public class NumberUtils {

    public Integer isEven(Integer number) {
        if (number % 2 == 0) {
            return 1;
        }
        return 0;
    }

    public Integer isOdd(Integer number) {
        if (number % 2 != 0) {
            return 1;
        }
        return 0;
    }

    public Integer max(Integer firstNumber, Integer secondNumber) {
        if (firstNumber > secondNumber) {
            return firstNumber;
        }
        return secondNumber;
    }

    public Integer min(Integer firstNumber, Integer secondNumber) {
        if (firstNumber < secondNumber) {
            return firstNumber;
        }
        return secondNumber;
    }

    public Integer absolute(Integer number) {
        if (number < 0) {
            return number * -1;
        }
        return number;
    }

    public Integer factorial(Integer number) {
        Integer result = 1;
        for (int i = 1; i <= number; i++) {
            result *= i;
        }
        return result;
    }
}