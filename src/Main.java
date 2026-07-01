//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    class Main {
        public static void main(String[] args) {
            // Задание 3: Вызываем метод 5 раз с разными аргументами
            System.out.println("=== Тест 1: Возраст 25, температура 10 ===");
            System.out.println(permission(25, 10));

            System.out.println("\n=== Тест 2: Возраст 15, температура 25 ===");
            System.out.println(permission(15, 25));

            System.out.println("\n=== Тест 3: Возраст 50, температура 0 ===");
            System.out.println(permission(50, 0));

            System.out.println("\n=== Тест 4: Возраст 30, температура 35 ===");
            System.out.println(permission(30, 35));

            System.out.println("\n=== Тест 5: Возраст 10, температура -5 ===");
            System.out.println(permission(10, -5));

            // Задание 5: Вызываем метод со случайным возрастом
            System.out.println("\n=== Тест со случайным возрастом ===");
            System.out.println("Случайный возраст: " + generateRandomAge());
            System.out.println(permission(generateRandomAge(), 10));

            // Дополнительно: несколько раз со случайным возрастом
            System.out.println("\n=== Ещё 3 теста со случайным возрастом ===");
            for (int i = 0; i < 3; i++) {
                int randomAge = generateRandomAge();
                int temp = -5 + (int)(Math.random() * 40); // случайная температура от -5 до 35
                System.out.println("Возраст: " + randomAge + ", Температура: " + temp +
                        " -> " + permission(randomAge, temp));
            }
        }

        // Задание 1: Возвращаемый метод permission
        public static String permission(int age, int temperature) {
            // Задание 2: Логика метода
            if (age >= 20 && age <= 45 && temperature >= -20 && temperature <= 30) {
                return "Можно идти гулять";
            } else if (age < 20 && temperature >= 0 && temperature <= 28) {
                return "Можно идти гулять";
            } else if (age > 45 && temperature >= -10 && temperature <= 25) {
                return "Можно идти гулять";
            } else {
                return "Оставайтесь дома";
            }
        }

        // Задание 4: Метод для генерации случайного возраста
        public static int generateRandomAge() {
            // Генерируем случайный возраст от 1 до 100 лет
            return 1 + (int)(Math.random() * 100);
        }
    }
    }
