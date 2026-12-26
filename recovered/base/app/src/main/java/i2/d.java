package i2;

import android.graphics.Paint;
import android.text.TextPaint;
import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import d1.h0;
import d1.k0;
import d1.l0;
import d1.o0;
import d1.q;
import d1.u;
import kotlin.jvm.internal.m;
import l2.j;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1.g f23608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f23609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f23610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f1.e f23611d;

    public d(float f10) {
        super(1);
        ((TextPaint) this).density = f10;
        this.f23608a = new d1.g(this);
        this.f23609b = j.f26516b;
        this.f23610c = l0.f19329d;
    }

    public final void a(q qVar, long j, float f10) {
        boolean z2 = qVar instanceof o0;
        d1.g gVar = this.f23608a;
        if ((z2 && ((o0) qVar).f19337a != u.f19349g) || ((qVar instanceof k0) && j != c1.f.f2955c)) {
            qVar.a(Float.isNaN(f10) ? ((Paint) gVar.f19306c).getAlpha() / 255.0f : l3.m(f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), j, gVar);
        } else if (qVar == null) {
            gVar.w(null);
        }
    }

    public final void b(f1.e eVar) {
        if (eVar == null || m.a(this.f23611d, eVar)) {
            return;
        }
        this.f23611d = eVar;
        boolean zEquals = eVar.equals(f1.g.f21512a);
        d1.g gVar = this.f23608a;
        if (zEquals) {
            gVar.A(0);
            return;
        }
        if (eVar instanceof f1.h) {
            gVar.A(1);
            f1.h hVar = (f1.h) eVar;
            gVar.z(hVar.f21513a);
            ((Paint) gVar.f19306c).setStrokeMiter(hVar.f21514b);
            gVar.y(hVar.f21516d);
            gVar.x(hVar.f21515c);
            gVar.v(hVar.f21517e);
        }
    }

    public final void c(l0 l0Var) {
        if (l0Var == null || m.a(this.f23610c, l0Var)) {
            return;
        }
        this.f23610c = l0Var;
        if (l0Var.equals(l0.f19329d)) {
            clearShadowLayer();
            return;
        }
        l0 l0Var2 = this.f23610c;
        float f10 = l0Var2.f19332c;
        if (f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f10 = Float.MIN_VALUE;
        }
        setShadowLayer(f10, c1.c.d(l0Var2.f19331b), c1.c.e(this.f23610c.f19331b), h0.u(this.f23610c.f19330a));
    }

    public final void d(j jVar) {
        if (jVar == null || m.a(this.f23609b, jVar)) {
            return;
        }
        this.f23609b = jVar;
        int i4 = jVar.f26519a;
        setUnderlineText((i4 | 1) == i4);
        int i10 = this.f23609b.f26519a;
        setStrikeThruText((i10 | 2) == i10);
    }
}
