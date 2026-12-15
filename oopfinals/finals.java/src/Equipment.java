class Equipment{
    private String item;
    private int duration;
    private int demand;
    private int quantity;

    Equipment(String item, int duration, int demand, int quantity){
        this.item = item;
        this.duration = duration;
        this.demand = demand;
        this.quantity = quantity;
    }

    protected boolean getavailability(int demand, int quantity){
        return demand <= this.quantity;
    }

    protected void borrowing (boolean isAvailable, Borrower Borrower){
        System.out.println("\n=== " + item + " Availability Check ===");
        System.out.println("Borrowing "+ this.demand +" " + item);

        if (isAvailable == false){
            System.out.println("Sorry, but the remaining equipment is insufficient.");
        }
        else {
            System.out.println("The equipment is available.");
            Borrower.IDsurrender();

        }
    }
    protected void CheckCondition(String item, int duration) {
        System.out.println("=== " + this.duration + " hours later ===");
        System.out.println("The duration has elapsed. Please return the " + item);
    }
}