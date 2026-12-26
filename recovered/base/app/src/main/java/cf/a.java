package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f3177c;

    public a(String algorithm, String value, boolean z2) {
        kotlin.jvm.internal.m.f(algorithm, "algorithm");
        kotlin.jvm.internal.m.f(value, "value");
        this.f3175a = algorithm;
        this.f3176b = value;
        this.f3177c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.m.a(this.f3175a, aVar.f3175a) && kotlin.jvm.internal.m.a(this.f3176b, aVar.f3176b) && this.f3177c == aVar.f3177c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3177c) + com.google.android.recaptcha.internal.a.d(this.f3175a.hashCode() * 31, 31, this.f3176b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ArchiveHash(algorithm=");
        sb2.append(this.f3175a);
        sb2.append(", value=");
        sb2.append(this.f3176b);
        sb2.append(", publisherProvided=");
        return l.c.o(sb2, this.f3177c, ')');
    }
}
