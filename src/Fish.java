public class Fish {
    private int Salmon;
    private int Hake;
    private int Mackerel;
    private int Herring;

    public Fish(int salmon, int hake, int mackerel, int herring) {
        Salmon = salmon;
        Hake = hake;
        Mackerel = mackerel;
        Herring = herring;
    }

    public String getAll() {
        return " Кількість лосося (кг): " + Salmon + " Кількість хека (кг): " + Hake + " Кількість скумбрії (кг): " + Mackerel + " Кількість оселедця (кг): " + Herring;
    }

    public int getSalmon() {
        return Salmon;
    }

    public void setSalmon(int salmon) {
        Salmon = salmon;
    }

    public int getHake() {
        return Hake;
    }

    public void setHake(int hake) {
        Hake = hake;
    }

    public int getMackerel() {
        return Mackerel;
    }

    public void setMackerel(int mackerel) {
        Mackerel = mackerel;
    }

    public int getHerring() {
        return Herring;
    }

    public void setHerring(int herring) {
        Herring = herring;
    }
}
