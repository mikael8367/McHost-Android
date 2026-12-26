package f1;

import android.graphics.Paint;
import android.graphics.Shader;
import d1.g0;
import d1.h0;
import d1.j;
import d1.q;
import d1.s;
import d1.u;
import kotlin.jvm.internal.m;
import m2.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f21507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.p000firebaseauthapi.f f21508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d1.g f21509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d1.g f21510d;

    public b() {
        f fVar = new f();
        long j = c1.f.f2954b;
        a aVar = new a();
        aVar.f21503a = c.f21511a;
        aVar.f21504b = l.f28118a;
        aVar.f21505c = fVar;
        aVar.f21506d = j;
        this.f21507a = aVar;
        this.f21508b = new com.google.android.gms.internal.p000firebaseauthapi.f(this);
    }

    public static d1.g a(b bVar, long j, e eVar, float f10, int i4) {
        d1.g gVarD = bVar.d(eVar);
        Paint paint = (Paint) gVarD.f19306c;
        if (f10 != 1.0f) {
            j = u.c(u.e(j) * f10, j);
        }
        if (!u.d(h0.c(paint.getColor()), j)) {
            gVarD.s(j);
        }
        if (((Shader) gVarD.f19307d) != null) {
            gVarD.w(null);
        }
        if (!m.a((d1.m) gVarD.f19308e, null)) {
            gVarD.t(null);
        }
        if (gVarD.f19305b != i4) {
            gVarD.r(i4);
        }
        if (paint.isFilterBitmap()) {
            return gVarD;
        }
        gVarD.u(1);
        return gVarD;
    }

    @Override // f1.d
    public final void A(g0 g0Var, q qVar, float f10, e eVar, int i4) {
        this.f21507a.f21505c.k(g0Var, c(qVar, eVar, f10, null, i4, 1));
    }

    @Override // f1.d
    public final void C(long j, long j10, long j11, float f10, int i4) {
        s sVar = this.f21507a.f21505c;
        d1.g gVarG = this.f21510d;
        if (gVarG == null) {
            gVarG = h0.g();
            gVarG.A(1);
            this.f21510d = gVarG;
        }
        Paint paint = (Paint) gVarG.f19306c;
        if (!u.d(h0.c(paint.getColor()), j)) {
            gVarG.s(j);
        }
        if (((Shader) gVarG.f19307d) != null) {
            gVarG.w(null);
        }
        if (!m.a((d1.m) gVarG.f19308e, null)) {
            gVarG.t(null);
        }
        if (gVarG.f19305b != 3) {
            gVarG.r(3);
        }
        if (paint.getStrokeWidth() != f10) {
            gVarG.z(f10);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (gVarG.n() != i4) {
            gVarG.x(i4);
        }
        if (gVarG.o() != 0) {
            gVarG.y(0);
        }
        if (!m.a((j) gVarG.f19309f, null)) {
            gVarG.v(null);
        }
        if (!paint.isFilterBitmap()) {
            gVarG.u(1);
        }
        sVar.f(j10, j11, gVarG);
    }

    @Override // f1.d
    public final void U(float f10, long j, long j10) {
        this.f21507a.f21505c.s(f10, j10, a(this, j, g.f21512a, 1.0f, 3));
    }

    @Override // f1.d
    public final com.google.android.gms.internal.p000firebaseauthapi.f Z() {
        return this.f21508b;
    }

    @Override // m2.b
    public final float b() {
        return this.f21507a.f21503a.b();
    }

    public final d1.g c(q qVar, e eVar, float f10, d1.m mVar, int i4, int i10) {
        d1.g gVarD = d(eVar);
        Paint paint = (Paint) gVarD.f19306c;
        if (qVar != null) {
            qVar.a(f10, f(), gVarD);
        } else {
            if (((Shader) gVarD.f19307d) != null) {
                gVarD.w(null);
            }
            long jC = h0.c(paint.getColor());
            long j = u.f19344b;
            if (!u.d(jC, j)) {
                gVarD.s(j);
            }
            if (paint.getAlpha() / 255.0f != f10) {
                gVarD.q(f10);
            }
        }
        if (!m.a((d1.m) gVarD.f19308e, mVar)) {
            gVarD.t(mVar);
        }
        if (gVarD.f19305b != i4) {
            gVarD.r(i4);
        }
        if (paint.isFilterBitmap() == i10) {
            return gVarD;
        }
        gVarD.u(i10);
        return gVarD;
    }

    public final d1.g d(e eVar) {
        if (m.a(eVar, g.f21512a)) {
            d1.g gVar = this.f21509c;
            if (gVar != null) {
                return gVar;
            }
            d1.g gVarG = h0.g();
            gVarG.A(0);
            this.f21509c = gVarG;
            return gVarG;
        }
        if (!(eVar instanceof h)) {
            throw new bb.m(false);
        }
        d1.g gVarG2 = this.f21510d;
        if (gVarG2 == null) {
            gVarG2 = h0.g();
            gVarG2.A(1);
            this.f21510d = gVarG2;
        }
        Paint paint = (Paint) gVarG2.f19306c;
        float strokeWidth = paint.getStrokeWidth();
        h hVar = (h) eVar;
        j jVar = hVar.f21517e;
        float f10 = hVar.f21513a;
        if (strokeWidth != f10) {
            gVarG2.z(f10);
        }
        int iN = gVarG2.n();
        int i4 = hVar.f21515c;
        if (iN != i4) {
            gVarG2.x(i4);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f11 = hVar.f21514b;
        if (strokeMiter != f11) {
            paint.setStrokeMiter(f11);
        }
        int iO = gVarG2.o();
        int i10 = hVar.f21516d;
        if (iO != i10) {
            gVarG2.y(i10);
        }
        if (!m.a((j) gVarG2.f19309f, jVar)) {
            gVarG2.v(jVar);
        }
        return gVarG2;
    }

    @Override // m2.b
    public final float getFontScale() {
        return this.f21507a.f21503a.getFontScale();
    }

    @Override // f1.d
    public final l getLayoutDirection() {
        return this.f21507a.f21504b;
    }

    @Override // f1.d
    public final void u(long j, long j10, long j11, float f10, e eVar, int i4) {
        this.f21507a.f21505c.a(c1.c.d(j10), c1.c.e(j10), c1.f.d(j11) + c1.c.d(j10), c1.f.b(j11) + c1.c.e(j10), a(this, j, eVar, f10, i4));
    }

    @Override // f1.d
    public final void v(d1.f fVar, long j, long j10, long j11, long j12, float f10, d1.m mVar, int i4) {
        this.f21507a.f21505c.i(fVar, j, j10, j11, j12, c(null, g.f21512a, f10, mVar, 3, i4));
    }
}
