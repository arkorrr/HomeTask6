package Tasks.Task1;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;

public class Task1
{

    static public void main(String[] args)
    {
        Predicate<Integer> isLeapYear = year -> LocalDate.of(year, 1, 1).isLeapYear();

        System.out.println("Is leap year: " + isLeapYear.test(2024));
        System.out.println("Is leap year: " + isLeapYear.test(2025));

        BiFunction<LocalDate, LocalDate, Long> daysBetween = (d1, d2) -> d2.toEpochDay() - d1.toEpochDay();

        System.out.println("Дней между 2024-01-01 и 2024-02-01: " + daysBetween.apply(LocalDate.of(2024,1,1), LocalDate.of(2024,2,1)));

        BiFunction<LocalDate, LocalDate, Long> weeksBetween = (d1, d2) ->
        {
            long count = 0;
            LocalDate current = d1;
            while (!current.isAfter(d2))
            {
                if (current.getDayOfWeek() == DayOfWeek.SUNDAY)
                {
                    count++;
                }
                current = current.plusDays(1);
            }
            return count;
        };

        System.out.println("Недель между 2024-01-01 и 2024-02-01: " + weeksBetween.apply(LocalDate.of(2024,1,1), LocalDate.of(2024,2,1)));

        Function<LocalDate, DayOfWeek> dayOfWeek = date -> date.getDayOfWeek();
        LocalDate moonLanding = LocalDate.of(1969, 7, 20);
        System.out.println("20 июля 1969 был день недели: " + dayOfWeek.apply(moonLanding));
    }
}
