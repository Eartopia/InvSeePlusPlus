package com.janboerman.invsee.spigot.internal.inventory;

/**
 * Marker for detached inventories that show a point-in-time copy of live player data.
 */
public interface ReadonlySnapshotInventory {

    public boolean isReadonlySnapshot();

}
