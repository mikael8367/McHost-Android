package androidx.compose.foundation;

import kotlin.jvm.internal.m;
import s.f0;
import s1.s0;
import u.r;
import u.t;
import u.u;
import w.k;
import x0.n;
import y1.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class ClickableElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f1095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f1098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.a f1099e;

    public ClickableElement(k kVar, boolean z2, String str, g gVar, kg.a aVar) {
        this.f1095a = kVar;
        this.f1096b = z2;
        this.f1097c = str;
        this.f1098d = gVar;
        this.f1099e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        return m.a(this.f1095a, clickableElement.f1095a) && this.f1096b == clickableElement.f1096b && m.a(this.f1097c, clickableElement.f1097c) && m.a(this.f1098d, clickableElement.f1098d) && m.a(this.f1099e, clickableElement.f1099e);
    }

    @Override // s1.s0
    public final n f() {
        return new r(this.f1095a, this.f1096b, this.f1097c, this.f1098d, this.f1099e);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iF = f0.f(this.f1095a.hashCode() * 31, 31, this.f1096b);
        String str = this.f1097c;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        g gVar = this.f1098d;
        return this.f1099e.hashCode() + ((iHashCode + (gVar != null ? Integer.hashCode(gVar.f36394a) : 0)) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        r rVar = (r) nVar;
        k kVar = rVar.L;
        k kVar2 = this.f1095a;
        if (!m.a(kVar, kVar2)) {
            rVar.A0();
            rVar.L = kVar2;
        }
        boolean z2 = rVar.M;
        boolean z8 = this.f1096b;
        if (z2 != z8) {
            if (!z8) {
                rVar.A0();
            }
            rVar.M = z8;
        }
        kg.a aVar = this.f1099e;
        rVar.N = aVar;
        u uVar = rVar.P;
        uVar.J = z8;
        uVar.K = this.f1097c;
        uVar.L = this.f1098d;
        uVar.M = aVar;
        t tVar = rVar.Q;
        tVar.L = z8;
        tVar.N = aVar;
        tVar.M = kVar2;
    }
}
