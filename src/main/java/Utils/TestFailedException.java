package Utils;

public class TestFailedException extends Exception {
    public TestFailedException(String message, Throwable cause) { super(message, cause); }
    public TestFailedException(String message) { super(message); }
}
