package dev.mrsterner.besmirchment.common.entity;

import java.util.List;
import moriyashiine.bewitchment.common.entity.DragonsBloodBroomEntity;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1301;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_3532;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/entity/FinalBroomEntity.class */
public class FinalBroomEntity extends DragonsBloodBroomEntity {
    public FinalBroomEntity(class_1299<?> type, class_1937 world) {
        super(type, world);
    }

    public void method_5773() {
        super.method_5773();
        if (this.field_6012 % 20 == 0 && (method_31483() instanceof class_1309) && !method_31483().method_6059(class_1294.field_5907)) {
            method_31483().method_6092(new class_1293(class_1294.field_5907, 40, 1, true, false, false));
        }
        List<class_1297> list = method_37908().method_8333(this, method_5829().method_1009(0.20000000298023224d, -0.009999999776482582d, 0.20000000298023224d), class_1301.method_5911(this));
        if (!list.isEmpty()) {
            for (class_1297 entity : list) {
                if (!entity.method_5626(this)) {
                    method_5697(entity);
                }
            }
        }
    }

    public void method_5697(class_1297 entity) {
        if ((entity instanceof class_1309) && method_18798().method_1033() > 1.0d) {
            entity.method_5643(entity.method_37908().method_48963().method_48828(), (float) Math.min(method_18798().method_1027(), 10.0d));
            ((class_1309) entity).method_6005(((float) method_18798().method_1033()) * 0.5f, class_3532.method_15374(method_36454() * 0.017453292f), -class_3532.method_15362(method_36454() * 0.017453292f));
            method_18799(method_18798().method_18805(0.6d, 1.0d, 0.6d));
        }
        super.method_5697(entity);
    }

    protected float getSpeed() {
        return 2.5f;
    }
}
