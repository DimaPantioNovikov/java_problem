public class Storge {
    private Veg Vegatable;
    private Fru Fruits;
    private Milk Milk_Product;
    private Meat Meat_Product;
    private Cer Cereals;
    private Fish Fish_Product;
    private Drinks Drinks_Product;
    private Sweets Sweets_Product;

    public Storge(Veg vegatable, Fru fruits, Milk milk_Product, Meat meat_Product, Cer cereals, Fish fish_Product, Drinks drinks_Product, Sweets sweets_Product) {
        Vegatable = vegatable;
        Fruits = fruits;
        Milk_Product = milk_Product;
        Meat_Product = meat_Product;
        Cereals = cereals;
        Fish_Product = fish_Product;
        Drinks_Product = drinks_Product;
        Sweets_Product = sweets_Product;
    }

    public String getAll() {
        return " Овочі: " + Vegatable.getAll() + " Фрукти: " + Fruits.getAll() + " Молочна продукція: " + Milk_Product.getAll() + " Мясна продукція: " + Meat_Product.getAll() + " Крупи: " + Cereals.getAll() + " Риба: " + Fish_Product.getAll() + " Напої: " + Drinks_Product.getAll() + " Солодощі: " + Sweets_Product.getAll();
    }

    public Veg getVegatable() {
        return Vegatable;
    }

    public void setVegatable(Veg vegatable) {
        Vegatable = vegatable;
    }

    public Fru getFruits() {
        return Fruits;
    }

    public void setFruits(Fru fruits) {
        Fruits = fruits;
    }

    public Milk getMilk_Product() {
        return Milk_Product;
    }

    public void setMilk_Product(Milk milk_Product) {
        Milk_Product = milk_Product;
    }

    public Meat getMeat_Product() {
        return Meat_Product;
    }

    public void setMeat_Product(Meat meat_Product) {
        Meat_Product = meat_Product;
    }

    public Cer getCereals() {
        return Cereals;
    }

    public void setCereals(Cer cereals) {
        Cereals = cereals;
    }

    public Fish getFish_Product() {
        return Fish_Product;
    }

    public void setFish_Product(Fish fish_Product) {
        Fish_Product = fish_Product;
    }

    public Drinks getDrinks_Product() {
        return Drinks_Product;
    }

    public void setDrinks_Product(Drinks drinks_Product) {
        Drinks_Product = drinks_Product;
    }

    public Sweets getSweets_Product() {
        return Sweets_Product;
    }

    public void setSweets_Product(Sweets sweets_Product) {
        Sweets_Product = sweets_Product;
    }
}
