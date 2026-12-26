package androidx.compose.foundation;

import d1.b0;
import d1.m0;
import d1.q;
import d1.u;
import kotlin.jvm.internal.m;
import s.f0;
import s1.s0;
import u.i;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class BackgroundElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f1089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m0 f1091d;

    public BackgroundElement(long j, b0 b0Var, m0 m0Var, int i4) {
        j = (i4 & 1) != 0 ? u.f19349g : j;
        b0Var = (i4 & 2) != 0 ? null : b0Var;
        this.f1088a = j;
        this.f1089b = b0Var;
        this.f1090c = 1.0f;
        this.f1091d = m0Var;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && u.d(this.f1088a, backgroundElement.f1088a) && m.a(this.f1089b, backgroundElement.f1089b) && this.f1090c == backgroundElement.f1090c && m.a(this.f1091d, backgroundElement.f1091d);
    }

    @Override // s1.s0
    public final n f() {
        i iVar = new i();
        iVar.J = this.f1088a;
        iVar.K = this.f1089b;
        iVar.L = this.f1090c;
        iVar.M = this.f1091d;
        return iVar;
    }

    @Override // s1.s0
    public final int hashCode() {
        int i4 = u.f19350h;
        int iHashCode = Long.hashCode(this.f1088a) * 31;
        q qVar = this.f1089b;
        return this.f1091d.hashCode() + f0.d(this.f1090c, (iHashCode + (qVar != null ? qVar.hashCode() : 0)) * 31, 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        i iVar = (i) nVar;
        iVar.J = this.f1088a;
        iVar.K = this.f1089b;
        iVar.L = this.f1090c;
        iVar.M = this.f1091d;
    }
}
