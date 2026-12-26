package lf;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27144a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f27146c;

    public /* synthetic */ l1(int i4, int i10, String str) {
        this.f27146c = i4;
        this.f27145b = str;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Object objI;
        String str;
        switch (this.f27144a) {
            case 0:
                ((Integer) obj2).getClass();
                x.e0(this.f27146c, l0.p.X(1), this.f27145b, (l0.o) obj);
                break;
            case 1:
                String str2 = this.f27145b;
                int i4 = this.f27146c;
                ((Integer) obj2).getClass();
                x.J0(str2, (l0.o) obj, l0.p.X(i4 | 1));
                break;
            default:
                int i10 = this.f27146c;
                String fallback = this.f27145b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    kotlin.jvm.internal.m.f(fallback, "fallback");
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(i10);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        String str3 = (String) objI;
                        if (str3 == null) {
                            str = fallback;
                        } else {
                            str = str3;
                        }
                    } else {
                        str = fallback;
                    }
                    j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ l1(int i4, String str) {
        this.f27146c = i4;
        this.f27145b = str;
    }

    public /* synthetic */ l1(String str, int i4) {
        this.f27145b = str;
        this.f27146c = i4;
    }
}
