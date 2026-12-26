package dagger.hilt.android.internal.modules;

import android.content.Context;
import cf.j3;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ApplicationContextModule_ProvideContextFactory implements c {
    private final ApplicationContextModule module;

    private ApplicationContextModule_ProvideContextFactory(ApplicationContextModule applicationContextModule) {
        this.module = applicationContextModule;
    }

    public static ApplicationContextModule_ProvideContextFactory create(ApplicationContextModule applicationContextModule) {
        return new ApplicationContextModule_ProvideContextFactory(applicationContextModule);
    }

    public static Context provideContext(ApplicationContextModule applicationContextModule) {
        Context contextProvideContext = applicationContextModule.provideContext();
        j3.e(contextProvideContext);
        return contextProvideContext;
    }

    @Override // uf.a
    public Context get() {
        return provideContext(this.module);
    }
}
