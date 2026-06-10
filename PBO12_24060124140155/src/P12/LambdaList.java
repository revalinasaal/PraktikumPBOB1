package P12;
import java.util.ArrayList;

/* Nama File : LambdaList.java
 * Deskripsi : Implementasi lambda pada List, digunakan sebagai parameter pada method.
 * Pembuat   : Revalina Salwa
*/
public class LambdaList{
    public static void main(String[] args){
        ArrayList<String> mahasiswaList = new ArrayList<>();
        mahasiswaList.add("alyssa");
        mahasiswaList.add("puti");
        mahasiswaList.add("galang");
        mahasiswaList.add("olivia");

        //lambda digunakan sebagai parameter
        mahasiswaList.forEach((nama) -> System.out.println(nama));
    }
}