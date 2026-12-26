package io.github.ladysnake.impersonate.impl;

import net.fabricmc.fabric.api.gamerule.v1.GameRuleFactory;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleRegistry;
import net.minecraft.class_1928;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/ImpersonateGamerules.class */
public final class ImpersonateGamerules {
    public static final class_1928.class_4313<class_1928.class_4310> FAKE_CAPES = register("fakeCapes", GameRuleFactory.createBooleanRule(false, (server, rule) -> {
        for (PlayerEntityExtensions playerEntityExtensions : server.method_3760().method_14571()) {
            if (rule.method_20753()) {
                playerEntityExtensions.impersonate_resetCape();
            } else {
                playerEntityExtensions.impersonate_disableCape();
            }
        }
    }));
    public static final class_1928.class_4313<class_1928.class_4310> OP_REVEAL_IMPERSONATIONS = register("opRevealImpersonations", GameRuleFactory.createBooleanRule(true));
    public static final class_1928.class_4313<class_1928.class_4310> LOG_REVEAL_IMPERSONATIONS = register("logRevealImpersonations", GameRuleFactory.createBooleanRule(true));

    private static <T extends class_1928.class_4315<T>> class_1928.class_4313<T> register(String name, class_1928.class_4314<T> type) {
        return GameRuleRegistry.register("impersonate:" + name, class_1928.class_5198.field_24094, type);
    }

    public static void init() {
    }
}
