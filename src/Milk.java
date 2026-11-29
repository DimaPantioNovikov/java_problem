public class Milk {
    private int Milk;
    private int Chees;
    private int Sour_cream;
    private int Yogurt;

    public Milk(int milk, int chees, int sour_cream, int yogurt) {
        Milk = milk;
        Chees = chees;
        Sour_cream = sour_cream;
        Yogurt = yogurt;
    }

    public String getAll() {
        return " Кількість пачок молока (шт): " + Milk + " Кількість головок сиру (шт): " + Chees + " Кількість сметани (шт): " + Sour_cream + " Кількість йогурту (шт): " + Yogurt;
    }

    public int getMilk() {
        return Milk;
    }

    public void setMilk(int milk) {
        Milk = milk;
    }

    public int getChees() {
        return Chees;
    }

    public void setChees(int chees) {
        Chees = chees;
    }

    public int getSour_cream() {
        return Sour_cream;
    }

    public void setSour_cream(int sour_cream) {
        Sour_cream = sour_cream;
    }

    public int getYogurt() {
        return Yogurt;
    }

    public void setYogurt(int yogurt) {
        Yogurt = yogurt;
    }
}
