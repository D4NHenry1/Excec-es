package excecoesTreatment.controlEstoque;

public class Product {
    private String name;
    private int stock;

    public Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    public void remove(int quantity) {
        if (quantity > stock) {
            throw new OutOfStockException(name, stock, quantity);
        }

        stock -= quantity;
        System.out.println(quantity + " unidades removidas de " + name +
                ". Estoque atual: " + stock);
    }
}