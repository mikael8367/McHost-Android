package androidx.compose.foundation.gestures;

import cf.h2;
import j0.p5;
import kotlin.jvm.internal.m;
import m1.d;
import s.f0;
import s1.s0;
import u.e1;
import v.e0;
import v.h1;
import v.i1;
import v.j;
import v.k0;
import v.l;
import v.n;
import v.o1;
import v.r0;
import v.v0;
import v.z0;
import w.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class ScrollableElement extends s0 {
    public final k C;
    public final j D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i1 f1115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r0 f1116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e1 f1117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f1120f;

    public ScrollableElement(i1 i1Var, r0 r0Var, e1 e1Var, boolean z2, boolean z8, n nVar, k kVar, oj.a aVar) {
        this.f1115a = i1Var;
        this.f1116b = r0Var;
        this.f1117c = e1Var;
        this.f1118d = z2;
        this.f1119e = z8;
        this.f1120f = nVar;
        this.C = kVar;
        this.D = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        return m.a(this.f1115a, scrollableElement.f1115a) && this.f1116b == scrollableElement.f1116b && m.a(this.f1117c, scrollableElement.f1117c) && this.f1118d == scrollableElement.f1118d && this.f1119e == scrollableElement.f1119e && m.a(this.f1120f, scrollableElement.f1120f) && m.a(this.C, scrollableElement.C) && m.a(this.D, scrollableElement.D);
    }

    @Override // s1.s0
    public final x0.n f() {
        return new h1(this.f1115a, this.f1116b, this.f1117c, this.f1118d, this.f1119e, this.f1120f, this.C, this.D);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iHashCode = (this.f1116b.hashCode() + (this.f1115a.hashCode() * 31)) * 31;
        e1 e1Var = this.f1117c;
        int iF = f0.f(f0.f((iHashCode + (e1Var != null ? e1Var.hashCode() : 0)) * 31, 31, this.f1118d), 31, this.f1119e);
        n nVar = this.f1120f;
        int iHashCode2 = (iF + (nVar != null ? nVar.hashCode() : 0)) * 31;
        k kVar = this.C;
        return this.D.hashCode() + ((iHashCode2 + (kVar != null ? kVar.hashCode() : 0)) * 31);
    }

    @Override // s1.s0
    public final void m(x0.n nVar) {
        h1 h1Var = (h1) nVar;
        boolean z2 = h1Var.O;
        boolean z8 = this.f1118d;
        if (z2 != z8) {
            h1Var.V.f33731b = z8;
            h1Var.X.J = z8;
        }
        n nVar2 = this.f1120f;
        n nVar3 = nVar2 == null ? h1Var.T : nVar2;
        o1 o1Var = h1Var.U;
        d dVar = h1Var.S;
        i1 i1Var = this.f1115a;
        o1Var.f33786a = i1Var;
        r0 r0Var = this.f1116b;
        o1Var.f33787b = r0Var;
        e1 e1Var = this.f1117c;
        o1Var.f33788c = e1Var;
        boolean z10 = this.f1119e;
        o1Var.f33789d = z10;
        o1Var.f33790e = nVar3;
        o1Var.f33791f = dVar;
        z0 z0Var = h1Var.Y;
        k0 k0Var = z0Var.Q;
        v0 v0Var = z0Var.N;
        s1.f0 f0Var = z0Var.O;
        h2 h2Var = a.f1121a;
        p5 p5Var = z0Var.P;
        e0 e0Var = e0.f33702c;
        k kVar = this.C;
        k0Var.E0(v0Var, e0Var, r0Var, z8, kVar, f0Var, h2Var, p5Var, false);
        l lVar = h1Var.W;
        lVar.J = r0Var;
        lVar.K = i1Var;
        lVar.L = z10;
        lVar.M = this.D;
        h1Var.L = i1Var;
        h1Var.M = r0Var;
        h1Var.N = e1Var;
        h1Var.O = z8;
        h1Var.P = z10;
        h1Var.Q = nVar2;
        h1Var.R = kVar;
    }
}
