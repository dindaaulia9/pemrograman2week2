//package: berbeda,bukan subclass - class Main

import base.Produk; // import class produk dari package elektronik 

public class main {
    
    public static void main(String[] args) {
        Produk p = new Produk("Indomie Goreng", 350, 100, "Makanan");

        System.out.println(p.stok); // public - boleh
        // System.out.println(p.harga); // ERROR - protected, bukan subclass
        // System.out.println(p.kategori); // ERROR -default, beda package
        // System.out.println(p.nama); //ERROR - private

        p.tampilInfo(); // public method - boleh

    }

        
}
