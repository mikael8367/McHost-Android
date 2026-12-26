package le;

import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f26642e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f26643a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zb.d f26644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ke.a f26645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f26646d;

    public g(oc.b bVar, zb.d dVar) {
        this.f26644b = dVar;
    }

    public static g b() {
        if (f26642e == null) {
            f26642e = new g(new oc.b(27), new zb.d(26));
        }
        return f26642e;
    }

    @Override // le.d
    public final void a(boolean z2) {
        if (z2) {
            pe.a.f29928g.getClass();
            pe.a.b();
            return;
        }
        pe.a.f29928g.getClass();
        Handler handler = pe.a.f29930i;
        if (handler != null) {
            handler.removeCallbacks(pe.a.f29931k);
            pe.a.f29930i = null;
        }
    }
}
