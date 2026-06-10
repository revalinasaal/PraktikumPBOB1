package P12;

import java.util.HashMap;
import java.util.Map;

/* Nama File : LambdaMap.java
 * Deskripsi : Implementasi lambda pada Map untuk menampilkan key (NIM) dan value (Nama Mahasiswa)
 * Pembuat   : Revalina Salwa
*/

public class LambdaMap{
    public static void main(String[] args){
        Map<String, String> mahasiswaMap = new HashMap<>();
        mahasiswaMap.put("2406012412038", "alyssa");
        mahasiswaMap.put("24060124140140", "puti");
        mahasiswaMap.put("24060124120080", "galang");
        mahasiswaMap.put("24060124120050", "olivia");

        mahasiswaMap.forEach((nim, nama) -> 
            System.out.println("NIM: " + nim + ", Nama: " + nama)
        );
    }
}