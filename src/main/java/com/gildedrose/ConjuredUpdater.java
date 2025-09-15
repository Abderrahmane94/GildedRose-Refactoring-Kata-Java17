package com.gildedrose;

/**
 * @author Abderrahmane SARDAOUI
 * @created 15/09/2025 - 22:41
 */
public final class ConjuredUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        int degrade = item.sellIn > 0 ? 2 : 4;
        item.quality = Math.max(0, item.quality - degrade);
        item.sellIn--;
    }
}
