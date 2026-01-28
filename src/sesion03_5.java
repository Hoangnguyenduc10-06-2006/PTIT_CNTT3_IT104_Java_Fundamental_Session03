import java.util.Scanner;

public class sesion03_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int BookDelete;
        int[] allBook = {101,201,301,401,501,601,701};
        int n= allBook.length;
        do{
            int idBookDelete =-1;
            System.out.printf("kho sách hiện tại (%d):[ ",n);
            for (int i = 0;i<n;i++){
                if (i != n-1){
                    System.out.printf("%d ",allBook[i]);
                }else { System.out.printf("%d ]\n",allBook[i]);}
            }

            System.out.print("nhập mã sách cần xóa(nhấn 0 để thoát): ");
              BookDelete=Integer.parseInt(sc.nextLine());
             for (int i= 0;i< n;i++){
                 if (allBook[i]==BookDelete){
                     idBookDelete = i ;
                        break;
                 }
             }
            if(BookDelete == 0){
                break;
            }

             if (idBookDelete ==-1){
                 System.out.println("mã sách ko tồn tại");
             }else {
               n=  deleteBook(allBook,n,idBookDelete);
             }

        }while (BookDelete != 0);
    }
    public static int deleteBook(int[] allBook, int n, int idBookDelete){
        System.out.printf("đã xóa thành công %s\n",allBook[idBookDelete]);
        for (int i =idBookDelete;i< n-1;i++){
            allBook[i]=allBook[i+1];

        }
        n--;
        return n;
    }
}
