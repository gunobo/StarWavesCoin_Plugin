package org.ggunobo.starWavesCoin.items;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class WolfCoin extends AbstractCoin {
    public WolfCoin(JavaPlugin plugin) {
        super(plugin, "wolf_coin", 102, CoinCategory.NORMAL);
    }
    @Override public String getCoinName() { return "늑대 코인"; }
    @Override public List<String> getCoinLore() { return List.of("특별 퀘스트 또는 납품, 이벤트를 통해 얻을 수 있는 코인"); }
}