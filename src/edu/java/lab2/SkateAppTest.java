
package edu.java.lab2;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkateAppTest {

    // 1. Проверка корректных данных
    @Test
    public void testValidData() throws Exception {
        SkateApp.validate("Edea", "Overture", "250",
                          "Начальный", "15000");
    }

    // 2. Проверка пустого поля "Бренд"
    @Test(expected = EmptyFieldException.class)
    public void testEmptyBrand() throws Exception {
        SkateApp.validate("", "Overture", "250",
                          "Начальный", "15000");
    }

    // 3. Проверка пустого поля "Модель"
    @Test(expected = EmptyFieldException.class)
    public void testEmptyModel() throws Exception {
        SkateApp.validate("Edea", "", "250",
                          "Начальный", "15000");
    }

    // 4. Проверка пустого поля "Размер"
    @Test(expected = EmptyFieldException.class)
    public void testEmptySize() throws Exception {
        SkateApp.validate("Edea", "Overture", "",
                          "Начальный", "15000");
    }

    // 5. Проверка пустого поля "Уровень"
    @Test(expected = EmptyFieldException.class)
    public void testEmptyLevel() throws Exception {
        SkateApp.validate("Edea", "Overture", "250",
                          "", "15000");
    }

    // 6. Проверка пустого поля "Цена"
    @Test(expected = EmptyFieldException.class)
    public void testEmptyPrice() throws Exception {
        SkateApp.validate("Edea", "Overture", "250",
                          "Начальный", "");
    }

    // 7. Проверка отрицательной цены
    @Test(expected = InvalidPriceException.class)
    public void testNegativePrice() throws Exception {
        SkateApp.validate("Edea", "Overture", "250",
                          "Начальный", "-100");
    }

    // 8. Проверка нечисловой цены
    @Test(expected = InvalidPriceException.class)
    public void testInvalidPrice() throws Exception {
        SkateApp.validate("Edea", "Overture", "250",
                          "Начальный", "abc");
    }
}
