public class session03_4 {
    public static void main(String[] args) {
        int[] idBook={9,5,8,3,4,1,2,5};
        System.out.print("mảng trước khi sắp xếp: [");
        for(int i=0;i<idBook.length;i++){
            if(i!=idBook.length-1){
                System.out.printf("%d, ",idBook[i]);
            }else {
                System.out.printf("%d]",idBook[i]);
            }

        }
        sortBooks(idBook);

    }
    // phương thức sắp xếp
    public static void sortBooks(int[] idBook){
        for (int i=0;i<idBook.length;i++){
            for (int j=0;j<idBook.length-1-i;j++){
                if(idBook[j]>idBook[j+1]){ // 106>102
                    int temp =  idBook[j];
                    idBook[j]=idBook[j+1] ;
                    idBook[j+1] =temp;
                }

            }
        }

        dispalyBooks(idBook);
    }
    public static void dispalyBooks(int[] idBook){
        System.out.print("\nmảng sau khi sắp xếp: [");
        for(int i=0;i<idBook.length;i++){
            if(i!=idBook.length-1){
                System.out.printf("%d, ",idBook[i]);
            }else {
                System.out.printf("%d]",idBook[i]);
            }
        }
    }
}
