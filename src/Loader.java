
public class Loader {

    //TODO 5.2. Создайте в гл.классе Loader метод генерации котёнка private static Cat getKitten() с весом 1100 грамм
    // TODO 5.2. In the main class Loader, create a method for generating a kitten private static Cat getKitten() with a weight of 1100 grams
    private static Cat getKitten()
    {
        return new Cat (1100);
    }

    public static void main(String[] args) {

        Cat murka = new Cat();
        Cat puschok = new Cat();
        Cat knopa = new Cat();
        Cat vaska = new Cat();
        Cat bazilio = new Cat();
        Cat lesia = new Cat();

        Cat alisa = new Cat(5000); //Создаем кошку с весом, переданным в НОВЫЙ конструктор

        //TODO 1.1. Выведите в консоли вес созданных кошек
        //TODO 1.1. Print the weight of the created cats in the console
        System.out.println("Васька весит / Vaska weighs: " + vaska.getWeight());
        System.out.println("Базилио весит / Bazilio weighs: " + bazilio.getWeight());
        System.out.println("Кнопа весит / Knopa weighs: " + knopa.getWeight());
        System.out.println("Леся весит / Lesia weighs: " + lesia.getWeight());
        System.out.println("Мурка весит / Murka weighs: " + murka.getWeight());
        System.out.println("Пушок весит / Pushok weighs: " + puschok.getWeight());
        System.out.println();

        //TODO 1.2. Покормите двух кошек, после этого распечатайте их вес
        //TODO 1.2. Feed two cats, then print their weight
        murka.feed(murka.getWeight() / 50);
        System.out.println("Мурку покормили, вес составляет / Murka was fed, the weight is: " + murka.getWeight());
        puschok.feed(puschok.getWeight() / 40);
        System.out.println("Пушка покормили, вес составляет / Pushok was fed, the weight is: " + puschok.getWeight());
        System.out.println();

        //TODO 1.3. Перекормите кошку, чтобы ее статус стал Exploded
        //TODO 1.3. Overfeed a cat so that its status becomes Exploded
        System.out.println("Вес Кнопы ДО / Knopa’s weight BEFORE: " + knopa.getWeight());
        do knopa.feed(knopa.getWeight() / 60);
        while (knopa.weight <= 9000);
        System.out.println("Кнопу перекормили, его вес / Knopa was overfed, his weight is: " + knopa.getWeight() + ", статус / status: " + knopa.getStatus());
        System.out.println();

        //TODO 1.4. «Замяукайте» кошку до статуса Dead
        //TODO 1.4. Make the cat meow until its status becomes Dead
        System.out.println("Вес Базилио ДО / Bazilio’s weight BEFORE: " + bazilio.getWeight());
        do bazilio.meow();
        while (bazilio.weight >= 1000);
        System.out.println("Вес Базилио ПОСЛЕ / Bazilio’s weight AFTER: " + bazilio.getWeight() + ", статус / status: " + bazilio.getStatus());
        System.out.println("\n---------------------------------------------------\n");

        System.out.println("Вес Леси ДО / Lesia’s weight BEFORE: " + lesia.getWeight());
        lesia.feed(150.0);
        System.out.println("Сумма съеденной еды текущей кошки / Total food eaten by the current cat: " + lesia.amountFood());
        lesia.pee();
        lesia.pee();
        lesia.pee();
        System.out.println("Сумма съеденной еды текущей кошки после туалета / Total food eaten by the current cat after toilet: " + lesia.amountFood());
        System.out.println("Вес Леси ПОСЛЕ / Lesia’s weight AFTER: " + lesia.getWeight());
        System.out.println("\n---------------------------------------------------\n");

        System.out.println("Счетчик кошек / Cat counter: " + Cat.getCount());
        System.out.println("Мурка жива? / Is Murka alive? " + murka.isCatAlive());
        System.out.println("Пушок жив? / Is Pushok alive? " + puschok.isCatAlive());
        System.out.println("Васька жив? / Is Vaska alive? " + vaska.isCatAlive());
        System.out.println("Кнопа жива? / Is Knopa alive? " + knopa.isCatAlive() + ", вес / weight: " + knopa.getWeight());
        System.out.println("Леся жива? / Is Lesia alive? " + lesia.isCatAlive());
        System.out.println("Базилио жив? / Is Bazilio alive? " + bazilio.isCatAlive() + ", вес / weight: " + bazilio.getWeight());
        System.out.println("\n---------------------------------------------------\n");

        System.out.println("Задание со * / Task with * : ");
        bazilio.drink(100.0);
        bazilio.feed(400.0);
        bazilio.meow();
        bazilio.pee();
        System.out.println("\n---------------------------------------------------\n");

        System.out.println("Создаем кошку с весом, переданным в НОВЫЙ конструктор / Creating a cat with the weight passed to the NEW constructor");
        System.out.println("Ее вес / Its weight: " + alisa.getWeight());
        System.out.println("\n---------------------------------------------------\n");

        Cat cat1 = getKitten();
        Cat cat2 = getKitten();
        Cat cat3 = getKitten();
        System.out.println("Котёнок 1 / Kitten 1 : " + cat1.getWeight());
        System.out.println("Котёнок 2 / Kitten 2 : " + cat2.getWeight());
        System.out.println("Котёнок 3 / Kitten 3 : " + cat3.getWeight());
    }
}