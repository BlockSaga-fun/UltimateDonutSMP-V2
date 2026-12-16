# `config.yml`

The main configuration file, and the one you will spend the most time in. It carries the
server-wide settings that do not deserve a file of their own: language selection, stored
locations, the feature toggle table, chat, crystal behaviour, teleport
cooldowns, currency formatting, performance tuning, and much more.

Two sections deserve attention before you change anything else:

- **`LANGUAGE`** picks the active locale from `languages/`. `LANGUAGE.ACTIVE` selects the
  file, `LANGUAGE.FALLBACK` is used for any key the active locale is missing.
- **`FEATURES`** / **`FEATURES_SETTINGS`** switch whole subsystems on and off.
  `FeatureManager` reads `FEATURES.<KEY>.ENABLED` first and falls back to the older
  `COMMANDS.<KEY>` boolean, so both styles work. `FEATURES_SETTINGS.DISABLED_COMMAND_ACTION`
  decides what a disabled command does: send a `MESSAGE`, pretend it is `UNKNOWN`, or
  `UNREGISTER` it from the server entirely.

On reload the plugin merges any keys that are new in the jar into your file rather than
overwriting it, and drops a copy of the previous version into `config-backups/<timestamp>/`.

| | |
| :--- | :--- |
| **On disk** | `plugins/UltimateDonutSmp2/config.yml` |
| **Commands** | `/ultimatedonutsmp2 reload`, `/ultimatedonutsmp2 features`, `/ultimatedonutsmp2 setup`, `/ultimatedonutsmp2 import v1` |
| **Player-facing text** | Not translated. Edit this file directly. |
| **Reload** | `/ultimatedonutsmp2 reload` |

## Sections in this file

