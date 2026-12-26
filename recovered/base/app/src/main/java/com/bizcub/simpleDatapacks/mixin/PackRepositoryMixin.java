package com.bizcub.simpleDatapacks.mixin;

import com.bizcub.simpleDatapacks.Main;
import com.mchost.compat.datapacks.ServerDatapackValidator;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_3264;
import net.minecraft.class_3279;
import net.minecraft.class_3283;
import net.minecraft.class_3285;
import net.minecraft.class_5352;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-datapack-provider-12111.class.patch */
@Mixin({class_3283.class})
public class PackRepositoryMixin {

    @Shadow
    @Mutable
    @Final
    private Set<class_3285> field_14227;

    @Inject(method = {"<init>"}, at = {@At("TAIL")})
    private void addSources(class_3285[] sources, CallbackInfo ci2) {
        if (Main.initialized) {
            Set<class_3285> sources1 = new HashSet<>(this.field_14227);
            sources1.addAll(sd$add(true));
            sources1.addAll(sd$add(false));
            this.field_14227 = sources1;
        }
    }

    @Unique
    private Set<class_3279> sd$add(boolean required) {
        List<String> listOptionalDatapacksPaths;
        Set<class_3279> providedDatapacks = new HashSet<>();
        if (required) {
            listOptionalDatapacksPaths = Main.getConfig().requiredDatapacksPaths();
        } else {
            listOptionalDatapacksPaths = Main.getConfig().optionalDatapacksPaths();
        }
        List<String> paths = listOptionalDatapacksPaths;
        paths.forEach(path -> {
            providedDatapacks.add(new class_3279(Paths.get(path, new String[0]), class_3264.field_14190, class_5352.field_25347, ServerDatapackValidator.finder()));
        });
        return providedDatapacks;
    }
}
