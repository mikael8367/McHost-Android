package dev.mrsterner.besmirchment.common.entity;

import dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity;
import dev.mrsterner.besmirchment.common.registry.BSMEntityTypes;
import dev.mrsterner.besmirchment.common.registry.BSMUtil;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.class_1293;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1673;
import net.minecraft.class_1844;
import net.minecraft.class_1937;
import net.minecraft.class_2390;
import net.minecraft.class_243;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2940;
import net.minecraft.class_2943;
import net.minecraft.class_2945;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import org.joml.Vector3f;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/InfectiousSpitEntity.class */
public class InfectiousSpitEntity extends class_1673 implements DyeableEntity {
    private final Set<class_1293> effects;
    private static final class_2940<Integer> COLOR = class_2945.method_12791(InfectiousSpitEntity.class, class_2943.field_13327);

    public InfectiousSpitEntity(class_1299<? extends class_1673> entityType, class_1937 world) {
        super(entityType, world);
        this.effects = new HashSet();
    }

    public InfectiousSpitEntity(class_1937 world, Set<class_1293> effects) {
        this(BSMEntityTypes.INFECTIOUS_SPIT, world);
        this.effects.addAll(effects);
        initColor();
    }

    public InfectiousSpitEntity(class_1937 world, double x3, double y2, double z2, double velocityX, double velocityY, double velocityZ) {
        this(BSMEntityTypes.INFECTIOUS_SPIT, world);
        method_5814(x3, y2, z2);
        method_18800(velocityX, velocityY, velocityZ);
    }

    public void init(class_1309 owner, class_1309 target, Set<class_1293> effects) {
        method_7432(owner);
        method_5814(owner.method_23317() - (((double) owner.method_17681()) * ((double) class_3532.method_15374(owner.field_6283 * 0.017453292f))), owner.method_23320() - 0.10000000149011612d, owner.method_23321() + (((double) owner.method_17681()) * ((double) class_3532.method_15362(owner.field_6283 * 0.017453292f))));
        if (target != null) {
            float targetX = (float) (target.method_23317() - method_23317());
            float targetY = (float) (target.method_23323(0.3333333333333333d) - method_23318());
            float targetZ = (float) (target.method_23321() - method_23321());
            float g3 = class_3532.method_15355((targetX * targetX) + (targetZ * targetZ)) * 0.2f;
            method_7485(targetX, ((double) targetY) + ((double) g3), targetZ, 1.5f, 10.0f);
        }
        this.effects.addAll(effects);
        initColor();
    }

    private void initColor() {
        if (this.effects.isEmpty()) {
            this.field_6011.method_12778(COLOR, 16777215);
        } else {
            this.field_6011.method_12778(COLOR, Integer.valueOf(class_1844.method_8055(this.effects)));
        }
    }

    public void method_5773() {
        if (method_37908().field_9236) {
            spawnParticles(2);
        }
        super.method_5773();
    }

    protected void method_7454(class_3966 entityHitResult) {
        super.method_7454(entityHitResult);
        class_1309 class_1309VarMethod_24921 = method_24921();
        if (class_1309VarMethod_24921 instanceof class_1309) {
            entityHitResult.method_17782().method_5643(method_37908().method_48963().method_48800(this, class_1309VarMethod_24921), 1.0f);
            if (entityHitResult.method_17782() instanceof class_1309) {
                class_1309 hit = entityHitResult.method_17782();
                for (class_1293 effect : this.effects) {
                    if (effect.method_5579().method_5561()) {
                        effect.method_5579().method_5564(this, class_1309VarMethod_24921, hit, effect.method_5578(), 0.0d);
                    } else {
                        hit.method_6092(effect);
                    }
                }
            }
        }
    }

    private void spawnParticles(int count) {
        int j = getColor();
        if (j != -1 && count > 0) {
            double d10 = ((double) ((j >> 16) & 255)) / 255.0d;
            double d11 = ((double) ((j >> 8) & 255)) / 255.0d;
            double d12 = ((double) ((j >> 0) & 255)) / 255.0d;
            for (int k10 = 0; k10 < count; k10++) {
                class_243 v2 = class_243.method_24457(BSMUtil.HSBtoRGB(this.field_5974.method_43057(), 1.0f, 1.0f));
                Vector3f rgb = new Vector3f((float) v2.field_1352, (float) v2.field_1351, (float) v2.field_1350);
                method_37908().method_8406(new class_2390(rgb, 3.0f), method_23322(0.5d), method_23319(), method_23325(0.5d), method_18798().field_1352, method_18798().field_1351, method_18798().field_1350);
            }
        }
    }

    protected void method_5693() {
        super.method_5693();
        this.field_6011.method_12784(COLOR, 16777215);
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity
    public void setColor(int color) {
        this.field_6011.method_12778(COLOR, Integer.valueOf(color));
    }

    @Override // dev.mrsterner.besmirchment.common.entity.interfaces.DyeableEntity
    public int getColor() {
        return ((Integer) this.field_6011.method_12789(COLOR)).intValue();
    }

    public void method_5652(class_2487 tag) {
        super.method_5652(tag);
        tag.method_10569("Color", getColor());
        if (!this.effects.isEmpty()) {
            class_2499 listTag = new class_2499();
            for (class_1293 effect : this.effects) {
                listTag.add(effect.method_5582(new class_2487()));
            }
            tag.method_10566("CustomPotionEffects", listTag);
        }
    }

    public void method_5749(class_2487 tag) {
        super.method_5749(tag);
        this.effects.addAll(class_1844.method_8060(tag));
        setColor(tag.method_10550("Color"));
    }
}
