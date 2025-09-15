package com.gildedrose;

/**
 * @author Abderrahmane SARDAOUI
 * @created 15/09/2025 - 22:44
 */
public final class ItemUpdaterFactory {
    public static ItemUpdater getUpdater(Item item) {
        return switch (item.name) {
            case "Aged Brie" -> new AgedBrieUpdater();
            case "Sulfuras, Hand of Ragnaros" -> new SulfurasUpdater();
            case "Backstage passes to a TAFKAL80ETC concert" -> new BackstagePassUpdater();
            default -> item.name.toLowerCase().contains("conjured")
                    ? new ConjuredUpdater()
                    : new NormalItemUpdater();
        };
    }
}
