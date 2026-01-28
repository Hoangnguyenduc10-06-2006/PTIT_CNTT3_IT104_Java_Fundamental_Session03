public class session03_3 {
    public static void main(String[] args) {
        String[] nameBooks = {"book1","book2","book3","book4","book5"};
        int[] quantities  = {50,20,90,80,90};
        maxQuantityOfBooks(nameBooks,quantities);
        System.out.print("-------------------------------------\n");
        minQuantityOfBooks(nameBooks,quantities);
    }
    public  static void maxQuantityOfBooks(String[] nameBooks,int[] quantities){
        int max= quantities[0] ;
        for (int i =0;i< quantities.length;i++){
            if (quantities[i] > max) {
                max =quantities[i];
            }
        }
        System.out.printf("số lượng lớn nhất (%d):\n",max);
        for (int i=0; i<quantities.length;i++){
            if (quantities[i]==max){
                System.out.printf("- %s\n",nameBooks[i]);
            }

        }
    }
    public  static void minQuantityOfBooks(String[] nameBooks,int[] quantities){
        int min = quantities[0];
        for ( int i= 0; i<quantities.length;i++){
            if (quantities[i]<min){
                min = quantities[i];
            }
        }
        System.out.printf("số lượng it nhất (%d):\n",min);
        for(int i=0;i<quantities.length;i++){
            if(quantities[i]==min){
                System.out.printf("- %s\n",nameBooks[i]);
            }
        }
    }
}
