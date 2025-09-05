package HomeWorks;

import java.util.*;
import java.util.stream.Collectors;

public class Ex_2 {
    public static void main(String[] args) {
        // Подготовка данных для генерации
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");

        // Создаем коллекцию из 10 миллионов человек
        Collection<Person> persons = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 10_000_000; i++) {
            persons.add(new Person(
                    names.get(random.nextInt(names.size())),
                    families.get(random.nextInt(families.size())),
                    random.nextInt(100), // возраст от 0 до 99
                    Sex.values()[random.nextInt(Sex.values().length)],
                    Education.values()[random.nextInt(Education.values().length)]
            ));
        }

        // Задание 1: Найти количество несовершеннолетних (младше 18 лет)
        long underageCount = persons.stream()
                .filter(person -> person.getAge() < 18)
                .count();

        System.out.println("Количество несовершеннолетних: " + underageCount);

        // Задание 2: Получить список фамилий призывников (мужчины 18-27 лет)
        List<String> conscripts = persons.stream()
                .filter(person -> person.getSex() == Sex.MAN)
                .filter(person -> person.getAge() >= 18 && person.getAge() <= 27)
                .map(Person::getFamily) // преобразуем Person в String (фамилию)
                .collect(Collectors.toList());

        System.out.println("Количество призывников: " + conscripts.size());
        // Для демонстрации выведем первые 10 фамилий
        System.out.println("Первые 10 призывников: " + conscripts.stream().limit(10).collect(Collectors.toList()));

        // Задание 3: Получить отсортированный список потенциально работоспособных людей с высшим образованием
        List<Person> workablePeople = persons.stream()
                .filter(person -> person.getEducation() == Education.HIGHER)
                .filter(person -> {
                    if (person.getSex() == Sex.MAN) {
                        return person.getAge() >= 18 && person.getAge() <= 65;
                    } else {
                        return person.getAge() >= 18 && person.getAge() <= 60;
                    }
                })
                .sorted(Comparator.comparing(Person::getFamily)) // сортировка по фамилии
                .collect(Collectors.toList());

        System.out.println("Количество работоспособных с высшим образованием: " + workablePeople.size());
        // Для демонстрации выведем первые 10 человек
        System.out.println("Первые 10 работоспособных:");
        workablePeople.stream().limit(10).forEach(System.out::println);
    }
}