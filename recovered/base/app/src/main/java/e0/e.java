package e0;

import a2.b0;
import cf.e1;
import cf.g1;
import cf.j5;
import cf.v;
import d0.z0;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f20386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f20387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f2.h f20388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20392g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m2.b f20394i;
    public a2.b j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f20395k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f20397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a2.p f20398n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m2.l f20399o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f20393h = a.f20359a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f20396l = e1.a(0, 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f20400p = kj.d.j(0, 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20401q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f20402r = -1;

    public e(String str, b0 b0Var, f2.h hVar, int i4, boolean z2, int i10, int i11) {
        this.f20386a = str;
        this.f20387b = b0Var;
        this.f20388c = hVar;
        this.f20389d = i4;
        this.f20390e = z2;
        this.f20391f = i10;
        this.f20392g = i11;
    }

    public final int a(int i4, m2.l lVar) {
        int i10 = this.f20401q;
        int i11 = this.f20402r;
        if (i4 == i10 && i10 != -1) {
            return i11;
        }
        int iM = z0.m(b(v.a(0, i4, 0, Integer.MAX_VALUE), lVar).b());
        this.f20401q = i4;
        this.f20402r = iM;
        return iM;
    }

    public final a2.b b(long j, m2.l lVar) {
        a2.p pVarD = d(lVar);
        long jL = j5.l(j, this.f20390e, this.f20389d, pVarD.c());
        boolean z2 = this.f20390e;
        int i4 = this.f20389d;
        int i10 = this.f20391f;
        return new a2.b((i2.c) pVarD, ((z2 || i4 != 2) && i10 >= 1) ? i10 : 1, i4 == 2, jL);
    }

    public final void c(m2.b bVar) {
        long jA;
        m2.b bVar2 = this.f20394i;
        if (bVar != null) {
            int i4 = a.f20360b;
            jA = a.a(bVar.b(), bVar.getFontScale());
        } else {
            jA = a.f20359a;
        }
        if (bVar2 == null) {
            this.f20394i = bVar;
            this.f20393h = jA;
            return;
        }
        if (bVar == null || this.f20393h != jA) {
            this.f20394i = bVar;
            this.f20393h = jA;
            this.j = null;
            this.f20398n = null;
            this.f20399o = null;
            this.f20401q = -1;
            this.f20402r = -1;
            this.f20400p = kj.d.j(0, 0);
            this.f20396l = e1.a(0, 0);
            this.f20395k = false;
        }
    }

    public final a2.p d(m2.l lVar) {
        a2.p cVar = this.f20398n;
        if (cVar == null || lVar != this.f20399o || cVar.a()) {
            this.f20399o = lVar;
            String str = this.f20386a;
            b0 b0VarP = g1.p(this.f20387b, lVar);
            m2.b bVar = this.f20394i;
            kotlin.jvm.internal.m.c(bVar);
            f2.h hVar = this.f20388c;
            t tVar = t.f35060a;
            cVar = new i2.c(str, b0VarP, tVar, tVar, hVar, bVar);
        }
        this.f20398n = cVar;
        return cVar;
    }
}
