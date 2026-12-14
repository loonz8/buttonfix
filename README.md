<div align="center">

![Button Fix banner](media/banner.png)

*A small client-side mod that fixes widget focus issues in any in-game GUI.*

---

[![Modrinth badge](https://img.shields.io/badge/Modrinth-00AF5C?logo=modrinth&logoColor=white&style=for-the-badge)](https://modrinth.com/mod/buttonfix)&emsp;
[![CurseForge badge](https://img.shields.io/badge/CurseForge-EB622B?logo=curseforge&logoColor=white&style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/buttonfix)&emsp;
[![GitHub Issues badge](https://img.shields.io/badge/GitHub-24292E?logo=github&logoColor=white&style=for-the-badge)](https://github.com/loonz8/buttonfix)

</div>

## Overview

In Vanilla Minecraft, many widgets remain highlighted after being clicked or dragged until another widget claims focus. This [issue](https://bugs.mojang.com/browse/MC/issues/MC-259387) affects versions starting with 1.19.4 and was fixed in 26.4.

The lingering highlight can be distracting, especially when using resource packs that customize widget textures. Button Fix hides it when you use the mouse while keeping keyboard navigation intact.

This works for button-like and slider widgets, such as the recipe book button in your inventory, buttons, sliders, checkboxes etc. in config screens, as well as many modded widgets, as long as they are based on Vanilla widget implementations.

## Showcases

<div align="center">

![Comparison of button behavior on mouse interaction between Vanilla and Button Fix](media/buttons.gif)<br>
*Vanilla leaves a clicked button highlighted. Button Fix hides the highlight after clicking with the mouse.*

![Comparison of slider behavior on mouse interaction between Vanilla and Button Fix](media/sliders.gif)<br>
*Vanilla leaves a dragged slider highlighted. Button Fix hides the highlight after dragging with the mouse.*

</div>
