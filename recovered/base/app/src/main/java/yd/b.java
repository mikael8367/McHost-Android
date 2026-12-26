package yd;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f36583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36584b;

    public b(int i4, ArrayList arrayList) {
        this.f36583a = new ArrayList(arrayList);
        this.f36584b = i4;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && this.f36583a.equals(((b) obj).f36583a);
    }

    public final int hashCode() {
        return this.f36583a.hashCode() ^ Boolean.FALSE.hashCode();
    }

    public final String toString() {
        return "{ " + this.f36583a + " }";
    }
}
