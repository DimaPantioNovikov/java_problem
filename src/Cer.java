public class Cer {
    private int Rice;
    private int Buckwheat;
    private int Oatmeal;
    private int Millet;

    public Cer(int rice, int buckwheat, int oatmeal, int millet) {
        Rice = rice;
        Buckwheat = buckwheat;
        Oatmeal = oatmeal;
        Millet = millet;
    }

    public String getAll() {
        return " Кількість пачок рису (шт): " + Rice + " Кількість пачок гречки (шт): " + Buckwheat + " Кількість пачок вівсянки (шт): " + Oatmeal + " Кількість пачок пшона (шт): " + Millet;
    }

    public int getRice() {
        return Rice;
    }

    public void setRice(int rice) {
        Rice = rice;
    }

    public int getBuckwheat() {
        return Buckwheat;
    }

    public void setBuckwheat(int buckwheat) {
        Buckwheat = buckwheat;
    }

    public int getOatmeal() {
        return Oatmeal;
    }

    public void setOatmeal(int oatmeal) {
        Oatmeal = oatmeal;
    }

    public int getMillet() {
        return Millet;
    }

    public void setMillet(int millet) {
        Millet = millet;
    }
}
