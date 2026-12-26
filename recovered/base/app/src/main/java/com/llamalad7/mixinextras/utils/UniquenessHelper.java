package com.llamalad7.mixinextras.utils;

import java.util.HashMap;
import java.util.Map;
import org.spongepowered.asm.util.Counter;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/utils/UniquenessHelper.class */
public class UniquenessHelper {
    private static final Map<String, Counter> TARGET_TO_COUNTER = (Map) Blackboard.getOrPut("UniquenessHelper_TargetToCounter", HashMap::new);

    public static int getNextId(String classRef) {
        Counter counterComputeIfAbsent = TARGET_TO_COUNTER.computeIfAbsent(classRef, k10 -> {
            return new Counter();
        });
        int i4 = counterComputeIfAbsent.value;
        counterComputeIfAbsent.value = i4 + 1;
        return i4;
    }

    public static void clear(String classRef) {
        TARGET_TO_COUNTER.remove(classRef);
    }
}
