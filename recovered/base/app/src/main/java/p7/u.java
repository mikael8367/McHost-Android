package p7;

import android.content.Context;
import com.google.android.gms.internal.ads.is;
import v7.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile s0 f29769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v8.d f29770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v8.d[] f29771c;

    static {
        v8.d dVar = new v8.d("additional_video_csi", -1, 1L, true);
        f29770b = dVar;
        f29771c = new v8.d[]{dVar};
    }

    public static s0 c(Context context) {
        if (f29769a == null) {
            synchronized (u.class) {
                try {
                    if (f29769a == null) {
                        v7.n nVar = v7.p.f34156g.f34158b;
                        is isVar = new is();
                        nVar.getClass();
                        f29769a = (s0) new v7.k(nVar, context, isVar).d(context, false);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f29769a;
    }

    public abstract void a(k kVar);

    public abstract void b(Object obj);
}
