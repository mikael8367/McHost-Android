package t;

import com.google.android.gms.internal.ads.sz1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f32322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32324c;

    public a0(s sVar, int i4, long j) {
        this.f32322a = sVar;
        this.f32323b = i4;
        this.f32324c = j;
    }

    @Override // t.h
    public final e1 a(c1 c1Var) {
        return new sz1(this.f32322a.a(c1Var), this.f32323b, this.f32324c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return a0Var.f32322a.equals(this.f32322a) && a0Var.f32323b == this.f32323b && a0Var.f32324c == this.f32324c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f32324c) + ((f.d(this.f32323b) + (this.f32322a.hashCode() * 31)) * 31);
    }
}
