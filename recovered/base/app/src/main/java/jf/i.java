package jf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f25034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f25035b;

    public i(d dVar, boolean z2) {
        this.f25034a = dVar;
        this.f25035b = z2;
    }

    public final int a(int i4) {
        if (this.f25035b) {
            return 0;
        }
        d dVar = d.f25020c;
        d dVar2 = this.f25034a;
        if (dVar2 == dVar) {
            return Math.min(i4, 120);
        }
        return dVar2 == d.f25019b ? Math.min(i4, 220) : i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f25034a == iVar.f25034a && this.f25035b == iVar.f25035b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25035b) + (this.f25034a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MotionPolicy(mode=");
        sb2.append(this.f25034a);
        sb2.append(", reducedMotion=");
        return l.c.o(sb2, this.f25035b, ')');
    }
}
