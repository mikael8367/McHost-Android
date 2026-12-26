package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kh implements bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bh f17397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17398b;

    public kh(bh bhVar, Object obj) {
        this.f17397a = bhVar;
        za.b(obj, "log site qualifier");
        this.f17398b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kh)) {
            return false;
        }
        kh khVar = (kh) obj;
        return this.f17397a.equals(khVar.f17397a) && this.f17398b.equals(khVar.f17398b);
    }

    public final int hashCode() {
        return this.f17397a.hashCode() ^ this.f17398b.hashCode();
    }

    public final String toString() {
        String string = this.f17397a.toString();
        int length = string.length();
        String string2 = this.f17398b.toString();
        StringBuilder sb2 = new StringBuilder(length + 47 + string2.length() + 3);
        a4.a.u(sb2, "SpecializedLogSiteKey{ delegate='", string, "', qualifier='", string2);
        sb2.append("' }");
        return sb2.toString();
    }
}
