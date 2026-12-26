package com.terraformersmc.terraform.sign;

import net.minecraft.class_4970;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/BlockSettingsLock.class */
public interface BlockSettingsLock {
    void lock();

    static class_4970.class_2251 lock(class_4970.class_2251 settings) {
        ((BlockSettingsLock) settings).lock();
        return settings;
    }
}
