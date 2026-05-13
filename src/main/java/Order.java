public class Order {

    private Long id;
    private int amount;

    public Order(Long id, int amount) {
        this.id = id;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }
}
