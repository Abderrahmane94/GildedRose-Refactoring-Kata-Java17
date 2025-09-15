package com.gildedrose;

/**
 * @author Abderrahmane SARDAOUI
 * @created 15/09/2025 - 22:40
 */
public final class SulfurasUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        // Sulfuras ne change jamais de qualité ni de sellIn
        item.quality = 80;
    }
}
