# Viking Expansion (Fabric, MC 26.4)
This mod implements viking tools armor and more into the base game \
Implements the fabric mod loader and fabricAPI\
Intended to be a vanilla+ type of mod\
This repo contains all the base files if you wish to contribute/modify your own\
however if you are just here for the mod download the .jar file and enjoy!\

## Layout
All the main content for the mods is in the src/ folder\
The gradle elements are for the build environment \
The .jar file for the mods folder is for users to download and play with\

## Setup / Install
Download the .jar file\
Navigate to the minecraft launcher installations page\
Select the folder icon on the fabric mod launcher\
Navigate to the mods folder and place the .jar file there (You will need the FarbicAPI.jar file for this mod to work)\
Launch your game and enjoy


## Adding a feature (For developers)
Create a package (e.g. `weapon/ModWeapons.java` with `initialize()`), call it in\
`VikingExpansion.onInitialize()`, and put assets under `assets/vikingmod/`.
