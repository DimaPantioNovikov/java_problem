public class Fru {
    private int Aplle;
    private int Green_Aplle;
    private int Pear;

    public Fru(int aplle, int green_Aplle, int pear) {
        Aplle = aplle;
        Green_Aplle = green_Aplle;
        Pear = pear;
    }

    public String getAll() {
        return " Кількість простих яблук (кг): " + Aplle + " Кількість зелених яблук (кг): " + Green_Aplle + " Кількість груш (кг): " + Pear;
    }

    public int getAplle() {
        return Aplle;
    }

    public void setAplle(int aplle) {
        Aplle = aplle;
    }

    public int getGreen_Aplle() {
        return Green_Aplle;
    }

    public void setGreen_Aplle(int green_Aplle) {
        Green_Aplle = green_Aplle;
    }

    public int getPear() {
        return Pear;
    }

    public void setPear(int pear) {
        Pear = pear;
    }
}
