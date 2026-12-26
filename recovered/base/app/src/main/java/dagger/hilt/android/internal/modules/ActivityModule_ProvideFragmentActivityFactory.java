package dagger.hilt.android.internal.modules;

import android.app.Activity;
import cf.j3;
import g4.p;
import sf.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityModule_ProvideFragmentActivityFactory implements c {
    private final c activityProvider;

    private ActivityModule_ProvideFragmentActivityFactory(c cVar) {
        this.activityProvider = cVar;
    }

    public static ActivityModule_ProvideFragmentActivityFactory create(c cVar) {
        return new ActivityModule_ProvideFragmentActivityFactory(cVar);
    }

    public static p provideFragmentActivity(Activity activity) {
        p pVarProvideFragmentActivity = ActivityModule.provideFragmentActivity(activity);
        j3.e(pVarProvideFragmentActivity);
        return pVarProvideFragmentActivity;
    }

    @Override // uf.a
    public p get() {
        return provideFragmentActivity((Activity) this.activityProvider.get());
    }
}
