package ef;

import j0.l6;
import java.util.List;
import lf.q6;
import lf.u2;
import qf.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o0 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f21061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f21062f;

    public /* synthetic */ o0(String str, h1.f fVar, String str2, boolean z2, boolean z8, t0.a aVar, int i4, int i10) {
        this.f21057a = 3;
        this.f21062f = str;
        this.C = fVar;
        this.D = str2;
        this.f21058b = z2;
        this.f21059c = z8;
        this.E = aVar;
        this.f21060d = i4;
        this.f21061e = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f21057a) {
            case 0:
                ((Integer) obj2).getClass();
                p1.t((o3) this.f21062f, this.f21058b, (kg.a) this.C, (List) this.D, this.f21059c, (kg.c) this.E, (l0.o) obj, l0.p.X(this.f21060d | 1), this.f21061e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                lf.x.l((String) this.f21062f, (String) this.C, (String) this.D, (String) this.E, this.f21058b, this.f21059c, (l0.o) obj, l0.p.X(this.f21060d | 1), this.f21061e);
                break;
            case 2:
                ((Integer) obj2).getClass();
                u2.V((String) this.f21062f, (String) this.C, this.f21058b, (kg.c) this.E, (h1.f) this.D, this.f21059c, (l0.o) obj, l0.p.X(this.f21060d | 1), this.f21061e);
                break;
            case 3:
                ((Integer) obj2).getClass();
                q6.c((String) this.f21062f, (h1.f) this.C, (String) this.D, this.f21058b, this.f21059c, (t0.a) this.E, (l0.o) obj, l0.p.X(this.f21060d | 1), this.f21061e);
                break;
            case 4:
                ((Integer) obj2).getClass();
                of.f0.n(this.f21058b, (kg.c) this.E, (x0.o) this.f21062f, this.f21059c, (l6) this.C, (w.k) this.D, (l0.o) obj, l0.p.X(this.f21060d | 1), this.f21061e);
                break;
            default:
                ((Integer) obj2).getClass();
                of.f0.b(this.f21058b, (kg.c) this.E, (x0.o) this.f21062f, this.f21059c, (j0.z0) this.C, (w.k) this.D, (l0.o) obj, l0.p.X(this.f21060d | 1), this.f21061e);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ o0(String str, String str2, String str3, String str4, boolean z2, boolean z8, int i4, int i10) {
        this.f21057a = 1;
        this.f21062f = str;
        this.C = str2;
        this.D = str3;
        this.E = str4;
        this.f21058b = z2;
        this.f21059c = z8;
        this.f21060d = i4;
        this.f21061e = i10;
    }

    public /* synthetic */ o0(String str, String str2, boolean z2, kg.c cVar, h1.f fVar, boolean z8, int i4, int i10) {
        this.f21057a = 2;
        this.f21062f = str;
        this.C = str2;
        this.f21058b = z2;
        this.E = cVar;
        this.D = fVar;
        this.f21059c = z8;
        this.f21060d = i4;
        this.f21061e = i10;
    }

    public /* synthetic */ o0(o3 o3Var, boolean z2, kg.a aVar, List list, boolean z8, kg.c cVar, int i4, int i10) {
        this.f21057a = 0;
        this.f21062f = o3Var;
        this.f21058b = z2;
        this.C = aVar;
        this.D = list;
        this.f21059c = z8;
        this.E = cVar;
        this.f21060d = i4;
        this.f21061e = i10;
    }

    public /* synthetic */ o0(boolean z2, kg.c cVar, x0.o oVar, boolean z8, Object obj, w.k kVar, int i4, int i10, int i11) {
        this.f21057a = i11;
        this.f21058b = z2;
        this.E = cVar;
        this.f21062f = oVar;
        this.f21059c = z8;
        this.C = obj;
        this.D = kVar;
        this.f21060d = i4;
        this.f21061e = i10;
    }
}
