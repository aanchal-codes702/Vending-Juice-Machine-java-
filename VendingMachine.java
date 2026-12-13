import java.util.ArrayList;



public class VendingMachine {

    private ArrayList<Product> juices=new ArrayList<>();
    public VendingMachine(){
        juices.add(new Product("J1","Orange Juice",60.0,5));
        juices.add(new Product("J2","Apple Juice",50.5,7));
        juices.add(new Product("J3","Grape Juice",55.0,10));
        juices.add(new Product("J4","Mango Juice",65.0,3));
        juices.add(new Product("J5","Pineapple Juice",70.0,8));
    }

    public void displayJuices(){
        System.out.println("Available Juices:");
        for(Product juice:juices){
            System.out.println(juice.getCode()+" - "+juice.getName()+" - Price: "+juice.getPrice()+" - Stock: "+juice.getStock());
        }
    }

    public void buyJuice(String code, double cash){
        for(Product juice:juices){
            if(juice.getCode().equals(code)){
                if(juice.getStock()>0){
                    if(cash>=juice.getPrice()){
                        juice.reduceStock();
                        double change=cash-juice.getPrice();
                        System.out.println("You have purchased "+juice.getName()+". Your change is: "+change);
                    }else{
                        System.out.println("Insufficient cash. Please insert at least: "+juice.getPrice());
                    }
                }else{
                    System.out.println("Sorry, "+juice.getName()+" is out of stock.");
                }
                return;
            }
        }
        System.out.println("Invalid code. Please try again.");
    }

    public void restockJuice(String code, int amount) {
        for (Product juice : juices) {
            if (juice.getCode().equalsIgnoreCase(code)) {
                juice.addStock(amount);
                System.out.println("Restocked " + juice.getName() + "! New stock: " + juice.getStock());
                return;
            }
        }
        System.out.println("Invalid code. Could not restock.");
    }

  

}
