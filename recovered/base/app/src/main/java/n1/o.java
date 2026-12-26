package n1;

import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28315a = new a(1000);

    static {
        new a(1007);
        new a(1008);
        new a(1002);
    }

    public static final boolean a(q qVar) {
        return !qVar.f28324h && qVar.f28320d;
    }

    public static final boolean b(q qVar) {
        return (qVar.b() || !qVar.f28324h || qVar.f28320d) ? false : true;
    }

    public static final boolean c(q qVar) {
        return qVar.f28324h && !qVar.f28320d;
    }

    public static final boolean d(q qVar, long j) {
        long j10 = qVar.f28319c;
        float fD = c1.c.d(j10);
        float fE = c1.c.e(j10);
        return fD < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fD > ((float) ((int) (j >> 32))) || fE < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || fE > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean e(q qVar, long j, long j10) {
        if (qVar.f28325i != 1) {
            return d(qVar, j);
        }
        long j11 = qVar.f28319c;
        float fD = c1.c.d(j11);
        float fE = c1.c.e(j11);
        return fD < (-c1.f.d(j10)) || fD > c1.f.d(j10) + ((float) ((int) (j >> 32))) || fE < (-c1.f.b(j10)) || fE > c1.f.b(j10) + ((float) ((int) (j & 4294967295L)));
    }

    public static final long f(q qVar, boolean z2) {
        return (z2 || !qVar.b()) ? c1.c.f(qVar.f28319c, qVar.f28323g) : c1.c.f2936b;
    }

    public static final void g(h hVar, long j, kg.c cVar, boolean z2) {
        b1.p pVar = hVar.f28306b;
        MotionEvent motionEvent = pVar != null ? (MotionEvent) ((com.google.android.gms.internal.p000firebaseauthapi.f) pVar.f1848c).f16406b : null;
        if (motionEvent == null) {
            throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.");
        }
        int action = motionEvent.getAction();
        if (z2) {
            motionEvent.setAction(3);
        }
        motionEvent.offsetLocation(-c1.c.d(j), -c1.c.e(j));
        cVar.invoke(motionEvent);
        motionEvent.offsetLocation(c1.c.d(j), c1.c.e(j));
        motionEvent.setAction(action);
    }
}
