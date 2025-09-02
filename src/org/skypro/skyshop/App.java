package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;

public class App {
    public static void main(String[] args) {

        Product laptop = new Product("Ноутбук", 50000);
        Product phone = new Product("Смартфон", 25000);
        Product headphones = new Product("Наушники", 5000);
        Product mouse = new Product("Мышь", 1500);
        Product keyboard = new Product("Клавиатура", 3000);
        Product tablet = new Product("Планшет", 20000);


        ProductBasket basket = new ProductBasket();


        System.out.println("1. Добавление продуктов:");
        basket.addProduct(laptop);
        basket.addProduct(phone);
        basket.addProduct(headphones);
        System.out.println("Добавлено 3 продукта\n");
        System.out.println("2. Попытка добавления в заполненную корзину:");
        basket.addProduct(mouse);
        basket.addProduct(keyboard);
        basket.addProduct(tablet);
        System.out.println();
        System.out.println("3. Содержимое корзины:");
        basket.printContents();
        System.out.println();
        System.out.println("4. Общая стоимость корзины: " + basket.getTotalCost() + " руб.");
        System.out.println();
        System.out.println("5. Поиск товаров:");
        String searchProduct1 = "Смартфон";
        System.out.println("Есть ли '" + searchProduct1 + "' в корзине: " + basket.containsProduct(searchProduct1));
        String searchProduct2 = "Планшет";
        System.out.println("Есть ли '" + searchProduct2 + "' в корзине: " + basket.containsProduct(searchProduct2));
        System.out.println();
        System.out.println("7. Очистка корзины...");
        basket.clearBasket();
        System.out.println("Корзина очищена\n");
        System.out.println("8. Содержимое пустой корзины:");
        basket.printContents();
        System.out.println();
        System.out.println("9. Стоимость пустой корзины: " + basket.getTotalCost() + " руб.");
        System.out.println();
        System.out.println("10. Поиск в пустой корзине:");
        System.out.println("Есть ли 'Ноутбук' в корзине: " + basket.containsProduct("Ноутбук"));

        ProductBasket basket2 = new ProductBasket();
        basket2.addProduct(new Product("Книга", 500));
        basket2.addProduct(new Product("Ручка", 50));
        basket2.printContents();
    }
}