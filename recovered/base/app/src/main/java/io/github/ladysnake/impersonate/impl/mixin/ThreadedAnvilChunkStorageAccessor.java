package io.github.ladysnake.impersonate.impl.mixin;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.class_3898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/mixin/ThreadedAnvilChunkStorageAccessor.class */
@Mixin({class_3898.class})
public interface ThreadedAnvilChunkStorageAccessor {
    @Accessor
    Int2ObjectMap<EntityTrackerAccessor> getEntityTrackers();
}
