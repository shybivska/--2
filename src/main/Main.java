package main; // Оголошення пакету 'main', де знаходиться головний клас програми.


import models.Customer;
import java.io.*;
import java.util.*;

// Головний клас програми
public class Main {

    public static void main(String[] args) {
        // Створюємо динамічний список для зберігання об'єктів типу Customer.
        // Він може змінювати свій розмір, на відміну від звичайного масиву.
        List<Customer> pokupci = new ArrayList<>();
        // Вказуємо шлях до файлу з даними.
        String filePath = "C:\\Users\\Ангеліна\\Documents\\ОІ-22\\прикладне програмування\\лабораторна 2\\customers.txt";

        // Блок try для безпечного читання файлу.
        // BufferedReader автоматично закриється після завершення блоку, навіть якщо буде помилка.
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line; // зберігання одного рядка з файлу.
            // Читаємо файл рядок за рядком, поки не дійдемо до кінця (readLine() поверне null).
            while ((line = reader.readLine()) != null) {
                // Розбиваємо рядок на масив частин по комі. Кожна частина відповідає полю покупця.
                String[] parts = line.split(",");
                // Перевіряємо, чи рядок містить усі 7 полів, щоб уникнути помилок.
                if (parts.length == 7) {
                    // Перетворюємо рядки на відповідні типи даних.
                    // .trim() видаляє зайві пробіли на початку та в кінці рядка.
                    int id = Integer.parseInt(parts[0].trim());
                    String prizvyshche = parts[1].trim();
                    String imia = parts[2].trim();
                    String pobatkovi = parts[3].trim();
                    String adres = parts[4].trim();
                    String karta = parts[5].trim();
                    double balans = Double.parseDouble(parts[6].trim());
                    // Створюємо новий об’єкт Customer за допомогою конструктора і додаємо його до списку.
                    pokupci.add(new Customer(id, prizvyshche, imia, pobatkovi, adres, karta, balans));
                }
            }
        } catch (IOException e) { // Обробка помилки, якщо файл не знайдено або сталася інша проблема.
            System.out.println("Помилка зчитування файлу: " + e.getMessage());
            return; // Завершуємо програму, якщо не вдалося зчитати дані.
        }

