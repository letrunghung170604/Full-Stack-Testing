package DoPrepare.Hooks;

public final class ScenarioContext {

    private static final ThreadLocal<String> REQUEST = new ThreadLocal<>();
    private static final ThreadLocal<String> RESPONSE = new ThreadLocal<>();
    private static final ThreadLocal<String> ERROR_MESSAGE = new ThreadLocal<>();

    private ScenarioContext() {
    }

    public static void setRequest(String request) {
        REQUEST.set(request);
    }

    public static String getRequest() {
        return REQUEST.get();
    }

    public static void setResponse(String response) {
        RESPONSE.set(response);
    }

    public static String getResponse() {
        return RESPONSE.get();
    }

    public static void setErrorMessage(String errorMessage) {
        ERROR_MESSAGE.set(errorMessage);
    }

    public static String getErrorMessage() {
        return ERROR_MESSAGE.get();
    }

    public static void clear() {
        REQUEST.remove();
        RESPONSE.remove();
        ERROR_MESSAGE.remove();
    }
}