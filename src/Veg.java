public class Veg {
    private int Potatoes;
    private int Tomatoes;
    private int Carrot;
    private int Beet;

    public Veg(int potatoes, int tomatoes, int carrot, int beet) {
        Potatoes = potatoes;
        Tomatoes = tomatoes;
        Carrot = carrot;
        Beet = beet;
    }

    public String getAll() {
        return " Кількість картоплі (кг): " + Potatoes + " Кількість помідор (кг): " + Tomatoes + " Кількість моркви (кг): " + Carrot + " Кількість буряку (кг): " + Beet;
    }

    public int getPotatoes() {
        return Potatoes;
    }

    public void setPotatoes(int potatoes) {
        Potatoes = potatoes;
    }

    public int getTomatoes() {
        return Tomatoes;
    }

    public void setTomatoes(int tomatoes) {
        Tomatoes = tomatoes;
    }

    public int getCarrot() {
        return Carrot;
    }

    public void setCarrot(int carrot) {
        Carrot = carrot;
    }

    public int getBeet() {
        return Beet;
    }

    public void setBeet(int beet) {
        Beet = beet;
    }
}
