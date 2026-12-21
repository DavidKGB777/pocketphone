# Pocket Phone (Fabric, Minecraft 1.21.11), client-side only

Not an item. Nothing is registered, so no crafting, no inventory slot, no server install.
- P: take the phone out / put it away (drawn in your hand at the bottom-right)
- V: open it while it's in your hand
Apps: Notes, Calculator, Clock, GPS, Camera.

Build: JDK 21 + Gradle 9.x, `gradle build`, use build/libs/pocketphone-1.0.0.jar (not -sources). Needs Fabric API.
The held phone is a 3D model drawn on your screen; other players cannot see it, and it does not show in third person.

## Getting the .jar without installing anything
1. Create a GitHub repo and upload this folder's contents (keep the .github folder).
2. Open the Actions tab, open the latest "build" run, download the "pocketphone-jar" artifact.
3. Unzip it; the jar inside goes in your mods folder with Fabric API.
If the build fails, copy the error log to Claude and it will fix the code.
