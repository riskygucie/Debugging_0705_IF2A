public class LatihanBug {
    public static void main(String[] args) {

        int[] stokBuku = {5, 3, 0, 8};
        String judul = null;
        

        for (int i = 0; i < stokBuku.length; i++) {                    
            System.out.println("Stok ke-" + (i+1) + ": " + stokBuku[i]);
        }
    
        boolean stokHabis = false;
        for (int i = 0; i < stokBuku.length; i++) {
            if (stokBuku[i] == 0) {
                stokHabis = true;
                break;
            }
        }

        if (stokHabis) {
            System.out.println("Stok habis");
        } else {
            System.out.println("Stok tersedia");
        }

        System.out.println(judul.length());  
}
}

 