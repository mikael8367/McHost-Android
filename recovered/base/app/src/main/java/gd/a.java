package gd;

import android.content.Context;
import android.os.Bundle;
import cf.th;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f22232a;

    public a(Context appContext) {
        kotlin.jvm.internal.m.f(appContext, "appContext");
        Bundle bundle = appContext.getPackageManager().getApplicationInfo(appContext.getPackageName(), 128).metaData;
        this.f22232a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // gd.n
    public final Boolean a() {
        Bundle bundle = this.f22232a;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // gd.n
    public final tg.a b() {
        Bundle bundle = this.f22232a;
        if (bundle.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return new tg.a(th.O(bundle.getInt("firebase_sessions_sessions_restart_timeout"), tg.c.SECONDS));
        }
        return null;
    }

    @Override // gd.n
    public final Double c() {
        Bundle bundle = this.f22232a;
        if (bundle.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(bundle.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }

    @Override // gd.n
    public final Object d(ag.c cVar) {
        return r.f34459a;
    }
}
