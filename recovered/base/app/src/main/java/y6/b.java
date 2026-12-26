package y6;

import af.x2;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import c1.f;
import cf.j5;
import cf.l3;
import d1.e;
import d1.s;
import kb.a2;
import kotlin.jvm.internal.m;
import l0.a1;
import l0.n1;
import l0.o0;
import l0.p;
import m2.l;
import s1.f0;
import s1.h0;
import vf.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends g1.b implements n1 {
    public final a1 C;
    public final a1 D;
    public final k E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f36519f;

    public b(Drawable drawable) {
        m.f(drawable, "drawable");
        this.f36519f = drawable;
        o0 o0Var = o0.f26392e;
        this.C = p.M(0, o0Var);
        Object obj = d.f36521a;
        this.D = p.M(new f((drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? f.f2955c : a2.a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight())), o0Var);
        this.E = j5.z(new f0(this, 21));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // l0.n1
    public final void a() {
        e();
    }

    @Override // g1.b
    public final boolean b(float f10) {
        this.f36519f.setAlpha(l3.n(x2.q(f10 * 255), 0, 255));
        return true;
    }

    @Override // g1.b
    public final void c(d1.m mVar) {
        this.f36519f.setColorFilter(mVar != null ? mVar.f19333a : null);
    }

    @Override // g1.b
    public final void d(l layoutDirection) {
        int i4;
        m.f(layoutDirection, "layoutDirection");
        int iOrdinal = layoutDirection.ordinal();
        if (iOrdinal != 0) {
            i4 = 1;
            if (iOrdinal != 1) {
                throw new bb.m(false);
            }
        } else {
            i4 = 0;
        }
        this.f36519f.setLayoutDirection(i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l0.n1
    public final void e() {
        Drawable drawable = this.f36519f;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l0.n1
    public final void g() {
        Drawable.Callback callback = (Drawable.Callback) this.E.getValue();
        Drawable drawable = this.f36519f;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // g1.b
    public final long h() {
        return ((f) this.D.getValue()).f2957a;
    }

    @Override // g1.b
    public final void i(h0 h0Var) {
        f1.b bVar = h0Var.f31833a;
        s sVarH = bVar.f21508b.h();
        ((Number) this.C.getValue()).intValue();
        int iQ = x2.q(f.d(bVar.f()));
        int iQ2 = x2.q(f.b(bVar.f()));
        Drawable drawable = this.f36519f;
        drawable.setBounds(0, 0, iQ, iQ2);
        try {
            sVarH.g();
            drawable.draw(e.a(sVarH));
        } finally {
            sVarH.q();
        }
    }
}
