Mergeable Banners
=================

Mergeable Banners is a Minecraft Forge mod for Minecraft 1.20.1.
It adds mergeable banner blocks that keep the vanilla banner pattern system
while rendering adjacent matching banners as one larger continuous banner.

Version
-------

Mod version: 1.0.0
Minecraft: 1.20.1
Forge: 47.4.10 or newer in the Forge 47.x loader range

Features
--------

- Adds 16 color variants of Mergeable Banner, matching the vanilla banner colors.
- Supports standing and wall placement.
- Uses vanilla BannerItem behavior, so loom patterns, banner pattern items, tooltips,
  item rendering, pick block, and NBT pattern data stay compatible with vanilla banners.
- Uses a custom block entity renderer based on the vanilla banner renderer.
- Adjacent Mergeable Banners with the same color, pattern data, and orientation merge
  visually when placed in a straight X or Z line.
- Only the root banner in a matching line renders the enlarged banner; the other
  matching blocks skip rendering.

Building
--------

Run:

    ./gradlew.bat build

The built mod jar is written under:

    build/libs/

Development Notes
-----------------

The mod id is:

    mergeablebanners

The main package is:

    com.watermelon0117.mergeablebanners

The merge root is calculated client-side by the banner block entity renderer.
For X-axis lines, the smallest X position is the root. For Z-axis lines, the
smallest Z position is the root.
