public interface Dispatchable {
    void dispatch(String destination);
    boolean isAvailable();
}
