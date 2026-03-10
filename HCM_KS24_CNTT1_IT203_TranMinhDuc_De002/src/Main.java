import java.util.Scanner;

// Xin vui long chay tung chuc nang giup em :((
// het gio r em khong dam sua

public class Main {
    public static void main(String[] args) {


        //C1-P1
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Nhap ho va ten: ");
//        String hoten =sc.nextLine();
//        hoten = hoten.replaceAll("[^a-zA-Z0-9 ]", "");
//
//
//        hoten = hoten.substring(0, 1).toUpperCase() + hoten.substring(1).toLowerCase();
//        hoten = hoten.replaceAll(" +", " ");
//        System.out.println("Ho va ten: "+hoten);
//        sc.close();



//         Cau 1-P2: Tim kys tu khong lap
//        Scanner sc2 = new Scanner(System.in);
//        System.out.println("Nhap 1 chuoi bat ky: ");
//        String chuoi2 = sc2.nextLine();
//        String isNotDuplicate = "";
//        if(chuoi2.isEmpty()){
//            System.out.println("Loi: khong nhap noi dung");
//            return;
//        }else{
//            for(int i = 0; i < chuoi2.length(); i++){
//                if(chuoi2.indexOf(chuoi2.charAt(i)) == chuoi2.lastIndexOf(chuoi2.charAt(i))){
//                    isNotDuplicate=isNotDuplicate+chuoi2.charAt(i);
//                    System.out.println(isNotDuplicate);
//                    return;
//                }
//            }
//        }
//        sc2.close();





//
////         Cau2-P1: Xu ly Mang 1 chieu
//        Scanner sc3 = new Scanner(System.in);
//        System.out.println("Nhap so phan tu cua mang: ");
//        int n = sc3.nextInt();
//        int[] arr = new int[n];
//        int[] tmp= new int[n];
//        for(int i = 0; i < n; i++){
//            System.out.println("Nhap phan tu thu " + (i+1) + ": ");
//            arr[i] = sc3.nextInt();
//        }
//        System.out.println("Nhap vao vi tri muon xoa: ");
//        int index = sc3.nextInt();
//        System.out.println("Mang sau khi xoa phan tu thu " + (sc3.nextInt()+1) + ":");
//
//
//        sc3.close();
//







////        Cau2-P2: tim missing number
//        Scanner sc4 = new Scanner(System.in);
//        System.out.println("Nhap so phan tu cua mang: ");
//        int n1 = sc4.nextInt();
//        int[] arr1 = new int[n1];
//        for(int i = 0; i < n1; i++){
//            System.out.println("Nhap phan tu thu " + (i+1) + ": ");
//            arr1[i] = sc4.nextInt();
//        }
//        int missingNumber = 0;
//        for(int i = 0; i < n1; i++){
//            missingNumber = missingNumber ^ (i+1) ^ arr1[i];
//        }
//        System.out.println("So con thieu trong mang: " + missingNumber);
//
//





//        //Cau3-P1: tu duy thuat toan nang cao
        int[] A= {1,2,2,5};
        int[] B= {2,5,5,7};
        int[] C= new int[A.length];
        for(int i = 0; i < A.length; i++){
            for(int j = 0; j < B.length; j++){
                if(A[i] == B[j]){
                    System.out.println(A[i]+"");                }
            }
        }





    }
}