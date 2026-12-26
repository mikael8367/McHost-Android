package com.terraformersmc.terraform.boat.impl.client;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.api.client.TerraformBoatClientHelper;
import com.terraformersmc.terraform.boat.impl.entity.TerraformBoatHolder;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1690;
import net.minecraft.class_2960;
import net.minecraft.class_4595;
import net.minecraft.class_5321;
import net.minecraft.class_554;
import net.minecraft.class_5601;
import net.minecraft.class_5617;
import net.minecraft.class_630;
import net.minecraft.class_7752;
import net.minecraft.class_7753;
import net.minecraft.class_7754;
import net.minecraft.class_881;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/client/TerraformBoatEntityRenderer.class */
@Environment(EnvType.CLIENT)
public class TerraformBoatEntityRenderer extends class_881 {
    private final Map<TerraformBoatType, Pair<class_2960, class_4595<class_1690>>> texturesAndModels;

    public TerraformBoatEntityRenderer(class_5617.class_5618 context, boolean chest) {
        super(context, chest);
        this.texturesAndModels = (Map) TerraformBoatTypeRegistry.INSTANCE.method_29722().stream().collect(ImmutableMap.toImmutableMap(entry -> {
            return (TerraformBoatType) entry.getValue();
        }, entry2 -> {
            String str;
            boolean raft = ((TerraformBoatType) entry2.getValue()).isRaft();
            if (raft) {
                str = chest ? "chest_raft/" : "raft/";
            } else {
                str = chest ? "chest_boat/" : "boat/";
            }
            String prefix = str;
            class_2960 id2 = ((class_5321) entry2.getKey()).method_29177();
            class_2960 textureId = new class_2960(id2.method_12836(), "textures/entity/" + prefix + id2.method_12832() + ".png");
            class_5601 layer = TerraformBoatClientHelper.getLayer(id2, raft, chest);
            class_4595<class_1690> model = createModel(context.method_32167(layer), raft, chest);
            return new Pair(textureId, model);
        }));
    }

    /* JADX INFO: renamed from: method_3891, reason: merged with bridge method [inline-methods] */
    public class_2960 method_3931(class_1690 entity) {
        if (entity instanceof TerraformBoatHolder) {
            TerraformBoatType boat = ((TerraformBoatHolder) entity).getTerraformBoat();
            return (class_2960) this.texturesAndModels.get(boat).getFirst();
        }
        return super.method_3891(entity);
    }

    public Pair<class_2960, class_4595<class_1690>> getTextureAndModel(TerraformBoatHolder holder) {
        return this.texturesAndModels.get(holder.getTerraformBoat());
    }

    private class_4595<class_1690> createModel(class_630 part, boolean raft, boolean chest) {
        if (raft) {
            return chest ? new class_7753(part) : new class_7754(part);
        }
        return chest ? new class_7752(part) : new class_554(part);
    }
}
