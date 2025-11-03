package org.mossimo;

import java.util.Scanner;

public class Main {
    public static int sum(int lowerBound, int upperBound) {
        if (lowerBound > upperBound) {
            int temp = lowerBound;
            lowerBound = upperBound;
            upperBound = temp;
        }

        int sum = 0;

        for (int num = lowerBound; num < upperBound; num++) {
            sum += num;
        }

        return sum;
    }


    // ---------------------------------------------FIRST WAY -----------------------------------------------

    /**
     * calculates the sum of number that has a factor of 3 ( can be divided by 3)
     * in range [1, bound], ex: 10 -> 3 + 6 + 9 = 18
     * If the bound is 0, return 0
     * If the bound is negative, use the absolute value of it
     *
     * @param bound the bound of the numbers (included)
     * @return the sum of numbers that has a factor of 3 in range [1, bound]
     */
    public static int sumNumWithFactorOfThree(int bound) {
        if (bound == 0) {
            return 0;
        }

        bound = Math.abs(bound);
        int sum = 0;

        for (int i = 3; i <= bound; i += 3) {
            sum += i;
        }

        return sum;
    }


    // --------------------------------------------- SECOND WAY ---------------------------------------------
    public static int sumNumWithFactorOfThree(int bound) {
        bound = Math.abs(bound);

        int sum = 0;

        for (int num = 1; num <= bound; num++) {
            if (num % 3 == 0) {
                sum += num;
            }
        }

        return sum;
    }


    // --------------------------------------------- CountVowels ---------------------------------------------

    /**
     * checks the number of vowels in a string
     *
     * @param str the input string to be checked
     * @return the number of vowels in the string
     */
    public static int countVowels(String str) {
        if (str == null) {
            return 0;
        }

        str = str.toLowerCase();
        int count = 0;
        String vowels = "aeiouAEIOU";

        // [0, length[
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (vowels.contains("" + c)) {
                count++;
            }

            /*
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
             */

        }

        return count;
    }
}
