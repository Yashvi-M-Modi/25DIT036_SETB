package kitchen.model;
import kitchen.model.ItemUnavailableException;
public final class Menu{
    public String item;
    private Menu(String item){
        this.item = item;
    }
    public static int price(String item){
        try{
        switch (item) {
            case "Pizza":
                return 300;
            case "Pasta":
                return 250;
            case "Soup":
                return 150;
        }
    }finally{
        System.out.println();
    }
    throw ItemUnavailableException(item);
    }
}
