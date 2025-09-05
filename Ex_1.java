package HomeWorks;

import java.util.*;

public class Ex_1 {
    public static void main(String[] args) {
        // Создаем список из заданных чисел
        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);
        //#1
        //Фильтруем положительные числа
        List<Integer> positiveNumbers = new ArrayList<>();
        for(Integer num : intList) {
            if(num > 0) {
                positiveNumbers.add(num);
            }
        }
        //Фильтруем четные числа из положительных
        List<Integer>evenPositiveNumbers = new ArrayList<>();
        for(Integer num : positiveNumbers) {
            if(num % 2 == 0) {
                evenPositiveNumbers.add(num);
            }
        }
        //Сортируем в порядке возрастания
        Collections.sort(evenPositiveNumbers);
        //Выводим результат
        System.out.println("Результат без Stream API:");
        for (Integer num : evenPositiveNumbers) {
            System.out.print(num + " ");
        }
        //#2
        System.out.println("Результат с Stream API:");
        intList.stream()
                .filter(x->x>0)
                .filter(x->x%2==0)
                .sorted(Comparator.naturalOrder())
                .forEach(x-> System.out.println(x + " "));
    }
}
