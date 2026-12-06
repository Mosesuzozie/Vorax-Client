package com.vorax.module.donutsmp;
import com.vorax.core.*; import com.vorax.setting.BooleanSetting; import java.util.ArrayList; import java.util.List;
public class ChatFilter extends Module {
    public final BooleanSetting hideAuctions = add(new BooleanSetting("Hide Auctions", true)); public final BooleanSetting hideJoins = add(new BooleanSetting("Hide Joins", true)); public static final List<String> AUCTION_LOGS = new ArrayList<>();
    public ChatFilter() { super("Chat Filter", "Hides spam.", Category.DONUTSMP); } public void logAuction(String message) { AUCTION_LOGS.add(message); if (AUCTION_LOGS.size() > 50) AUCTION_LOGS.remove(0); }
}
