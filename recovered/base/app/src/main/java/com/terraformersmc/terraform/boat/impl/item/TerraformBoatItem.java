package com.terraformersmc.terraform.boat.impl.item;

import com.terraformersmc.terraform.boat.api.TerraformBoatType;
import com.terraformersmc.terraform.boat.api.TerraformBoatTypeRegistry;
import com.terraformersmc.terraform.boat.impl.entity.TerraformBoatEntity;
import com.terraformersmc.terraform.boat.impl.entity.TerraformChestBoatEntity;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1271;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3468;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5321;
import net.minecraft.class_5712;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/boat/impl/item/TerraformBoatItem.class */
public class TerraformBoatItem extends class_1792 {
    private static final Predicate<class_1297> RIDERS = class_1301.field_6155.and((v0) -> {
        return v0.method_5863();
    });
    private final class_5321<TerraformBoatType> boatKey;
    private final boolean chest;

    public TerraformBoatItem(class_5321<TerraformBoatType> boatKey, boolean chest, class_1792.class_1793 settings) {
        super(settings);
        this.boatKey = boatKey;
        this.chest = chest;
    }

    public class_1271<class_1799> method_7836(class_1937 world, class_1657 user, class_1268 hand) {
        class_1297 class_1297Var;
        class_1799 stack = user.method_5998(hand);
        class_3965 class_3965VarMethod_7872 = class_1792.method_7872(world, user, class_3959.class_242.field_1347);
        if (class_3965VarMethod_7872.method_17783() == class_239.class_240.field_1333) {
            return class_1271.method_22430(stack);
        }
        class_243 rotationVec = user.method_5828(1.0f);
        List<class_1297> riders = world.method_8333(user, user.method_5829().method_18804(rotationVec.method_1021(5.0d)).method_1014(1.0d), RIDERS);
        if (!riders.isEmpty()) {
            class_243 eyePos = user.method_33571();
            for (class_1297 entity : riders) {
                class_238 box = entity.method_5829().method_1014(entity.method_5871());
                if (box.method_1006(eyePos)) {
                    return class_1271.method_22430(stack);
                }
            }
        }
        if (class_3965VarMethod_7872.method_17783() == class_239.class_240.field_1332) {
            double x3 = class_3965VarMethod_7872.method_17784().field_1352;
            double y2 = class_3965VarMethod_7872.method_17784().field_1351;
            double z2 = class_3965VarMethod_7872.method_17784().field_1350;
            TerraformBoatType boatType = (TerraformBoatType) TerraformBoatTypeRegistry.INSTANCE.method_31140(this.boatKey);
            if (this.chest) {
                class_1297 terraformChestBoatEntity = new TerraformChestBoatEntity(world, x3, y2, z2);
                terraformChestBoatEntity.setTerraformBoat(boatType);
                class_1297Var = terraformChestBoatEntity;
            } else {
                class_1297 terraformBoatEntity = new TerraformBoatEntity(world, x3, y2, z2);
                terraformBoatEntity.setTerraformBoat(boatType);
                class_1297Var = terraformBoatEntity;
            }
            class_1297Var.method_36456(user.method_36454());
            if (!world.method_8587(class_1297Var, class_1297Var.method_5829().method_1014(-0.1d))) {
                return class_1271.method_22431(stack);
            }
            if (!world.method_8608()) {
                world.method_8649(class_1297Var);
                world.method_33596(user, class_5712.field_28738, class_2338.method_49638(class_3965VarMethod_7872.method_17784()));
                if (!user.method_31549().field_7477) {
                    stack.method_7934(1);
                }
            }
            user.method_7259(class_3468.field_15372.method_14956(this));
            return class_1271.method_29237(stack, world.method_8608());
        }
        return class_1271.method_22430(stack);
    }
}
