package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kg.c f5296e;

    public xf(String str, String str2, String str3, int i4, kg.c cVar) {
        this.f5292a = str;
        this.f5293b = str2;
        this.f5294c = str3;
        this.f5295d = i4;
        this.f5296e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf)) {
            return false;
        }
        xf xfVar = (xf) obj;
        return this.f5292a.equals(xfVar.f5292a) && this.f5293b.equals(xfVar.f5293b) && this.f5294c.equals(xfVar.f5294c) && this.f5295d == xfVar.f5295d && this.f5296e.equals(xfVar.f5296e);
    }

    public final int hashCode() {
        return this.f5296e.hashCode() + com.google.android.recaptcha.internal.a.u(this.f5295d, com.google.android.recaptcha.internal.a.d(com.google.android.recaptcha.internal.a.d(this.f5292a.hashCode() * 31, 31, this.f5293b), 31, this.f5294c), 31);
    }

    public final String toString() {
        return "Patch(path=" + this.f5292a + ", originalClassHash=" + this.f5293b + ", patchHash=" + this.f5294c + ", patchBytes=" + this.f5295d + ", transform=" + this.f5296e + ')';
    }
}
