package coil.compose;

import c1.f;
import f6.l;
import f6.r;
import kotlin.jvm.internal.m;
import q1.j;
import s.f0;
import s1.s0;
import x0.g;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ContentPainterElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f5533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f5534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f5535c;

    public ContentPainterElement(l lVar, g gVar, j jVar) {
        this.f5533a = lVar;
        this.f5534b = gVar;
        this.f5535c = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPainterElement)) {
            return false;
        }
        ContentPainterElement contentPainterElement = (ContentPainterElement) obj;
        return this.f5533a.equals(contentPainterElement.f5533a) && m.a(this.f5534b, contentPainterElement.f5534b) && m.a(this.f5535c, contentPainterElement.f5535c) && Float.compare(1.0f, 1.0f) == 0;
    }

    @Override // s1.s0
    public final n f() {
        r rVar = new r();
        rVar.J = this.f5533a;
        rVar.K = this.f5534b;
        rVar.L = this.f5535c;
        rVar.M = 1.0f;
        return rVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        return f0.d(1.0f, (this.f5535c.hashCode() + ((this.f5534b.hashCode() + (this.f5533a.hashCode() * 31)) * 31)) * 31, 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        r rVar = (r) nVar;
        long jH = rVar.J.h();
        l lVar = this.f5533a;
        boolean zA = f.a(jH, lVar.h());
        rVar.J = lVar;
        rVar.K = this.f5534b;
        rVar.L = this.f5535c;
        rVar.M = 1.0f;
        if (!zA) {
            s1.f.u(rVar);
        }
        s1.f.t(rVar);
    }

    public final String toString() {
        return "ContentPainterElement(painter=" + this.f5533a + ", alignment=" + this.f5534b + ", contentScale=" + this.f5535c + ", alpha=1.0, colorFilter=null)";
    }
}