        // метод, який показує меню користувача
        menyu(pokupci, filePath);
    }

    // Метод для збереження актуального списку покупців у файл.
    public static void zberehtyUFayl(List<Customer> pokupci, String filePath) {
        // Використовуємо try-with-resources для автоматичного закриття файлу.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Проходимо по кожному об'єкту Customer у списку.
            for (Customer c : pokupci) {
                // Викликаємо метод toFileFormat() об'єкта, щоб отримати рядок для запису.
                writer.write(c.toFileFormat());
                // Додаємо символ нового рядка, щоб кожен запис був на окремому рядку.
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Помилка під час збереження файлу: " + e.getMessage());
        }
    }

    // Метод, що реалізує текстове меню для взаємодії з користувачем.
    public static void menyu(List<Customer> pokupci, String filePath) {
        // Створюємо об'єкт Scanner для зчитування вводу з консолі.
        Scanner sc = new Scanner(System.in);
        int vibor; // Змінна для зберігання вибору користувача.

        // Цикл do-while забезпечує повторне відображення меню, поки користувач не вибере '0' (Вихід).
        do {
            System.out.println("\n================ МЕНЮ ================");
            System.out.println("1. Показати всіх покупців");
            System.out.println("2. Пошук покупців за ім’ям");
            System.out.println("3. Пошук за інтервалом номерів картки");
            System.out.println("4. Показати покупців із заборгованістю");
            System.out.println("5. Додати нового покупця");
            System.out.println("6. Видалити покупця за ID");
            System.out.println("0. Вихід");
            System.out.print("Оберіть пункт меню: ");

            vibor = sc.nextInt(); // Зчитує тільки число з консолі.
            sc.nextLine(); // "З'їдає" залишковий символ нового рядка, щоб уникнути проблем при подальшому читанні рядків.

            // Конструкція switch обробляє вибір користувача і викликає відповідний метод.
            switch (vibor) {
                case 1 -> pokazatyVsikh(pokupci);
                case 2 -> poshukZaImiam(pokupci, sc);
                case 3 -> poshukZaKartoju(pokupci, sc);
                case 4 -> pokazatyBorgovyh(pokupci);
                case 5 -> dodatyPokupcya(pokupci, sc);
                case 6 -> vydalytyPokupcya(pokupci, sc);
                case 0 -> { // Якщо користувач вибрав вихід.
                    System.out.println("Збереження змін у файл...");
                    zberehtyUFayl(pokupci, filePath); // Зберігаємо всі зміни у файл.
                    System.out.println("Зміни збережено! Вихід з програми.");
                }
                default -> System.out.println("Невірний вибір, спробуйте ще раз."); // Якщо введено неіснуючий пункт.
            }
        } while (vibor != 0); // Цикл триває, поки 'vibor' не дорівнює 0.
    }


    // Метод для виведення всіх покупців зі списку.
    public static void pokazatyVsikh(List<Customer> pokupci) {
        System.out.println("\n--- Список усіх покупців ---");
        // Проходимо по кожному покупцю і виводимо його на екран.
        // System.out.println(c) автоматично викликає метод c.toString().
        for (Customer c : pokupci) {
            System.out.println(c);
        }
        // **НОВИЙ РЯДОК**: Виводимо загальну кількість покупців у списку.
        System.out.println("--- Всього покупців: " + pokupci.size() + " ---");
    }

    // Метод для пошуку покупців за іменем.
    public static void poshukZaImiam(List<Customer> pokupci, Scanner sc) {
        System.out.print("Введіть ім’я для пошуку: ");
        String imia = sc.nextLine();
        boolean znajdeno = false; // Прапорець, щоб відстежити, чи знайдено хоч одного покупця.
        int kilkist = 0; // **НОВИЙ РЯДОК**: Лічильник для знайдених покупців.

        for (Customer c : pokupci) {
            // Порівнюємо імена без врахування регістру.
            if (c.getImia().equalsIgnoreCase(imia)) {
                if (!znajdeno) { // Якщо це перший знайдений покупець, виводимо заголовок.
                    System.out.println("\n--- Знайдені покупці з ім'ям '" + imia + "' ---");
                }
                System.out.println(c); // Виводимо знайденого покупця.
                znajdeno = true;       // Піднімаємо прапорець.
                kilkist++;             // **НОВИЙ РЯДОК**: Збільшуємо лічильник.
            }
        }

        // Якщо після циклу прапорець залишився false, значить нікого не знайдено.
        if (!znajdeno) {
            System.out.println("Покупців із таким ім’ям не знайдено.");
        } else {
            // **НОВИЙ БЛОК**: Інакше виводимо кількість знайдених.
            System.out.println("--- Всього знайдено: " + kilkist + " ---");
        }
    }

    // Метод для пошуку покупців за діапазоном номерів карток.
    public static void poshukZaKartoju(List<Customer> pokupci, Scanner sc) {
        System.out.println("Введіть початок і кінець інтервалу номера картки:");
        System.out.print("Початок: ");
        String start = sc.nextLine();
        System.out.print("Кінець: ");
        String end = sc.nextLine();
        boolean znajdeno = false;
        int kilkist = 0; // **НОВИЙ РЯДОК**: Лічильник для знайдених покупців.

        for (Customer c : pokupci) {
            // Метод compareTo() порівнює рядки лексикографічно (як у словнику).
            // Перевіряємо, чи номер картки є більшим або рівним 'start' І меншим або рівним 'end'.
            if (c.getNomerKarty().compareTo(start) >= 0 && c.getNomerKarty().compareTo(end) <= 0) {
                if (!znajdeno) { // Якщо це перший знайдений покупець, виводимо заголовок.
                    System.out.println("\n--- Покупці в діапазоні карток [" + start + " - " + end + "] ---");
                }
                System.out.println(c);
                znajdeno = true;
                kilkist++; // **НОВИЙ РЯДОК**: Збільшуємо лічильник.
            }
        }
        if (!znajdeno) {
            System.out.println("Покупців у цьому інтервалі не знайдено.");
        } else {
            // **НОВИЙ БЛОК**: Інакше виводимо кількість знайдених.
            System.out.println("--- Всього знайдено в діапазоні: " + kilkist + " ---");
        }
    }

    // Метод для виведення покупців із заборгованістю.
    public static void pokazatyBorgovyh(List<Customer> pokupci) {
        System.out.println("\n--- Покупці із заборгованістю ---");
        int kilkist = 0; // Лічильник для підрахунку кількості боржників.
        for (Customer c : pokupci) {
            // Перевіряємо, чи баланс покупця є від'ємним.
            if (c.getBalans() < 0) {
                System.out.println(c);
                kilkist++; // Збільшуємо лічильник.
            }
        }
        // Тут вже був лічильник, тому ми його залишили.
        System.out.println("--- Кількість покупців із заборгованістю: " + kilkist + " ---");
    }

    // Метод для додавання нового покупця до списку.
    public static void dodatyPokupcya(List<Customer> pokupci, Scanner sc) {
        System.out.println("\n--- Додавання нового покупця ---");
        System.out.print("Введіть ID: ");
        int id = sc.nextInt(); sc.nextLine(); // Зчитуємо ID і очищуємо буфер.

        // Перевірка на унікальність ID.
        for (Customer c : pokupci) {
            // Якщо знаходимо покупця з таким самим ID...
            if (c.getId() == id) {
                // ...повідомляємо про помилку і негайно виходимо з методу.
                System.out.println("Помилка: Покупець з ID " + id + " вже існує. Додавання скасовано.");
                return;
            }
        }

        // Якщо ID унікальний, продовжуємо збір даних.
        System.out.print("Прізвище: "); String prizvyshche = sc.nextLine();
        System.out.print("Ім’я: "); String imia = sc.nextLine();
        System.out.print("По батькові: "); String pobatkovi = sc.nextLine();
        System.out.print("Адреса: "); String adres = sc.nextLine();
        System.out.print("Номер картки: "); String karta = sc.nextLine();
        System.out.print("Баланс: "); double balans = sc.nextDouble(); sc.nextLine();

        // Створюємо нового покупця і додаємо його у список.
        pokupci.add(new Customer(id, prizvyshche, imia, pobatkovi, adres, karta, balans));
        System.out.println("Покупця успішно додано!");
    }

    // Метод для видалення покупця за ID.
    public static void vydalytyPokupcya(List<Customer> pokupci, Scanner sc) {
        System.out.print("\nВведіть ID покупця для видалення: ");
        int id = sc.nextInt(); sc.nextLine();
        boolean znajdeno = false;
        // Використовуємо Iterator, щоб безпечно видаляти елемент під час проходження списку.
        // Видалення в циклі for-each може спричинити помилку ConcurrentModificationException.
        Iterator<Customer> it = pokupci.iterator();
        while (it.hasNext()) { // Поки є наступний елемент у списку.
            Customer c = it.next(); // Отримуємо наступний елемент.
            if (c.getId() == id) { // Якщо ID збігається...
                it.remove(); // ...безпечно видаляємо цей елемент.
                System.out.println("Покупця з ID " + id + " видалено.");
                znajdeno = true;
                break; // Виходимо з циклу, оскільки ID унікальні, і шукати далі немає сенсу.
            }
        }
        if (!znajdeno) System.out.println("Покупця з таким ID не знайдено.");
    }
}