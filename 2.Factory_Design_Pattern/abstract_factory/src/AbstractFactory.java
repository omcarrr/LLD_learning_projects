
import java.util.*;

// PRODUCT 1 - BURGER
interface Burger {
    public abstract void prepare();

}

class SimpleBurger implements Burger {
    public void prepare() {
        System.out.printf("\nMaking a --SIMPLE BURGER--\n");
    }
}

class CheeseBurger implements Burger {

    public void prepare() {
        System.out.printf("\nMaking a --CHEESE BURGER--\n");
    }
}

class StandardBurger implements Burger {

    public void prepare() {
        System.out.printf("\nMaking a --STANDARD BURGER--\n");
    }
}

class PremiumBurger implements Burger {

    public void prepare() {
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
        System.out.println(
                "Preparing Premium Wheat Burger with gourmet bun, premium patty, cheese, lettuce, and secret sauce!");
    }
}

// PRODUCT 2 - GARLIC BREAD

interface GarlicBread {
    public abstract void prepare();
}

class SimpleGBread implements GarlicBread {
    public void prepare() {
        System.out.printf("\nMaking a --SIMPLE GARLIC BREAD --\n");
    }
}

class PremiumGBread implements GarlicBread {
    public void prepare() {
        System.out.printf("\nMaking a --PREMIUM GARLIC BREAD --\n");
    }
}

class CheeseGBread implements GarlicBread {
    public void prepare() {
        System.out.printf("\nMaking a --CHEESE GARLIC BREAD --\n");
    }
}

class SimpleWheatGBread implements GarlicBread {
    public void prepare() {
        System.out.printf("\nMaking a --SIMPLE WHEAT GARLIC BREAD --\n");
    }
}

class PremiumWheatGBread implements GarlicBread {
    public void prepare() {
        System.out.printf("\nMaking a --PREMIUM WHEAT  GARLIC BREAD --\n");
    }
}

class CheeseWheatGBread implements GarlicBread {
    public void prepare() {
        System.out.printf("\nMaking a --CHEESE WHEAT GARLIC BREAD --\n");
    }
}

// This is Abstract MEAL FACTORY
interface MealFactory {
    abstract public Burger CreateBurger(String type);

    abstract public GarlicBread CreateGarlicBread(String type);
}

// FACTORY - 1 BURGER KING
class BurgerKing implements MealFactory {
    @Override
    public Burger CreateBurger(String type) {
        switch (type) {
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

    @Override
    public GarlicBread CreateGarlicBread(String type) {
        switch (type) {
            case "SIMPLE":
                return new SimpleGBread();

            case "CHEESE":
                return new CheeseGBread();

            case "PREMIUM":
                return new PremiumGBread();
            default:
                System.out.printf("\nGive a valid Garlic Bread type in all caps\n");
        }
        return null;
    }
}

// FACTORY - 2 BURGER SINGH
class BurgerSingh implements MealFactory {
    @Override
    public Burger CreateBurger(String type) {
        switch (type) {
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

    @Override
    public GarlicBread CreateGarlicBread(String type) {
        switch (type) {
            case "SIMPLE":
                return new SimpleWheatGBread();

            case "CHEESE":
                return new CheeseWheatGBread();

            case "PREMIUM":
                return new PremiumWheatGBread();
            default:
                System.out.printf("\nGive a valid WHEAT Garlic Bread type in all caps\n");
        }
        return null;
    }

}

public class AbstractFactory {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out
                .printf("\n Give a valid burger type from the given types\n\t(SIMPLE\tSTANDARD\tCHEESE\tPREMIUM\t)\n");
        String type = sc.nextLine();
        System.out
                .printf("\nFrom which Burger Factory u want Burger\n(Type (1) for BurgerKing ,(2)for BurgerSingh)\n:");
        int n = sc.nextInt();
    
        System.out.printf("\nWhat do you want\n1:Burger\n2:Garlic Bread\nType the option number:");
        int k=sc.nextInt();
        
        MealFactory Factory;
        if (n == 1) {
            Factory = new BurgerKing();
        } else {
            Factory = new BurgerSingh();
        }
        if(k==1){
            Burger burger = Factory.CreateBurger(type);
            if (burger != null) {
                burger.prepare();
            }
        }else {
            GarlicBread Gbread=Factory.CreateGarlicBread(type);
            if(Gbread!=null){
                Gbread.prepare();
            }
        }
        sc.close();
    }

}
