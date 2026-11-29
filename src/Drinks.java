public class Drinks {
    private int Water;
    private int Juice;
    private int Tea;
    private int Coffee;

    public Drinks(int water, int juice, int tea, int coffee) {
        Water = water;
        Juice = juice;
        Tea = tea;
        Coffee = coffee;
    }

    public String getAll() {
        return " Кількість води (шт): " + Water + " Кількість соку (шт): " + Juice + " Кількість чаю (шт): " + Tea + " Кількість кави (шт): " + Coffee;
    }

    public int getWater() {
        return Water;
    }

    public void setWater(int water) {
        Water = water;
    }

    public int getJuice() {
        return Juice;
    }

    public void setJuice(int juice) {
        Juice = juice;
    }

    public int getTea() {
        return Tea;
    }

    public void setTea(int tea) {
        Tea = tea;
    }

    public int getCoffee() {
        return Coffee;
    }

    public void setCoffee(int coffee) {
        Coffee = coffee;
    }
}
