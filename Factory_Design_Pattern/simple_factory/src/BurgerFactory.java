import java.util.*;

interface Burger{
    public abstract void prepare();

}

class SimpleBurger implements Burger{
    public void prepare(){
        System.out.printf("\nMaking a --SIMPLE BURGER--\n");
    }
}

class CheeseBurger implements Burger{

    public void prepare(){
        System.out.printf("\nMaking a --CHEESE BURGER--\n");
    }
}
class StandardBurger implements Burger{

    public void prepare(){
        System.out.printf("\nMaking a --STANDARD BURGER--\n");
    }
}
class PremiumBurger implements Burger{

    public void prepare(){
        System.out.printf("\nMaking a --PREMIUM BURGER--\n");
    }
}


public class BurgerFactory{
    public Burger CreateBurger(String type){
        switch (type){
            case "SIMPLE":
                    return new SimpleBurger();
                
            case "CHEESE":
                    return new CheeseBurger();
                
            case "STANDARD":
                    return new StandardBurger();
            case "PREMIUM":
                    return new PremiumBurger();
            default:
                System.out.printf("\nGive a valid Burger type in all caps\n");
        }
        return null;
    }


    public static void main(String args[]){
        System.out.printf("\n Give a valid burger type from the given types\n\t(SIMPLE\tSTANDARD\tCHEESE\tPREMIUM\t)\n");
        Scanner sc=new Scanner(System.in);
        String type=sc.nextLine();
        BurgerFactory bFactory=new BurgerFactory();
        Burger burger=bFactory.CreateBurger(type);
        if(burger!=null){
            burger.prepare();  
        }
        sc.close();
    }

}