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
class CheeseWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Cheesy Wheat Burger with bun, patty, and ketchup!");
    }
}
class SimpleWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Simple Wheat Burger with bun, patty, and ketchup!");
    }
}

class StandardWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Standard Wheat Burger with bun, patty, cheese, and lettuce!");
    }
}

class PremiumWheatBurger implements Burger {
    public void prepare() {
        System.out.println("Preparing Premium Wheat Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}


// BURGER FACTORY ---- //
interface BurgerFactory{
    abstract public Burger CreateBurger(String type);
}

 class BurgerKing implements BurgerFactory{
    @Override
    public Burger CreateBurger(String type){
        switch (type){
            case "SIMPLE":
                    return new SimpleWheatBurger();
                
            case "CHEESE":
                    return new CheeseWheatBurger();
                
            case "STANDARD":
                    return new StandardWheatBurger();
            case "PREMIUM":
                    return new PremiumWheatBurger();
            default:
                System.out.printf("\nGive a valid Burger type in all caps\n");
        }
        return null;
    }
 }
 class BurgerSingh implements BurgerFactory{
    @Override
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

}

public class FactoryMethod{
    public static void main(String args[]){
        System.out.printf("\n Give a valid burger type from the given types\n\t(SIMPLE\tSTANDARD\tCHEESE\tPREMIUM\t)\n");
        Scanner sc=new Scanner(System.in);
        String type=sc.nextLine();
        System.out.printf("\nFrom which Burger Factory u want Burger\n(Type (1) for BurgerKing ,(2)for BurgerSingh)\n:");
        int n=sc.nextInt();
        BurgerFactory BFactory;
        if(n==1){
            BFactory=new BurgerKing();
        }else{
            BFactory=new BurgerSingh();
        }

        Burger burger = BFactory.CreateBurger(type);
        if(burger!=null){
            burger.prepare();  
        }
        sc.close();
    }

}
