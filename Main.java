import java.time.*;
import java.time.format.*;
import java.util.*;
import java.io.*;

class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LocalDateTime[] dates = new LocalDateTime[50];
        String[] notes = new String[50];
        int count = 0;

        DateTimeFormatter storageFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
        DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        System.out.println("1 - створити новий щоденник");
        System.out.println("2 - відкрити існуючий");

        int startChoice = scanner.nextInt();
        scanner.nextLine();

        if (startChoice == 2) {
            try {
                System.out.println("Введіть шлях до файлу:");
                String path = scanner.nextLine();

                BufferedReader reader = new BufferedReader(new FileReader(path));
                String line;

                while ((line = reader.readLine()) != null) {

                    if (line.isEmpty()) continue;

                    LocalDateTime date = LocalDateTime.parse(line, storageFormatter);
                    String text = reader.readLine();

                    dates[count] = date;
                    notes[count] = text;
                    count++;

                    reader.readLine();
                }

                reader.close();
                System.out.println("Щоденник завантажено!");

            } catch (Exception e) {
                System.out.println("Помилка завантаження файлу!");
            }
        }

        System.out.println("Оберіть формат відображення дати:");
        System.out.println("1 - yyyy-MM-dd HH:mm");
        System.out.println("2 - dd.MM.yyyy HH:mm");
        System.out.println("3 - власний формат");

        int formatChoice = scanner.nextInt();
        scanner.nextLine();

        try {
            if (formatChoice == 2) {
                displayFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
            } else if (formatChoice == 3) {
                System.out.println("Введіть свій формат:");
                String pattern = scanner.nextLine();
                displayFormatter = DateTimeFormatter.ofPattern(pattern);
            }
        } catch (Exception e) {
            System.out.println("yевірний формат! використовується стандартний.");
        }

        while (true) {

            System.out.println("\n1 - додати запис");
            System.out.println("2 - видалити запис");
            System.out.println("3 - переглянути записи");
            System.out.println("0 - вихід");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {

                System.out.println("зберегти щоденник? (так/ні)");
                String saveChoice = scanner.nextLine();

                if (saveChoice.equalsIgnoreCase("так")) {
                    try {
                        System.out.println("введіть шлях до файлу:");
                        String path = scanner.nextLine();

                        BufferedWriter writer = new BufferedWriter(new FileWriter(path));

                        for (int i = 0; i < count; i++) {
                            writer.write(dates[i].format(storageFormatter));
                            writer.newLine();
                            writer.write(notes[i]);
                            writer.newLine();
                            writer.newLine();
                        }

                        writer.close();
                        System.out.println("щоденник збережено!");
                    } catch (IOException e) {
                        System.out.println("помилка збереження!");
                    }
                }

                break;
            }

            switch (choice) {

                case 1:
                    if (count >= 50) {
                        System.out.println("щоденник заповнений!");
                        break;
                    }

                    try {
                        System.out.println("введіть дату і час (yyyy-MM-dd HH:mm):");
                        String input = scanner.nextLine();

                        DateTimeFormatter inputFormatter =
                                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

                        LocalDateTime date =
                                LocalDateTime.parse(input, inputFormatter);

                        System.out.println("введіть текст запису:");
                        String text = scanner.nextLine();

                        dates[count] = date;
                        notes[count] = text;
                        count++;

                        System.out.println("запис додано!");

                    } catch (DateTimeParseException e) {
                        System.out.println("невірний формат дати!");
                    }

                    break;

                case 2:
                    try {
                        System.out.println("введіть дату і час для видалення (yyyy-MM-dd HH:mm):");
                        String input = scanner.nextLine();

                        DateTimeFormatter inputFormatter =
                                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

                        LocalDateTime target =
                                LocalDateTime.parse(input, inputFormatter);

                        boolean found = false;

                        for (int i = 0; i < count; i++) {
                            if (dates[i].isEqual(target)) {

                                for (int j = i; j < count - 1; j++) {
                                    dates[j] = dates[j + 1];
                                    notes[j] = notes[j + 1];
                                }

                                count--;
                                found = true;
                                System.out.println("запис видалено!");
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("запис не знайдено!");
                        }

                    } catch (Exception e) {
                        System.out.println("помілка введення!");
                    }

                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("записів немає.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println(
                                    dates[i].format(displayFormatter)
                                            + " -> " + notes[i]
                            );
                        }
                    }
                    break;

                default:
                    System.out.println("невірний вибір!");
            }
        }

        scanner.close();
    }
}