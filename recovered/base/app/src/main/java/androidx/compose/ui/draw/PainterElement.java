package androidx.compose.ui.draw;

import a1.i;
import c1.f;
import d1.m;
import g1.b;
import q1.j;
import s.f0;
import s1.s0;
import x0.g;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class PainterElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f1182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f1183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f1185e;

    public PainterElement(b bVar, g gVar, j jVar, float f10, m mVar) {
        this.f1181a = bVar;
        this.f1182b = gVar;
        this.f1183c = jVar;
        this.f1184d = f10;
        this.f1185e = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) obj;
        return kotlin.jvm.internal.m.a(this.f1181a, painterElement.f1181a) && kotlin.jvm.internal.m.a(this.f1182b, painterElement.f1182b) && kotlin.jvm.internal.m.a(this.f1183c, painterElement.f1183c) && Float.compare(this.f1184d, painterElement.f1184d) == 0 && kotlin.jvm.internal.m.a(this.f1185e, painterElement.f1185e);
    }

    @Override // s1.s0
    public final n f() {
        i iVar = new i();
        iVar.J = this.f1181a;
        iVar.K = true;
        iVar.L = this.f1182b;
        iVar.M = this.f1183c;
        iVar.N = this.f1184d;
        iVar.O = this.f1185e;
        return iVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        int iD = f0.d(this.f1184d, (this.f1183c.hashCode() + ((this.f1182b.hashCode() + f0.f(this.f1181a.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        m mVar = this.f1185e;
        return iD + (mVar == null ? 0 : mVar.hashCode());
    }

    @Override // s1.s0
    public final void m(n nVar) {
        i iVar = (i) nVar;
        boolean z2 = iVar.K;
        b bVar = this.f1181a;
        boolean z8 = (z2 && f.a(iVar.J.h(), bVar.h())) ? false : true;
        iVar.J = bVar;
        iVar.K = true;
        iVar.L = this.f1182b;
        iVar.M = this.f1183c;
        iVar.N = this.f1184d;
        iVar.O = this.f1185e;
        if (z8) {
            s1.f.u(iVar);
        }
        s1.f.t(iVar);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f1181a + ", sizeToIntrinsics=true, alignment=" + this.f1182b + ", contentScale=" + this.f1183c + ", alpha=" + this.f1184d + ", colorFilter=" + this.f1185e + ')';
    }
}
