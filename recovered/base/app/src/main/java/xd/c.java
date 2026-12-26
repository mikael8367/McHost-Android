package xd;

import id.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f35920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o[] f35921c;

    public c(int i4, int i10, int i11, int i12, int[] iArr) {
        this.f35919a = i4;
        this.f35920b = iArr;
        float f10 = i12;
        this.f35921c = new o[]{new o(i10, f10), new o(i11, f10)};
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c) && this.f35919a == ((c) obj).f35919a;
    }

    public final int hashCode() {
        return this.f35919a;
    }
}
