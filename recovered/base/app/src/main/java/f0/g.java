package f0;

import android.os.Build;
import android.os.Trace;
import cf.j5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f21310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, Object obj, Object obj2, Object obj3, boolean z2) {
        super(1);
        this.f21306a = i4;
        this.f21308c = obj;
        this.f21307b = z2;
        this.f21309d = obj2;
        this.f21310e = obj3;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        String str;
        switch (this.f21306a) {
            case 0:
                d1.m mVar = (d1.m) this.f21310e;
                d1.f fVar = (d1.f) this.f21309d;
                s1.h0 h0Var = (s1.h0) obj;
                h0Var.a();
                f1.b bVar = h0Var.f31833a;
                if (((Boolean) ((a2.a) this.f21308c).invoke()).booleanValue()) {
                    if (this.f21307b) {
                        long jE0 = bVar.e0();
                        com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = bVar.f21508b;
                        long jI = fVar2.i();
                        fVar2.h().g();
                        ((r8.i) fVar2.f16406b).j(-1.0f, 1.0f, jE0);
                        f1.d.J(h0Var, fVar, mVar);
                        fVar2.h().q();
                        fVar2.m(jI);
                    } else {
                        f1.d.J(h0Var, fVar, mVar);
                    }
                }
                break;
            default:
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof s5.s) {
                    ((r5.u) this.f21308c).stop(((s5.s) th2).f32043a);
                }
                if (this.f21307b && (str = (String) this.f21309d) != null) {
                    s5.a0 a0Var = (s5.a0) this.f21310e;
                    r5.w wVar = a0Var.f31966f.f31418m;
                    int iHashCode = a0Var.f31961a.hashCode();
                    wVar.getClass();
                    if (Build.VERSION.SDK_INT >= 29) {
                        m5.a.b(iHashCode, j5.D(str));
                    } else {
                        String strD = j5.D(str);
                        try {
                            if (j5.f4038i == null) {
                                j5.f4038i = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                            }
                            j5.f4038i.invoke(null, Long.valueOf(j5.f4035f), strD, Integer.valueOf(iHashCode));
                        } catch (Exception e10) {
                            j5.s("asyncTraceEnd", e10);
                        }
                    }
                }
                break;
        }
        return vf.r.f34459a;
    }
}