| Section | Type | Contents |
| :--- | :--- | :--- |
| [`LANGUAGE`](#section-language) | section | 2 keys |
| [`LOCATIONS`](#section-locations) | section | 2 keys |
| [`SETTINGS`](#section-settings) | section | 15 keys |
| [`FEATURES_SETTINGS`](#section-features-settings) | section | 1 keys |
| [`CHAT`](#section-chat) | section | 11 keys |
| [`AFK-SYSTEM`](#section-afk-system) | section | 5 keys |
| [`PREVENT-ITEM-DROP`](#section-prevent-item-drop) | section | 4 keys |
| [`CUBOID-BINDS`](#section-cuboid-binds) | section | 2 keys |
| [`FLY-SYSTEM`](#section-fly-system) | section | 4 keys |
| [`WORTH-LORE`](#section-worth-lore) | section | 2 keys |
| [`MONEY-NAMETAGS`](#section-money-nametags) | section | 4 keys |
| [`END-CRYSTAL`](#section-end-crystal) | section | 2 keys |
| [`FAST-CRYSTALS`](#section-fast-crystals) | section | 5 keys |
| [`RESPAWN-ANCHOR`](#section-respawn-anchor) | section | 2 keys |
| [`BOSS-SOUNDS`](#section-boss-sounds) | section | 4 keys |
| [`ENDER-CHEST`](#section-ender-chest) | section | 1 keys |
| [`TEAM`](#section-team) | section | 3 keys |
| [`OPTIMIZATION`](#section-optimization) | section | 8 keys |
| [`JOIN-WARMUP`](#section-join-warmup) | section | 15 keys |
| [`ENTITY-PRESSURE`](#section-entity-pressure) | section | 4 keys |
| [`CLEAR-LAG`](#section-clear-lag) | section | 12 keys |
| [`FIRST-JOIN-RTP`](#section-first-join-rtp) | section | 6 keys |
| [`RESPAWN-RTP`](#section-respawn-rtp) | section | 5 keys |
| [`TELEPORT-COOLDOWN`](#section-teleport-cooldown) | section | 8 keys |
| [`BOUNTY`](#section-bounty) | section | 1 keys |
| [`VOICE-CHAT`](#section-voice-chat) | section | 3 keys |
| [`FEATURES`](#section-features) | section | 1 keys |
| [`COMMANDS`](#section-commands) | section | 27 keys |

---

## Section: `LANGUAGE`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `LANGUAGE.ACTIVE` | `string` | Any text | `en_US` | Active. |
| `LANGUAGE.FALLBACK` | `string` | Any text | `en_US` | Supplies any message the active language is missing |

<details>
<summary>Default <code>LANGUAGE</code> block as shipped</summary>

```yaml
# Configuration section for Language.
LANGUAGE:
  # The language players see, taken from the matching file in the languages folder
  # Bundled locales: en_US, es_ES, id_ID, pt_BR, de_DE, fr_FR, ru_RU, zh_CN
  # Names such as Bahasa Indonesia, Spanish or pt-BR resolve to those, and a custom
  # file dropped into the languages folder can be selected by its file name
  # Available options: Any valid string text
  ACTIVE: en_US
  # Supplies any message the active language is missing
  # Available options: Any valid string text
  FALLBACK: en_US
```

</details>

---

## Section: `LOCATIONS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `LOCATIONS.SPAWN-LOCATION` | `string` | Any text | `''` | Spawn location. |
| `LOCATIONS.AFK-LOCATION` | `string` | Any text | `''` | Afk location. |

<details>
<summary>Default <code>LOCATIONS</code> block as shipped</summary>

```yaml
# Configuration section for Locations.
LOCATIONS:
  # The text or value for Spawn Location. Available options: Any valid string text
  SPAWN-LOCATION: ''
  # The text or value for Afk Location. Available options: Any valid string text
  AFK-LOCATION: ''
```

</details>

---

## Section: `SETTINGS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SETTINGS.RESPAWN-ON-BED` | `boolean` | `true`, `false` | `false` | On/off for respawn on bed. |
| `SETTINGS.HOME-DISABLED-WORLDS` | `list` | A list of world names | _(empty list)_ | Worlds where players cannot use /sethome (for example your spawn or AFK world). Players with ultimatedonutsmp2.homes.bypassworld can still set homes there. The message is HOME.WORLD-DISABLED in languages/&lt;locale&gt;.yml. |
| `SETTINGS.HOME-DEFAULT` | `integer` | Any integer | `3` | Homes every player gets when no HOME-PERMISSIONS entry applies to them Raise the HOME-PERMISSIONS entries below to hand out extra homes as a rank perk |
| `SETTINGS.MONEY-PER-DEFAULT` | `decimal` | Any decimal number | `1000.0` | Money per default. |
| `SETTINGS.SELL-MESSAGE` | `string` | Any text | `&a+$%price%` | Sell message. |
| `SETTINGS.SPAWN-MENU` | `boolean` | `true`, `false` | `true` | On/off for spawn menu. |
| `SETTINGS.AFK-MENU` | `boolean` | `true`, `false` | `true` | On/off for afk menu. |
| `SETTINGS.TELEPORT-SPAWN-ON-FIRST-JOIN` | `boolean` | `true`, `false` | `true` | Determines whether players are teleported to the spawn location the first time they join the server. Ignored while First Join Rtp Enabled is true. |
| `SETTINGS.FIRST-JOIN-SPAWN-DELAY-TICKS` | `integer` | Any integer | `20` | First join spawn delay ticks. Ticks (20 = 1 second). |
| `SETTINGS.MOB-SPAWN-RADIUS` | `integer` | Any integer | `128` | Mob spawn radius. Blocks. |
| `SETTINGS.PHANTOM-SPAWN-RADIUS` | `integer` | Any integer | `40` | Phantom spawn radius. Blocks. |
| `SETTINGS.DISABLE-MOB-SPAWN-LIMIT-SECONDS` | `integer` | Any integer | `-1` | Disable mob spawn limit seconds. Seconds. |
| `SETTINGS.DISABLE-PHANTOM-SPAWN-LIMIT-SECONDS` | `integer` | Any integer | `3600` | Disable phantom spawn limit seconds. Seconds. |
| `SETTINGS.MOB-SPAWN-TOGGLE-BLOCKS-TRIAL-SPAWNERS` | `boolean` | `true`, `false` | `false` | Determines whether the per player mob spawn toggle also stops trial spawners in trial chambers. Leave it false so the chamber still has to be fought. A trial spawner ejects its rewards once the mobs it released are gone, so blocking those spawns hands out the loot for free. |

### `SETTINGS.HOME-PERMISSIONS`

Per-rank home limits resolved from permissions

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SETTINGS.HOME-PERMISSIONS.ENABLED` | `boolean` | `true`, `false` | `true` | Enable or disable permission based home limits |

#### `SETTINGS.HOME-PERMISSIONS.PERMISSIONS`

##### Values (27 entries)

| Key | Value | Key | Value | Key | Value |
| :--- | ---: | :--- | ---: | :--- | ---: |
| `ultimatedonutsmp2.donutplusplusplus` | `90` | `donutplusplusplus` | `90` | `ultimatedonutsmp2.homes.donutplusplusplus` | `90` |
| `ultimatedonutsmp2.donut+++` | `90` | `donut+++` | `90` | `ultimatedonutsmp2.homes.donut+++` | `90` |
| `group.donutplusplusplus` | `90` | `group.donut+++` | `90` | `ultimatedonutsmp2.donutplusplus` | `27` |
| `donutplusplus` | `27` | `ultimatedonutsmp2.homes.donutplusplus` | `27` | `ultimatedonutsmp2.donut++` | `27` |
| `donut++` | `27` | `ultimatedonutsmp2.homes.donut++` | `27` | `group.donutplusplus` | `27` |
| `group.donut++` | `27` | `ultimatedonutsmp2.donutplus` | `9` | `donutplus` | `9` |
| `ultimatedonutsmp2.homes.donutplus` | `9` | `ultimatedonutsmp2.donut+` | `9` | `donut+` | `9` |
| `ultimatedonutsmp2.homes.donut+` | `9` | `group.donutplus` | `9` | `group.donut+` | `9` |
| `ultimatedonutsmp2.homes.vip++` | `90` | `ultimatedonutsmp2.homes.vip+` | `27` | `ultimatedonutsmp2.homes.vip` | `9` |

<details>
<summary>Default <code>SETTINGS</code> block as shipped</summary>

```yaml
SETTINGS:
  # Determines whether Respawn On Bed is enabled or disabled. Available options: true, false
  RESPAWN-ON-BED: false
  # Worlds where players cannot use /sethome (for example your spawn or AFK world).
  # Players with ultimatedonutsmp2.homes.bypassworld can still set homes there.
  # The message is HOME.WORLD-DISABLED in languages/<locale>.yml.
  # Available options: A list of world names
  HOME-DISABLED-WORLDS: []
  # Homes every player gets when no HOME-PERMISSIONS entry applies to them
  # Raise the HOME-PERMISSIONS entries below to hand out extra homes as a rank perk
  # Available options: Any valid integer
  HOME-DEFAULT: 3
  # Per-rank home limits resolved from permissions
  HOME-PERMISSIONS:
    # Enable or disable permission based home limits
    ENABLED: true
    # Explicit mapping from permission node to home limit
    # Players can also be given ultimatedonutsmp2.homes.<1-100> directly, for example
    # ultimatedonutsmp2.homes.10 for ten homes, or ultimatedonutsmp2.homes.page.<1-100> to
    # hand out whole pages of five at a time
    # Players with Donut+, Donut++, or Donut+++ automatically receive their configured home slots
    # The highest value the player has wins
    # Players without any of these permissions keep HOME-DEFAULT above
    PERMISSIONS:
      "ultimatedonutsmp2.donutplusplusplus": 90
      "donutplusplusplus": 90
      "ultimatedonutsmp2.homes.donutplusplusplus": 90
      "ultimatedonutsmp2.donut+++": 90
      "donut+++": 90
      "ultimatedonutsmp2.homes.donut+++": 90
      "group.donutplusplusplus": 90
      "group.donut+++": 90
      "ultimatedonutsmp2.donutplusplus": 27
      "donutplusplus": 27
      "ultimatedonutsmp2.homes.donutplusplus": 27
      "ultimatedonutsmp2.donut++": 27
      "donut++": 27
      "ultimatedonutsmp2.homes.donut++": 27
      "group.donutplusplus": 27
      "group.donut++": 27
      "ultimatedonutsmp2.donutplus": 9
      "donutplus": 9
      "ultimatedonutsmp2.homes.donutplus": 9
      "ultimatedonutsmp2.donut+": 9
      "donut+": 9
      "ultimatedonutsmp2.homes.donut+": 9
      "group.donutplus": 9
      "group.donut+": 9
# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `FEATURES_SETTINGS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FEATURES_SETTINGS.DISABLED_COMMAND_ACTION` | `string` | Any text | `MESSAGE` | Disabled command action. |

<details>
<summary>Default <code>FEATURES_SETTINGS</code> block as shipped</summary>

```yaml
# Configuration section for Features.
FEATURES_SETTINGS:
  # Action when executing a command linked to a disabled feature.
  # Options:
  # - "MESSAGE": Shows "The <feature> feature is currently disabled."
  # - "UNKNOWN": Shows default unknown command message.
  # - "UNREGISTER": Dynamically unregister command from Bukkit command map.
  DISABLED_COMMAND_ACTION: "MESSAGE"
```

</details>

---

## Section: `CHAT`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FORMAT-ENABLED` | `boolean` | `true`, `false` | `true` | On/off for format enabled. |
| `CHAT.FORMAT` | `string` | Any text | `&f%prefix%%player%&7: &f%message%` | How the value is printed. Placeholders are listed on the feature page. |
| `CHAT.GLOBAL-CHAT-MUTED` | `boolean` | `true`, `false` | `false` | On/off for global chat muted. |
| `CHAT.GLOBAL-CHAT-DELAY-ENABLED` | `boolean` | `true`, `false` | `false` | On/off for global chat delay enabled. |
| `CHAT.GLOBAL-CHAT-DELAY` | `integer` | Any integer | `3` | Global chat delay. |
| `CHAT.MAX-DELAY-SECONDS` | `integer` | Any integer | `30` | Max delay seconds. Seconds. |
| `CHAT.CLEAR-LINES` | `integer` | Any integer | `150` | Clear lines. |

### `CHAT.MESSAGE-COLORS`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.MESSAGE-COLORS.default` | `string` | Any text | `&f` | Default. |
| `CHAT.MESSAGE-COLORS.owner` | `string` | Any text | `&#0000FF` | Owner. |

### `CHAT.CLICKABLE-NAME`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.CLICKABLE-NAME.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `CLICKABLE-NAME` section on or off. |
| `CHAT.CLICKABLE-NAME.HOVER-TEXT` | `list` | A list of values | _list of 8 items_ | The hover text list. |
| `CHAT.CLICKABLE-NAME.SUGGEST-COMMAND` | `string` | Any text | `/msg &lt;player&gt; ` | Console command, without a leading slash. Empty means none. |

<details>
<summary>Default contents of <code>CHAT.CLICKABLE-NAME.HOVER-TEXT</code> (8 items)</summary>

```yaml
HOVER-TEXT:
  - '%luckperms_prefix%%player%'
  - '&7&m----------'
  - '&#00FC00&l$ &fmoney &#00FC00%economy_money%'
  - '&#FC0000⚔ &fkills &#FC0000%economy_kills%'
  - '&#FCE300⌚ &fplaytime &#FCE300%economy_playtime%'
  - '&#F97603☠ &fdeaths &#F97603%economy_deaths%'
  - '&7&m----------'
  - '&7click to view stats'
```

</details>

### `CHAT.LOGGING`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.LOGGING.ENABLED` | `boolean` | `true`, `false` | `true` | Master switch for chat logging. With this off, neither public nor private messages are recorded, whatever the two switches below say. |
| `CHAT.LOGGING.PUBLIC-MESSAGES` | `boolean` | `true`, `false` | `true` | Records normal public chat. Only messages that actually reach chat are stored, so muted, filtered and rate-limited messages are left out. |
| `CHAT.LOGGING.PRIVATE-MESSAGES` | `boolean` | `true`, `false` | `true` | Records private messages sent with /msg and /reply, on both sides of the conversation. |

### `CHAT.FILTER`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `FILTER` section on or off. |
| `CHAT.FILTER.BLOCK-MESSAGE` | `string` | Any text | `&7Please avoid using inappropriate words.` | Block message. |
| `CHAT.FILTER.WORDS` | `list` | A list of values | _list of 3 items_ | The words list. |

<details>
<summary>Default contents of <code>CHAT.FILTER.WORDS</code> (3 items)</summary>

```yaml
WORDS:
  - 'fuck'
  - 'shit'
  - 'bitch'
```

</details>

#### `CHAT.FILTER.LANGUAGE`

##### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.LANGUAGE.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `LANGUAGE` section on or off. |
| `CHAT.FILTER.LANGUAGE.ALLOWED-ALPHABETS` | `list` | A list of values | _list of 3 items_ | The allowed alphabets list. |
| `CHAT.FILTER.LANGUAGE.BLOCK-MESSAGE` | `string` | Any text | `&cYour message contains characters that are not allowed o…` | Block message. |

<details>
<summary>Default contents of <code>CHAT.FILTER.LANGUAGE.ALLOWED-ALPHABETS</code> (3 items)</summary>

```yaml
ALLOWED-ALPHABETS:
  - 'LATIN'
  - 'NUMBERS'
  - 'SYMBOLS'
```

</details>

#### `CHAT.FILTER.CAPS`

##### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.CAPS.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `CAPS` section on or off. |
| `CHAT.FILTER.CAPS.PERCENTAGE` | `integer` | Any integer | `70` | Percentage. |
| `CHAT.FILTER.CAPS.MIN-LENGTH` | `integer` | Any integer | `5` | Min length. |
| `CHAT.FILTER.CAPS.BLOCK-MESSAGE` | `string` | Any text | `&cPlease avoid using too many capital letters.` | Block message. |

#### `CHAT.FILTER.ANTI-REPEAT`

##### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.ANTI-REPEAT.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `ANTI-REPEAT` section on or off. |
| `CHAT.FILTER.ANTI-REPEAT.BLOCK-MESSAGE` | `string` | Any text | `&cYou cannot repeat the same message!` | Block message. |

#### `CHAT.FILTER.ANTI-LINK`

##### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.ANTI-LINK.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `ANTI-LINK` section on or off. |
| `CHAT.FILTER.ANTI-LINK.ALLOWED` | `list` | A list of values | _list of 2 items_ | The allowed list. |
| `CHAT.FILTER.ANTI-LINK.BLOCK-MESSAGE` | `string` | Any text | `&cLinks are not allowed in the chat!` | Block message. |

<details>
<summary>Default contents of <code>CHAT.FILTER.ANTI-LINK.ALLOWED</code> (2 items)</summary>

```yaml
ALLOWED:
  - 'google.com'
  - 'youtube.com'
```

</details>

#### `CHAT.FILTER.LENGTH`

##### `CHAT.FILTER.LENGTH.MIN`

###### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.LENGTH.MIN.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `MIN` section on or off. |
| `CHAT.FILTER.LENGTH.MIN.VALUE` | `integer` | Any integer | `1` | Value. |
| `CHAT.FILTER.LENGTH.MIN.BLOCK-MESSAGE` | `string` | Any text | `&cYour message is too short! (Min: %min%)` | Block message. |

##### `CHAT.FILTER.LENGTH.MAX`

###### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CHAT.FILTER.LENGTH.MAX.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `MAX` section on or off. |
| `CHAT.FILTER.LENGTH.MAX.VALUE` | `integer` | Any integer | `100` | Value. |
| `CHAT.FILTER.LENGTH.MAX.BLOCK-MESSAGE` | `string` | Any text | `&cYour message is too long! (Max: %max%)` | Block message. |

<details>
<summary>Default <code>CHAT</code> block as shipped</summary>

```yaml
# Configuration section for Chat.
CHAT:
  # Determines whether Format Enabled is enabled or disabled. Available options: true, false
  FORMAT-ENABLED: true
  # The text or value for Format. Available options: Any valid string text
  FORMAT: '&f%prefix%%player%&7: &f%message%'
  # Configuration section for Message Colors.
  MESSAGE-COLORS:
    # The text or value for Default. Available options: Any valid string text
    default: '&f'
    # The text or value for Owner. Available options: Any valid string text
    owner: '&#0000FF'
  # Configuration section for Clickable Name.
  CLICKABLE-NAME:
    # Determines whether Enabled is enabled or disabled. Available options: true, false
    ENABLED: true
    # Configuration section for Hover Text.
    HOVER-TEXT:
    - '%luckperms_prefix%%player%'
    - '&7&m----------'
    - '&#00FC00&l$ &fmoney &#00FC00%economy_money%'
    - '&#FC0000⚔ &fkills &#FC0000%economy_kills%'
    - '&#FCE300⌚ &fplaytime &#FCE300%economy_playtime%'
    - '&#F97603☠ &fdeaths &#F97603%economy_deaths%'
    - '&7&m----------'
    - '&7click to view stats'
    # The text or value for Suggest Command. Available options: Any valid string text
    SUGGEST-COMMAND: '/msg <player> '
  # Determines whether Global Chat Muted is enabled or disabled. Available options: true, false
  GLOBAL-CHAT-MUTED: false
  # Determines whether Global Chat Delay Enabled is enabled or disabled. Available options: true, false
  GLOBAL-CHAT-DELAY-ENABLED: false
  # The numerical value for Global Chat Delay. Available options: Any valid integer
  GLOBAL-CHAT-DELAY: 3
  # The numerical value for Max Delay Seconds. Available options: Any valid integer
  MAX-DELAY-SECONDS: 30
  # The numerical value for Clear Lines. Available options: Any valid integer
  CLEAR-LINES: 150
  # Configuration section for Logging. Writes chat into each player's own log, so staff can
  # read it back with /logs <player> or browse the whole server with /chatlog. None of these
  # switches change what players see in chat.
  LOGGING:
    # Master switch for chat logging. With this off, neither public nor private messages are
    # recorded, whatever the two switches below say. Available options: true, false
    ENABLED: true
    # Records normal public chat. Only messages that actually reach chat are stored, so muted,
    # filtered and rate-limited messages are left out. Available options: true, false
    PUBLIC-MESSAGES: true
# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `AFK-SYSTEM`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `AFK-SYSTEM.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `AFK-SYSTEM` section on or off. |
| `AFK-SYSTEM.TIME` | `integer` | Any integer | `180` | Time. |
| `AFK-SYSTEM.SPAWN-CUBOID-NAME` | `string` | Any text | `spawn` | Spawn cuboid name. |
| `AFK-SYSTEM.AFK-CUBOID-NAME` | `string` | Any text | `''` | Afk cuboid name. |
| `AFK-SYSTEM.MESSAGE` | `string` | Any text | `&7You have been moved to the AFK area for being inactive …` | Message. |

<details>
<summary>Default <code>AFK-SYSTEM</code> block as shipped</summary>

```yaml
AFK-SYSTEM:
  # Determines whether Enabled is enabled or disabled. Available options: true, false
  ENABLED: true
  # The numerical value for Time. Available options: Any valid integer
  TIME: 180
  # The text or value for Spawn Cuboid Name. Available options: Any valid string text
  SPAWN-CUBOID-NAME: spawn
  # The text or value for Afk Cuboid Name. Available options: Any valid string text
  AFK-CUBOID-NAME: ''
  # The text or value for Message. Available options: Any valid string text
  MESSAGE: '&7You have been moved to the AFK area for being inactive in the spawn.'
```

</details>

---

## Section: `PREVENT-ITEM-DROP`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `PREVENT-ITEM-DROP.SPAWN` | `boolean` | `true`, `false` | `true` | Prevent players from dropping items while in the spawn region. |
| `PREVENT-ITEM-DROP.AFK` | `boolean` | `true`, `false` | `true` | Prevent players from dropping items while AFK (either in the AFK area or has AFK status). |
| `PREVENT-ITEM-DROP.BYPASS-PERMISSION` | `string` | Any text | `ultimatedonutsmp2.preventdrop.bypass` | Bypass permission for admins/staff to allow item dropping. |
| `PREVENT-ITEM-DROP.MESSAGE` | `string` | Any text | `&c✗ You are not allowed to drop items in spawn or AFK are…` | Message sent to player when their drop is cancelled. Set to '' to disable message. |

<details>
<summary>Default <code>PREVENT-ITEM-DROP</code> block as shipped</summary>

```yaml
# Configuration section for Item Drop Prevention.
PREVENT-ITEM-DROP:
  # Prevent players from dropping items while in the spawn region.
  SPAWN: true
  # Prevent players from dropping items while AFK (either in the AFK area or has AFK status).
  AFK: true
  # Bypass permission for admins/staff to allow item dropping.
  BYPASS-PERMISSION: 'ultimatedonutsmp2.preventdrop.bypass'
  # Message sent to player when their drop is cancelled. Set to '' to disable message.
  MESSAGE: '&c✗ You are not allowed to drop items in spawn or AFK areas!'
```

</details>

---

## Section: `CUBOID-BINDS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CUBOID-BINDS.SPAWN` | `list` | Multiple items | _(empty list)_ | A list configuration for Spawn. |
| `CUBOID-BINDS.AFK` | `list` | Multiple items | _(empty list)_ | A list configuration for Afk. |

<details>
<summary>Default <code>CUBOID-BINDS</code> block as shipped</summary>

```yaml
# Configuration section for Cuboid Binds.
CUBOID-BINDS:
  # A list configuration for Spawn. Available options: Multiple items
  SPAWN: []
  # A list configuration for Afk. Available options: Multiple items
  AFK: []
```

</details>

---

## Section: `FLY-SYSTEM`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FLY-SYSTEM.PLAYER-FLY-PERMISSION` | `string` | Any text | `ultimatedonutsmp2.player.fly` | The permission required for regular players/ranks to fly in spawn or cuboids. |
| `FLY-SYSTEM.AUTO-DISABLE-OUTSIDE` | `boolean` | `true`, `false` | `true` | Disable flight automatically when the player leaves the allowed areas or enters combat. |
| `FLY-SYSTEM.MIN-SPEED` | `integer` | Any integer | `1` | Minimum allowed flying speed (integer/decimal between 1 and 10) |
| `FLY-SYSTEM.MAX-SPEED` | `integer` | Any integer | `10` | Maximum allowed flying speed (integer/decimal between 1 and 10) |

<details>
<summary>Default <code>FLY-SYSTEM</code> block as shipped</summary>

```yaml
# Configuration section for Fly System.
FLY-SYSTEM:
  # The permission required for regular players/ranks to fly in spawn or cuboids.
  PLAYER-FLY-PERMISSION: 'ultimatedonutsmp2.player.fly'
  # Disable flight automatically when the player leaves the allowed areas or enters combat.
  AUTO-DISABLE-OUTSIDE: true
  # Minimum allowed flying speed (integer/decimal between 1 and 10)
  MIN-SPEED: 1
  # Maximum allowed flying speed (integer/decimal between 1 and 10)
  MAX-SPEED: 10
```

</details>

---

## Section: `WORTH-LORE`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `WORTH-LORE.ENABLED` | `boolean` | `true`, `false` | `true` | Determines whether the worth line is shown at all. Turning this off takes the line away from everyone, whatever players picked under /settings &gt; Worth Display. |
| `WORTH-LORE.FORMAT` | `string` | Any text | `&#00FC00$ &f%price%` | Tooltip line under the item name: currency icon and compact amount only. Do not prefix this with ~. |

<details>
<summary>Default <code>WORTH-LORE</code> block as shipped</summary>

```yaml
# Configuration section for Worth Lore.
WORTH-LORE:
  # Determines whether the worth line is shown at all. Turning this off takes the line away
  # from everyone, whatever players picked under /settings > Worth Display.
  # Available options: true, false
  ENABLED: true
  # Tooltip line under the item name: currency icon and compact amount only.
  # Do not prefix this with ~. Available options: Any valid string text
  FORMAT: '&#00FC00$ &f%price%'
```

</details>

---

## Section: `MONEY-NAMETAGS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `MONEY-NAMETAGS.ENABLED` | `boolean` | `true`, `false` | `true` | Determines whether Money Nametags is enabled or disabled. Turning this off takes the line away from everyone, whatever players picked in /settings. |
| `MONEY-NAMETAGS.FORMAT` | `string` | Any text | `&a$ &f{balance}` | How the value is printed. Placeholders are listed on the feature page. |
| `MONEY-NAMETAGS.SHORT-FORMAT` | `boolean` | `true`, `false` | `true` | Determines whether balances are shortened to 1.1K, 1.1M, 1.1B and so on instead of being written out as 1,100,000. |
| `MONEY-NAMETAGS.UPDATE-INTERVAL-TICKS` | `integer` | 1 to 40 | `10` | How quickly a balance change shows up on the line, in ticks. Where the line sits is the client's business, so this only decides how fresh the number is. |

<details>
<summary>Default <code>MONEY-NAMETAGS</code> block as shipped</summary>

```yaml
# The balance line players can switch on under /settings > Money Nametags. It uses the
# scoreboard slot Minecraft reserves for a line under a username, so the client draws it
# itself, one line below the name and never anywhere else. Two of the client's own rules
# come with that: the line only appears within about ten blocks, and only one plugin can
# own that slot at a time. Every player keeps their own switch, so turning it on only
# changes what that player sees under other players' names.
MONEY-NAMETAGS:
  # Determines whether Money Nametags is enabled or disabled. Turning this off takes the
  # line away from everyone, whatever players picked in /settings.
  # Available options: true, false
  ENABLED: true
  # The text or value for Format. Supports {balance} and PlaceholderAPI placeholders.
  # Available options: Any valid string text
  FORMAT: '&a$ &f{balance}'
  # Determines whether balances are shortened to 1.1K, 1.1M, 1.1B and so on instead of
  # being written out as 1,100,000. Available options: true, false
  SHORT-FORMAT: true
  # How quickly a balance change shows up on the line, in ticks. Where the line sits is the
  # client's business, so this only decides how fresh the number is.
  # Available options: 1 to 40
  UPDATE-INTERVAL-TICKS: 10
```

</details>

---

## Section: `END-CRYSTAL`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `END-CRYSTAL.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `END-CRYSTAL` section on or off. |
| `END-CRYSTAL.DAMAGE` | `decimal` | Any decimal number | `2.0` | Damage. |

<details>
<summary>Default <code>END-CRYSTAL</code> block as shipped</summary>

```yaml
# Configuration section for End Crystal.
END-CRYSTAL:
  # Determines whether Enabled is enabled or disabled. Available options: true, false
  ENABLED: false
  # The decimal value for Damage. Available options: Any decimal number
  DAMAGE: 2.0
```

</details>

---

## Section: `FAST-CRYSTALS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FAST-CRYSTALS.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `FAST-CRYSTALS` section on or off. |
| `FAST-CRYSTALS.DEFAULT-PLAYER-STATE` | `boolean` | `true`, `false` | `true` | On/off for default player state. |
| `FAST-CRYSTALS.EXCLUDED-WORLDS` | `list` | A list of values | _list of 1 item_ | The excluded worlds list. |

<details>
<summary>Default contents of <code>FAST-CRYSTALS.EXCLUDED-WORLDS</code> (1 item)</summary>

```yaml
EXCLUDED-WORLDS:
  - 'duels'
```

</details>

### `FAST-CRYSTALS.PLACE`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FAST-CRYSTALS.PLACE.ENABLED-COOLDOWN-TICKS` | `integer` | Any integer | `0` | Enabled cooldown ticks. Ticks (20 = 1 second). |
| `FAST-CRYSTALS.PLACE.DISABLED-COOLDOWN-TICKS` | `integer` | Any integer | `8` | Disabled cooldown ticks. Ticks (20 = 1 second). |
| `FAST-CRYSTALS.PLACE.DEBOUNCE-MS` | `integer` | Any integer | `40` | Debounce ms. Milliseconds. |
| `FAST-CRYSTALS.PLACE.REQUIRE-VALID-BASE` | `boolean` | `true`, `false` | `true` | On/off for require valid base. |
| `FAST-CRYSTALS.PLACE.VALID-BASES` | `list` | A list of values | _list of 2 items_ | The valid bases list. |
| `FAST-CRYSTALS.PLACE.REQUIRE-AIR-ABOVE` | `boolean` | `true`, `false` | `true` | On/off for require air above. |
| `FAST-CRYSTALS.PLACE.REQUIRE-AIR-TWO-ABOVE` | `boolean` | `true`, `false` | `true` | On/off for require air two above. |

<details>
<summary>Default contents of <code>FAST-CRYSTALS.PLACE.VALID-BASES</code> (2 items)</summary>

```yaml
VALID-BASES:
  - 'OBSIDIAN'
  - 'BEDROCK'
```

</details>

### `FAST-CRYSTALS.BREAK`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FAST-CRYSTALS.BREAK.CLEAR-COOLDOWN-AFTER-HIT` | `boolean` | `true`, `false` | `true` | On/off for clear cooldown after hit. |

<details>
<summary>Default <code>FAST-CRYSTALS</code> block as shipped</summary>

```yaml
# Configuration section for Fast Crystals.
FAST-CRYSTALS:
  # Determines whether Enabled is enabled or disabled. Available options: true, false
  ENABLED: true
  # Determines whether Default Player State is enabled or disabled. Available options: true, false
  DEFAULT-PLAYER-STATE: true
  # Configuration section for Excluded Worlds.
  EXCLUDED-WORLDS:
  - duels
  # Configuration section for Place.
  PLACE:
    # The numerical value for Enabled Cooldown Ticks. Available options: Any valid integer
    ENABLED-COOLDOWN-TICKS: 0
    # The numerical value for Disabled Cooldown Ticks. Available options: Any valid integer
    DISABLED-COOLDOWN-TICKS: 8
    # The numerical value for Debounce Ms. Available options: Any valid integer
    DEBOUNCE-MS: 40
    # Determines whether Require Valid Base is enabled or disabled. Available options: true, false
    REQUIRE-VALID-BASE: true
    # Configuration section for Valid Bases.
    VALID-BASES:
    - OBSIDIAN
    - BEDROCK
    # Determines whether Require Air Above is enabled or disabled. Available options: true, false
    REQUIRE-AIR-ABOVE: true
    # Determines whether Require Air Two Above is enabled or disabled. Available options: true, false
    REQUIRE-AIR-TWO-ABOVE: true
  # Configuration section for Break.
  BREAK:
    # Determines whether Clear Cooldown After Hit is enabled or disabled. Available options: true, false
    CLEAR-COOLDOWN-AFTER-HIT: true
```

</details>

---

## Section: `RESPAWN-ANCHOR`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `RESPAWN-ANCHOR.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `RESPAWN-ANCHOR` section on or off. |
| `RESPAWN-ANCHOR.DAMAGE` | `decimal` | Any decimal number | `2.0` | Damage. |

<details>
<summary>Default <code>RESPAWN-ANCHOR</code> block as shipped</summary>

```yaml
# Configuration section for Respawn Anchor.
RESPAWN-ANCHOR:
  # Determines whether Enabled is enabled or disabled. Available options: true, false
  ENABLED: false
  # The decimal value for Damage. Available options: Any decimal number
  DAMAGE: 2.0
```

</details>

---

## Section: `BOSS-SOUNDS`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `BOSS-SOUNDS.ENABLED` | `boolean` | `true`, `false` | `true` | Determines whether Enabled is enabled or disabled. When true, the two boss sounds Minecraft plays to everyone online are kept to players within RADIUS blocks of the boss. Set it to false to leave the vanilla behaviour alone. |
| `BOSS-SOUNDS.RADIUS` | `integer` | Any integer | `1600` | Radius. Blocks. |
| `BOSS-SOUNDS.WITHER-SPAWN` | `boolean` | `true`, `false` | `true` | Determines whether Wither Spawn is enabled or disabled. Covers the roar a wither makes once it finishes charging up. |
| `BOSS-SOUNDS.ENDER-DRAGON-DEATH` | `boolean` | `true`, `false` | `true` | Determines whether Ender Dragon Death is enabled or disabled. Covers the growl an ender dragon makes as it starts dying. |

<details>
<summary>Default <code>BOSS-SOUNDS</code> block as shipped</summary>

```yaml
# Configuration section for Boss Sounds.
BOSS-SOUNDS:
  # Determines whether Enabled is enabled or disabled. When true, the two boss sounds Minecraft
  # plays to everyone online are kept to players within RADIUS blocks of the boss. Set it to false
  # to leave the vanilla behaviour alone. Available options: true, false
  ENABLED: true
  # The numerical value for Radius. How far the sound carries, in blocks, measured from the boss to
  # the player. 1600 is 100 chunks. Players in another world never hear it. A value of 0 or less
  # turns the limit off. Available options: Any valid integer
  RADIUS: 1600
  # Determines whether Wither Spawn is enabled or disabled. Covers the roar a wither makes once it
  # finishes charging up. Available options: true, false
  WITHER-SPAWN: true
  # Determines whether Ender Dragon Death is enabled or disabled. Covers the growl an ender dragon
  # makes as it starts dying. Available options: true, false
  ENDER-DRAGON-DEATH: true
```

</details>

---

## Section: `ENDER-CHEST`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `ENDER-CHEST.SIX-ROW` | `boolean` | `true`, `false` | `true` | On/off for six row. |

<details>
<summary>Default <code>ENDER-CHEST</code> block as shipped</summary>

```yaml
# Configuration section for Ender Chest.
ENDER-CHEST:
  # Determines whether Six Row is enabled or disabled. Available options: true, false
  SIX-ROW: true
```

</details>

---

## Section: `TEAM`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `TEAM.NAME-MIN-LENGTH` | `integer` | Any integer | `3` | Name min length. |
| `TEAM.NAME-MAX-LENGTH` | `integer` | Any integer | `5` | Name max length. |
| `TEAM.LIMIT-MEMBERS` | `integer` | Any integer | `10` | Limit members. |

<details>
<summary>Default <code>TEAM</code> block as shipped</summary>

```yaml
TEAM:
  # The numerical value for Name Min Length. Available options: Any valid integer
  NAME-MIN-LENGTH: 3
  # The numerical value for Name Max Length. Available options: Any valid integer
  NAME-MAX-LENGTH: 5
  # The numerical value for Limit Members. Available options: Any valid integer
  LIMIT-MEMBERS: 10
```

</details>

---

## Section: `OPTIMIZATION`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `OPTIMIZATION.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `OPTIMIZATION` section on or off. |
| `OPTIMIZATION.MONITOR-INTERVAL-TICKS` | `integer` | Any integer | `100` | Monitor interval ticks. Ticks (20 = 1 second). |
| `OPTIMIZATION.STARTUP-GRACE-TICKS` | `integer` | Any integer | `1200` | Ignore TPS/MSPT for this many ticks after the plugin enables. Paper's one-minute TPS right after Done is the whole short window, including JVM JIT. |
| `OPTIMIZATION.TPS-WARN-THRESHOLD` | `decimal` | Any decimal number | `18.5` | Tps warn threshold. |
| `OPTIMIZATION.TPS-CRITICAL-THRESHOLD` | `decimal` | Any decimal number | `16.0` | Tps critical threshold. |
| `OPTIMIZATION.MSPT-WARN-THRESHOLD` | `decimal` | Any decimal number | `45.0` | Mspt warn threshold. |
| `OPTIMIZATION.RECOVERY-SAMPLES` | `integer` | Any integer | `3` | Recovery samples. |
| `OPTIMIZATION.LOG-STATE-CHANGES` | `boolean` | `true`, `false` | `true` | On/off for log state changes. |

<details>
<summary>Default <code>OPTIMIZATION</code> block as shipped</summary>

```yaml
OPTIMIZATION:
  # Determines whether Enabled is enabled or disabled. Available options: true, false
  ENABLED: true
  # The numerical value for Monitor Interval Ticks. Available options: Any valid integer
  MONITOR-INTERVAL-TICKS: 100
  # Ignore TPS/MSPT for this many ticks after the plugin enables. Paper's one-minute
  # TPS right after Done is the whole short window, including JVM JIT.
  STARTUP-GRACE-TICKS: 1200
  # The decimal value for Tps Warn Threshold. Available options: Any decimal number
  TPS-WARN-THRESHOLD: 18.5
  # The decimal value for Tps Critical Threshold. Available options: Any decimal number
  TPS-CRITICAL-THRESHOLD: 16.0
  # The decimal value for Mspt Warn Threshold. Available options: Any decimal number
  MSPT-WARN-THRESHOLD: 45.0
  # The numerical value for Recovery Samples. Available options: Any valid integer
  RECOVERY-SAMPLES: 3
  # Determines whether Log State Changes is enabled or disabled. Available options: true, false
  LOG-STATE-CHANGES: true
```

</details>

---

## Section: `JOIN-WARMUP`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `JOIN-WARMUP.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `JOIN-WARMUP` section on or off. |
| `JOIN-WARMUP.KEEP-SPAWN-IN-MEMORY` | `boolean` | `true`, `false` | `false` | Leave false. Multiverse already sets keep-spawn-in-memory false. Forcing spawn chunks to stay loaded makes an empty server tick hundreds of mobs. |
| `JOIN-WARMUP.PIN-LOADED-CHUNKS` | `boolean` | `true`, `false` | `true` | Pin only the inner logout square while that player is logging in. |
| `JOIN-WARMUP.RELEASE-TICKETS-AFTER-EMPTY-TICKS` | `integer` | Any integer | `200` | Release tickets after empty ticks. Ticks (20 = 1 second). |
| `JOIN-WARMUP.SPAWN-CHUNK-RADIUS` | `integer` | Any integer | `10` | Spawn chunk radius. Blocks. |
| `JOIN-WARMUP.CHUNKS-PER-TICK` | `integer` | Any integer | `1` | Chunks scheduled per tick while a player is logging in. Keep this at 1 so join does not freeze the tick thread. |
| `JOIN-WARMUP.WARM-ENTITY-API` | `boolean` | `true`, `false` | `true` | On/off for warm entity api. |
| `JOIN-WARMUP.PRELOAD-LOGOUT-CHUNKS` | `boolean` | `true`, `false` | `true` | On/off for preload logout chunks. |
| `JOIN-WARMUP.LOGOUT-CHUNK-RADIUS` | `integer` | Any integer | `2` | Logout chunk radius. Blocks. |
| `JOIN-WARMUP.LOGOUT-WAIT-RADIUS` | `integer` | Any integer | `2` | Logout wait radius. Blocks. |
| `JOIN-WARMUP.LOGOUT-WAIT-MILLIS` | `integer` | Any integer | `1500` | Logout wait millis. Milliseconds. |
| `JOIN-WARMUP.STARTUP-LOGOUT-ANCHORS` | `integer` | Any integer | `4` | Startup logout anchors. |
| `JOIN-WARMUP.MOVEMENT-AHEAD-CHUNKS` | `integer` | Any integer | `2` | Movement ahead chunks. |
| `JOIN-WARMUP.MOVEMENT-AHEAD-RADIUS` | `integer` | Any integer | `2` | Movement ahead radius. Blocks. |
| `JOIN-WARMUP.MOVEMENT-AHEAD-MAX-CHUNKS` | `integer` | Any integer | `10` | Movement ahead max chunks. |

<details>
<summary>Default <code>JOIN-WARMUP</code> block as shipped</summary>

```yaml
JOIN-WARMUP:
  ENABLED: true
  # Leave false. Multiverse already sets keep-spawn-in-memory false. Forcing spawn
  # chunks to stay loaded makes an empty server tick hundreds of mobs.
  KEEP-SPAWN-IN-MEMORY: false
  # Pin only the inner logout square while that player is logging in.
  PIN-LOADED-CHUNKS: true
  RELEASE-TICKETS-AFTER-EMPTY-TICKS: 200
  SPAWN-CHUNK-RADIUS: 10
  # Chunks scheduled per tick while a player is logging in. Keep this at 1 so join
  # does not freeze the tick thread.
  CHUNKS-PER-TICK: 1
  WARM-ENTITY-API: true
  PRELOAD-LOGOUT-CHUNKS: true
  LOGOUT-CHUNK-RADIUS: 2
  LOGOUT-WAIT-RADIUS: 2
  LOGOUT-WAIT-MILLIS: 1500
  STARTUP-LOGOUT-ANCHORS: 4
  MOVEMENT-AHEAD-CHUNKS: 2
  MOVEMENT-AHEAD-RADIUS: 2
  MOVEMENT-AHEAD-MAX-CHUNKS: 10
```

</details>

---

## Section: `ENTITY-PRESSURE`

Caps ticking mobs per chunk when that chunk's entities are loaded. Trimming on ChunkLoadEvent is too early: the mobs are not in the chunk yet, so a join still spends seconds ticking every stored bat and sheep. Named and tamed mobs stay.

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `ENTITY-PRESSURE.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `ENTITY-PRESSURE` section on or off. |
| `ENTITY-PRESSURE.MAX-AMBIENT-PER-CHUNK` | `integer` | Any integer | `2` | Bats and other ambient mobs. The watchdog dump was frozen in Bat.tick. |
| `ENTITY-PRESSURE.MAX-ANIMALS-PER-CHUNK` | `integer` | Any integer | `24` | Named and tamed mobs are never removed. Spawner and egg spawns are not cancelled; only natural/chunk-load piles are trimmed so grinders keep working. |
| `ENTITY-PRESSURE.MAX-MONSTERS-PER-CHUNK` | `integer` | Any integer | `24` | Zombies, creepers, and other monsters. Spawner grinders are not cancelled at spawn time. |

<details>
<summary>Default <code>ENTITY-PRESSURE</code> block as shipped</summary>

```yaml
# Caps ticking mobs per chunk when that chunk's entities are loaded. Trimming on
# ChunkLoadEvent is too early: the mobs are not in the chunk yet, so a join still
# spends seconds ticking every stored bat and sheep. Named and tamed mobs stay.
ENTITY-PRESSURE:
  ENABLED: true
  # Bats and other ambient mobs. The watchdog dump was frozen in Bat.tick.
  MAX-AMBIENT-PER-CHUNK: 2
  # Named and tamed mobs are never removed. Spawner and egg spawns are not cancelled;
  # only natural/chunk-load piles are trimmed so grinders keep working.
  MAX-ANIMALS-PER-CHUNK: 24
  # Zombies, creepers, and other monsters. Spawner grinders are not cancelled at spawn time.
  MAX-MONSTERS-PER-CHUNK: 24
```

</details>

---

## Section: `CLEAR-LAG`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CLEAR-LAG.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `CLEAR-LAG` section on or off. |
| `CLEAR-LAG.EVERY` | `integer` | Any integer | `5` | Every. |
| `CLEAR-LAG.ANIMALS` | `boolean` | `true`, `false` | `false` | On/off for animals. |
| `CLEAR-LAG.MONSTERS` | `boolean` | `true`, `false` | `false` | On/off for monsters. |
| `CLEAR-LAG.DROPPED-ITEMS` | `boolean` | `true`, `false` | `true` | On/off for dropped items. |
| `CLEAR-LAG.MIN-ITEM-AGE-SECONDS` | `integer` | Any integer | `60` | Min item age seconds. Seconds. |
| `CLEAR-LAG.EXCLUDED-WORLDS` | `list` | A list of values | _list of 1 item_ | The excluded worlds list. |
| `CLEAR-LAG.EXCLUDE-NAMED` | `boolean` | `true`, `false` | `true` | On/off for exclude named. |
| `CLEAR-LAG.EXCLUDE-TAMED` | `boolean` | `true`, `false` | `true` | On/off for exclude tamed. |
| `CLEAR-LAG.EXCLUDE-VILLAGERS` | `boolean` | `true`, `false` | `true` | On/off for exclude villagers. |
| `CLEAR-LAG.EXCLUDED-ENTITY-TYPES` | `list` | A list of values | _(empty list)_ | The excluded entity types list. |
| `CLEAR-LAG.EXCLUDED-ITEM-MATERIALS` | `list` | A list of values | _(empty list)_ | The excluded item materials list. |

<details>
<summary>Default contents of <code>CLEAR-LAG.EXCLUDED-WORLDS</code> (1 item)</summary>

```yaml
EXCLUDED-WORLDS:
  - 'duels'
```

</details>

<details>
<summary>Default <code>CLEAR-LAG</code> block as shipped</summary>

```yaml
# Configuration section for Clear Lag.
CLEAR-LAG:
  # Determines whether Enabled is enabled or disabled. Available options: true, false
  ENABLED: true
  # The numerical value for Every. Available options: Any valid integer
  EVERY: 5
  # Determines whether Animals is enabled or disabled. Available options: true, false
  ANIMALS: false
  # Determines whether Monsters is enabled or disabled. Available options: true, false
  MONSTERS: false
  # Determines whether Dropped Items is enabled or disabled. Available options: true, false
  DROPPED-ITEMS: true
  # The numerical value for Min Item Age Seconds. Dropped items younger than this are kept,
  # so items dropped just before a cleanup are not wiped. Set to 0 to disable the delay.
  # Available options: Any valid integer
  MIN-ITEM-AGE-SECONDS: 60
  # Configuration section for Excluded Worlds.
  EXCLUDED-WORLDS:
  - duels
  EXCLUDE-NAMED: true
  EXCLUDE-TAMED: true
  EXCLUDE-VILLAGERS: true
  # Configuration section for Excluded Entity Types. Entity types listed here are never
  # cleared, for example ALLAY or IRON_GOLEM.
  EXCLUDED-ENTITY-TYPES: []
  # Configuration section for Excluded Item Materials. Dropped items of these materials are
  # never cleared, for example NETHERITE_INGOT or ELYTRA.
  EXCLUDED-ITEM-MATERIALS: []
```

</details>

---

## Section: `FIRST-JOIN-RTP`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FIRST-JOIN-RTP.ENABLED` | `boolean` | `true`, `false` | `false` | Determines whether First Join Rtp is enabled or disabled. Takes priority over Settings Teleport Spawn On First Join. |
| `FIRST-JOIN-RTP.FALLBACK-TO-SPAWN` | `boolean` | `true`, `false` | `true` | Determines whether the player is sent to the spawn location when no safe random location can be found. |
| `FIRST-JOIN-RTP.SEARCHING-MESSAGE` | `string` | Any text | `&7Finding you a safe place to start...` | Searching message. |
| `FIRST-JOIN-RTP.SUCCESS-MESSAGE` | `string` | Any text | `&aWelcome! You spawned at &fX:{x} Y:{y} Z:{z}&a.` | Success message. |
| `FIRST-JOIN-RTP.FAILED-MESSAGE` | `string` | Any text | `&cCould not find a random spawn location for you.` | Failed message. |

### `FIRST-JOIN-RTP.WORLD`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FIRST-JOIN-RTP.WORLD.NAME` | `string` | Any text | `''` | The world to drop new players in. Leave empty to use the world they join in. |
| `FIRST-JOIN-RTP.WORLD.CENTER-X` | `integer` | Any integer | `0` | Center x. |
| `FIRST-JOIN-RTP.WORLD.CENTER-Z` | `integer` | Any integer | `0` | Center z. |
| `FIRST-JOIN-RTP.WORLD.MIN-RADIUS` | `integer` | Any integer | `500` | Min radius. Blocks. |
| `FIRST-JOIN-RTP.WORLD.MAX-RADIUS` | `integer` | Any integer | `5000` | Max radius. Blocks. |

<details>
<summary>Default <code>FIRST-JOIN-RTP</code> block as shipped</summary>

```yaml
FIRST-JOIN-RTP:
  # Determines whether First Join Rtp is enabled or disabled. Takes priority over Settings
  # Teleport Spawn On First Join. Available options: true, false
  ENABLED: false
  # Determines whether the player is sent to the spawn location when no safe random
  # location can be found. Available options: true, false
  FALLBACK-TO-SPAWN: true
  # The text or value for Searching Message, sent while the safe location is being looked
  # up. Set to '' to disable. Available options: Any valid string text
  SEARCHING-MESSAGE: '&7Finding you a safe place to start...'
  # The text or value for Success Message, sent once the player has been dropped.
  # Supports {world}, {x}, {y}, {z}. Set to '' to disable. Available options: Any valid
  # string text
  SUCCESS-MESSAGE: '&aWelcome! You spawned at &fX:{x} Y:{y} Z:{z}&a.'
  # The text or value for Failed Message, sent when no safe location could be found. Set
  # to '' to disable. Available options: Any valid string text
  FAILED-MESSAGE: '&cCould not find a random spawn location for you.'
  # Configuration section for World.
  WORLD:
    # The world to drop new players in. Leave empty to use the world they join in.
    # Available options: Any valid string text
    NAME: ''
    # The numerical value for Center X. Available options: Any valid integer
    CENTER-X: 0
    # The numerical value for Center Z. Available options: Any valid integer
    CENTER-Z: 0
    # The numerical value for Min Radius. Available options: Any valid integer
    MIN-RADIUS: 500
    # The numerical value for Max Radius. Available options: Any valid integer
    MAX-RADIUS: 5000
```

</details>

---

## Section: `RESPAWN-RTP`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `RESPAWN-RTP.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `RESPAWN-RTP` section on or off. |
| `RESPAWN-RTP.SEARCHING-MESSAGE` | `string` | Any text | `&7Finding you a safe place to respawn...` | Searching message. |
| `RESPAWN-RTP.SUCCESS-MESSAGE` | `string` | Any text | `&aYou respawned at &fX:{x} Y:{y} Z:{z}&a.` | Success message. |
| `RESPAWN-RTP.FAILED-MESSAGE` | `string` | Any text | `&cCould not find a random respawn location for you.` | Failed message. |

### `RESPAWN-RTP.WORLD`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `RESPAWN-RTP.WORLD.NAME` | `string` | Any text | `''` | The world to drop dead players in. Leave empty to use the world they died in. |
| `RESPAWN-RTP.WORLD.USE-RTP-BOUNDS` | `boolean` | `true`, `false` | `true` | Determines whether the boundaries from World Settings in rtp.yml are reused for that world. The Center X, Center Z, Min Radius, and Max Radius below are only read when this is false, or when the world has no entry in rtp.yml. |
| `RESPAWN-RTP.WORLD.CENTER-X` | `integer` | Any integer | `0` | Center x. |
| `RESPAWN-RTP.WORLD.CENTER-Z` | `integer` | Any integer | `0` | Center z. |
| `RESPAWN-RTP.WORLD.MIN-RADIUS` | `integer` | Any integer | `500` | Min radius. Blocks. |
| `RESPAWN-RTP.WORLD.MAX-RADIUS` | `integer` | Any integer | `5000` | Max radius. Blocks. |

<details>
<summary>Default <code>RESPAWN-RTP</code> block as shipped</summary>

```yaml
# Configuration section for Respawn Rtp. Sends players back out into the world at a random
# location after they die, instead of leaving them standing on spawn. The search ignores RTP
# cooldowns, playtime requirements, and the RTP queue, but it does require the RTP feature
# itself to be enabled. Players who keep their bed or anchor respawn under Settings Respawn
# On Bed are left alone.
RESPAWN-RTP:
  # Determines whether Respawn Rtp is enabled or disabled. Available options: true, false
  ENABLED: false
  # The text or value for Searching Message, sent while the safe location is being looked
  # up. Set to '' to disable. Available options: Any valid string text
  SEARCHING-MESSAGE: '&7Finding you a safe place to respawn...'
  # The text or value for Success Message, sent once the player has been dropped. Supports
  # {world}, {x}, {y}, {z}. Set to '' to disable. Available options: Any valid string text
  SUCCESS-MESSAGE: '&aYou respawned at &fX:{x} Y:{y} Z:{z}&a.'
  # The text or value for Failed Message, sent when no safe location could be found. The
  # player is left on the normal respawn location. Set to '' to disable. Available options:
  # Any valid string text
  FAILED-MESSAGE: '&cCould not find a random respawn location for you.'
  # Configuration section for World.
  WORLD:
    # The world to drop dead players in. Leave empty to use the world they died in.
    # Available options: Any valid string text
    NAME: ''
    # Determines whether the boundaries from World Settings in rtp.yml are reused for that
    # world. The Center X, Center Z, Min Radius, and Max Radius below are only read when
    # this is false, or when the world has no entry in rtp.yml. Available options: true,
    # false
    USE-RTP-BOUNDS: true
    # The numerical value for Center X. Available options: Any valid integer
    CENTER-X: 0
    # The numerical value for Center Z. Available options: Any valid integer
    CENTER-Z: 0
    # The numerical value for Min Radius. Available options: Any valid integer
    MIN-RADIUS: 500
    # The numerical value for Max Radius. Available options: Any valid integer
    MAX-RADIUS: 5000
```

</details>

---

## Section: `TELEPORT-COOLDOWN`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `TELEPORT-COOLDOWN.HOME` | `integer` | Any integer | `0` | Home. |
| `TELEPORT-COOLDOWN.TEAM-HOME` | `integer` | Any integer | `5` | Team home. |
| `TELEPORT-COOLDOWN.SPAWN` | `integer` | Any integer | `5` | Spawn. |
| `TELEPORT-COOLDOWN.AFK` | `integer` | Any integer | `5` | Afk. |
| `TELEPORT-COOLDOWN.TPA` | `integer` | Any integer | `5` | Tpa. |
| `TELEPORT-COOLDOWN.TPAHERE` | `integer` | Any integer | `5` | Tpahere. |
| `TELEPORT-COOLDOWN.WARP` | `integer` | Any integer | `5` | Warp. |
| `TELEPORT-COOLDOWN.RTP` | `integer` | Any integer | `0` | Rtp. |

<details>
<summary>Default <code>TELEPORT-COOLDOWN</code> block as shipped</summary>

```yaml
# Configuration section for Teleport Cooldown.
TELEPORT-COOLDOWN:
  # The numerical value for Home. Available options: Any valid integer
  HOME: 0
  # The numerical value for Team Home. Available options: Any valid integer
  TEAM-HOME: 5
  # The numerical value for Spawn. Available options: Any valid integer
  SPAWN: 5
  # The numerical value for Afk. Available options: Any valid integer
  AFK: 5
  # The numerical value for Tpa. Available options: Any valid integer
  TPA: 5
  # The numerical value for Tpahere. Available options: Any valid integer
  TPAHERE: 5
  # The numerical value for Warp. Available options: Any valid integer
  WARP: 5
  # The numerical value for Rtp. Available options: Any valid integer
  RTP: 0
```

</details>

---

## Section: `BOUNTY`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `BOUNTY.EXCLUDED-WORLDS` | `list` | A list of values | _list of 1 item_ | The excluded worlds list. |

<details>
<summary>Default contents of <code>BOUNTY.EXCLUDED-WORLDS</code> (1 item)</summary>

```yaml
EXCLUDED-WORLDS:
  - 'duels'
```

</details>

<details>
<summary>Default <code>BOUNTY</code> block as shipped</summary>

```yaml
# Configuration section for Bounty.
BOUNTY:
  # Configuration section for Excluded Worlds.
  EXCLUDED-WORLDS:
  - duels
```

</details>

---

## Section: `VOICE-CHAT`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `VOICE-CHAT.PROMPT-ON-JOIN` | `boolean` | `true`, `false` | `true` | On/off for prompt on join. |
| `VOICE-CHAT.PROMPT-DELAY-TICKS` | `integer` | Any whole number | `40` | The number for Prompt Delay Ticks. |
| `VOICE-CHAT.MUTE-UNTIL-ACCEPTED` | `boolean` | `true`, `false` | `true` | On/off for mute until accepted. |

<details>
<summary>Default <code>VOICE-CHAT</code> block as shipped</summary>

```yaml
# Configuration section for Commands.
# Configuration section for Voice Chat.
VOICE-CHAT:
  # Determines whether Prompt On Join is enabled or disabled. Available options: true, false
  PROMPT-ON-JOIN: true
  # The number for Prompt Delay Ticks. Available options: Any whole number
  PROMPT-DELAY-TICKS: 40
  # Determines whether Mute Until Accepted is enabled or disabled. Available options: true, false
  MUTE-UNTIL-ACCEPTED: true
```

</details>

---

## Section: `FEATURES`

### `FEATURES.TEAMS`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FEATURES.TEAMS.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `TEAMS` section on or off. |

<details>
<summary>Default <code>FEATURES</code> block as shipped</summary>

```yaml
# Configuration section for Features.
FEATURES:
  TEAMS:
    ENABLED: false
```

</details>

---

## Section: `COMMANDS`

### Values (27 entries)

| Key | Value | Key | Value | Key | Value |
| :--- | ---: | :--- | ---: | :--- | ---: |
| `CHAT` | `true` | `IGNORE` | `true` | `MESSAGE` | `true` |
| `BOUNTY` | `true` | `CUBOID` | `true` | `AFK` | `true` |
| `WARP` | `true` | `TEAM` | `false` | `HOME` | `true` |
| `LEADERBOARDS` | `true` | `NIGHT-VISION` | `true` | `PHANTOM` | `true` |
| `RTP` | `true` | `SELL` | `true` | `SETTINGS` | `true` |
| `SHOP` | `true` | `ENDERCHEST` | `true` | `GAMEMODE` | `true` |
| `SOCIAL` | `true` | `SPAWN` | `true` | `STATS` | `true` |
| `TPA` | `true` | `TPAUTO` | `true` | `FINDPLAYER` | `true` |
| `RANKS` | `true` | `RULES` | `true` | `HELP` | `true` |

<details>
<summary>Default <code>COMMANDS</code> block as shipped</summary>

```yaml
COMMANDS:
  # Determines whether Chat is enabled or disabled. Available options: true, false
  CHAT: true
  # Determines whether Ignore is enabled or disabled. Available options: true, false
  IGNORE: true
  # Determines whether Message is enabled or disabled. Available options: true, false
  MESSAGE: true
  # Determines whether Bounty is enabled or disabled. Available options: true, false
  BOUNTY: true
  # Determines whether Cuboid is enabled or disabled. Available options: true, false
  CUBOID: true
  # Determines whether Afk is enabled or disabled. Available options: true, false
  AFK: true
  WARP: true
  # Determines whether Team is enabled or disabled. Available options: true, false
  TEAM: false
  # Determines whether Home is enabled or disabled. Available options: true, false
  HOME: true
  # Determines whether Leaderboards is enabled or disabled. Available options: true, false
  LEADERBOARDS: true
  # Determines whether Night Vision is enabled or disabled. Available options: true, false
  NIGHT-VISION: true
  # Determines whether Phantom is enabled or disabled. Available options: true, false
  PHANTOM: true
  # Determines whether Rtp is enabled or disabled. Available options: true, false
  RTP: true
  # Determines whether Sell is enabled or disabled. Available options: true, false
  SELL: true
  # Determines whether Settings is enabled or disabled. Available options: true, false
  SETTINGS: true
  # Determines whether Shop is enabled or disabled. Available options: true, false
  SHOP: true
  # Determines whether Enderchest is enabled or disabled. Available options: true, false
  ENDERCHEST: true
  # Determines whether Gamemode is enabled or disabled. Available options: true, false
  GAMEMODE: true
  # Determines whether Social is enabled or disabled. Available options: true, false
  SOCIAL: true
  # Determines whether Spawn is enabled or disabled. Available options: true, false
  SPAWN: true
  # Determines whether Stats is enabled or disabled. Available options: true, false
  STATS: true
  # Determines whether Tpa is enabled or disabled. Available options: true, false
  TPA: true
  # Determines whether Tpauto is enabled or disabled. Available options: true, false
  TPAUTO: true
  # Determines whether Findplayer is enabled or disabled. Available options: true, false
  FINDPLAYER: true
# ... section continues, see the file on disk for the full block
```

</details>

---

Defaults above match the file shipped in the jar.
