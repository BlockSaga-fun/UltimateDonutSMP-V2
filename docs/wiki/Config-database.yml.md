# `database.yml`

Chooses where player data is stored.

`DATABASE.TYPE` picks one of three backends. `SQLITE` is the default and needs no setup —
everything lands in a single file under the plugin folder. `MYSQL` is the right choice when
several servers must share one set of balances, homes and punishments. `MONGODB` is
supported as well, backed by a local cache file so the server survives a brief outage.

| | |
| :--- | :--- |
| **On disk** | `plugins/UltimateDonutSmp2/database.yml` |
| **Commands** | `/ultimatedonutsmp2 reload` |
| **Player-facing text** | Not translated. Edit this file directly. |
| **Reload** | `/ultimatedonutsmp2 reload` |

## Sections in this file

| Section | Type | Contents |
| :--- | :--- | :--- |
| [`DATABASE`](#section-database) | section | 4 keys |

---

## Section: `DATABASE`

### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DATABASE.TYPE` | `string` | Any text | `SQLITE` | Storage backend. `SQLITE` (default, zero setup), `MYSQL` (shared across a network), or `MONGODB`. |

### `DATABASE.SQLITE`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DATABASE.SQLITE.FILE` | `string` | Any text | `data/data.db` | Path to the SQLite file, relative to the plugin folder. |

### `DATABASE.MYSQL`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DATABASE.MYSQL.HOST` | `string` | Any text | `localhost` | Hostname or IP of the remote server. |
| `DATABASE.MYSQL.PORT` | `integer` | Any integer | `3306` | TCP port. |
| `DATABASE.MYSQL.DATABASE` | `string` | Any text | `ultimatedonutsmp2` | Database name. |
| `DATABASE.MYSQL.USERNAME` | `string` | Any text | `root` | Login username. |
| `DATABASE.MYSQL.PASSWORD` | `string` | Any text | `''` | Password. Leave empty if none is set. |
| `DATABASE.MYSQL.CREATE-DATABASE` | `boolean` | `true`, `false` | `true` | Issue `CREATE DATABASE IF NOT EXISTS` on connect. Requires a MySQL user with create rights. |
| `DATABASE.MYSQL.PARAMETERS` | `string` | Any text | `useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=…` | JDBC query string appended to the connection URL. |

### `DATABASE.MONGODB`

#### Options

| Option path | Type | Accepted values | Default | What it does |
| :--- | :--- | :--- | :--- | :--- |
| `DATABASE.MONGODB.URI` | `string` | Any text | `mongodb://localhost:27017` | Connection URI. |
| `DATABASE.MONGODB.DATABASE` | `string` | Any text | `ultimatedonutsmp2` | Database name. |
| `DATABASE.MONGODB.CACHE-FILE` | `string` | Any text | `data/mongodb-cache.db` | Local cache used to keep serving reads while MongoDB is unreachable. |
| `DATABASE.MONGODB.SYNC-ON-AUTOSAVE` | `boolean` | `true`, `false` | `true` | Flush the local cache to MongoDB on every autosave rather than only on shutdown. |

<details>
<summary>Default <code>DATABASE</code> block as shipped</summary>

```yaml
# Configuration section for Database.
DATABASE:
  TYPE: SQLITE
  # Configuration section for Sqlite.
  SQLITE:
    # The text or value for File. Available options: Any valid string text
    FILE: data/data.db
  # Configuration section for Mysql.
  MYSQL:
    # The text or value for Host. Available options: Any valid string text
    HOST: localhost
    # The numerical value for Port. Available options: Any valid integer
    PORT: 3306
    # The text or value for Database. Available options: Any valid string text
    DATABASE: ultimatedonutsmp2
    # The text or value for Username. Available options: Any valid string text
    USERNAME: root
    # The text or value for Password. Available options: Any valid string text
    PASSWORD: ''
    # Determines whether Create Database is enabled or disabled. Available options: true, false
    CREATE-DATABASE: true
    # The text or value for Parameters. Available options: Any valid string text
    PARAMETERS: useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=utf8
  # Configuration section for Mongodb.
  MONGODB:
    # The text or value for Uri. Available options: Any valid string text
    URI: mongodb://localhost:27017
    # The text or value for Database. Available options: Any valid string text
    DATABASE: ultimatedonutsmp2
    # The text or value for Cache File. Available options: Any valid string text
    CACHE-FILE: data/mongodb-cache.db
    # Determines whether Sync On Autosave is enabled or disabled. Available options: true, false
    SYNC-ON-AUTOSAVE: true
```

</details>

---

Defaults above match the file shipped in the jar.
