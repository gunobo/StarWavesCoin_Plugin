package org.ggunobo.starWavesCoin.items;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class RabbitCoin extends AbstractCoin {
    public RabbitCoin(JavaPlugin plugin) {
        super(plugin, "rabbit_coin", 101, CoinCategory.NORMAL);
    }
    @Override public String getCoinName() { return "토끼 코인"; }
    @Override public List<String> getCoinLore() { return List.of(); }
}