package androidx.compose.foundation.text.modifiers;

import a2.b0;
import a2.g;
import com.google.android.recaptcha.internal.a;
import f2.h;
import java.util.List;
import kg.c;
import kotlin.jvm.internal.m;
import s.f0;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class TextAnnotatedStringElement extends s0 {
    public final int C;
    public final int D;
    public final List E;
    public final c F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f1165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f1166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f1167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f1168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1170f;

    public TextAnnotatedStringElement(g gVar, b0 b0Var, h hVar, c cVar, int i4, boolean z2, int i10, int i11, List list, c cVar2) {
        this.f1165a = gVar;
        this.f1166b = b0Var;
        this.f1167c = hVar;
        this.f1168d = cVar;
        this.f1169e = i4;
        this.f1170f = z2;
        this.C = i10;
        this.D = i11;
        this.E = list;
        this.F = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return m.a(this.f1165a, textAnnotatedStringElement.f1165a) && m.a(this.f1166b, textAnnotatedStringElement.f1166b) && m.a(this.E, textAnnotatedStringElement.E) && m.a(this.f1167c, textAnnotatedStringElement.f1167c) && m.a(this.f1168d, textAnnotatedStringElement.f1168d) && this.f1169e == textAnnotatedStringElement.f1169e && this.f1170f == textAnnotatedStringElement.f1170f && this.C == textAnnotatedStringElement.C && this.D == textAnnotatedStringElement.D && m.a(this.F, textAnnotatedStringElement.F);
    }

    @Override // s1.s0
    public final n f() {
        return new e0.m(this.f1165a, this.f1166b, this.f1167c, this.f1168d, this.f1169e, this.f1170f, this.C, this.D, this.E, this.F, null);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iHashCode = (this.f1167c.hashCode() + ((this.f1166b.hashCode() + (this.f1165a.hashCode() * 31)) * 31)) * 31;
        c cVar = this.f1168d;
        int iF = (((f0.f(a.u(this.f1169e, (iHashCode + (cVar != null ? cVar.hashCode() : 0)) * 31, 31), 31, this.f1170f) + this.C) * 31) + this.D) * 31;
        List list = this.E;
        int iHashCode2 = (iF + (list != null ? list.hashCode() : 0)) * 31;
        c cVar2 = this.F;
        return (iHashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 961;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    @Override // s1.s0
    public final void m(n nVar) {
        boolean z2;
        g gVar;
        g gVar2;
        boolean z8;
        e0.m mVar = (e0.m) nVar;
        b0 b0Var = mVar.K;
        b0 b0Var2 = this.f1166b;
        if (b0Var2 != b0Var) {
            if (!b0Var2.f61a.b(b0Var.f61a)) {
                z2 = true;
            }
            gVar = mVar.J;
            gVar2 = this.f1165a;
            if (m.a(gVar, gVar2)) {
                z8 = false;
            } else {
                mVar.J = gVar2;
                mVar.X.setValue(null);
                z8 = true;
            }
            mVar.z0(z2, z8, mVar.E0(this.f1166b, this.E, this.D, this.C, this.f1170f, this.f1167c, this.f1169e), mVar.D0(this.f1168d, this.F, null));
        }
        b0Var2.getClass();
        z2 = false;
        gVar = mVar.J;
        gVar2 = this.f1165a;
        if (m.a(gVar, gVar2)) {
            z8 = false;
        } else {
            mVar.J = gVar2;
            mVar.X.setValue(null);
            z8 = true;
        }
        mVar.z0(z2, z8, mVar.E0(this.f1166b, this.E, this.D, this.C, this.f1170f, this.f1167c, this.f1169e), mVar.D0(this.f1168d, this.F, null));
    }
}
