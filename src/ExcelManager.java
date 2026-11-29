import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelManager {

    private static final String[] COLUMNS = {
            "Магазин",
            "Робітників працює", "Усього працівників",
            "Картопля (кг)", "Помідори (кг)", "Морква (кг)", "Буряк (кг)",
            "Яблука (кг)", "Зелені яблука (кг)", "Груші (кг)",
            "Молоко (шт)", "Сир (шт)", "Сметана (шт)", "Йогурт (шт)",
            "Яловичина (кг)", "Свинина (кг)", "Курятина (кг)", "Ковбаса (кг)",
            "Рис (пачки)", "Гречка (пачки)", "Вівсянка (пачки)", "Пшоно (пачки)",
            "Лосось (кг)", "Хек (кг)", "Скумбрія (кг)", "Оселедець (кг)",
            "Вода (шт)", "Сік (шт)", "Чай (шт)", "Кава (шт)",
            "Шоколад (шт)", "Цукерки (кг)", "Печиво (уп)", "Торти (шт)"
    };

    public static void saveLibraries(List<Library> libraries, String fileName) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Дані магазинів");

            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            headerStyle.setWrapText(true);

            Row header = sheet.createRow(0);
            for (int i = 0; i < COLUMNS.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(COLUMNS[i]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(i, 18 * 256);
            }
            sheet.setColumnWidth(0, 12 * 256);
            header.setHeightInPoints(42);

            int rowNumber = 1;
            for (Library library : libraries) {
                Row row = sheet.createRow(rowNumber++);
                Storge products = library.getProducts();

                int column = 0;
                row.createCell(column++).setCellValue(rowNumber - 1);
                row.createCell(column++).setCellValue(library.getPersonall().getWorck_person());
                row.createCell(column++).setCellValue(library.getPersonall().getAll_person());

                Veg veg = products.getVegatable();
                row.createCell(column++).setCellValue(veg.getPotatoes());
                row.createCell(column++).setCellValue(veg.getTomatoes());
                row.createCell(column++).setCellValue(veg.getCarrot());
                row.createCell(column++).setCellValue(veg.getBeet());

                Fru fruits = products.getFruits();
                row.createCell(column++).setCellValue(fruits.getAplle());
                row.createCell(column++).setCellValue(fruits.getGreen_Aplle());
                row.createCell(column++).setCellValue(fruits.getPear());

                Milk milk = products.getMilk_Product();
                row.createCell(column++).setCellValue(milk.getMilk());
                row.createCell(column++).setCellValue(milk.getChees());
                row.createCell(column++).setCellValue(milk.getSour_cream());
                row.createCell(column++).setCellValue(milk.getYogurt());

                Meat meat = products.getMeat_Product();
                row.createCell(column++).setCellValue(meat.getBeef());
                row.createCell(column++).setCellValue(meat.getPork());
                row.createCell(column++).setCellValue(meat.getChicken());
                row.createCell(column++).setCellValue(meat.getSausage());

                Cer cereals = products.getCereals();
                row.createCell(column++).setCellValue(cereals.getRice());
                row.createCell(column++).setCellValue(cereals.getBuckwheat());
                row.createCell(column++).setCellValue(cereals.getOatmeal());
                row.createCell(column++).setCellValue(cereals.getMillet());

                Fish fish = products.getFish_Product();
                row.createCell(column++).setCellValue(fish.getSalmon());
                row.createCell(column++).setCellValue(fish.getHake());
                row.createCell(column++).setCellValue(fish.getMackerel());
                row.createCell(column++).setCellValue(fish.getHerring());

                Drinks drinks = products.getDrinks_Product();
                row.createCell(column++).setCellValue(drinks.getWater());
                row.createCell(column++).setCellValue(drinks.getJuice());
                row.createCell(column++).setCellValue(drinks.getTea());
                row.createCell(column++).setCellValue(drinks.getCoffee());

                Sweets sweets = products.getSweets_Product();
                row.createCell(column++).setCellValue(sweets.getChocolate());
                row.createCell(column++).setCellValue(sweets.getCandy());
                row.createCell(column++).setCellValue(sweets.getCookies());
                row.createCell(column).setCellValue(sweets.getCake());
            }

            sheet.createFreezePane(1, 1);
            sheet.setAutoFilter(new org.apache.poi.ss.util.CellRangeAddress(0, libraries.size(), 0, COLUMNS.length - 1));

            try (FileOutputStream output = new FileOutputStream(fileName)) {
                workbook.write(output);
            }
        }
    }

    public static List<Library> loadLibraries(String fileName) throws IOException {
        List<Library> libraries = new ArrayList<>();

        try (FileInputStream input = new FileInputStream(fileName);
             Workbook workbook = new XSSFWorkbook(input)) {

            Sheet sheet = workbook.getSheet("Дані магазинів");
            if (sheet == null) {
                return libraries;
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null || row.getCell(0) == null) {
                    continue;
                }

                int column = 1;
                Units units = new Units(
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Veg veg = new Veg(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Fru fruits = new Fru(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Milk milk = new Milk(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Meat meat = new Meat(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Cer cereals = new Cer(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Fish fish = new Fish(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Drinks drinks = new Drinks(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++)
                );

                Sweets sweets = new Sweets(
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column++),
                        getNumber(row, column)
                );

                Storge storage = new Storge(veg, fruits, milk, meat, cereals, fish, drinks, sweets);
                libraries.add(new Library(units, storage));
            }
        }

        return libraries;
    }

    private static int getNumber(Row row, int column) {
        Cell cell = row.getCell(column);
        if (cell == null) {
            return 0;
        }
        switch (cell.getCellType()) {
            case NUMERIC:
                return (int) Math.round(cell.getNumericCellValue());
            case FORMULA:
                // Результат формули може бути числом або текстом.
                if (cell.getCachedFormulaResultType() == CellType.NUMERIC) {
                    return (int) Math.round(cell.getNumericCellValue());
                }
                return parseInt(cell.getStringCellValue());
            case STRING:
                return parseInt(cell.getStringCellValue());
            default: // BLANK, BOOLEAN, ERROR
                return 0;
        }
    }

    // Не падаємо, якщо користувач ввів у вікні текст замість числа ("abc", "12,5", порожньо).
    private static int parseInt(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }
        try {
            return (int) Math.round(Double.parseDouble(text.trim().replace(',', '.')));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
