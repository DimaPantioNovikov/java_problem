public class Units {
    private int Worck_person;
    private int All_person;

    public Units(int worck_person, int all_person) {
        Worck_person = worck_person;
        All_person = all_person;
    }

    public String getAll() {
        return "Робітників взагалом: " + All_person + " Працює на даний момент: " + Worck_person;
    }

    public int getWorck_person() {
        return Worck_person;
    }

    public void setWorck_person(int worck_person) {
        Worck_person = worck_person;
    }

    public int getAll_person() {
        return All_person;
    }

    public void setAll_person(int all_person) {
        All_person = all_person;
    }
}
