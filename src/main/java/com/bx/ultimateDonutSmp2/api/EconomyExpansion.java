package com.bx.ultimateDonutSmp2.api;

import com.bx.ultimateDonutSmp2.UltimateDonutSmp2;
import com.bx.ultimateDonutSmp2.managers.CurrencyManager;
import com.bx.ultimateDonutSmp2.models.PlayerData;
import com.bx.ultimateDonutSmp2.utils.NumberUtils;
import com.bx.ultimateDonutSmp2.utils.PermissionUtils;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Provides %economy_*% placeholders for scoreboards, chat, holograms, etc.
 *
 * Supported:
 *   %economy_money%                raw money
 *   %economy_nicestMoney%          compact money amount (1,5K, 2,3M, ...)
 *   %economy_money_short%          compact money amount
 *   %economy_money_formatted%      configured money display
 *   %economy_money_symbol%         configured money symbol
 *   %economy_money_symbol_color%   configured money symbol color
 *   %economy_money_color%          configured money amount/display color
 *   %economy_money_name%           configured singular money name
 *   %economy_top_money_1_name%     leaderboard name for rank 1
 *   %economy_top_money_1_value%    full leaderboard value for rank 1
 *   %economy_top_money_1_value_short% compact leaderboard value for rank 1
 *   %economy_top_money_1_display%  ready-to-render leaderboard line for rank 1
 *   %economy_kills%                kill count
 *   %economy_deaths%               death count
 *   %economy_playtime%             formatted playtime
 *   %economy_team%                 team name (or "none")
 *   %economy_ping%                 player ping in ms
 *   %economy_username%             player name
 *   %economy_keyall_countdown%     time until next key-all
 *   %economy_booster_countdown%    time until booster expires (or "inactive")
 *   %economy_x%                    player display X coordinate (randomized if setting enabled)
 *   %economy_y%                    player display Y coordinate
 *   %economy_z%                    player display Z coordinate (randomized if setting enabled)
 *   %economy_coords%               player display formatted coordinates (X, Y, Z)
 *   %economy_randomized_coords%    boolean setting state
 *   %economy_setting_<id>%         a player setting's current value, coloured for display
 *                                  (publicchat, payalerts, scoreboard, sellshulkers, ...)
 */
public class EconomyExpansion extends PlaceholderExpansion {

    private static final String SETTING_PREFIX = "setting_";

    private final UltimateDonutSmp2 plugin;
    private final LeaderboardPlaceholderResolver leaderboardPlaceholderResolver;

    public EconomyExpansion(UltimateDonutSmp2 plugin) {
        this.plugin = plugin;
        this.leaderboardPlaceholderResolver = new LeaderboardPlaceholderResolver(plugin);
    }

    @Override
    public @NotNull String getIdentifier() { return "economy"; }

    @Override
    public @NotNull String getAuthor() { return "UltimateDonutSmp2"; }

    @Override
    public @NotNull String getVersion() { return "1.1"; }

    @Override
    public boolean persist() { return true; }

