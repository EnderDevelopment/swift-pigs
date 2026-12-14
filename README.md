# Swift Pigs – Minecraft Plugin

Swift Pigs is a lightweight Minecraft server plugin for Paper/Spigot 1.21 that makes pigs faster while you ride them. When a player sits on a saddled pig, the plugin boosts the pig's movement speed by a configurable multiplier, turning pig riding from a novelty into a genuinely fun (and fast) way to travel. The speed multiplier can be adjusted live in-game with a simple command, is persisted to the config file, and is capped between 1.0 (vanilla speed) and 5.0 to keep gameplay balanced.

## Install

1. Build the plugin with Maven (`mvn package`) or download the prebuilt `plugin.jar`.
2. Copy the jar into your server's `plugins/` folder.
3. Restart the server. The plugin creates a default `config.yml` with `speed-multiplier: 2.0`.
4. (Optional) Edit `plugins/FastPigs/config.yml` to change the default multiplier, then restart or use the in-game command.

## Use

1. Saddle a pig and ride it as usual — the pig is automatically boosted while you steer it.
2. Use `/pigspeed` to see the current speed multiplier.
3. Use `/pigspeed <value>` to set a new multiplier between 1.0 and 5.0, for example `/pigspeed 3.5`.
4. Changing the multiplier with the command requires the `fastpigs.speed` permission (granted to server operators by default).
5. Values set via the command are saved to the config and persist across server restarts.

The boost only applies to saddled pigs with a player as passenger; pigs on their own are unaffected. The boost scales the pig's horizontal velocity, capped at a maximum so the pig remains controllable.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/6fc42c40-e6be-45ba-a131-861dd32ba6a2?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=6fc42c40-e6be-45ba-a131-861dd32ba6a2
