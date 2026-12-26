package a2;

import com.google.protobuf.CodedOutputStream;
import d1.l0;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l2.o f126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f2.s f128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f2.o f129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f2.p f130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f2.i f131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l2.a f134i;
    public final l2.p j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h2.b f135k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f136l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final l2.j f137m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final l0 f138n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final t f139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final f1.e f140p;

    public v(l2.o oVar, long j, f2.s sVar, f2.o oVar2, f2.p pVar, f2.i iVar, String str, long j10, l2.a aVar, l2.p pVar2, h2.b bVar, long j11, l2.j jVar, l0 l0Var, t tVar, f1.e eVar) {
        this.f126a = oVar;
        this.f127b = j;
        this.f128c = sVar;
        this.f129d = oVar2;
        this.f130e = pVar;
        this.f131f = iVar;
        this.f132g = str;
        this.f133h = j10;
        this.f134i = aVar;
        this.j = pVar2;
        this.f135k = bVar;
        this.f136l = j11;
        this.f137m = jVar;
        this.f138n = l0Var;
        this.f139o = tVar;
        this.f140p = eVar;
    }

    public final boolean a(v vVar) {
        if (this == vVar) {
            return true;
        }
        return m2.n.a(this.f127b, vVar.f127b) && kotlin.jvm.internal.m.a(this.f128c, vVar.f128c) && kotlin.jvm.internal.m.a(this.f129d, vVar.f129d) && kotlin.jvm.internal.m.a(this.f130e, vVar.f130e) && kotlin.jvm.internal.m.a(this.f131f, vVar.f131f) && kotlin.jvm.internal.m.a(this.f132g, vVar.f132g) && m2.n.a(this.f133h, vVar.f133h) && kotlin.jvm.internal.m.a(this.f134i, vVar.f134i) && kotlin.jvm.internal.m.a(this.j, vVar.j) && kotlin.jvm.internal.m.a(this.f135k, vVar.f135k) && d1.u.d(this.f136l, vVar.f136l) && kotlin.jvm.internal.m.a(this.f139o, vVar.f139o);
    }

    public final boolean b(v vVar) {
        return kotlin.jvm.internal.m.a(this.f126a, vVar.f126a) && kotlin.jvm.internal.m.a(this.f137m, vVar.f137m) && kotlin.jvm.internal.m.a(this.f138n, vVar.f138n) && kotlin.jvm.internal.m.a(this.f140p, vVar.f140p);
    }

    public final v c(v vVar) {
        if (vVar == null) {
            return this;
        }
        l2.o oVar = vVar.f126a;
        return w.a(this, oVar.b(), oVar.c(), oVar.a(), vVar.f127b, vVar.f128c, vVar.f129d, vVar.f130e, vVar.f131f, vVar.f132g, vVar.f133h, vVar.f134i, vVar.j, vVar.f135k, vVar.f136l, vVar.f137m, vVar.f138n, vVar.f139o, vVar.f140p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return a(vVar) && b(vVar);
    }

    public final int hashCode() {
        l2.o oVar = this.f126a;
        long jB = oVar.b();
        int i4 = d1.u.f19350h;
        int iHashCode = Long.hashCode(jB) * 31;
        d1.q qVarC = oVar.c();
        int iHashCode2 = (Float.hashCode(oVar.a()) + ((iHashCode + (qVarC != null ? qVarC.hashCode() : 0)) * 31)) * 31;
        m2.o[] oVarArr = m2.n.f28122b;
        int iG = f0.g(iHashCode2, this.f127b, 31);
        f2.s sVar = this.f128c;
        int i10 = (iG + (sVar != null ? sVar.f21566a : 0)) * 31;
        f2.o oVar2 = this.f129d;
        int iHashCode3 = (i10 + (oVar2 != null ? Integer.hashCode(oVar2.f21558a) : 0)) * 31;
        f2.p pVar = this.f130e;
        int iHashCode4 = (iHashCode3 + (pVar != null ? Integer.hashCode(pVar.f21559a) : 0)) * 31;
        f2.i iVar = this.f131f;
        int iHashCode5 = (iHashCode4 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        String str = this.f132g;
        int iG2 = f0.g((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, this.f133h, 31);
        l2.a aVar = this.f134i;
        int iHashCode6 = (iG2 + (aVar != null ? Float.hashCode(aVar.f26499a) : 0)) * 31;
        l2.p pVar2 = this.j;
        int iHashCode7 = (iHashCode6 + (pVar2 != null ? pVar2.hashCode() : 0)) * 31;
        h2.b bVar = this.f135k;
        int iG3 = f0.g((iHashCode7 + (bVar != null ? bVar.f23074a.hashCode() : 0)) * 31, this.f136l, 31);
        l2.j jVar = this.f137m;
        int i11 = (iG3 + (jVar != null ? jVar.f26519a : 0)) * 31;
        l0 l0Var = this.f138n;
        int iHashCode8 = (i11 + (l0Var != null ? l0Var.hashCode() : 0)) * 31;
        t tVar = this.f139o;
        int iHashCode9 = (iHashCode8 + (tVar != null ? tVar.hashCode() : 0)) * 31;
        f1.e eVar = this.f140p;
        return iHashCode9 + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        l2.o oVar = this.f126a;
        sb2.append((Object) d1.u.j(oVar.b()));
        sb2.append(", brush=");
        sb2.append(oVar.c());
        sb2.append(", alpha=");
        sb2.append(oVar.a());
        sb2.append(", fontSize=");
        sb2.append((Object) m2.n.d(this.f127b));
        sb2.append(", fontWeight=");
        sb2.append(this.f128c);
        sb2.append(", fontStyle=");
        sb2.append(this.f129d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.f130e);
        sb2.append(", fontFamily=");
        sb2.append(this.f131f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f132g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) m2.n.d(this.f133h));
        sb2.append(", baselineShift=");
        sb2.append(this.f134i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.j);
        sb2.append(", localeList=");
        sb2.append(this.f135k);
        sb2.append(", background=");
        f0.w(this.f136l, ", textDecoration=", sb2);
        sb2.append(this.f137m);
        sb2.append(", shadow=");
        sb2.append(this.f138n);
        sb2.append(", platformStyle=");
        sb2.append(this.f139o);
        sb2.append(", drawStyle=");
        sb2.append(this.f140p);
        sb2.append(')');
        return sb2.toString();
    }

    public v(long j, long j10, f2.s sVar, f2.o oVar, f2.p pVar, f2.i iVar, String str, long j11, l2.a aVar, l2.p pVar2, h2.b bVar, long j12, l2.j jVar, l0 l0Var, int i4) {
        this((i4 & 1) != 0 ? d1.u.f19349g : j, (i4 & 2) != 0 ? m2.n.f28123c : j10, (i4 & 4) != 0 ? null : sVar, (i4 & 8) != 0 ? null : oVar, (i4 & 16) != 0 ? null : pVar, (i4 & 32) != 0 ? null : iVar, (i4 & 64) != 0 ? null : str, (i4 & 128) != 0 ? m2.n.f28123c : j11, (i4 & 256) != 0 ? null : aVar, (i4 & 512) != 0 ? null : pVar2, (i4 & 1024) != 0 ? null : bVar, (i4 & 2048) != 0 ? d1.u.f19349g : j12, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? null : jVar, (i4 & 8192) != 0 ? null : l0Var, (t) null);
    }

    public v(long j, long j10, f2.s sVar, f2.o oVar, f2.p pVar, f2.i iVar, String str, long j11, l2.a aVar, l2.p pVar2, h2.b bVar, long j12, l2.j jVar, l0 l0Var, t tVar) {
        this(j != d1.u.f19349g ? new l2.c(j) : l2.m.f26521a, j10, sVar, oVar, pVar, iVar, str, j11, aVar, pVar2, bVar, j12, jVar, l0Var, tVar, null);
    }
}
