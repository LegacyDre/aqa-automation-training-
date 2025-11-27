package com.andriibulavin;

public class VariablesDemo {

    public static void main(String[] args) {
        int age = 35;
        double temperature = 36.6;
        boolean isAutomation = true;
        String name = "Andrii";

        double price = 99.99;

        int a = 10;
        int b = 3;
        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        double quotient = (double) a / b;
        double averageAB = (a + b) / 2.0;

        double x = 4.5;
        double y = 7.0;
        double z = 6.5;
        double averageXYZ = (x + y + z) / 3;

        String firstName = "Andrii";
        String lastName = "Bulavin";
        String fullName = firstName + " " + lastName;

        System.out.println("Возраст: " + age);
        System.out.println("Температура: " + temperature);
        System.out.println("Автоматизация? " + isAutomation);
        System.out.println("Имя: " + name);

        System.out.println("Цена: " + price);

        System.out.println("Сумма: " + sum);
        System.out.println("Разность: " + difference);
        System.out.println("Произведение: " + product);
        System.out.println("Частное: " + quotient);
        System.out.println("Среднее (a и b): " + averageAB);

        System.out.println("Среднее (x, y, z): " + averageXYZ);

        System.out.println("Полное имя: " + fullName);
    }
}