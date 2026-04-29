public class StudentRegistration {
    
    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {
        // Validasi 1: Cek apakah nama kosong
        if (nama.isEmpty()) {
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }
        
        // Validasi 2: Cek rentang umur
        if (umur < 16 || umur > 60) {
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }
        
        // Jika lolos semua validasi
        System.out.println("Pendaftaran Mahasiswa [" + nama + "] Berhasil!");
    }
}