package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bn0 f7155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bn0 f7156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7158i;

    public d6(bn0 bn0Var, bn0 bn0Var2, boolean z2) throws ra {
        this.f7156g = bn0Var;
        this.f7155f = bn0Var2;
        this.f7154e = z2;
        bn0Var2.E(12);
        this.f7150a = bn0Var2.h();
        bn0Var.E(12);
        this.f7158i = bn0Var.h();
        tt.l("first_chunk must be 1", bn0Var.b() == 1);
        this.f7151b = -1;
    }

    public final boolean a() {
        int i4 = this.f7151b + 1;
        this.f7151b = i4;
        if (i4 == this.f7150a) {
            return false;
        }
        boolean z2 = this.f7154e;
        bn0 bn0Var = this.f7155f;
        this.f7153d = z2 ? bn0Var.j() : bn0Var.P();
        if (this.f7151b == this.f7157h) {
            bn0 bn0Var2 = this.f7156g;
            this.f7152c = bn0Var2.h();
            bn0Var2.G(4);
            int i10 = this.f7158i - 1;
            this.f7158i = i10;
            this.f7157h = i10 > 0 ? (-1) + bn0Var2.h() : -1;
        }
        return true;
    }
}
