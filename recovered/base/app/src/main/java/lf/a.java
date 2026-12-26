package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f26647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26650d;

    public a(int i4, String str, boolean z2, boolean z8) {
        this.f26647a = z2;
        this.f26648b = str;
        this.f26649c = i4;
        this.f26650d = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f26647a == aVar.f26647a && kotlin.jvm.internal.m.a(this.f26648b, aVar.f26648b) && this.f26649c == aVar.f26649c && this.f26650d == aVar.f26650d;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f26647a) * 31;
        String str = this.f26648b;
        return Boolean.hashCode(this.f26650d) + com.google.android.recaptcha.internal.a.u(this.f26649c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BedrockJoin(enabled=");
        sb2.append(this.f26647a);
        sb2.append(", host=");
        sb2.append(this.f26648b);
        sb2.append(", port=");
        sb2.append(this.f26649c);
        sb2.append(", waitsForAd=");
        return l.c.o(sb2, this.f26650d, ')');
    }
}
