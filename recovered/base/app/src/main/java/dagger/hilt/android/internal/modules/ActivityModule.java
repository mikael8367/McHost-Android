package dagger.hilt.android.internal.modules;

import android.app.Activity;
import android.content.Context;
import g4.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
abstract class ActivityModule {
    private ActivityModule() {
    }

    public static p provideFragmentActivity(Activity activity) {
        try {
            return (p) activity;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Expected activity to be a FragmentActivity: " + activity, e10);
        }
    }

    public abstract Context provideContext(Activity activity);
}
