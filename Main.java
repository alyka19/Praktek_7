public class Main {
    public static void main(String[] args) {
        StudentRegistration system = new StudentRegistration();

        // Data uji coba
        String[] namaUji = {"Budi", "", "Siti"};
        int[] umurUji = {20, 19, 15};

        for (int i = 0; i < 3; i++) {
            try {
                System.out.println("Mencoba mendaftarkan: " + (namaUji[i].equals("") ? "(Nama Kosong)" : namaUji[i]) + ", Umur: " + umurUji[i]);
                
                // Pemanggilan method register
                system.register(namaUji[i], umurUji[i]);
                
            } catch (InvalidNameException e) {
                // Menangkap error nama
                System.out.println("Kesalahan: " + e.getMessage());
            } catch (InvalidAgeException e) {
                // Menangkap error umur
                System.out.println("Kesalahan: " + e.getMessage());
            }
            System.out.println("------------------------------------");
        }
    }
}