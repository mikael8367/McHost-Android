package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f32344c;

    public b1(int i4, t tVar, int i10) {
        this((i10 & 1) != 0 ? 300 : i4, 0, (i10 & 4) != 0 ? v.f32461a : tVar);
    }

    @Override // t.h
    public final e1 a(c1 c1Var) {
        return new com.google.android.gms.internal.consent_sdk.a(this.f32342a, this.f32343b, this.f32344c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b1) {
            b1 b1Var = (b1) obj;
            if (b1Var.f32342a == this.f32342a && b1Var.f32343b == this.f32343b && kotlin.jvm.internal.m.a(b1Var.f32344c, this.f32344c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f32344c.hashCode() + (this.f32342a * 31)) * 31) + this.f32343b;
    }

    @Override // t.s, t.h
    public final f1 a(c1 c1Var) {
        return new com.google.android.gms.internal.consent_sdk.a(this.f32342a, this.f32343b, this.f32344c);
    }

    public b1(int i4, int i10, t tVar) {
        this.f32342a = i4;
        this.f32343b = i10;
        this.f32344c = tVar;
    }
}
