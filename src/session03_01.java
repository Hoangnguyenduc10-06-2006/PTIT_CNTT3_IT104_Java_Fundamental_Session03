import java.util.Scanner;

public class session03_01 {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        System.out.print("nhập số sách cần quản lý:  ");
        int totalBook =Integer.parseInt(sc.nextLine());
        String[] book = new String[totalBook];
        addBook(book,totalBook);
        printBook(book);
    }

    // phương thức để nhập sách
    public static void addBook(String[] book,int totalBook ){
        Scanner sc = new Scanner(System.in);
        System.out.printf("nhập mã số cho %d quyển sách\n",totalBook);
        for (int i=0 ;i< totalBook;i++){
            System.out.printf("nhập mã số cho quyển sách %d: ",i+1);
            book[i]=sc.nextLine();
        }
    }
    // phương thức để in ra màn hình
    public static  void printBook(String[] book){
        System.out.print("---kết quả---\n");
        System.out.print("danh sách mã sách:");
        for (int i =0;i<book.length;i++){
            if (i != book.length-1){
                System.out.printf("%s,\t",book[i]);
            }else{
                System.out.printf("%s",book[i]);
            } ;

        }

    }
}
