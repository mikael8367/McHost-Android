package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0.d f23923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0.d f23924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c0.d f23925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c0.d f23926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0.d f23927e;

    public a5(c0.d dVar, c0.d dVar2, c0.d dVar3, c0.d dVar4, c0.d dVar5) {
        this.f23923a = dVar;
        this.f23924b = dVar2;
        this.f23925c = dVar3;
        this.f23926d = dVar4;
        this.f23927e = dVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a5)) {
            return false;
        }
        a5 a5Var = (a5) obj;
        return kotlin.jvm.internal.m.a(this.f23923a, a5Var.f23923a) && kotlin.jvm.internal.m.a(this.f23924b, a5Var.f23924b) && kotlin.jvm.internal.m.a(this.f23925c, a5Var.f23925c) && kotlin.jvm.internal.m.a(this.f23926d, a5Var.f23926d) && kotlin.jvm.internal.m.a(this.f23927e, a5Var.f23927e);
    }

    public final int hashCode() {
        return this.f23927e.hashCode() + ((this.f23926d.hashCode() + ((this.f23925c.hashCode() + ((this.f23924b.hashCode() + (this.f23923a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f23923a + ", small=" + this.f23924b + ", medium=" + this.f23925c + ", large=" + this.f23926d + ", extraLarge=" + this.f23927e + ')';
    }
}
