public class Library {
    private Units Personall;
    private Storge Products;

    public Library(Units personall, Storge products) {
        Personall = personall;
        Products = products;
    }

    public String getAll() {
        return "Магазин: " + Personall.getAll() + Products.getAll();
    }

    public Units getPersonall() {
        return Personall;
    }

    public void setPersonall(Units personall) {
        Personall = personall;
    }

    public Storge getProducts() {
        return Products;
    }

    public void setProducts(Storge products) {
        Products = products;
    }
}
