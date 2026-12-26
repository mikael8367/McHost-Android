package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4207c;

    public l4(String str, String str2, String str3) {
        this.f4205a = str;
        this.f4206b = str2;
        this.f4207c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4)) {
            return false;
        }
        l4 l4Var = (l4) obj;
        return kotlin.jvm.internal.m.a(this.f4205a, l4Var.f4205a) && kotlin.jvm.internal.m.a(this.f4206b, l4Var.f4206b) && kotlin.jvm.internal.m.a(this.f4207c, l4Var.f4207c);
    }

    public final int hashCode() {
        return this.f4207c.hashCode() + com.google.android.recaptcha.internal.a.d(this.f4205a.hashCode() * 31, 31, this.f4206b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PaperclipPatchEntry(location=");
        sb2.append(this.f4205a);
        sb2.append(", outputHash=");
        sb2.append(this.f4206b);
        sb2.append(", outputPath=");
        return l.c.m(sb2, this.f4207c, ')');
    }
}
