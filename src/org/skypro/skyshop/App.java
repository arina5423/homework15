package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;

public class App {
    public static void main(String[] args) {
        SimpleProduct laptop = new SimpleProduct("Ноутбук", 50000);
        SimpleProduct phone = new SimpleProduct("Смартфон", 25000);
        DiscountedProduct headphones = new DiscountedProduct("Наушники", 8000, 25); // 25% скидка
        DiscountedProduct mouse = new DiscountedProduct("Мышь", 2000, 10); // 10% скидка
        FixPriceProduct keyboard = new FixPriceProduct("Клавиатура");
        FixPriceProduct tablet = new FixPriceProduct("Планшет");

        ProductBasket basket = new ProductBasket();

        System.out.println("=== Демонстрация работы корзины с разными типами товаров ===\n");

        System.out.println("1. Добавление продуктов:");
        basket.addProduct(laptop);
        basket.addProduct(phone);
        basket.addProduct(headphones);
        basket.addProduct(mouse);
        basket.addProduct(keyboard);
        System.out.println("Добавлено 5 продуктов\n");

        System.out.println("2. Попытка добавления в заполненную корзину:");
        basket.addProduct(tablet);
        System.out.println();

        System.out.println("3. Содержимое корзины:");
        basket.printContents();
        System.out.println();

        System.out.println("4. Общая стоимость корзины: " + basket.getTotalCost() + " руб.");
        System.out.println();

        System.out.println("5. Поиск товаров:");
        System.out.println("Есть ли 'Смартфон' в корзине: " + basket.containsProduct("Смартфон"));
        System.out.println("Есть ли 'Планшет' в корзине: " + basket.containsProduct("Планшет"));
        System.out.println();

        System.out.println("6. Очистка корзины...");
        basket.clearBasket();
        System.out.println("Корзина очищена\n");


        System.out.println("7. Демонстрация с другой корзиной:");
        ProductBasket basket2 = new ProductBasket();
        basket2.addProduct(new SimpleProduct("Книга", 500));
        basket2.addProduct(new DiscountedProduct("Ручка", 100, 50)); // 50% скидка
        basket2.addProduct(new FixPriceProduct("Блокнот"));
        basket2.printContents();
    }
}