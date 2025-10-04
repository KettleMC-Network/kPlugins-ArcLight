package net.kettlemc.kcommon.worldguard;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.managers.RegionManager;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import org.bukkit.Location;

import java.util.HashSet;
import java.util.Set;

public class WorldGuardUtil {

    private static final RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();

    public static Set<ProtectedRegion> getRegionsAt(Location location) {
        if (location == null || location.getWorld() == null) {
            return new HashSet<>();
        }

        RegionManager regionManager = container.get(BukkitAdapter.adapt(location.getWorld()));

        if (regionManager == null) {
            return new HashSet<>();
        }

        return regionManager.getApplicableRegions(getBlockVector(location)).getRegions();
    }

    public static BlockVector3 getBlockVector(Location location) {
        if (location == null) {
            return null;
        }
        return BlockVector3.at(location.getX(), location.getY(), location.getZ());
    }

}
