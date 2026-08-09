package org.ggunobo.starWavesCoin;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.ggunobo.starWavesCoin.items.*;
import org.jetbrains.annotations.NotNull;
import java.util.*;
import java.util.stream.Collectors;

public class StarWavesCoin extends JavaPlugin implements Listener, BasicCommand {

    private final Map<String, AbstractCoin> coinMap = new HashMap<>();

    @Override
    public void onEnable() {
        // 코인 등록
        coinMap.put("rabbit", new RabbitCoin(this));
        coinMap.put("wolf", new WolfCoin(this));
        coinMap.put("star", new StarCoin(this));
        coinMap.put("invite", new InviteCoin(this));

        // 명령어 등록 (Paper 1.21+)
        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register("coin", "코인 시스템 메인 명령어", this);
        });

        getServer().getPluginManager().registerEvents(this, this);
    }

    @Override
    public void execute(@NotNull CommandSourceStack stack, @NotNull String[] args) {
        var sender = stack.getSender();
        if (!sender.hasPermission("staff.admin")) {
            sender.sendMessage(Component.text("❌ 권한이 없습니다.").color(NamedTextColor.RED));
            return;
        }

        if (args.length < 3) {
            sender.sendMessage(Component.text("사용법: /coin <종류> <플레이어> <수량>").color(NamedTextColor.RED));
            return;
        }

        AbstractCoin coin = coinMap.get(args[0].toLowerCase());
        Player target = Bukkit.getPlayer(args[1]);

        if (coin == null || target == null) {
            sender.sendMessage(Component.text("❌ 코인 종류나 플레이어가 올바르지 않습니다.").color(NamedTextColor.RED));
            return;
        }

        try {
            int amount = Integer.parseInt(args[2]);
            ItemStack coinItem = coin.create(amount);
            target.getInventory().addItem(coinItem);

            Component coinName = coinItem.getItemMeta().displayName();
            if (coinName == null) coinName = Component.text(coin.getCoinName());

            sender.sendMessage(Component.text("✅ " + target.getName() + "에게 ").color(NamedTextColor.GREEN)
                    .append(coinName)
                    .append(Component.text(" " + amount + "개를 지급했습니다.").color(NamedTextColor.GREEN)));
        } catch (NumberFormatException e) {
            sender.sendMessage(Component.text("❌ 수량은 숫자여야 합니다.").color(NamedTextColor.RED));
        }
    }

    @Override
    public @NotNull Collection<String> suggest(@NotNull CommandSourceStack stack, @NotNull String[] args) {
        if (args.length == 1) return coinMap.keySet();
        if (args.length == 2) return Bukkit.getOnlinePlayers().stream().map(Player::getName).collect(Collectors.toList());
        if (args.length == 3) return List.of("1", "10", "64");
        return List.of();
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        if (isCoin(e.getItemInHand())) {
            e.setCancelled(true);
            e.getPlayer().sendMessage(Component.text("⚠️ 코인은 설치할 수 없습니다!").color(NamedTextColor.RED));
        }
    }

    @EventHandler
    public void onAnvil(PrepareAnvilEvent e) {
        if (isCoin(e.getInventory().getFirstItem())) e.setResult(null);
    }

    private boolean isCoin(ItemStack item) {
        if (item == null || !item.hasItemMeta()) return false;
        return coinMap.values().stream().anyMatch(c -> item.getItemMeta().getPersistentDataContainer().has(c.getKey()));
    }
}