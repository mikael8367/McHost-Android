package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q20 f12593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tp0 f12594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jp0 f12595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g90 f12596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d70 f12597f;

    public /* synthetic */ s20(q20 q20Var, int i4) {
        this.f12592a = i4;
        this.f12593b = q20Var;
    }

    public t20 a() {
        nn1.d(this.f12596e, g90.class);
        nn1.d(this.f12597f, d70.class);
        return new t20(this.f12593b, new o90(15), this.f12596e, this.f12597f, new wy0(29), this.f12594c, this.f12595d);
    }

    public b30 b() {
        nn1.d(this.f12596e, g90.class);
        nn1.d(this.f12597f, d70.class);
        return new b30(this.f12593b, new o90(15), this.f12596e, this.f12597f, new wy0(29), this.f12594c, this.f12595d);
    }

    public final /* bridge */ Object c() {
        switch (this.f12592a) {
            case 0:
                return a();
            default:
                return b();
        }
    }
}
