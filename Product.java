public class Product {
    private String nameProduct;
    private int countOfProduct;
    private int cost;
    protected String characteristic;
    protected int rating;

    public Product() {
        product();
    }
    // якщо користувач захоче поставити оцінку
    public void resp() {
        Response rsp = new Response();
        System.out.println(rsp);
    }
    // коли користувач обрав що хоче купити
    public void basket() {
//        Basket bs = new Basket();
//        bs.basket(nameProduct(ці змінні будуть мати значення), countOfProduct(ці також), cost);
//        Приклад - bs.basket("Планшет" , 10, 5000);
    }

    public void product() {
        String nameproduct = nameProduct;
        int costproduct = countOfProduct;
        String chatacter = characteristic;
        int ratings = rating;
        int countproduct = countOfProduct;
//      вивід продуктів на екран
    }
}
