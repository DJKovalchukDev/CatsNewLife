
public class Cat
{
    private double originWeight;
    public double weight;

    private double amountFood;
    public static int count;

    public static final int EYES_COUNT = 2;
    public static final double MIN_WEIGHT = 1000;
    public static final double MAX_WEIGHT = 9000;

    //TODO 2.1. Создайте в классе Cat метод, который возвращает сумму съеденной еды текущей кошки
    // TODO 2.1. Create a method in the Cat class that returns the total amount of food eaten by the current cat
    public double amountFood()
    {
        return amountFood;
    }

    //TODO 2.2. Создайте в классе Cat метод «Сходить в туалет» pee(), который уменьшает вес кошки и что-нибудь печатает
    // TODO 2.2. Create a method in the Cat class “Go to toilet” pee(), which decreases the cat’s weight and prints something
    public void pee()
    {
        if(isCatAlive()){
            weight = weight - 20;
            System.out.println("Кошка сходила в туалет / The cat went to the toilet");
        }
        else {
            System.out.println("Кошка не может сходить в туалет, она мертва :( / The cat cannot go to the toilet, it is dead :(");
        }
    }

    // TODO 3.2. Создайте статический метод getCount(), который возвращает количество кошек
    // TODO 3.2. Create a static method getCount() that returns the number of cats
    public static int getCount()
    {
        return count;
    }

    // TODO 3.3. Задание со *: придумайте способ,проверяющий,жива ли кошка (на основе её веса)
    // TODO 3.3. Task with *: come up with a way to check if the cat is alive (based on its weight)
    public  boolean isCatAlive()
    {
        if (weight < MIN_WEIGHT || weight > MAX_WEIGHT) {
            return false;
        } else {
            return true;
        }
    }

    public Cat()
    {
        weight = 1500.0 + 3000.0 * Math.random();
        originWeight = weight;
        count = count + 1;
    }

    // TODO 5.1. Сделайте в классе Cat ещё один конструктор,чтобы создать кошку с весом,переданным в конструктор
    // TODO 5.1. Create another constructor in the Cat class to create a cat with the weight passed to the constructor
    public Cat (double weight)
    {
        this.weight = weight;
    }

    public void meow()
    {
        if(isCatAlive()) {
            weight = weight - 1;
            System.out.println("Meow");
            if (weight < MIN_WEIGHT)
                count = count - 1;
        }
        else {
            System.out.println("Вы пытаетесь ЗАМЯУКАТЬ мёртвую кошку :( / You are trying to MEOW a dead cat :(");
        }
    }

    public void feed(Double amount)
    {
        if(isCatAlive()){
            weight = weight + amount;
            amountFood = amountFood + amount;
            if(weight > MAX_WEIGHT)
                count = count - 1;
        }
        else {
            System.out.println("Вы пытаетесь НАКОРМИТЬ мёртвую кошку :( / You are trying to FEED a dead cat :(");
        }
    }

    public void drink(Double amount)
    {
        if(isCatAlive()){
            weight = weight + amount;
        }
        else {
            System.out.println("Вы пытаетесь НАПОИТЬ мёртвую кошку :( / You are trying to GIVE WATER to a dead cat :(");
        }
    }

    public Double getWeight()
    {
        return weight;
    }

    public String getStatus()
    {
        if(weight < MIN_WEIGHT) {
            return "Dead";
        }
        else if(weight > MAX_WEIGHT) {
            return "Exploded";
        }
        else if(weight > originWeight) {
            return "Sleeping";
        }
        else {
            return "Playing";
        }
    }
}