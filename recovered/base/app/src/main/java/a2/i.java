package a2;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f84a;

    public i(x xVar) {
        this.f84a = xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        x xVar = this.f84a;
        g gVar = xVar.f146a;
        long j = xVar.j;
        x xVar2 = ((i) obj).f84a;
        return kotlin.jvm.internal.m.a(gVar, xVar2.f146a) && xVar.f147b.c(xVar2.f147b) && kotlin.jvm.internal.m.a(xVar.f148c, xVar2.f148c) && xVar.f149d == xVar2.f149d && xVar.f150e == xVar2.f150e && xVar.f151f == xVar2.f151f && kotlin.jvm.internal.m.a(xVar.f152g, xVar2.f152g) && xVar.f153h == xVar2.f153h && xVar.f154i == xVar2.f154i && m2.a.h(j) == m2.a.h(xVar2.j) && m2.a.g(j) == m2.a.g(xVar2.j);
    }

    public final int hashCode() {
        x xVar = this.f84a;
        g gVar = xVar.f146a;
        long j = xVar.j;
        int iHashCode = gVar.hashCode() * 31;
        b0 b0Var = xVar.f147b;
        v vVar = b0Var.f61a;
        long j10 = vVar.f127b;
        m2.o[] oVarArr = m2.n.f28122b;
        int iHashCode2 = Long.hashCode(j10) * 31;
        f2.s sVar = vVar.f128c;
        int i4 = (iHashCode2 + (sVar != null ? sVar.f21566a : 0)) * 31;
        f2.o oVar = vVar.f129d;
        int iHashCode3 = (i4 + (oVar != null ? Integer.hashCode(oVar.f21558a) : 0)) * 31;
        f2.p pVar = vVar.f130e;
        int iHashCode4 = (iHashCode3 + (pVar != null ? Integer.hashCode(pVar.f21559a) : 0)) * 31;
        f2.i iVar = vVar.f131f;
        int iHashCode5 = (iHashCode4 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        String str = vVar.f132g;
        int iG = f0.g((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, vVar.f133h, 31);
        l2.a aVar = vVar.f134i;
        int iHashCode6 = (iG + (aVar != null ? Float.hashCode(aVar.f26499a) : 0)) * 31;
        l2.p pVar2 = vVar.j;
        int iHashCode7 = (iHashCode6 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31;
        h2.b bVar = vVar.f135k;
        int iHashCode8 = (iHashCode7 + (bVar != null ? bVar.f23074a.hashCode() : 0)) * 31;
        long j11 = vVar.f136l;
        int i10 = d1.u.f19350h;
        int iG2 = f0.g(iHashCode8, j11, 31);
        t tVar = vVar.f139o;
        int iHashCode9 = (b0Var.f62b.hashCode() + ((iG2 + (tVar != null ? tVar.hashCode() : 0)) * 31)) * 31;
        u uVar = b0Var.f63c;
        return Integer.hashCode(m2.a.g(j)) + ((Integer.hashCode(m2.a.h(j)) + ((xVar.f154i.hashCode() + ((xVar.f153h.hashCode() + ((xVar.f152g.hashCode() + com.google.android.recaptcha.internal.a.u(xVar.f151f, f0.f((com.google.android.recaptcha.internal.a.e(xVar.f148c, (iHashCode9 + (uVar != null ? uVar.hashCode() : 0) + iHashCode) * 31, 31) + xVar.f149d) * 31, 31, xVar.f150e), 31)) * 31)) * 31)) * 31)) * 31);
    }
}