    @Override
    public @Nullable String onRequest(OfflinePlayer offlinePlayer, @NotNull String params) {
        String leaderboardValue = leaderboardPlaceholderResolver.resolve(offlinePlayer, params);
        if (leaderboardValue != null) {
            return leaderboardValue;
        }

        // Settings the dialog buttons label themselves with, e.g. %economy_setting_publicchat%.
        if (params.regionMatches(true, 0, SETTING_PREFIX, 0, SETTING_PREFIX.length())) {
            // A setting only means anything for a player who is here to have one.
            if (offlinePlayer == null || !offlinePlayer.isOnline()
                    || plugin.getPlayerSettingToggles() == null) {
                return "";
            }
            String status = plugin.getPlayerSettingToggles()
                    .status(offlinePlayer.getPlayer(), params.substring(SETTING_PREFIX.length()));
            return status == null ? "" : status;
        }

        // Key-all and booster don't need player data

        // Booster countdown (needs uuid)





        // Ping (online only)
        if (params.equalsIgnoreCase("ping")) {
            if (offlinePlayer == null || !offlinePlayer.isOnline()) return "0";
            return String.valueOf(plugin.getPingManager().getPing(offlinePlayer.getPlayer()));
        }

        // Username
        if (params.equalsIgnoreCase("username")) {
            if (offlinePlayer == null) return "unknown";
            return plugin.getHideManager() == null
                    ? (offlinePlayer.getName() != null ? offlinePlayer.getName() : "unknown")
                    : plugin.getHideManager().publicName(offlinePlayer.getUniqueId(), offlinePlayer.getName());
        }

        if (params.equalsIgnoreCase("last_online") || params.equalsIgnoreCase("lastonline")) {
            if (offlinePlayer == null) {
                return "";
            }
            if (offlinePlayer.isOnline()) {
                return "online";
            }
            long lastSeen = offlinePlayer.getLastPlayed();
            if (lastSeen <= 0L) {
                return "";
            }
            return formatLastOnline(Math.max(0L, System.currentTimeMillis() - lastSeen));
        }

        CurrencyManager currencyManager = plugin.getCurrencyManager();
        if (params.equalsIgnoreCase("money_symbol")) {
            return currencyManager.symbol(CurrencyManager.CurrencyType.MONEY);
        }
        if (params.equalsIgnoreCase("money_symbol_color")) {
            return currencyManager.symbolColor(CurrencyManager.CurrencyType.MONEY);
        }
        if (params.equalsIgnoreCase("money_symbol_colored")) {
            return currencyManager.coloredSymbol(CurrencyManager.CurrencyType.MONEY);
        }
        if (params.equalsIgnoreCase("money_color")) {
            return currencyManager.color(CurrencyManager.CurrencyType.MONEY);
        }
        if (params.equalsIgnoreCase("money_name")) {
            return currencyManager.singular(CurrencyManager.CurrencyType.MONEY);
        }
        if (params.equalsIgnoreCase("money_name_plural")) {
            return currencyManager.plural(CurrencyManager.CurrencyType.MONEY);
        }

        // Team
        if (params.equalsIgnoreCase("team")) {
            if (offlinePlayer == null) return "none";
            String team = offlinePlayer.isOnline()
                    ? plugin.getTeamManager().getTeamName(offlinePlayer.getPlayer())
                    : null;
            return team != null ? team.toUpperCase() : "none";
        }

        // All others require player data. A caller that hands us no player still gets the zeroed
        // defaults below rather than an empty string, so an unresolved placeholder is never
        // mistaken for a real blank value.
        PlayerData data = null;
        if (offlinePlayer != null) {
            data = plugin.getPlayerDataManager().get(offlinePlayer.getUniqueId());
            if (data == null && offlinePlayer.isOnline()) {
                data = plugin.getPlayerDataManager().get(offlinePlayer.getPlayer());
            }
        }
        if (data == null) {
            return switch (params) {
                case "nicestMoney", "money_short", "money_amount_short", "nicestmoney" ->
                        currencyManager.formatCompactAmount(CurrencyManager.CurrencyType.MONEY, 0D);
                case "money_formatted", "money-formatted" -> currencyManager.formatMoney(0D);
                case "money_short_formatted", "nicestMoney_formatted", "nicestmoney_formatted" -> currencyManager.formatMoneyCompact(0D);
                default -> "0";
            };
        }

        return switch (params) {
            case "donutplus", "display_donutplus" -> {
                if (offlinePlayer == null || !offlinePlayer.isOnline()) yield "";
                org.bukkit.entity.Player p = offlinePlayer.getPlayer();
                if (p != null && data.isDisplayDonutPlusEnabled() && (PermissionUtils.hasExact(p, "ultimatedonutsmp2.donutplus") || PermissionUtils.hasExact(p, "donutplus"))) {
                    yield "&e&lDonut+ &r";
                }
                yield "";
            }
            case "money" -> NumberUtils.format(data.getMoney());
            case "nicestMoney", "money_short", "money_amount_short", "nicestmoney" ->
                    currencyManager.formatCompactAmount(CurrencyManager.CurrencyType.MONEY, data.getMoney());
            case "money_formatted", "money-formatted" -> currencyManager.formatMoney(data.getMoney());
            case "money_short_formatted", "nicestMoney_formatted", "nicestmoney_formatted" -> currencyManager.formatMoneyCompact(data.getMoney());
            case "kills" -> String.valueOf(data.getKills());
            case "deaths" -> String.valueOf(data.getDeaths());
            case "playtime" -> NumberUtils.formatTimeScoreboard(data.getTotalPlaytimeSeconds());
            case "killStreak", "killstreak" -> String.valueOf(data.getKillStreak());
            case "highestKillStreak", "highestkillstreak" -> String.valueOf(data.getHighestKillStreak());
            case "blocksPlaced", "blocksplaced" -> String.valueOf(data.getBlocksPlaced());
            case "blocksBroken", "blocksbroken" -> String.valueOf(data.getBlocksBroken());
            case "mobsKilled", "mobskilled" -> String.valueOf(data.getMobsKilled());
            case "moneySpent", "moneyspent" -> NumberUtils.format(data.getMoneySpent());
            case "moneyMade", "moneymade" -> NumberUtils.format(data.getMoneyMade());
            case "x", "coord_x", "coords_x" -> {
                if (offlinePlayer == null || !offlinePlayer.isOnline() || offlinePlayer.getPlayer() == null) yield "0";
                yield String.valueOf(data.getDisplayX(offlinePlayer.getPlayer().getLocation().getBlockX()));
            }
            case "y", "coord_y", "coords_y" -> {
                if (offlinePlayer == null || !offlinePlayer.isOnline() || offlinePlayer.getPlayer() == null) yield "0";
                yield String.valueOf(data.getDisplayY(offlinePlayer.getPlayer().getLocation().getBlockY()));
            }
            case "z", "coord_z", "coords_z" -> {
                if (offlinePlayer == null || !offlinePlayer.isOnline() || offlinePlayer.getPlayer() == null) yield "0";
                yield String.valueOf(data.getDisplayZ(offlinePlayer.getPlayer().getLocation().getBlockZ()));
            }
            case "coords", "location", "formatted_coords" -> {
                if (offlinePlayer == null || !offlinePlayer.isOnline() || offlinePlayer.getPlayer() == null) yield "0, 0, 0";
                yield data.getDisplayCoords(offlinePlayer.getPlayer().getLocation());
            }
            case "randomized_coords", "randomized_coords_enabled" -> String.valueOf(data.isRandomizedCoords());
            default -> null;
        };
    }
    private static String formatLastOnline(long millis) {
        long seconds = millis / 1000L;
        long days = seconds / 86400L;
        if (days > 0) {
            return days + "d ago";
        }
        long hours = seconds / 3600L;
        if (hours > 0) {
            return hours + "h ago";
        }
        long minutes = seconds / 60L;
        return minutes > 0 ? minutes + "m ago" : "just now";
    }

}
