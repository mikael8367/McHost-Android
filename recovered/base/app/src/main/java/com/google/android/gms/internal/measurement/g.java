package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0 f17202a = b0.f17060c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17203b;

    public g(String str) {
        this.f17203b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f17202a.equals(gVar.f17202a) && this.f17203b.equals(gVar.f17203b);
    }

    public final int hashCode() {
        return this.f17202a.hashCode() ^ this.f17203b.hashCode();
    }
}
