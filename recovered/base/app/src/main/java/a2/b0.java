package a2;

import d1.l0;
import j0.t1;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0 f60d = new b0(0, 0, null, null, 0, 0, 16777215);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f61a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f62b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f63c;

    public b0(v vVar, q qVar, u uVar) {
        this.f61a = vVar;
        this.f62b = qVar;
        this.f63c = uVar;
    }

    public static b0 a(b0 b0Var, long j, long j10, f2.s sVar, f2.i iVar, long j11, long j12, l2.g gVar, int i4) {
        l2.o cVar;
        u uVar = t1.f24575a;
        long jB = (i4 & 1) != 0 ? b0Var.f61a.f126a.b() : j;
        long j13 = (i4 & 2) != 0 ? b0Var.f61a.f127b : j10;
        f2.s sVar2 = (i4 & 4) != 0 ? b0Var.f61a.f128c : sVar;
        v vVar = b0Var.f61a;
        f2.o oVar = vVar.f129d;
        f2.p pVar = vVar.f130e;
        f2.i iVar2 = (i4 & 32) != 0 ? vVar.f131f : iVar;
        String str = vVar.f132g;
        long j14 = (i4 & 128) != 0 ? vVar.f133h : j11;
        l2.a aVar = vVar.f134i;
        l2.p pVar2 = vVar.j;
        h2.b bVar = vVar.f135k;
        long j15 = vVar.f136l;
        l2.j jVar = vVar.f137m;
        l0 l0Var = vVar.f138n;
        f1.e eVar = vVar.f140p;
        q qVar = b0Var.f62b;
        int i10 = qVar.f110a;
        int i11 = qVar.f111b;
        long j16 = (i4 & 131072) != 0 ? qVar.f112c : j12;
        l2.q qVar2 = qVar.f113d;
        u uVar2 = (i4 & 524288) != 0 ? b0Var.f63c : uVar;
        l2.g gVar2 = (i4 & 1048576) != 0 ? qVar.f115f : gVar;
        int i12 = qVar.f116g;
        int i13 = qVar.f117h;
        l2.r rVar = qVar.f118i;
        if (d1.u.d(jB, vVar.f126a.b())) {
            cVar = vVar.f126a;
        } else {
            cVar = jB != d1.u.f19349g ? new l2.c(jB) : l2.m.f26521a;
        }
        return new b0(new v(cVar, j13, sVar2, oVar, pVar, iVar2, str, j14, aVar, pVar2, bVar, j15, jVar, l0Var, uVar2 != null ? uVar2.f124a : null, eVar), new q(i10, i11, j16, qVar2, uVar2 != null ? uVar2.f125b : null, gVar2, i12, i13, rVar), uVar2);
    }

    public static b0 e(b0 b0Var, long j, long j10, f2.s sVar, f2.i iVar, long j11, int i4, long j12, int i10) {
        long j13 = (i10 & 2) != 0 ? m2.n.f28123c : j10;
        f2.s sVar2 = (i10 & 4) != 0 ? null : sVar;
        f2.i iVar2 = (i10 & 32) != 0 ? null : iVar;
        long j14 = (i10 & 128) != 0 ? m2.n.f28123c : j11;
        long j15 = d1.u.f19349g;
        int i11 = (32768 & i10) != 0 ? Integer.MIN_VALUE : i4;
        long j16 = (i10 & 131072) != 0 ? m2.n.f28123c : j12;
        v vVarA = w.a(b0Var.f61a, j, null, Float.NaN, j13, sVar2, null, null, iVar2, null, j14, null, null, null, j15, null, null, null, null);
        q qVarA = r.a(b0Var.f62b, i11, Integer.MIN_VALUE, j16, null, null, null, 0, Integer.MIN_VALUE, null);
        return (b0Var.f61a == vVarA && b0Var.f62b == qVarA) ? b0Var : new b0(vVarA, qVarA);
    }

    public final long b() {
        return this.f61a.f126a.b();
    }

    public final boolean c(b0 b0Var) {
        if (this != b0Var) {
            return kotlin.jvm.internal.m.a(this.f62b, b0Var.f62b) && this.f61a.a(b0Var.f61a);
        }
        return true;
    }

    public final b0 d(b0 b0Var) {
        return (b0Var == null || b0Var.equals(f60d)) ? this : new b0(this.f61a.c(b0Var.f61a), this.f62b.a(b0Var.f62b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.m.a(this.f61a, b0Var.f61a) && kotlin.jvm.internal.m.a(this.f62b, b0Var.f62b) && kotlin.jvm.internal.m.a(this.f63c, b0Var.f63c);
    }

    public final int hashCode() {
        int iHashCode = (this.f62b.hashCode() + (this.f61a.hashCode() * 31)) * 31;
        u uVar = this.f63c;
        return iHashCode + (uVar != null ? uVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) d1.u.j(b()));
        sb2.append(", brush=");
        v vVar = this.f61a;
        sb2.append(vVar.f126a.c());
        sb2.append(", alpha=");
        sb2.append(vVar.f126a.a());
        sb2.append(", fontSize=");
        sb2.append((Object) m2.n.d(vVar.f127b));
        sb2.append(", fontWeight=");
        sb2.append(vVar.f128c);
        sb2.append(", fontStyle=");
        sb2.append(vVar.f129d);
        sb2.append(", fontSynthesis=");
        sb2.append(vVar.f130e);
        sb2.append(", fontFamily=");
        sb2.append(vVar.f131f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(vVar.f132g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) m2.n.d(vVar.f133h));
        sb2.append(", baselineShift=");
        sb2.append(vVar.f134i);
        sb2.append(", textGeometricTransform=");
        sb2.append(vVar.j);
        sb2.append(", localeList=");
        sb2.append(vVar.f135k);
        sb2.append(", background=");
        f0.w(vVar.f136l, ", textDecoration=", sb2);
        sb2.append(vVar.f137m);
        sb2.append(", shadow=");
        sb2.append(vVar.f138n);
        sb2.append(", drawStyle=");
        sb2.append(vVar.f140p);
        sb2.append(", textAlign=");
        q qVar = this.f62b;
        sb2.append((Object) l2.i.a(qVar.f110a));
        sb2.append(", textDirection=");
        sb2.append((Object) l2.k.a(qVar.f111b));
        sb2.append(", lineHeight=");
        sb2.append((Object) m2.n.d(qVar.f112c));
        sb2.append(", textIndent=");
        sb2.append(qVar.f113d);
        sb2.append(", platformStyle=");
        sb2.append(this.f63c);
        sb2.append(", lineHeightStyle=");
        sb2.append(qVar.f115f);
        sb2.append(", lineBreak=");
        sb2.append((Object) l2.e.a(qVar.f116g));
        sb2.append(", hyphens=");
        sb2.append((Object) l2.d.a(qVar.f117h));
        sb2.append(", textMotion=");
        sb2.append(qVar.f118i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(v vVar, q qVar) {
        t tVar = vVar.f139o;
        s sVar = qVar.f114e;
        this(vVar, qVar, (tVar == null && sVar == null) ? null : new u(tVar, sVar));
    }

    public b0(long j, long j10, f2.s sVar, f2.i iVar, long j11, long j12, int i4) {
        this(new v((i4 & 1) != 0 ? d1.u.f19349g : j, (i4 & 2) != 0 ? m2.n.f28123c : j10, (i4 & 4) != 0 ? null : sVar, (f2.o) null, (f2.p) null, (i4 & 32) != 0 ? null : iVar, (String) null, (i4 & 128) != 0 ? m2.n.f28123c : j11, (l2.a) null, (l2.p) null, (h2.b) null, d1.u.f19349g, (l2.j) null, (l0) null, (t) null), new q(Integer.MIN_VALUE, Integer.MIN_VALUE, (i4 & 131072) != 0 ? m2.n.f28123c : j12, null, null, null, 0, Integer.MIN_VALUE, null), null);
    }
}
