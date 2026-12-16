# Configuration Reference

21 YAML files live in `plugins/UltimateDonutSmp2/`. Each one has its own page with every
key, type, and shipped default. `plugin.yml` is not listed — edit commands through
[Commands & Permissions](Commands-and-Permissions), not that file.

## Rules that apply to every file

- Use spaces, never tabs.
- `/ultimatedonutsmp2 reload` (also `/uds reload`) picks up most edits. `dialog.yml` →
  `PAUSE-SCREEN` needs a full restart.
- Dialog screens need a **Java client 1.21.6 or newer**. 1.21.5 and older render a broken UI.
  See [Dialog API & older clients](Dialog-API-and-Older-Clients).
- New keys from an update are merged in. Your old file is copied to `config-backups/`.
  The arena blocks in `duels.yml` are never overwritten.
- If a file is marked **translated**, change wording in `languages/<locale>.yml` and leave
  this file for layout and numbers. See [Localization & Messages](Localization-and-Messages).

## I want to…

| … | Open |
| :--- | :--- |
| Change language, features, chat, combat, teleports | [config.yml](Config-config.yml) |
| Switch storage | [database.yml](Config-database.yml) |
| Change sell prices | [worth.yml](Config-worth.yml) |
| Change the shop | [shop.yml](Config-shop.yml) |
| Move a menu button | [menus.yml](Config-menus.yml) |
| Set up duels | [duels.yml](Config-duels.yml) |
| Change staff tools or punishments | [staff-mode.yml](Config-staff-mode.yml), [offenses.yml](Config-offenses.yml) |
| Change a sound | [sounds.yml](Config-sounds.yml) |

## Every file

| File | What it is for | Translated? |
| :--- | :--- | :---: |
| [`anvil-moderation.yml`](Config-anvil-moderation.yml) | Block slurs and ads in anvil renames | No |
| [`auction-house.yml`](Config-auction-house.yml) | Rules for `/ah` listings, claims, and bots | Yes |
| [`config.yml`](Config-config.yml) | Language, features, chat, teleports, and performance | No |
| [`database.yml`](Config-database.yml) | SQLite / MySQL / MongoDB | No |
| [`death-messages.yml`](Config-death-messages.yml) | Wording for custom death messages | Yes |
| [`dialog.yml`](Config-dialog.yml) | Native 1.21.6+ dialog screens (pay, homes, pause) | Yes |
| [`duels.yml`](Config-duels.yml) | 1v1 queue, arenas, and rollback | Yes |
| [`ender-chest.yml`](Config-ender-chest.yml) | Network ender chest size and `/ecsee` | Yes |
| [`filter.yml`](Config-filter.yml) | Item categories for AH / Orders browse buttons | No |
| [`freeze.yml`](Config-freeze.yml) | What a frozen player can still do | Yes |
| [`hide.yml`](Config-hide.yml) | Scramble names and `/disguise` skins | No |
| [`invsee.yml`](Config-invsee.yml) | Staff inventory inspector layout | Yes |
| [`menus.yml`](Config-menus.yml) | Every chest GUI layout | Yes |
| [`offenses.yml`](Config-offenses.yml) | Preset `/offend` punishments and wipe flag | No |
| [`orders.yml`](Config-orders.yml) | Buy-order board, matching, Bedrock forms | Yes |
| [`rtp.yml`](Config-rtp.yml) | Random teleport worlds, cache, and queue | Yes |
| [`server-wipe.yml`](Config-server-wipe.yml) | Season reset worlds and confirmation token | Yes |
| [`shop.yml`](Config-shop.yml) | Quick Buy prices, icons, and layout | Yes |
| [`sounds.yml`](Config-sounds.yml) | Every sound the plugin plays | No |
| [`staff-mode.yml`](Config-staff-mode.yml) | Staff hotbar and vanish | Yes |
| [`worth.yml`](Config-worth.yml) | Sell prices and worth tooltips | Yes |

---

_Option counts are generated from `src/main/resources`, so they track the shipped files exactly._
