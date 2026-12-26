package uh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c[] f33634c = new c[1001];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33636b;

    public c(int i4, int i10) {
        this.f33635a = i4;
        this.f33636b = i10;
    }

    public static c a(int i4, int i10) {
        if (i4 != i10 || i4 < 0 || i4 > 1000) {
            return new c(i4, i10);
        }
        c[] cVarArr = f33634c;
        if (cVarArr[i4] == null) {
            cVarArr[i4] = new c(i4, i4);
        }
        return cVarArr[i4];
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof c)) {
            c cVar = (c) obj;
            if (this.f33635a == cVar.f33635a && this.f33636b == cVar.f33636b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((713 + this.f33635a) * 31) + this.f33636b;
    }

    public final String toString() {
        return this.f33635a + ".." + this.f33636b;
    }
}
