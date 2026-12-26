package dagger.hilt.android.internal.modules;

import android.app.Application;
import cf.j3;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ApplicationContextModule_ProvideApplicationFactory implements c {
    private final ApplicationContextModule module;

    private ApplicationContextModule_ProvideApplicationFactory(ApplicationContextModule applicationContextModule) {
        this.module = applicationContextModule;
    }

    public static ApplicationContextModule_ProvideApplicationFactory create(ApplicationContextModule applicationContextModule) {
        return new ApplicationContextModule_ProvideApplicationFactory(applicationContextModule);
    }

    public static Application provideApplication(ApplicationContextModule applicationContextModule) {
        Application applicationProvideApplication = applicationContextModule.provideApplication();
        j3.e(applicationProvideApplication);
        return applicationProvideApplication;
    }

    @Override // uf.a
    public Application get() {
        return provideApplication(this.module);
    }
}
