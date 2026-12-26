package ef;

import com.android.billingclient.api.Purchase;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f21129b;

    public /* synthetic */ s1(z1 z1Var, int i4) {
        this.f21128a = i4;
        this.f21129b = z1Var;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) throws Throwable {
        Object value;
        switch (this.f21128a) {
            case 0:
                Object objA = z1.a(this.f21129b, (Purchase) obj, cVar);
                return objA == bg.a.f2840a ? objA : vf.r.f34459a;
            default:
                String str = (String) obj;
                if (str != null) {
                    xg.h1 h1Var = this.f21129b.f21226f;
                    do {
                        value = h1Var.getValue();
                    } while (!h1Var.i(value, q1.a((q1) value, false, false, null, null, null, false, false, 0, str, null, null, 0, null, null, null, false, null, 0L, 524029)));
                }
                return vf.r.f34459a;
        }
    }
}
