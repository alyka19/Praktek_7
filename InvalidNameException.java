// Kelas ini digunakan jika nama mahasiswa kosong
public class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}