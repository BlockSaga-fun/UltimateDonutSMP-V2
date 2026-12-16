# `shop.yml`

The server shop. `SHOP-GUI` and `QUICK-BUY` are the DonutSMP-style quick buy
flow, which fills orders straight from the Auction House rather than from an infinite admin
stock. Sell prices are not set here — they come from `worth.yml`.

Comment at the top of the shipped file:

```text
UltimateDonutSMP2 Shop Configuration
/shop is modern DonutSMP Quick Buy with full Auction House integration.
```

| | |
| :--- | :--- |
| **On disk** | `plugins/UltimateDonutSmp2/shop.yml` |
| **Commands** | `/shop`, `/sell` |
| **Player-facing text** | Edit `CONFIG.SHOP` in `languages/<locale>.yml` — not this file |
| **Reload** | `/ultimatedonutsmp2 reload` |

## Sections in this file

| Section | Type | Contents |
| :--- | :--- | :--- |
| [`SETTINGS`](#section-settings) | section | 1 keys |
| [`CATEGORIES`](#section-categories) | section | 7 keys |
| [`BACK-BUTTON`](#section-back-button) | section | 3 keys |
| [`END-MENU`](#section-end-menu) | section | 5 keys |
| [`NETHER-MENU`](#section-nether-menu) | section | 5 keys |
| [`GEAR-MENU`](#section-gear-menu) | section | 5 keys |
| [`FOOD-MENU`](#section-food-menu) | section | 5 keys |
| [`SHOP-GUI`](#section-shop-gui) | section | 4 keys |
| [`QUICK-BUY`](#section-quick-buy) | section | 11 keys |
| [`YOUR-ITEMS`](#section-your-items) | section | 11 keys |
| [`INSERT-ITEM`](#section-insert-item) | section | 4 keys |
| [`CONFIRM-LISTING`](#section-confirm-listing) | section | 5 keys |
| [`TRANSACTIONS`](#section-transactions) | section | 4 keys |

---

## Section: `SETTINGS`

General Shop Settings

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SETTINGS.DROP-ITEMS-IF-FULL` | `boolean` | `true`, `false` | `true` | Make sure if you have this setting set to true, that your server has the correct safeguards so if someone spam buys something it doesn't lag your server. |

<details>
<summary>Default <code>SETTINGS</code> block as shipped</summary>

```yaml
# General Shop Settings
SETTINGS:
  # Make sure if you have this setting set to true,
  # that your server has the correct safeguards so
  # if someone spam buys something it doesn't lag your server.
  DROP-ITEMS-IF-FULL: true
```

</details>

---

## Section: `CATEGORIES`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CATEGORIES.MENU-TITLE` | `string` | Any text | `&8Shop` | Menu title. Supports `&` colours and `&#RRGGBB` hex. |
| `CATEGORIES.MENU-SIZE` | `integer` | Any integer | `27` | Chest size. Must be a multiple of 9 between 9 and 54. |
| `CATEGORIES.ORDER` | `list` | A list of values | _list of 4 items_ | The order list. |

<details>
<summary>Default contents of <code>CATEGORIES.ORDER</code> (4 items)</summary>

```yaml
ORDER:
  - 'END'
  - 'NETHER'
  - 'GEAR'
  - 'FOOD'
```

</details>

### `CATEGORIES.END`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CATEGORIES.END.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `END` section on or off. |
| `CATEGORIES.END.OPEN-MENU` | `string` | Any text | `END-MENU` | Open menu. |
| `CATEGORIES.END.MATERIAL` | `string` | Any text | `END_STONE` | Bukkit `Material` name for the icon. |
| `CATEGORIES.END.DISPLAY-NAME` | `string` | Any text | `&#BE29F1&lᴇɴᴅ` | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `CATEGORIES.END.SLOT` | `integer` | Any integer | `11` | Inventory slot, `0` is the top-left cell. |
| `CATEGORIES.END.LORE` | `list` | A list of values | _list of 2 items_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>CATEGORIES.END.LORE</code> (2 items)</summary>

```yaml
LORE:
  - ''
  - '&7Click to open'
```

</details>

### `CATEGORIES.NETHER`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CATEGORIES.NETHER.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `NETHER` section on or off. |
| `CATEGORIES.NETHER.OPEN-MENU` | `string` | Any text | `NETHER-MENU` | Open menu. |
| `CATEGORIES.NETHER.MATERIAL` | `string` | Any text | `NETHERRACK` | Bukkit `Material` name for the icon. |
| `CATEGORIES.NETHER.DISPLAY-NAME` | `string` | Any text | `&#F12941&lɴᴇᴛʜᴇʀ` | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `CATEGORIES.NETHER.SLOT` | `integer` | Any integer | `12` | Inventory slot, `0` is the top-left cell. |
| `CATEGORIES.NETHER.LORE` | `list` | A list of values | _list of 2 items_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>CATEGORIES.NETHER.LORE</code> (2 items)</summary>

```yaml
LORE:
  - ''
  - '&7Click to open'
```

</details>

### `CATEGORIES.GEAR`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CATEGORIES.GEAR.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `GEAR` section on or off. |
| `CATEGORIES.GEAR.OPEN-MENU` | `string` | Any text | `GEAR-MENU` | Open menu. |
| `CATEGORIES.GEAR.MATERIAL` | `string` | Any text | `TOTEM_OF_UNDYING` | Bukkit `Material` name for the icon. |
| `CATEGORIES.GEAR.DISPLAY-NAME` | `string` | Any text | `&#29F1B8&lɢᴇᴀʀ` | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `CATEGORIES.GEAR.SLOT` | `integer` | Any integer | `13` | Inventory slot, `0` is the top-left cell. |
| `CATEGORIES.GEAR.LORE` | `list` | A list of values | _list of 2 items_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>CATEGORIES.GEAR.LORE</code> (2 items)</summary>

```yaml
LORE:
  - ''
  - '&7Click to open'
```

</details>

### `CATEGORIES.FOOD`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CATEGORIES.FOOD.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `FOOD` section on or off. |
| `CATEGORIES.FOOD.OPEN-MENU` | `string` | Any text | `FOOD-MENU` | Open menu. |
| `CATEGORIES.FOOD.MATERIAL` | `string` | Any text | `COOKED_BEEF` | Bukkit `Material` name for the icon. |
| `CATEGORIES.FOOD.DISPLAY-NAME` | `string` | Any text | `&#F1DB29&lꜰᴏᴏᴅ` | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `CATEGORIES.FOOD.SLOT` | `integer` | Any integer | `14` | Inventory slot, `0` is the top-left cell. |
| `CATEGORIES.FOOD.LORE` | `list` | A list of values | _list of 2 items_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>CATEGORIES.FOOD.LORE</code> (2 items)</summary>

```yaml
LORE:
  - ''
  - '&7Click to open'
```

</details>

<details>
<summary>Default <code>CATEGORIES</code> block as shipped</summary>

```yaml
CATEGORIES:
  MENU-TITLE: "&8Shop"
  MENU-SIZE: 27
  ORDER: [END, NETHER, GEAR, FOOD]
  END:
    ENABLED: true
    OPEN-MENU: END-MENU
    MATERIAL: END_STONE
    DISPLAY-NAME: "&#BE29F1&lᴇɴᴅ"
    SLOT: 11
    LORE:
      - ""
      - "&7Click to open"
  NETHER:
    ENABLED: true
    OPEN-MENU: NETHER-MENU
    MATERIAL: NETHERRACK
    DISPLAY-NAME: "&#F12941&lɴᴇᴛʜᴇʀ"
    SLOT: 12
    LORE:
      - ""
      - "&7Click to open"
  GEAR:
    ENABLED: true
    OPEN-MENU: GEAR-MENU
    MATERIAL: TOTEM_OF_UNDYING
    DISPLAY-NAME: "&#29F1B8&lɢᴇᴀʀ"
    SLOT: 13
    LORE:
      - ""
      - "&7Click to open"
  FOOD:
    ENABLED: true
    OPEN-MENU: FOOD-MENU
    MATERIAL: COOKED_BEEF
    DISPLAY-NAME: "&#F1DB29&lꜰᴏᴏᴅ"
    SLOT: 14
    LORE:
      - ""
      - "&7Click to open"
```

</details>

---

## Section: `BACK-BUTTON`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `BACK-BUTTON.MATERIAL` | `string` | Any text | `RED_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `BACK-BUTTON.DISPLAY-NAME` | `string` | Any text | `&cBack` | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `BACK-BUTTON.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>BACK-BUTTON.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&7Return to the shop'
```

</details>

<details>
<summary>Default <code>BACK-BUTTON</code> block as shipped</summary>

```yaml
BACK-BUTTON:
  MATERIAL: RED_STAINED_GLASS_PANE
  DISPLAY-NAME: "&cBack"
  LORE:
    - "&7Return to the shop"
```

</details>

---

## Section: `END-MENU`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `END-MENU.TITLE` | `string` | Any text | `&8End Shop` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `END-MENU.SIZE` | `integer` | Any integer | `27` | Chest size. Must be a multiple of 9 between 9 and 54. |
| `END-MENU.CURRENCY` | `string` | Any text | `MONEY` | `MONEY` or `SHARD`. |
| `END-MENU.BACK-BUTTON-SLOT` | `integer` | Any integer | `18` | Inventory slot, `0` is the top-left cell. |

### `END-MENU.ITEMS`

#### Entry schema (9 entries)

Each entry under `END-MENU.ITEMS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `DISPLAY-NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `ENDER_CHEST` | `&fEnder Chest` | `ENDER_CHEST` | `9` |
| `ENDER_PEARL` | `&fEnder Pearl` | `ENDER_PEARL` | `10` |
| `END_STONE` | `&fEnd Stone` | `END_STONE` | `11` |
| `DRAGON_BREATH` | `&fDragon Breath` | `DRAGON_BREATH` | `12` |
| `END_ROD` | `&fEnd Rod` | `END_ROD` | `13` |
| `CHORUS_FRUIT` | `&fChorus Fruit` | `CHORUS_FRUIT` | `14` |
| `POPPED_CHORUS_FRUIT` | `&fPopped Chorus Fruit` | `POPPED_CHORUS_FRUIT` | `15` |
| `SHULKER_SHELL` | `&fShulker Shell` | `SHULKER_SHELL` | `16` |
| `SHULKER_BOX` | `&fShulker Box` | `SHULKER_BOX` | `17` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DISPLAY-NAME` | `string` | Any text | Required | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `PRICE-PER-UNIT` | `integer` | Any integer | Required | Price for one item. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |
| `DEFAULT-QUANTITY` | `integer` | Any integer | Optional (1/9) | Default quantity. |
| `LORE` | `list` | A list of values | Optional (1/9) | Tooltip lines under the item name. |
| `MAX-QUANTITY` | `integer` | Any integer | Optional (1/9) | Max quantity. |
| `MIN-QUANTITY` | `integer` | Any integer | Optional (1/9) | Min quantity. |

<details>
<summary>Default <code>END-MENU</code> block as shipped</summary>

```yaml
END-MENU:
  TITLE: "&8End Shop"
  SIZE: 27
  CURRENCY: MONEY
  BACK-BUTTON-SLOT: 18
  ITEMS:
    ENDER_CHEST:
      MATERIAL: ENDER_CHEST
      DISPLAY-NAME: "&fEnder Chest"
      SLOT: 9
      PRICE-PER-UNIT: 2500

    ENDER_PEARL:
      MATERIAL: ENDER_PEARL
      DISPLAY-NAME: "&fEnder Pearl"
      SLOT: 10
      PRICE-PER-UNIT: 75

    END_STONE:
      MATERIAL: END_STONE
      DISPLAY-NAME: "&fEnd Stone"
      SLOT: 11
      PRICE-PER-UNIT: 8
      LORE:
        - "&716x = &a$128"
      MIN-QUANTITY: 1
      MAX-QUANTITY: 64
      DEFAULT-QUANTITY: 16

    DRAGON_BREATH:
      MATERIAL: DRAGON_BREATH
      DISPLAY-NAME: "&fDragon Breath"
      SLOT: 12
      PRICE-PER-UNIT: 1000

    END_ROD:
      MATERIAL: END_ROD
      DISPLAY-NAME: "&fEnd Rod"
      SLOT: 13
      PRICE-PER-UNIT: 100

    CHORUS_FRUIT:
      MATERIAL: CHORUS_FRUIT
      DISPLAY-NAME: "&fChorus Fruit"
      SLOT: 14
      PRICE-PER-UNIT: 108

    POPPED_CHORUS_FRUIT:
# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `NETHER-MENU`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `NETHER-MENU.TITLE` | `string` | Any text | `&8Nether Shop` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `NETHER-MENU.SIZE` | `integer` | Any integer | `27` | Chest size. Must be a multiple of 9 between 9 and 54. |
| `NETHER-MENU.CURRENCY` | `string` | Any text | `MONEY` | `MONEY` or `SHARD`. |
| `NETHER-MENU.BACK-BUTTON-SLOT` | `integer` | Any integer | `18` | Inventory slot, `0` is the top-left cell. |

### `NETHER-MENU.ITEMS`

#### Entry schema (9 entries)

Each entry under `NETHER-MENU.ITEMS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `DISPLAY-NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `BLAZE_ROD` | `&fBlaze Rod` | `BLAZE_ROD` | `9` |
| `NETHER_WART` | `&fNether Wart` | `NETHER_WART` | `10` |
| `GLOWSTONE_DUST` | `&fGlowstone Dust` | `GLOWSTONE_DUST` | `11` |
| `MAGMA_CREAM` | `&fMagma Cream` | `MAGMA_CREAM` | `12` |
| `GHAST_TEAR` | `&fGhast Tear` | `GHAST_TEAR` | `13` |
| `NETHER_QUARTZ` | `&fNether Quartz` | `QUARTZ` | `14` |
| `SOUL_SAND` | `&fSoul Sand` | `SOUL_SAND` | `15` |
| `MAGMA_BLOCK` | `&fMagma Block` | `MAGMA_BLOCK` | `16` |
| `CRYING_OBSIDIAN` | `&fCrying Obsidian` | `CRYING_OBSIDIAN` | `17` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DISPLAY-NAME` | `string` | Any text | Required | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `PRICE-PER-UNIT` | `integer` | Any integer | Required | Price for one item. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |

<details>
<summary>Default <code>NETHER-MENU</code> block as shipped</summary>

```yaml
NETHER-MENU:
  TITLE: "&8Nether Shop"
  SIZE: 27
  CURRENCY: MONEY
  BACK-BUTTON-SLOT: 18
  ITEMS:
    BLAZE_ROD:
      MATERIAL: BLAZE_ROD
      DISPLAY-NAME: "&fBlaze Rod"
      SLOT: 9
      PRICE-PER-UNIT: 150

    NETHER_WART:
      MATERIAL: NETHER_WART
      DISPLAY-NAME: "&fNether Wart"
      SLOT: 10
      PRICE-PER-UNIT: 96

    GLOWSTONE_DUST:
      MATERIAL: GLOWSTONE_DUST
      DISPLAY-NAME: "&fGlowstone Dust"
      SLOT: 11
      PRICE-PER-UNIT: 15

    MAGMA_CREAM:
      MATERIAL: MAGMA_CREAM
      DISPLAY-NAME: "&fMagma Cream"
      SLOT: 12
      PRICE-PER-UNIT: 96

    GHAST_TEAR:
      MATERIAL: GHAST_TEAR
      DISPLAY-NAME: "&fGhast Tear"
      SLOT: 13
      PRICE-PER-UNIT: 350

    NETHER_QUARTZ:
      MATERIAL: QUARTZ
      DISPLAY-NAME: "&fNether Quartz"
      SLOT: 14
      PRICE-PER-UNIT: 30

    SOUL_SAND:
      MATERIAL: SOUL_SAND
      DISPLAY-NAME: "&fSoul Sand"
      SLOT: 15
      PRICE-PER-UNIT: 50

# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `GEAR-MENU`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `GEAR-MENU.TITLE` | `string` | Any text | `&8Gear Shop` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `GEAR-MENU.SIZE` | `integer` | Any integer | `27` | Chest size. Must be a multiple of 9 between 9 and 54. |
| `GEAR-MENU.CURRENCY` | `string` | Any text | `MONEY` | `MONEY` or `SHARD`. |
| `GEAR-MENU.BACK-BUTTON-SLOT` | `integer` | Any integer | `18` | Inventory slot, `0` is the top-left cell. |

### `GEAR-MENU.ITEMS`

#### Entry schema (9 entries)

Each entry under `GEAR-MENU.ITEMS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `DISPLAY-NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `OBSIDIAN` | `&fObsidian` | `OBSIDIAN` | `9` |
| `END_CRYSTAL` | `&fEnd Crystal` | `END_CRYSTAL` | `10` |
| `RESPAWN_ANCHOR` | `&fRespawn Anchor` | `RESPAWN_ANCHOR` | `11` |
| `GLOWSTONE` | `&fGlowstone` | `GLOWSTONE` | `12` |
| `TOTEM_OF_UNDYING` | `&fTotem of Undying` | `TOTEM_OF_UNDYING` | `13` |
| `ENDER_PEARL` | `&fEnder Pearl` | `ENDER_PEARL` | `14` |
| `GOLDEN_APPLE` | `&fGolden Apple` | `GOLDEN_APPLE` | `15` |
| `EXPERIENCE_BOTTLE` | `&fExperience Bottle` | `EXPERIENCE_BOTTLE` | `16` |
| `ARROW_SLOW_FALLING` | `&fArrow of Slow Falling (0:30)` | `TIPPED_ARROW` | `17` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DISPLAY-NAME` | `string` | Any text | Required | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `PRICE-PER-UNIT` | `integer` | Any integer | Required | Price for one item. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |
| `POTION-EFFECTS` | `list` | A list of values | Optional (1/9) | The potion effects list. |

<details>
<summary>Default <code>GEAR-MENU</code> block as shipped</summary>

```yaml
GEAR-MENU:
  TITLE: "&8Gear Shop"
  SIZE: 27
  CURRENCY: MONEY
  BACK-BUTTON-SLOT: 18
  ITEMS:
    OBSIDIAN:
      MATERIAL: OBSIDIAN
      DISPLAY-NAME: "&fObsidian"
      SLOT: 9
      PRICE-PER-UNIT: 100

    END_CRYSTAL:
      MATERIAL: END_CRYSTAL
      DISPLAY-NAME: "&fEnd Crystal"
      SLOT: 10
      PRICE-PER-UNIT: 350

    RESPAWN_ANCHOR:
      MATERIAL: RESPAWN_ANCHOR
      DISPLAY-NAME: "&fRespawn Anchor"
      SLOT: 11
      PRICE-PER-UNIT: 1000

    GLOWSTONE:
      MATERIAL: GLOWSTONE
      DISPLAY-NAME: "&fGlowstone"
      SLOT: 12
      PRICE-PER-UNIT: 100

    TOTEM_OF_UNDYING:
      MATERIAL: TOTEM_OF_UNDYING
      DISPLAY-NAME: "&fTotem of Undying"
      SLOT: 13
      PRICE-PER-UNIT: 1500

    ENDER_PEARL:
      MATERIAL: ENDER_PEARL
      DISPLAY-NAME: "&fEnder Pearl"
      SLOT: 14
      PRICE-PER-UNIT: 75

    GOLDEN_APPLE:
      MATERIAL: GOLDEN_APPLE
      DISPLAY-NAME: "&fGolden Apple"
      SLOT: 15
      PRICE-PER-UNIT: 250

# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `FOOD-MENU`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `FOOD-MENU.TITLE` | `string` | Any text | `&8Food Shop` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `FOOD-MENU.SIZE` | `integer` | Any integer | `27` | Chest size. Must be a multiple of 9 between 9 and 54. |
| `FOOD-MENU.CURRENCY` | `string` | Any text | `MONEY` | `MONEY` or `SHARD`. |
| `FOOD-MENU.BACK-BUTTON-SLOT` | `integer` | Any integer | `18` | Inventory slot, `0` is the top-left cell. |

### `FOOD-MENU.ITEMS`

#### Entry schema (9 entries)

Each entry under `FOOD-MENU.ITEMS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `DISPLAY-NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `POTATO` | `&fPotato` | `POTATO` | `9` |
| `SWEET_BERRIES` | `&fSweet Berries` | `SWEET_BERRIES` | `10` |
| `MELON_SLICE` | `&fMelon Slice` | `MELON_SLICE` | `11` |
| `CARROT` | `&fCarrot` | `CARROT` | `12` |
| `APPLE` | `&fApple` | `APPLE` | `13` |
| `COOKED_CHICKEN` | `&fCooked Chicken` | `COOKED_CHICKEN` | `14` |
| `COOKED_BEEF` | `&fSteak` | `COOKED_BEEF` | `15` |
| `GOLDEN_CARROT` | `&fGolden Carrot` | `GOLDEN_CARROT` | `16` |
| `GOLDEN_APPLE` | `&fGolden Apple` | `GOLDEN_APPLE` | `17` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DISPLAY-NAME` | `string` | Any text | Required | Item name. Supports `&` colours and `&#RRGGBB` hex. |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `PRICE-PER-UNIT` | `integer` | Any integer | Required | Price for one item. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |

<details>
<summary>Default <code>FOOD-MENU</code> block as shipped</summary>

```yaml
FOOD-MENU:
  TITLE: "&8Food Shop"
  SIZE: 27
  CURRENCY: MONEY
  BACK-BUTTON-SLOT: 18
  ITEMS:
    POTATO:
      MATERIAL: POTATO
      DISPLAY-NAME: "&fPotato"
      SLOT: 9
      PRICE-PER-UNIT: 96

    SWEET_BERRIES:
      MATERIAL: SWEET_BERRIES
      DISPLAY-NAME: "&fSweet Berries"
      SLOT: 10
      PRICE-PER-UNIT: 50

    MELON_SLICE:
      MATERIAL: MELON_SLICE
      DISPLAY-NAME: "&fMelon Slice"
      SLOT: 11
      PRICE-PER-UNIT: 36

    CARROT:
      MATERIAL: CARROT
      DISPLAY-NAME: "&fCarrot"
      SLOT: 12
      PRICE-PER-UNIT: 96

    APPLE:
      MATERIAL: APPLE
      DISPLAY-NAME: "&fApple"
      SLOT: 13
      PRICE-PER-UNIT: 25

    COOKED_CHICKEN:
      MATERIAL: COOKED_CHICKEN
      DISPLAY-NAME: "&fCooked Chicken"
      SLOT: 14
      PRICE-PER-UNIT: 30

    COOKED_BEEF:
      MATERIAL: COOKED_BEEF
      DISPLAY-NAME: "&fSteak"
      SLOT: 15
      PRICE-PER-UNIT: 30

# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `SHOP-GUI`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SHOP-GUI.SHOW-AUCTION-PRICE` | `boolean` | `true`, `false` | `false` | On/off for show auction price. |

### `SHOP-GUI.ITEM`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SHOP-GUI.ITEM.LORE` | `list` | A list of values | _list of 3 items_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>SHOP-GUI.ITEM.LORE</code> (3 items)</summary>

```yaml
LORE:
  - '&7Price: {shop_price}'
  - ''
  - '&eClick to buy'
```

</details>

### `SHOP-GUI.FAVORITES`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SHOP-GUI.FAVORITES.ENABLED` | `boolean` | `true`, `false` | `false` | Turns the `FAVORITES` section on or off. |

### `SHOP-GUI.WEB-SERVER`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `SHOP-GUI.WEB-SERVER.ENABLED` | `boolean` | `true`, `false` | `false` | Set to true to enable the embedded Shop Analytics web server |
| `SHOP-GUI.WEB-SERVER.PORT` | `integer` | Any integer | `8080` | Port for the embedded web server (e.g. 8080 or 25580) |
| `SHOP-GUI.WEB-SERVER.PUBLIC-URL` | `string` | Any text | `''` | Optional custom domain or public URL (e.g. "https://stats.ultimatedonutsmp2mc.net" or "http://192.168.1.15:8080/stats") If left empty (""), it automatically resolves to http://localhost:&lt;PORT&gt;/stats |

<details>
<summary>Default <code>SHOP-GUI</code> block as shipped</summary>

```yaml
SHOP-GUI:
  SHOW-AUCTION-PRICE: false
  # Configuration section for Item.
  ITEM:
    # Configuration section for Lore.
    LORE:
    - '&7Price: {shop_price}'
    - ''
    - '&eClick to buy'
  FAVORITES:
    ENABLED: false
  WEB-SERVER:
    # Set to true to enable the embedded Shop Analytics web server
    ENABLED: false
    # Port for the embedded web server (e.g. 8080 or 25580)
    PORT: 8080
    # Optional custom domain or public URL (e.g. "https://stats.ultimatedonutsmp2mc.net" or "http://192.168.1.15:8080/stats")
    # If left empty (""), it automatically resolves to http://localhost:<PORT>/stats
    PUBLIC-URL: ""
```

</details>

---

## Section: `QUICK-BUY`

Quick Buy configuration (/shop overhaul)

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `QUICK-BUY.ENABLED` | `boolean` | `true`, `false` | `false` | Master toggle for Quick Buy system (false =&gt; /shop opens the category menu) |
| `QUICK-BUY.ACTION-BAR` | `string` | Any text | `&fYou bought {amount} {item} for &a$ &f{price}` | Action bar message displayed above the hotbar when purchasing an item Placeholders: {amount}, {item}, {price}, {price_formatted} |
| `QUICK-BUY.PURCHASE-SOUND` | `string` | Any text | `minecraft:entity.experience_orb.pickup\|1.0\|1.0` | Optional override for the purchase sound. Leave blank to use sounds.yml QUICK_BUY.BUY-SUCCESS. |
| `QUICK-BUY.TITLE` | `string` | Any text | `&8Quick Buy` | Main GUI title and inventory size |
| `QUICK-BUY.SIZE` | `integer` | Any integer | `54` | Chest size. Must be a multiple of 9 between 9 and 54. |

### `QUICK-BUY.PRICING`

Dynamic pricing settings for Quick Buy and market price estimation

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `QUICK-BUY.PRICING.USE-AUCTION-HOUSE` | `boolean` | `true`, `false` | `true` | Whether to follow the lowest active Auction House price when available |
| `QUICK-BUY.PRICING.WORTH-MULTIPLIER` | `decimal` | Any decimal number | `1.0` | Multiplier applied when using baseline price from worth.yml (default: 1.0) |
| `QUICK-BUY.PRICING.AUTO-BALANCE-MISSING` | `boolean` | `true`, `false` | `true` | Automatically calculate a fair balanced price for items missing from worth.yml |
| `QUICK-BUY.PRICING.AUTO-BALANCE-MULTIPLIER` | `decimal` | Any decimal number | `1.0` | Multiplier applied to automatically balanced prices (default: 1.0) |
| `QUICK-BUY.PRICING.UNLISTED` | `string` | Any text | `WORTH` | Unlisted. |

### `QUICK-BUY.CHOOSE-ITEM`

Item selection dialog configuration (Choose Item screen)

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `QUICK-BUY.CHOOSE-ITEM.MODE` | `string` | Any text | `VANILLA` | Mode for obtaining selectable items: VANILLA: all items/blocks/armor/swords directly from vanilla Minecraft matching the server version (default) CUSTOM: items configured in worth.yml |
| `QUICK-BUY.CHOOSE-ITEM.MAX-ITEMS` | `integer` | Any integer | `2000` | Maximum number of items to display in the selection list (default: 2000) |
| `QUICK-BUY.CHOOSE-ITEM.BLACKLIST` | `list` | A list of values | _list of 30 items_ | Extra materials hidden from Quick Buy's Choose Item screen. Does not affect /orders. Wildcards such as *_SPAWN_EGG are allowed. Command-block variants, infested blocks, and spawn eggs are always hidden even if omitted here. |

<details>
<summary>Default contents of <code>QUICK-BUY.CHOOSE-ITEM.BLACKLIST</code> (30 items)</summary>

```yaml
BLACKLIST:
  - 'BEDROCK'
  - 'BARRIER'
  - 'COMMAND_BLOCK'
  - 'CHAIN_COMMAND_BLOCK'
  - 'REPEATING_COMMAND_BLOCK'
  - 'COMMAND_BLOCK_MINECART'
  - 'STRUCTURE_BLOCK'
  - 'STRUCTURE_VOID'
  - 'JIGSAW'
  - 'LIGHT'
  - 'DEBUG_STICK'
  - 'KNOWLEDGE_BOOK'
  - 'TEST_BLOCK'
  - 'TEST_INSTANCE_BLOCK'
  - 'END_PORTAL_FRAME'
  - 'SPAWNER'
  - 'TRIAL_SPAWNER'
  - 'VAULT'
  - 'SPAWNER_EGG'
  - 'REINFORCED_DEEPSLATE'
  - 'BUDDING_AMETHYST'
  - 'FARMLAND'
  - 'DIRT_PATH'
  - 'CHORUS_PLANT'
  - 'PETRIFIED_OAK_SLAB'
  - 'FROGSPAWN'
  - 'SUSPICIOUS_SAND'
  - 'SUSPICIOUS_GRAVEL'
  - '*_SPAWN_EGG'
  - 'INFESTED_*'
```

</details>

### `QUICK-BUY.BEDROCK`

Bedrock freezes on the Choose Item dialog, which is one button per material. Floodgate players get a paged form with search. Submitting search stays on that form. Without Floodgate, search asks in chat. false uses the chest catalogue for pinning.

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `QUICK-BUY.BEDROCK.ENABLED` | `boolean` | `true`, `false` | `true` | Turns the `BEDROCK` section on or off. |
| `QUICK-BUY.BEDROCK.PAGE-SIZE` | `integer` | Any integer | `20` | Page size. |

### `QUICK-BUY.EMPTY-SLOT`

Configuration for empty grid slots (slots 0-44)

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `QUICK-BUY.EMPTY-SLOT.MATERIAL` | `string` | Any text | `GRAY_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `QUICK-BUY.EMPTY-SLOT.NAME` | `string` | Any text | `&fEmpty` | Display name shown to players. |
| `QUICK-BUY.EMPTY-SLOT.LORE` | `list` | A list of values | _list of 2 items_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>QUICK-BUY.EMPTY-SLOT.LORE</code> (2 items)</summary>

```yaml
LORE:
  - '&o&7Click to choose'
  - '&o&7an item to buy'
```

</details>

### `QUICK-BUY.ITEM`

Item display and pricing lore formats for pinned quick buy items

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `QUICK-BUY.ITEM.PRICE-FORMAT` | `string` | Any text | `&a$ &f{price}` | Price format. |
| `QUICK-BUY.ITEM.OUT-OF-STOCK` | `string` | Any text | `&cOut of stock` | Out of stock. |
| `QUICK-BUY.ITEM.EDIT-REMOVE-LORE` | `string` | Any text | `&o&7Click to remove` | Edit remove lore. |
| `QUICK-BUY.ITEM.EDIT-RESTORE-LORE` | `string` | Any text | `&o&7Click to add back` | Edit restore lore. |

### `QUICK-BUY.BUTTONS`

Bottom navigation buttons in Quick Buy GUI

#### Entry schema (6 entries)

Each entry under `QUICK-BUY.BUTTONS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `FILTER` | `&fFilter` | `HOPPER` | `47` |
| `REFRESH` | `&fQuick Buy` | `ENDER_CHEST` | `48` |
| `AUCTION` | `&fAuction` | `ANVIL` | `49` |
| `SEARCH` | `&fSearch` | `OAK_SIGN` | `50` |
| `YOUR-ITEMS` | `&fYour Items` | `CHEST` | `51` |
| `EDIT` | `&fEdit` | `STICK` | `53` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `NAME` | `string` | Any text | Required | Display name shown to players. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |
| `LORE` | `string` | Any text | Optional (5/6) | Tooltip lines under the item name. |
| `ACTIVE-QUERY-LORE` | `list` | A list of values | Optional (1/6) | The active query lore list. |
| `LORE-EDITING` | `string` | Any text | Optional (1/6) | Lore editing. |
| `LORE-NORMAL` | `string` | Any text | Optional (1/6) | Lore normal. |

<details>
<summary>Default <code>QUICK-BUY</code> block as shipped</summary>

```yaml
# Quick Buy configuration (/shop overhaul)
QUICK-BUY:
  # Master toggle for Quick Buy system (false => /shop opens the category menu)
  ENABLED: false

  # Action bar message displayed above the hotbar when purchasing an item
  # Placeholders: {amount}, {item}, {price}, {price_formatted}
  ACTION-BAR: "&fYou bought {amount} {item} for &a$ &f{price}"

  # Optional override for the purchase sound. Leave blank to use sounds.yml QUICK_BUY.BUY-SUCCESS.
  PURCHASE-SOUND: "minecraft:entity.experience_orb.pickup|1.0|1.0"

  # Dynamic pricing settings for Quick Buy and market price estimation
  PRICING:
    # Whether to follow the lowest active Auction House price when available
    USE-AUCTION-HOUSE: true
    # Multiplier applied when using baseline price from worth.yml (default: 1.0)
    WORTH-MULTIPLIER: 1.0
    # Automatically calculate a fair balanced price for items missing from worth.yml
    AUTO-BALANCE-MISSING: true
    # Multiplier applied to automatically balanced prices (default: 1.0)
    AUTO-BALANCE-MULTIPLIER: 1.0
    # WORTH (default) still prices items that are not listed under FIXED-ITEMS from worth.yml.
    # AUCTION-ONLY leaves those items out of stock until a matching auction listing exists.
    # A material under FIXED-ITEMS sells at that price per item even when the auction house is empty.
    # A cheaper auction listing still wins. A more expensive listing is ignored.
    # Enchantment worth from worth.yml is added on top, so a sharpness sword costs more than the plain sword.
    # ENCHANTED_BOOK is the exception. That one price covers every enchant and level, including a book
    # with more than one enchant. Worth.yml is not added.
    # A line such as ENCHANTED_BOOK:SHARPNESS:3 overrides just that book.
    # Names are Bukkit materials. Quote a namespaced id, for example "minecraft:stick".
    UNLISTED: WORTH
    # FIXED-ITEMS:
    #   STICK: 1.0
    #   DIAMOND: 50.0
    #   ENCHANTED_BOOK: 23332
    #   ENCHANTED_BOOK:SHARPNESS:3: 5000

  # Main GUI title and inventory size
  TITLE: '&8Quick Buy'
  SIZE: 54

  # Item selection dialog configuration (Choose Item screen)
  CHOOSE-ITEM:
    # Mode for obtaining selectable items:
    # VANILLA: all items/blocks/armor/swords directly from vanilla Minecraft matching the server version (default)
    # CUSTOM: items configured in worth.yml
    MODE: VANILLA
# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `YOUR-ITEMS`

Auction -> Your Items menu configuration Page 1 (free rank): 18 List slots + 27 Donut+ locks. Page 2: 45 Donut++ locks (all five content rows), Previous page on the left. Visual slots follow rank, not listing limit.

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `YOUR-ITEMS.TITLE` | `string` | Any text | `Auction -&gt; Your Items` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `YOUR-ITEMS.SIZE` | `integer` | Any integer | `54` | Chest size. Must be a multiple of 9 between 9 and 54. |
| `YOUR-ITEMS.UNLOCKED-SLOTS` | `integer` | Any integer | `18` | Unlocked slots. |
| `YOUR-ITEMS.DONUT-PLUS-SLOTS` | `integer` | Any integer | `45` | Donut plus slots. |
| `YOUR-ITEMS.PLUS-PAGE-SLOTS` | `integer` | Any integer | `45` | Plus page slots. |

### `YOUR-ITEMS.SELL-BUTTON`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `YOUR-ITEMS.SELL-BUTTON.SLOT` | `integer` | Any integer | `0` | Inventory slot, `0` is the top-left cell. |
| `YOUR-ITEMS.SELL-BUTTON.MATERIAL` | `string` | Any text | `GRAY_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `YOUR-ITEMS.SELL-BUTTON.NAME` | `string` | Any text | `&fList` | Display name shown to players. |
| `YOUR-ITEMS.SELL-BUTTON.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>YOUR-ITEMS.SELL-BUTTON.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&o&7Click to sell an item'
```

</details>

### `YOUR-ITEMS.EMPTY-SLOT`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `YOUR-ITEMS.EMPTY-SLOT.MATERIAL` | `string` | Any text | `GRAY_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `YOUR-ITEMS.EMPTY-SLOT.NAME` | `string` | Any text | `&fList` | Display name shown to players. |
| `YOUR-ITEMS.EMPTY-SLOT.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>YOUR-ITEMS.EMPTY-SLOT.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&o&7Click to sell an item'
```

</details>

### `YOUR-ITEMS.LOCKED-SLOT`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `YOUR-ITEMS.LOCKED-SLOT.MATERIAL` | `string` | Any text | `RED_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `YOUR-ITEMS.LOCKED-SLOT.NAME` | `string` | Any text | `&cLocked` | Display name shown to players. |
| `YOUR-ITEMS.LOCKED-SLOT.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>YOUR-ITEMS.LOCKED-SLOT.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&fBuy Donut&b+&f for more auction slots'
```

</details>

### `YOUR-ITEMS.LOCKED-PLUS-SLOT`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `YOUR-ITEMS.LOCKED-PLUS-SLOT.MATERIAL` | `string` | Any text | `RED_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `YOUR-ITEMS.LOCKED-PLUS-SLOT.NAME` | `string` | Any text | `&cLocked` | Display name shown to players. |
| `YOUR-ITEMS.LOCKED-PLUS-SLOT.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>YOUR-ITEMS.LOCKED-PLUS-SLOT.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&fBuy Donut&b++&f for even more auction slots'
```

</details>

### `YOUR-ITEMS.ACTIVE-ITEM`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `YOUR-ITEMS.ACTIVE-ITEM.PRICE-FORMAT` | `string` | Any text | `&7Price: &a${price}` | Price format. |
| `YOUR-ITEMS.ACTIVE-ITEM.EXPIRES-FORMAT` | `string` | Any text | `&7Expires in: &e{time}` | Expires format. |
| `YOUR-ITEMS.ACTIVE-ITEM.CANCEL-LORE` | `string` | Any text | `&cClick to cancel listing` | Cancel lore. |

### `YOUR-ITEMS.BUTTONS`

#### Entry schema (7 entries)

Each entry under `YOUR-ITEMS.BUTTONS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `PREV` | `&fPrevious page` | `ARROW` | `45` |
| `FILTER` | `&fFilter` | `HOPPER` | `47` |
| `QUICK-BUY` | `&fQuick Buy` | `ENDER_CHEST` | `48` |
| `AUCTION` | `&fAuction` | `ANVIL` | `49` |
| `SEARCH` | `&fSearch` | `OAK_SIGN` | `50` |
| `TRANSACTIONS` | `&fTransactions` | `WRITABLE_BOOK` | `51` |
| `NEXT` | `&fNext page` | `ARROW` | `53` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `LORE` | `list` | A list of values | Required | Tooltip lines under the item name. |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `NAME` | `string` | Any text | Required | Display name shown to players. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |
| `ACTIVE-QUERY-LORE` | `list` | A list of values | Optional (1/7) | The active query lore list. |

<details>
<summary>Default <code>YOUR-ITEMS</code> block as shipped</summary>

```yaml
# Auction -> Your Items menu configuration
# Page 1 (free rank): 18 List slots + 27 Donut+ locks. Page 2: 45 Donut++ locks
# (all five content rows), Previous page on the left. Visual slots follow rank, not listing limit.
YOUR-ITEMS:
  TITLE: 'Auction -> Your Items'
  SIZE: 54
  UNLOCKED-SLOTS: 18
  DONUT-PLUS-SLOTS: 45
  PLUS-PAGE-SLOTS: 45
  SELL-BUTTON:
    SLOT: 0
    MATERIAL: GRAY_STAINED_GLASS_PANE
    NAME: '&fList'
    LORE:
    - '&o&7Click to sell an item'
  EMPTY-SLOT:
    MATERIAL: GRAY_STAINED_GLASS_PANE
    NAME: '&fList'
    LORE:
    - '&o&7Click to sell an item'
  LOCKED-SLOT:
    MATERIAL: RED_STAINED_GLASS_PANE
    NAME: '&cLocked'
    LORE:
    - '&fBuy Donut&b+&f for more auction slots'
  LOCKED-PLUS-SLOT:
    MATERIAL: RED_STAINED_GLASS_PANE
    NAME: '&cLocked'
    LORE:
    - '&fBuy Donut&b++&f for even more auction slots'
  ACTIVE-ITEM:
    PRICE-FORMAT: '&7Price: &a${price}'
    EXPIRES-FORMAT: '&7Expires in: &e{time}'
    CANCEL-LORE: '&cClick to cancel listing'
  BUTTONS:
    PREV:
      SLOT: 45
      MATERIAL: ARROW
      NAME: '&fPrevious page'
      LORE:
      - '&o&7Click to view previous page'
    FILTER:
      SLOT: 47
      MATERIAL: HOPPER
      NAME: '&fFilter'
      LORE:
      - '&o&7Click to change'
    QUICK-BUY:
# ... section continues, see the file on disk for the full block
```

</details>

---

## Section: `INSERT-ITEM`

Click to sell an item (5-slot hopper menu) configuration

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `INSERT-ITEM.TITLE` | `string` | Any text | `Click to sell an item` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `INSERT-ITEM.ESTIMATED-PRICE-FORMAT` | `string` | Any text | `&a$ &f{price}` | Estimated price format. |

### `INSERT-ITEM.CANCEL-BUTTON`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `INSERT-ITEM.CANCEL-BUTTON.SLOT` | `integer` | Any integer | `0` | Inventory slot, `0` is the top-left cell. |
| `INSERT-ITEM.CANCEL-BUTTON.MATERIAL` | `string` | Any text | `RED_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `INSERT-ITEM.CANCEL-BUTTON.NAME` | `string` | Any text | `&cCancel` | Display name shown to players. |
| `INSERT-ITEM.CANCEL-BUTTON.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>INSERT-ITEM.CANCEL-BUTTON.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&7Click to cancel and return'
```

</details>

### `INSERT-ITEM.CONFIRM-BUTTON`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `INSERT-ITEM.CONFIRM-BUTTON.SLOT` | `integer` | Any integer | `4` | Inventory slot, `0` is the top-left cell. |
| `INSERT-ITEM.CONFIRM-BUTTON.MATERIAL` | `string` | Any text | `LIME_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `INSERT-ITEM.CONFIRM-BUTTON.NAME` | `string` | Any text | `&fConfirm` | Display name shown to players. |
| `INSERT-ITEM.CONFIRM-BUTTON.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>INSERT-ITEM.CONFIRM-BUTTON.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&o&7Click to confirm'
```

</details>

<details>
<summary>Default <code>INSERT-ITEM</code> block as shipped</summary>

```yaml
# Click to sell an item (5-slot hopper menu) configuration
INSERT-ITEM:
  TITLE: 'Click to sell an item'
  CANCEL-BUTTON:
    SLOT: 0
    MATERIAL: RED_STAINED_GLASS_PANE
    NAME: '&cCancel'
    LORE:
    - '&7Click to cancel and return'
  CONFIRM-BUTTON:
    SLOT: 4
    MATERIAL: LIME_STAINED_GLASS_PANE
    NAME: '&fConfirm'
    LORE:
    - '&o&7Click to confirm'
  ESTIMATED-PRICE-FORMAT: '&a$ &f{price}'
```

</details>

---

## Section: `CONFIRM-LISTING`

Confirm Listing (27-slot chest menu) configuration

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CONFIRM-LISTING.TITLE` | `string` | Any text | `Confirm Listing` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `CONFIRM-LISTING.SIZE` | `integer` | Any integer | `27` | Chest size. Must be a multiple of 9 between 9 and 54. |

### `CONFIRM-LISTING.CANCEL-BUTTON`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CONFIRM-LISTING.CANCEL-BUTTON.SLOT` | `integer` | Any integer | `11` | Inventory slot, `0` is the top-left cell. |
| `CONFIRM-LISTING.CANCEL-BUTTON.MATERIAL` | `string` | Any text | `RED_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `CONFIRM-LISTING.CANCEL-BUTTON.NAME` | `string` | Any text | `&cCancel` | Display name shown to players. |
| `CONFIRM-LISTING.CANCEL-BUTTON.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>CONFIRM-LISTING.CANCEL-BUTTON.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&o&7Click to cancel the sale'
```

</details>

### `CONFIRM-LISTING.CONFIRM-BUTTON`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CONFIRM-LISTING.CONFIRM-BUTTON.SLOT` | `integer` | Any integer | `15` | Inventory slot, `0` is the top-left cell. |
| `CONFIRM-LISTING.CONFIRM-BUTTON.MATERIAL` | `string` | Any text | `LIME_STAINED_GLASS_PANE` | Bukkit `Material` name for the icon. |
| `CONFIRM-LISTING.CONFIRM-BUTTON.NAME` | `string` | Any text | `&fConfirm` | Display name shown to players. |
| `CONFIRM-LISTING.CONFIRM-BUTTON.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>CONFIRM-LISTING.CONFIRM-BUTTON.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&o&7Click to sell'
```

</details>

### `CONFIRM-LISTING.PREVIEW-ITEM`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `CONFIRM-LISTING.PREVIEW-ITEM.SLOT` | `integer` | Any integer | `13` | Inventory slot, `0` is the top-left cell. |
| `CONFIRM-LISTING.PREVIEW-ITEM.NOTICE-LINE-1` | `string` | Any text | `&fYou're going to sell` | Notice line 1. |
| `CONFIRM-LISTING.PREVIEW-ITEM.NOTICE-LINE-2` | `string` | Any text | `&fthis item for &#00FC00$ &#00FC00{price}` | Notice line 2. |

<details>
<summary>Default <code>CONFIRM-LISTING</code> block as shipped</summary>

```yaml
# Confirm Listing (27-slot chest menu) configuration
CONFIRM-LISTING:
  TITLE: 'Confirm Listing'
  SIZE: 27
  CANCEL-BUTTON:
    SLOT: 11
    MATERIAL: RED_STAINED_GLASS_PANE
    NAME: '&cCancel'
    LORE:
    - '&o&7Click to cancel the sale'
  CONFIRM-BUTTON:
    SLOT: 15
    MATERIAL: LIME_STAINED_GLASS_PANE
    NAME: '&fConfirm'
    LORE:
    - '&o&7Click to sell'
  PREVIEW-ITEM:
    SLOT: 13
    NOTICE-LINE-1: '&fYou''re going to sell'
    NOTICE-LINE-2: '&fthis item for &#00FC00$ &#00FC00{price}'
```

</details>

---

## Section: `TRANSACTIONS`

Transactions log (54-slot chest menu) configuration

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `TRANSACTIONS.TITLE` | `string` | Any text | `Transactions` | Title text. Supports `&` colours and `&#RRGGBB` hex. |
| `TRANSACTIONS.SIZE` | `integer` | Any integer | `54` | Chest size. Must be a multiple of 9 between 9 and 54. |

### `TRANSACTIONS.END-OF-LIST`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `TRANSACTIONS.END-OF-LIST.MATERIAL` | `string` | Any text | `PAPER` | Bukkit `Material` name for the icon. |
| `TRANSACTIONS.END-OF-LIST.NAME` | `string` | Any text | `&cYou've reached the end` | Display name shown to players. |
| `TRANSACTIONS.END-OF-LIST.LORE` | `list` | A list of values | _list of 1 item_ | Tooltip lines under the item name. |

<details>
<summary>Default contents of <code>TRANSACTIONS.END-OF-LIST.LORE</code> (1 item)</summary>

```yaml
LORE:
  - '&fTransactions only last 90d'
```

</details>

### `TRANSACTIONS.BUTTONS`

#### Entry schema (6 entries)

Each entry under `TRANSACTIONS.BUTTONS` is keyed by a name you choose, and every entry accepts the same options:

#### Shipped entries

| Entry key | `NAME` | `MATERIAL` | `SLOT` |
| :--- | :--- | :--- | :--- |
| `STATS` | `&fStats` | `BOOK` | `48` |
| `REFRESH` | `&fTransactions` | `WRITABLE_BOOK` | `49` |
| `SEARCH` | `&fSearch` | `OAK_SIGN` | `50` |
| `PREV-PAGE` | `&fPrevious Page` | `ARROW` | `45` |
| `NEXT-PAGE` | `&fNext Page` | `ARROW` | `53` |
| `BACK` | `&fBack` | `ARROW` | `-1` |

| Key | Type | Accepted values | Required? | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `MATERIAL` | `string` | Any text | Required | Bukkit `Material` name for the icon. |
| `NAME` | `string` | Any text | Required | Display name shown to players. |
| `SLOT` | `integer` | Any integer | Required | Inventory slot, `0` is the top-left cell. |
| `LORE` | `list` | A list of values | Optional (5/6) | Tooltip lines under the item name. |
| `ACTIVE-QUERY-LORE` | `list` | A list of values | Optional (1/6) | The active query lore list. |
| `LORE-MADE` | `string` | Any text | Optional (1/6) | Lore made. |
| `LORE-SPENT` | `string` | Any text | Optional (1/6) | Lore spent. |

<details>
<summary>Default <code>TRANSACTIONS</code> block as shipped</summary>

```yaml
# Transactions log (54-slot chest menu) configuration
TRANSACTIONS:
  TITLE: 'Transactions'
  SIZE: 54
  END-OF-LIST:
    MATERIAL: PAPER
    NAME: '&cYou''ve reached the end'
    LORE:
    - '&fTransactions only last 90d'
  BUTTONS:
    STATS:
      SLOT: 48
      MATERIAL: BOOK
      NAME: '&fStats'
      LORE-SPENT: '&fTotal Spent: &a${spent}'
      LORE-MADE: '&fTotal Made: &a${made}'
    REFRESH:
      SLOT: 49
      MATERIAL: WRITABLE_BOOK
      NAME: '&fTransactions'
      LORE:
      - '&o&7Click to refresh'
    SEARCH:
      SLOT: 50
      MATERIAL: OAK_SIGN
      NAME: '&fSearch'
      LORE:
      - '&o&7Click to search'
      ACTIVE-QUERY-LORE:
      - '&7Current: &e{query}'
      - '&8Right-click to clear'
    PREV-PAGE:
      SLOT: 45
      MATERIAL: ARROW
      NAME: '&fPrevious Page'
      LORE:
      - '&7Page {page}'
    NEXT-PAGE:
      SLOT: 53
      MATERIAL: ARROW
      NAME: '&fNext Page'
      LORE:
      - '&7Page {page}'
    BACK:
      SLOT: -1
      MATERIAL: ARROW
      NAME: '&fBack'
      LORE:
# ... section continues, see the file on disk for the full block
```

</details>

---

Defaults above match the file shipped in the jar.
