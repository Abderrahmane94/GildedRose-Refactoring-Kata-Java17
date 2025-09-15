package com.gildedrose;

/**
 * @author Abderrahmane SARDAOUI
 * @created 15/09/2025 - 22:39
 */
public sealed interface ItemUpdater permits NormalItemUpdater, AgedBrieUpdater, SulfurasUpdater, BackstagePassUpdater, ConjuredUpdater {
    void update(Item item);
}
