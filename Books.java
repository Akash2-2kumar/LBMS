class Books {
    static int a = 0;
    int book_id = 0;
    String book_name;
    String Writer_name;
    int price;
    int quantity;

    Books(String book_name, String Writer_name, int price, int quantity) {
        this.book_name = book_name;
        this.Writer_name = Writer_name;
        this.price = price;
        this.quantity = quantity;
        this.book_id = a;
        a++;
    }

    public int getBook_id() {
        return book_id;
    }

    public String getBook_name() {
        return book_name;
    }

    public String getWriter_name() {
        return Writer_name;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

}