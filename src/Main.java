import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Main {

    /* Works both from the project directory and when Main is run from src/. */
    private static final String FILE_NAME = getDataFileName();

    private static String getDataFileName() {
        Path fileInSourceDirectory = Path.of("src", "Library_Store_Data.xlsx");
        return Files.exists(fileInSourceDirectory)
                ? fileInSourceDirectory.toString()
                : "Library_Store_Data.xlsx";
    }

    public static void main(String[] args) {

        Library[] libraries ={
                new Library(new Units(15, 30),new Storge(new Veg(25, 15, 10, 10),new Fru(15, 10, 10),new Milk(30, 45, 50, 150),new Meat(25, 15, 20, 10),new Cer(25, 35, 15, 50),new Fish(10, 20, 15, 12),new Drinks(100, 45, 30, 25),new Sweets(35, 20, 40, 8))),

                new Library(new Units(20, 35),new Storge(new Veg(30, 20, 15, 25),new Fru(20, 15, 10),new Milk(40, 35, 60, 120),new Meat(30, 20, 25, 15),new Cer(35, 25, 20, 45),new Fish(15, 18, 12, 20),new Drinks(120, 50, 35, 30),new Sweets(40, 25, 35, 10))),

                new Library(new Units(12, 25),new Storge(new Veg(15, 20, 10, 15),new Fru(25, 20, 15),new Milk(50, 40, 35, 100),new Meat(20, 25, 15, 10),new Cer(20, 30, 25, 40),new Fish(8, 15, 10, 18),new Drinks(90, 40, 25, 20),new Sweets(25, 30, 20, 6))),

                new Library(new Units(18, 40),new Storge(new Veg(35, 25, 20, 15),new Fru(30, 15, 20),new Milk(45, 50, 40, 130),new Meat(35, 25, 20, 15),new Cer(40, 30, 20, 55),new Fish(12, 22, 16, 14),new Drinks(140, 60, 40, 35),new Sweets(45, 35, 50, 12))),

                new Library(new Units(10, 20),new Storge(new Veg(20, 15, 25, 10),new Fru(15, 25, 10),new Milk(25, 35, 45, 90),new Meat(15, 20, 25, 10),new Cer(25, 20, 15, 35),new Fish(6, 12, 8, 10),new Drinks(70, 30, 20, 15),new Sweets(20, 15, 25, 5))),

                new Library(new Units(25, 45),new Storge(new Veg(40, 30, 20, 25),new Fru(35, 25, 20),new Milk(60, 55, 50, 180),new Meat(40, 30, 25, 20),new Cer(45, 35, 25, 60),new Fish(20, 25, 18, 22),new Drinks(160, 70, 50, 45),new Sweets(55, 40, 60, 15))),

                new Library(new Units(15, 30),new Storge(new Veg(25, 20, 15, 20),new Fru(20, 15, 25),new Milk(35, 45, 40, 110),new Meat(25, 20, 15, 20),new Cer(30, 25, 20, 45),new Fish(11, 17, 13, 16),new Drinks(110, 45, 32, 28),new Sweets(30, 25, 45, 9)))
        };

        try {
            File excelFile = new File(FILE_NAME);

            // Якщо Excel-файлу ще немає, створюємо його з початковими даними.
            if (!excelFile.exists()) {
                ExcelManager.saveLibraries(Arrays.asList(libraries), FILE_NAME);
                System.out.println("Excel-файл створено: " + FILE_NAME);
            }

            // Завантажуємо дані магазинів з Excel-файлу.
            List<Library> loadedLibraries = ExcelManager.loadLibraries(FILE_NAME);

            for (Library c : loadedLibraries) {
                System.out.println(c.getAll());
            }

            // Якщо змінив дані в об'єктах Java і хочеш записати їх в Excel,
            // виклич цей метод після внесення змін:
            // ExcelManager.saveLibraries(loadedLibraries, FILE_NAME);

        } catch (IOException e) {
            System.out.println("Помилка роботи з Excel-файлом: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
