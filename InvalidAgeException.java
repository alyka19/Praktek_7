// Kelas ini digunakan jika umur tidak sesuai kriteria (16-60 tahun)
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}