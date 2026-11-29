public class Meat {
    private int Beef;
    private int Pork;
    private int Chicken;
    private int Sausage;

    public Meat(int beef, int pork, int chicken, int sausage) {
        Beef = beef;
        Pork = pork;
        Chicken = chicken;
        Sausage = sausage;
    }

    public String getAll() {
        return " Кількість яловичини (кг): " + Beef + " Кількість свинини (кг): " + Pork + " Кількість курятини (кг): " + Chicken + " Кількість ковбаси (кг): " + Sausage;
    }

    public int getBeef() {
        return Beef;
    }

    public void setBeef(int beef) {
        Beef = beef;
    }

    public int getPork() {
        return Pork;
    }

    public void setPork(int pork) {
        Pork = pork;
    }

    public int getChicken() {
        return Chicken;
    }

    public void setChicken(int chicken) {
        Chicken = chicken;
    }

    public int getSausage() {
        return Sausage;
    }

    public void setSausage(int sausage) {
        Sausage = sausage;
    }
}
