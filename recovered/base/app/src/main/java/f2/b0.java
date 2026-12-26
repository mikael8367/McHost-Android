package f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f21526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f21527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f21530e;

    public b0(i iVar, s sVar, int i4, int i10, Object obj) {
        this.f21526a = iVar;
        this.f21527b = sVar;
        this.f21528c = i4;
        this.f21529d = i10;
        this.f21530e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return kotlin.jvm.internal.m.a(this.f21526a, b0Var.f21526a) && kotlin.jvm.internal.m.a(this.f21527b, b0Var.f21527b) && this.f21528c == b0Var.f21528c && this.f21529d == b0Var.f21529d && kotlin.jvm.internal.m.a(this.f21530e, b0Var.f21530e);
    }

    public final int hashCode() {
        i iVar = this.f21526a;
        int iU = com.google.android.recaptcha.internal.a.u(this.f21529d, com.google.android.recaptcha.internal.a.u(this.f21528c, (((iVar == null ? 0 : iVar.hashCode()) * 31) + this.f21527b.f21566a) * 31, 31), 31);
        Object obj = this.f21530e;
        return iU + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f21526a);
        sb2.append(", fontWeight=");
        sb2.append(this.f21527b);
        sb2.append(", fontStyle=");
        String str2 = "Invalid";
        int i4 = this.f21528c;
        if (i4 == 0) {
            str = "Normal";
        } else {
            str = i4 == 1 ? "Italic" : "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", fontSynthesis=");
        int i10 = this.f21529d;
        if (i10 == 0) {
            str2 = "None";
        } else if (i10 == 1) {
            str2 = "All";
        } else if (i10 == 2) {
            str2 = "Weight";
        } else if (i10 == 3) {
            str2 = "Style";
        }
        sb2.append((Object) str2);
        sb2.append(", resourceLoaderCacheKey=");
        sb2.append(this.f21530e);
        sb2.append(')');
        return sb2.toString();
    }
}
