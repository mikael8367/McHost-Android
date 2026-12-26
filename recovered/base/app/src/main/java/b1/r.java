package b1;

import cf.a5;
import cf.j5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f1851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f1852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f1854e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(o oVar, o oVar2, int i4, e eVar, int i10) {
        super(1);
        this.f1850a = i10;
        this.f1851b = oVar;
        this.f1852c = oVar2;
        this.f1853d = i4;
        this.f1854e = eVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f1850a) {
            case 0:
                q1.d dVar = (q1.d) obj;
                boolean zW = a5.w(this.f1851b, this.f1852c, this.f1853d, this.f1854e);
                Boolean boolValueOf = Boolean.valueOf(zW);
                if (zW || !dVar.a()) {
                    return boolValueOf;
                }
                return null;
            default:
                q1.d dVar2 = (q1.d) obj;
                boolean zC = j5.C(this.f1851b, this.f1852c, this.f1853d, this.f1854e);
                Boolean boolValueOf2 = Boolean.valueOf(zC);
                if (zC || !dVar2.a()) {
                    return boolValueOf2;
                }
                return null;
        }
    }
}
