package io.gitlab.jfronny.libjf.mainhttp.api.v0;

import io.gitlab.jfronny.libjf.mainhttp.impl.MainHttp;
import mchost.compat.DeferredMainHttpActivation;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/api/v0/ServerState.class */
public interface ServerState {
    static void onActivate(Runnable listener) {
        DeferredMainHttpActivation.register(listener);
    }

    static boolean isActive() {
        return !MainHttp.GAME_PORT.isEmpty();
    }

    static int getPort() {
        return MainHttp.GAME_PORT.getTopmost().intValue();
    }
}
