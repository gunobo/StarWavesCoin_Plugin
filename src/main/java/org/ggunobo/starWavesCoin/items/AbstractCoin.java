package org.ggunobo.starWavesCoin.items;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCoin {
    protected final NamespacedKey key;
    protected final int customModelData;
    protected final CoinCategory category;

    public AbstractCoin(JavaPlugin plugin, String keyName, int customModelData, CoinCategory category) {
        this.key = new NamespacedKey(plugin, keyName);
        this.customModelData = customModelData;
        this.category = category;
    }

    public abstract String getCoinName();
    public abstract List<String> getCoinLore();

    public ItemStack create(int amount) {
        // 리소스팩이 입혀질 기본 아이템 (종이)
        ItemStack item = new ItemStack(Material.PAPER, amount);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return item;

        // [1] 등급별 이름 디자인 처리
        Component displayName;
        switch (category) {
            case EVENT:
                // 이벤트: MiniMessage로 그라데이션 태그 해석
                displayName = MiniMessage.miniMessage().deserialize(getCoinName());
                break;
            case SPECIAL:
                // 스페셜: 금색 + 굵게
                displayName = Component.text(getCoinName())
                        .color(NamedTextColor.GOLD)
                        .decoration(TextDecoration.BOLD, true);
                break;
            default:
                // 일반: 노란색
                displayName = Component.text(getCoinName())
                        .color(NamedTextColor.YELLOW);
                break;
        }

        // 마인크래프트 기본 이탈릭(기울임) 제거
        meta.displayName(displayName.decoration(TextDecoration.ITALIC, false));

        // [2] 설명(Lore) 처리
        List<Component> loreList = new ArrayList<>();
        for (String line : getCoinLore()) {
            loreList.add(Component.text(line)
                    .color(NamedTextColor.GRAY)
                    .decoration(TextDecoration.ITALIC, false));
        }
        meta.lore(loreList);

        // [3] 리소스팩 핵심: CustomModelData 주입
        meta.setCustomModelData(this.customModelData);

        // [4] 보안 핵심: 고유 키 주입 (설치/합성 방지용)
        meta.getPersistentDataContainer().set(key, PersistentDataType.BYTE, (byte) 1);

        item.setItemMeta(meta);
        return item;
    }

    public NamespacedKey getKey() { return key; }
}