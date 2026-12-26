package e0;

import a2.b0;
import a2.x;
import a2.y;
import cf.e1;
import cf.g1;
import cf.j5;
import cf.v;
import d0.z0;
import java.util.List;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a2.g f20371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0 f20372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f2.h f20373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f20378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f20379i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m2.b f20380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public we.d f20381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m2.l f20382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public y f20383n;
    public long j = a.f20359a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f20384o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20385p = -1;

    public d(a2.g gVar, b0 b0Var, f2.h hVar, int i4, boolean z2, int i10, int i11, List list) {
        this.f20371a = gVar;
        this.f20372b = b0Var;
        this.f20373c = hVar;
        this.f20374d = i4;
        this.f20375e = z2;
        this.f20376f = i10;
        this.f20377g = i11;
        this.f20378h = list;
    }

    public final int a(int i4, m2.l lVar) {
        int i10 = this.f20384o;
        int i11 = this.f20385p;
        if (i4 == i10 && i10 != -1) {
            return i11;
        }
        int iM = z0.m(b(v.a(0, i4, 0, Integer.MAX_VALUE), lVar).f94e);
        this.f20384o = i4;
        this.f20385p = iM;
        return iM;
    }

    public final a2.l b(long j, m2.l lVar) {
        we.d dVarD = d(lVar);
        long jL = j5.l(j, this.f20375e, this.f20374d, dVarD.c());
        boolean z2 = this.f20375e;
        int i4 = this.f20374d;
        int i10 = this.f20376f;
        if ((!z2 && i4 == 2) || i10 < 1) {
            i10 = 1;
        }
        return new a2.l(dVarD, jL, i10, i4 == 2);
    }

    public final void c(m2.b bVar) {
        long jA;
        m2.b bVar2 = this.f20380k;
        if (bVar != null) {
            int i4 = a.f20360b;
            jA = a.a(bVar.b(), bVar.getFontScale());
        } else {
            jA = a.f20359a;
        }
        if (bVar2 == null) {
            this.f20380k = bVar;
            this.j = jA;
        } else if (bVar == null || this.j != jA) {
            this.f20380k = bVar;
            this.j = jA;
            this.f20381l = null;
            this.f20383n = null;
            this.f20385p = -1;
            this.f20384o = -1;
        }
    }

    public final we.d d(m2.l lVar) {
        we.d dVar = this.f20381l;
        if (dVar == null || lVar != this.f20382m || dVar.a()) {
            this.f20382m = lVar;
            a2.g gVar = this.f20371a;
            b0 b0VarP = g1.p(this.f20372b, lVar);
            m2.b bVar = this.f20380k;
            kotlin.jvm.internal.m.c(bVar);
            f2.h hVar = this.f20373c;
            List list = this.f20378h;
            if (list == null) {
                list = t.f35060a;
            }
            dVar = new we.d(gVar, b0VarP, list, bVar, hVar);
        }
        this.f20381l = dVar;
        return dVar;
    }

    public final y e(m2.l lVar, long j, a2.l lVar2) {
        float fMin = Math.min(lVar2.f90a.c(), lVar2.f93d);
        a2.g gVar = this.f20371a;
        b0 b0Var = this.f20372b;
        List list = this.f20378h;
        if (list == null) {
            list = t.f35060a;
        }
        int i4 = this.f20376f;
        boolean z2 = this.f20375e;
        int i10 = this.f20374d;
        m2.b bVar = this.f20380k;
        kotlin.jvm.internal.m.c(bVar);
        return new y(new x(gVar, b0Var, list, i4, z2, i10, bVar, lVar, this.f20373c, j), lVar2, v.k(j, e1.a(z0.m(fMin), z0.m(lVar2.f94e))));
    }
}
