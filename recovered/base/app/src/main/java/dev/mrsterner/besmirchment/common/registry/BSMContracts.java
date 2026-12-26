package dev.mrsterner.besmirchment.common.registry;

import moriyashiine.bewitchment.api.registry.Contract;
import moriyashiine.bewitchment.common.registry.BWRegistries;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:dev/mrsterner/besmirchment/common/registry/BSMContracts.class */
public class BSMContracts {
    public static final Contract CONQUEST = new Contract();

    public static void init() {
        BSMUtil.register(BWRegistries.CONTRACT, "conquest", CONQUEST);
    }
}
