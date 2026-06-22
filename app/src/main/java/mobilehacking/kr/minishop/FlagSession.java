package mobilehacking.kr.minishop;

public class FlagSession {

    private static boolean staticCollected;
    private static boolean dynamicCollected;
    private static boolean vipCollected;

    private FlagSession() {
    }

    public static void collectStatic() {
        staticCollected = true;
    }

    public static void collectDynamic() {
        dynamicCollected = true;
    }

    public static void collectVip() {
        vipCollected = true;
    }

    public static boolean isStaticCollected() {
        return staticCollected;
    }

    public static boolean isDynamicCollected() {
        return dynamicCollected;
    }

    public static boolean isVipCollected() {
        return vipCollected;
    }

    public static boolean isComplete() {
        return staticCollected && dynamicCollected && vipCollected;
    }
}
