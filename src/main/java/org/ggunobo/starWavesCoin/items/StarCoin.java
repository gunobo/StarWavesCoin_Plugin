package org.ggunobo.starWavesCoin.items;

import org.bukkit.plugin.java.JavaPlugin;
import java.util.List;

public class StarCoin extends AbstractCoin {
    public StarCoin(JavaPlugin plugin) {
        super(plugin, "star_coin", 103, CoinCategory.SPECIAL); // 리소스팩 CMD 3001번
    }
    @Override public String getCoinName() {
        return "<gradient:#fbff00:#ff8800><bold>별 코인</bold></gradient>";
    }
    @Override public List<String> getCoinLore() { return List.of("스트리머 초대를 통해 얻을 수 있는 별코인"); }
}