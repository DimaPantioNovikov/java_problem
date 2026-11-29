public class Sweets {
    private int Chocolate;
    private int Candy;
    private int Cookies;
    private int Cake;

    public Sweets(int chocolate, int candy, int cookies, int cake) {
        Chocolate = chocolate;
        Candy = candy;
        Cookies = cookies;
        Cake = cake;
    }

    public String getAll() {
        return " Кількість шоколаду (шт): " + Chocolate + " Кількість цукерок (кг): " + Candy + " Кількість печива (уп): " + Cookies + " Кількість тортів (шт): " + Cake;
    }

    public int getChocolate() {
        return Chocolate;
    }

    public void setChocolate(int chocolate) {
        Chocolate = chocolate;
    }

    public int getCandy() {
        return Candy;
    }

    public void setCandy(int candy) {
        Candy = candy;
    }

    public int getCookies() {
        return Cookies;
    }

    public void setCookies(int cookies) {
        Cookies = cookies;
    }

    public int getCake() {
        return Cake;
    }

    public void setCake(int cake) {
        Cake = cake;
    }
}
