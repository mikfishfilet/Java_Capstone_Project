public class Transaction {

    private String description;
    private String category;
    private double amount;
    private String type;


    public Transaction(String description, String category, double amount, String type) {
        this.description = description;
        this.category = category;
        this.amount = amount;
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public void displayTransaction() {
        System.out.println(type + " | " + description +
                " | " + category + " | $" + String.format("%.2f", amount));
    }
}
