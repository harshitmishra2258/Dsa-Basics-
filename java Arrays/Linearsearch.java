public class Linearsearch {

    public static int LinearSearch(String menu[],String key) {
        for (int i = 0; i < menu.length; i++) {
            if(menu[i]==key){
                return i;

            }
            return -1;    
        }
        return -1;
        
    }
    public static void main(String[] args) {
        String menu[]={ "Aam ","Dosa","Lassi"};
        String key="Aam ";
        int index=LinearSearch(menu,key);

        if (index==-1){
            System.out.println("Item not found ");
        }
        else{
            System.out.println("item found at index "+index);
        }
    }
}
