public class session03_6 {
    public static void main(String[] args) {
        int[] arrayFirst ={1,3,5,7,9};
        int[] arraySecond  ={2,3,5,6,8,9,10};
        System.out.print("kho cũ [ ");
        printArray(arrayFirst);
        System.out.print("lô mới [ ");
        printArray(arraySecond);

        arrayMerge(arraySecond,arrayFirst);
    }

    public static void printArray(int arr[]){
        System.out.print("\n[");
        for(int i=0;i<arr.length;i++){
            if(i!=arr.length-1){
                System.out.printf("%d, ",arr[i]);
            }else {
                System.out.printf("%d]\n",arr[i]);
            }

        }
    }
    public static void arrayMerge(int[] a, int[] b){
        int lengArrayMerge=0;
        int lengArrayTemp= a.length+b.length;
        int[] arrayTemp = new int[lengArrayTemp];
        // cho a vaog tạm
        for (int i=0;i<a.length;i++){
            arrayTemp[i]=a[i];
        }
        // cho b vaog tạm
        for (int i=0;i<b.length;i++){
            arrayTemp[a.length+i]=b[i];
        }
        // sắp xếp
        for (int i=0;i<arrayTemp.length;i++){
            for (int j=0;j<arrayTemp.length-1-i;j++){
                if(arrayTemp[j]>arrayTemp[j+1]){ //
                    int temp =  arrayTemp[j];
                    arrayTemp[j]=arrayTemp[j+1] ;
                    arrayTemp[j+1] =temp;
                }
            }
        }

        // loại bỏ trùng và tính chiều dài của mang chính


        System.out.println("mảng tạm:");
        for(int i=0;i<arrayTemp.length;i++){
            System.out.print(arrayTemp[i]+",");
        }

        // loại bỏ trùng và tính chiều dài của mang chính
        int[] temp2 = new int[arrayTemp.length]; // tạo
        int value =0 ; // vị trí
        for(int i=0;i<temp2.length;i++){
            boolean check = true ; // bien kiem tra có trùng ko
            for (int j=i+1;j<temp2.length;j++){
                if (arrayTemp[i] ==arrayTemp[j]){
                    check=false;

                }
            }
            if (check){
                temp2[value]=arrayTemp[i];
                lengArrayMerge++;
                value++;
            }

        }
        System.out.println("\nmảng tạm2:");
        for(int i=0;i<temp2.length;i++){
            System.out.print(temp2[i]+",");
        }

        System.out.print("\n lengArrayMerge: "+lengArrayMerge);

        // taạo mảng chính
        int[] arrayMerge=new int[lengArrayMerge];
        for (int i=0;i<arrayMerge.length;i++){
            arrayMerge[i]=temp2[i];
        }


        printArray(arrayMerge);
    }
}
