package com.bx.ultimateDonutSmp2.dialogs.screens;
import com.bx.ultimateDonutSmp2.managers.PlayerSkinManager;

import com.bx.ultimateDonutSmp2.UltimateDonutSmp2;
import com.bx.ultimateDonutSmp2.managers.SkinsRestorerSkinLookup;
import com.destroystokyo.paper.profile.ProfileProperty;
import io.papermc.paper.datacomponent.item.ResolvableProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.Style;
import net.kyori.adventure.text.object.ObjectContents;
import net.kyori.adventure.text.object.PlayerHeadObjectContents;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Inline player heads for dialog text.
 *
 * <p>Minecraft 1.21.9 treats a head with a name and UUID but no {@code properties} as static, then
 * paints the offline-mode default skin for that UUID. One of those defaults is Sunny — the yellow
 * face with two dark eyes. Dialogs never refresh after that, so the placeholder stays.
 *
 * <p>These components therefore send the texture bytes and nothing else: no player UUID, no
 * username. That keeps the profile static with a real skin instead of a default.
 */
final class DialogPlayerHeads {

    private static final Map<UUID, CacheEntry> TEXTURE_CACHE = new ConcurrentHashMap<>();
    private static final long CACHE_TTL_MS = 60_000L;
    private static final long NEGATIVE_CACHE_TTL_MS = 10_000L;

    private record CacheEntry(PlayerSkinManager.SkinTexture texture, long timestamp, boolean isNegative) {
        boolean isExpired() {
            long ttl = isNegative ? NEGATIVE_CACHE_TTL_MS : CACHE_TTL_MS;
            return System.currentTimeMillis() - timestamp > ttl;
        }
    }

    private DialogPlayerHeads() {
    }

    static PlayerSkinManager.SkinTexture resolveSkinTexture(UUID uuid, String name) {
        if (Bukkit.getServer() == null || (uuid == null && (name == null || name.isBlank()))) {
            return null;
        }

        Player online = findOnlinePlayer(uuid, name);
        if (online != null) {
            uuid = online.getUniqueId();
            name = online.getName();
        } else if (uuid != null && (name == null || name.isBlank())) {
            name = offlineName(uuid);
        }

        if (online == null && uuid != null) {
            CacheEntry entry = TEXTURE_CACHE.get(uuid);
            if (entry != null && !entry.isExpired()) {
                return entry.texture();
            }
        }

        PlayerSkinManager.SkinTexture texture = resolveFreshSkinTexture(uuid, name, online);
        if (uuid != null) {
            TEXTURE_CACHE.put(uuid, new CacheEntry(
                    valid(texture) ? texture : null,
                    System.currentTimeMillis(),
                    !valid(texture)
            ));
        }
        return valid(texture) ? texture : null;
    }

    static Component component(UUID uuid, String name) {
        return componentFromTexture(resolveSkinTexture(uuid, name));
    }

    /**
     * Object sprites inherit the parent text colour and use it as a tint. Rank {@code #1} is
     * yellow, so a head appended onto that prefix paints Sunny-yellow over the skin. Keep the
     * head as a sibling of the coloured text instead of a child, and clear its own style.
     */
    static Component insertBetween(Component prefix, Component head, Component suffix) {
        return Component.empty()
                .append(prefix == null ? Component.empty() : prefix)
                .append(untinted(head))
                .append(suffix == null ? Component.empty() : suffix);
    }

    static Component untinted(Component head) {
        if (head == null || Component.empty().equals(head)) {
            return Component.empty();
        }
        return head.style(Style.empty());
    }

    static Component componentFromTexture(PlayerSkinManager.SkinTexture texture) {
        if (!valid(texture)) {
            return Component.empty();
        }

        Component adventure = adventurePropertyComponent(texture);
        if (adventure != null && !adventure.equals(Component.empty())) {
            return adventure;
        }
        Component paper = paperProfileComponent(texture);
        return paper != null ? paper : Component.empty();
    }

    private static Component paperProfileComponent(PlayerSkinManager.SkinTexture texture) {
        try {
            ProfileProperty property = texture.signature() != null && !texture.signature().isBlank()
                    ? new ProfileProperty("textures", texture.value(), texture.signature())
                    : new ProfileProperty("textures", texture.value());
            ResolvableProfile profile = ResolvableProfile.resolvableProfile()
                    .addProperty(property)
                    .build();
            return Component.object(ObjectContents.playerHead()
                    .hat(true)
                    .skin(profile)
                    .build());
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static Component adventurePropertyComponent(PlayerSkinManager.SkinTexture texture) {
        try {
            PlayerHeadObjectContents.ProfileProperty property = texture.signature() != null
                    && !texture.signature().isBlank()
                    ? PlayerHeadObjectContents.property("textures", texture.value(), texture.signature())
                    : PlayerHeadObjectContents.property("textures", texture.value());
            PlayerHeadObjectContents contents = ObjectContents.playerHead()
                    .hat(true)
                    .profileProperties(List.of(property))
                    .build();
            if (contents.profileProperties().isEmpty()) {
                return Component.empty();
            }
            return Component.object(contents);
        } catch (Throwable ignored) {
            return Component.empty();
        }
    }

    private static PlayerSkinManager.SkinTexture resolveFreshSkinTexture(UUID uuid, String name, Player online) {
        UltimateDonutSmp2 plugin = UltimateDonutSmp2.getInstance();

        if (online != null) {
            PlayerSkinManager.SkinTexture worn = resolvePaperProfileTexture(online);
            if (valid(worn)) {
                return worn;
            }
        }

        if (skinsRestorerEnabled()) {
            try {
                PlayerSkinManager.SkinTexture srTexture = SkinsRestorerSkinLookup.resolve(uuid, name);
                if (valid(srTexture)) {
                    return srTexture;
                }
            } catch (Throwable ignored) {
            }
        }

        if (plugin != null && plugin.getPlayerSkinManager() != null) {
            PlayerSkinManager.SkinTexture resolved = plugin.getPlayerSkinManager().resolveSkinTexture(uuid, name);
            if (valid(resolved)) {
                return resolved;
            }
        }

        return null;
    }

    private static PlayerSkinManager.SkinTexture resolvePaperProfileTexture(Player player) {
        try {
            if (player.getPlayerProfile() instanceof com.destroystokyo.paper.profile.PlayerProfile paperProfile) {
                for (ProfileProperty property : paperProfile.getProperties()) {
                    if (property != null
                            && "textures".equalsIgnoreCase(property.getName())
                            && property.getValue() != null
                            && !property.getValue().isBlank()) {
                        return new PlayerSkinManager.SkinTexture(property.getValue(), property.getSignature());
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static Player findOnlinePlayer(UUID uuid, String name) {
        if (name != null && !name.isBlank()) {
            Player byName = Bukkit.getPlayerExact(name);
            if (byName != null && byName.isOnline()) {
                return byName;
            }
        }
        if (uuid != null) {
            Player byId = Bukkit.getPlayer(uuid);
            if (byId != null && byId.isOnline()) {
                return byId;
            }
        }
        return null;
    }

    private static String offlineName(UUID uuid) {
        try {
            OfflinePlayer offline = Bukkit.getOfflinePlayer(uuid);
            return offline.getName();
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static boolean skinsRestorerEnabled() {
        try {
            return Bukkit.getPluginManager() != null
                    && Bukkit.getPluginManager().isPluginEnabled("SkinsRestorer");
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean valid(PlayerSkinManager.SkinTexture texture) {
        return texture != null && texture.isValid();
    }
}
