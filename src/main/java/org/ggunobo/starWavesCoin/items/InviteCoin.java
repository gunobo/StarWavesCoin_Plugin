package org.ggunobo.starWavesCoin.items;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class InviteCoin extends AbstractCoin {
    public InviteCoin(JavaPlugin plugin) {
        super(plugin, "streamer_invite_paper", 104, CoinCategory.SPECIAL);
    }
    @Override public String getCoinName() { return "\uD83C\uDF1F스트리머 초대권\uD83C\uDF1F"; }
    @Override public List<String> getCoinLore() { return List.of("스트리머를 초대할수 있는 초대권입니다! 관리자를 불러주세요"); }
}
