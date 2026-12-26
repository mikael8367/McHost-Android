package io.gitlab.jfronny.libjf.mainhttp.api.v0;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/api/v0/MainHttpHandler.class */
public interface MainHttpHandler {
    byte[] handle(byte[] bArr);

    default boolean isActive() {
        return true;
    }
}
