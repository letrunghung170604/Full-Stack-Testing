package DoPrepare.Commons;

public class UiRunContext {

    private static final ThreadLocal<String> BROWSER_TYPE = new ThreadLocal<>();
    private static final ThreadLocal<String> WEB_URL = new ThreadLocal<>();

    public static void setBrowserType(String browserType) {
        BROWSER_TYPE.set(browserType);
    }

    public static String getBrowserType() {
        return BROWSER_TYPE.get();
    }

    public static void setWebURL(String webURL) {
        WEB_URL.set(webURL);
    }

    public static String getWebURL() {
        return WEB_URL.get();
    }

    public static void clear() {
        BROWSER_TYPE.remove();
        WEB_URL.remove();
    }
}