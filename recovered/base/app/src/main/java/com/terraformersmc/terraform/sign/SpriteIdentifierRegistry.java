package com.terraformersmc.terraform.sign;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.minecraft.class_4730;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:com/terraformersmc/terraform/sign/SpriteIdentifierRegistry.class */
public class SpriteIdentifierRegistry {
    public static final SpriteIdentifierRegistry INSTANCE = new SpriteIdentifierRegistry();
    private final List<class_4730> identifiers = new ArrayList();

    private SpriteIdentifierRegistry() {
    }

    public void addIdentifier(class_4730 sprite) {
        this.identifiers.add(sprite);
    }

    public Collection<class_4730> getIdentifiers() {
        return Collections.unmodifiableList(this.identifiers);
    }
}
