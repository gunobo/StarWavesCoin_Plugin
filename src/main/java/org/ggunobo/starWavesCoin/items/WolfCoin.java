package org.ggunobo.starWavesCoin.items;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class WolfCoin extends AbstractCoin {
    public WolfCoin(JavaPlugin plugin) {
        super(plugin, "wolf_coin", 102, CoinCategory.NORMAL);
    }
    @Override public String getCoinName() { return "늑대 코인"; }
    @Override public List<String> getCoinLore() { return List.of(); }
}