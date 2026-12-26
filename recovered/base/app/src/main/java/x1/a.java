package x1;

import h1.f;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f35307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35308b;

    public a(f fVar, int i4) {
        this.f35307a = fVar;
        this.f35308b = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return m.a(this.f35307a, aVar.f35307a) && this.f35308b == aVar.f35308b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f35308b) + (this.f35307a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImageVectorEntry(imageVector=");
        sb2.append(this.f35307a);
        sb2.append(", configFlags=");
        return com.google.android.recaptcha.internal.a.n(sb2, this.f35308b, ')');
    }
}
