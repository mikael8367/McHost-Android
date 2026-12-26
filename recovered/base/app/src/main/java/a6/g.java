package a6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f193c;

    public g(String workSpecId, int i4, int i10) {
        kotlin.jvm.internal.m.f(workSpecId, "workSpecId");
        this.f191a = workSpecId;
        this.f192b = i4;
        this.f193c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return kotlin.jvm.internal.m.a(this.f191a, gVar.f191a) && this.f192b == gVar.f192b && this.f193c == gVar.f193c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f193c) + com.google.android.recaptcha.internal.a.u(this.f192b, this.f191a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f191a);
        sb2.append(", generation=");
        sb2.append(this.f192b);
        sb2.append(", systemId=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f193c, ')');
    }
}
