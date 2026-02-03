package Tasks.Task2;

import java.util.function.Function;

public class Task2
{
    static public void main(String[] args)
    {
        int a = 5;

        BoolFunction<Integer> isMoreThen = x -> x > a;
        BoolFunction<Integer> isLessThen = x -> x < a;

        System.out.println(runCheck(6, isMoreThen));
        System.out.println(runCheck(6, isLessThen));

        int start = 10;
        int end = 20;

        BoolFunction<Integer> inRange = x -> x >= start && x <= end;

        System.out.println("Number in range: " + runCheck(5, inRange));

        BoolFunction<Integer> isMoreNull = x -> x > 0;
        BoolFunction<Integer> isLessNull = x -> x < 0;

        System.out.println("More then null: " + runCheck(5, isMoreNull));
        System.out.println("Less then null: " + runCheck(-1, isLessNull));

        int[] numbers = {1, 2, 3, 4, 5};
        int sum = sumWithTransform(numbers, x -> x + x);
        System.out.println("Сумма: " + sum);
    }

    public static int sumWithTransform(int[] arr, Function<Integer, Integer> transformer)
    {
        int sum = 0;
        for (int a : arr)
        {
            sum += transformer.apply(a);
        }
        return sum;
    }

    public static <T> boolean runCheck(T value, BoolFunction<T> func)
    {
        return func.apply(value);
    }

    @FunctionalInterface interface BoolFunction<T>
    {
        boolean apply(T value);
    }
}
