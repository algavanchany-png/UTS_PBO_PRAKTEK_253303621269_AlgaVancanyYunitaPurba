// Custom Exception untuk agent yang sudah "mati"
public class DeadAgentException extends Exception {
    
    public DeadAgentException(String message) {
        super(message); // kirim pesan error ke parent Exception
    }
}