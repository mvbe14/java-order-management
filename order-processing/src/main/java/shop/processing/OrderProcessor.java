package shop.processing;

public class OrderProcessor<T extends Product> {
    private final T product;

    public OrderProcessor(T product) {
        if (product == null) throw new IllegalArgumentException("Missing product");
        this.product = product;
    }

    public T process() {
        System.out.println("Processing " + product.getName() + " in " + Thread.currentThread().getName());
        return product;
    }
}
