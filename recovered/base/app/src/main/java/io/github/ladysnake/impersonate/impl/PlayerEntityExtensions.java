package io.github.ladysnake.impersonate.impl;

import com.mojang.authlib.GameProfile;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/PlayerEntityExtensions.class */
public interface PlayerEntityExtensions {
    GameProfile impersonate_getActualGameProfile();

    void impersonate_resetCape();

    void impersonate_disableCape();
}
