package mobilehacking.kr.minishop;

import android.content.Context;

public class FlagManager {

    private static final String PLACEHOLDER = "???";

    private FlagManager() {
    }

    public static String getPart(Context context, int flagId) {
        return new FlagDatabaseHelper(context.getApplicationContext()).getFlag(flagId);
    }

    public static String buildFormattedFlag(Context context) {
        String staticPart = FlagSession.isStaticCollected()
                ? getPart(context, FlagDatabaseHelper.FLAG_STATIC) : PLACEHOLDER;
        String dynamicPart = FlagSession.isDynamicCollected()
                ? getPart(context, FlagDatabaseHelper.FLAG_DYNAMIC) : PLACEHOLDER;
        String vipPart = FlagSession.isVipCollected()
                ? getPart(context, FlagDatabaseHelper.FLAG_VIP) : PLACEHOLDER;
        return "flag format: flag{" + staticPart + "_" + dynamicPart + "_" + vipPart + "}";
    }
}
