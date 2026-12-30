package net.ethylene.server.init;

import com.bluedragonmc.steelworldgen.Dimension;
import com.bluedragonmc.steelworldgen.WorldGenProvider;
import net.kyori.adventure.key.Key;
import net.minestom.server.MinecraftServer;
import net.minestom.server.instance.InstanceContainer;
import net.minestom.server.instance.InstanceManager;
import net.minestom.server.instance.LightingChunk;
import net.minestom.server.instance.anvil.AnvilLoader;
import net.minestom.server.world.DimensionType;

import java.nio.file.Path;

public class Levels {
    public static InstanceContainer OVERWORLD;
    public static InstanceContainer NETHER;
    public static InstanceContainer END;

    public static void init() {
        InstanceManager instanceManager = MinecraftServer.getInstanceManager();


        OVERWORLD = instanceManager.createInstanceContainer();
        OVERWORLD.setChunkLoader(new AnvilLoader(Path.of("world"), Key.key("overworld")));
        OVERWORLD.setGenerator(WorldGenProvider.getGenerator(1000));
        OVERWORLD.setChunkSupplier(LightingChunk::new);

        NETHER = instanceManager.createInstanceContainer(DimensionType.THE_NETHER);
        OVERWORLD.setChunkLoader(new AnvilLoader(Path.of("world"), Key.key("nether")));
        NETHER.setGenerator(WorldGenProvider.getGenerator(1000, Dimension.NETHER));
        NETHER.setChunkSupplier(LightingChunk::new);

        END = instanceManager.createInstanceContainer(DimensionType.THE_END);
        OVERWORLD.setChunkLoader(new AnvilLoader(Path.of("world"), Key.key("the_end")));
        END.setGenerator(WorldGenProvider.getGenerator(1000, Dimension.THE_END));
        END.setChunkSupplier(LightingChunk::new);
    }
}
