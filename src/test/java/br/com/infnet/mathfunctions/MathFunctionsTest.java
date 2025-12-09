package br.com.infnet.mathfunctions;

import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;

import java.util.Arrays;
import java.util.List;

import static br.com.infnet.MathFunctions.*;


public class MathFunctionsTest {

    @Property
    boolean multiplyByTwo(@ForAll int num) {
        double result = MultiplyByTwo(num);
        return result % 2 == 0;
    }

    @Property
    boolean generateMultiplicationTable(@ForAll @IntRange(min = -1000000, max = 1000000) int num,
                                        @ForAll @IntRange(min = 1, max = 500) int limit) {
        Assume.that(num != 0);

        int[] results = GenerateMultiplicationTable(num, limit);

        for (int result : results) {
            if (result % num != 0) return false;
        }

        return true;
    }

    @Property
    boolean isPrime(@ForAll("primos") int num) {
        return IsPrime(num);
    }

    @Provide
    Arbitrary<Integer> primos() {
        List<Integer> primes = List.of(
                 2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
                31, 37, 41, 43, 47, 53, 59, 61, 67, 71,
                73, 79, 83, 89, 97, 101, 103, 107, 109, 113
        );

        return Arbitraries.of(primes);
    }

    @Property
    boolean calculateAverage(@ForAll int[] nums) {
        Assume.that(nums != null && nums.length > 0);

        int max = Arrays.stream(nums).max().orElse(0);
        int min = Arrays.stream(nums).min().orElse(0);

        double avg = CalculateAverage(nums);

        return avg >= min && avg <= max;
    }
}
