package a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i2.c f107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f109c;

    public o(i2.c cVar, int i4, int i10) {
        this.f107a = cVar;
        this.f108b = i4;
        this.f109c = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f107a.equals(oVar.f107a) && this.f108b == oVar.f108b && this.f109c == oVar.f109c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f109c) + com.google.android.recaptcha.internal.a.u(this.f108b, this.f107a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f107a);
        sb2.append(", startIndex=");
        sb2.append(this.f108b);
        sb2.append(", endIndex=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f109c, ')');
    }
}
