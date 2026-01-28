import java.util.Scanner;

public class session03_2 {
    public static void main(String[] args) {
        String[] listBook= {"ma","cười","hài","kinh dị","tâm trạng"};
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tên sách cần tìm: ");
        String findBook = sc.nextLine();
       int result= searchBooks(listBook,findBook);
        if (result == -1){
            System.out.print("sách không tồn tại trong thư viện!!!");
        }else {
            System.out.printf("tìm thấy sách %s tại vị trí số: %d",findBook,result+1);
        }
    }

    public static int searchBooks( String[] listBook,String findBook){
        for(int i =0;i< listBook.length;i++){
            if (listBook[i].equals(findBook)){
                return i ;
            }

        }
        return -1;
    }
}
