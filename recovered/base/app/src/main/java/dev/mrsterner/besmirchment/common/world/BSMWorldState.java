package dev.mrsterner.besmirchment.common.world;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_18;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2512;
import net.minecraft.class_3218;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/world/BSMWorldState.class */
public class BSMWorldState extends class_18 {
    public static final Map<UUID, class_2338> phylacteries = new HashMap();

    public class_2487 method_75(class_2487 tag) {
        class_2499 phylacteryList = new class_2499();
        phylacteries.forEach((uuid, blockPos) -> {
            class_2487 phylacteryTag = new class_2487();
            phylacteryTag.method_25927("Player", uuid);
            phylacteryTag.method_10566("Pos", class_2512.method_10692(blockPos));
            phylacteryList.add(phylacteryTag);
        });
        tag.method_10566("Phylacteries", phylacteryList);
        return tag;
    }

    public void addPhylactery(UUID uuid, class_2338 pos) {
        phylacteries.put(uuid, pos);
        method_80();
    }

    public void removePhylactery(UUID uuid) {
        phylacteries.remove(uuid);
        method_80();
    }

    public static BSMWorldState readNbt(class_2487 tag) {
        BSMWorldState worldState = new BSMWorldState();
        class_2499<class_2487> phylacteryList = tag.method_10554("Phylacteries", 10);
        for (class_2487 phylacteryTag : phylacteryList) {
            phylacteries.put(phylacteryTag.method_25926("Player"), class_2512.method_10691(phylacteryTag.method_10562("Pos")));
        }
        return worldState;
    }

    public static BSMWorldState get(class_1937 world) {
        return (BSMWorldState) ((class_3218) world).method_17983().method_17924(BSMWorldState::readNbt, BSMWorldState::new, "besmirchment_universal");
    }
}
