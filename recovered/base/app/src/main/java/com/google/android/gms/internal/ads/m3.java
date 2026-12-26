package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f10447a = new byte[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f10450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10453g;

    public final void a(q2 q2Var) {
        if (this.f10448b) {
            return;
        }
        byte[] bArr = this.f10447a;
        q2Var.i(bArr, 0, 10);
        q2Var.zzl();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
            this.f10448b = true;
        }
    }

    public final void b(l3 l3Var, long j, int i4, int i10, int i11, j3 j3Var) {
        iz.P("TrueHD chunk samples must be contiguous in the sample queue.", this.f10453g <= i10 + i11);
        if (this.f10448b) {
            int i12 = this.f10449c;
            int i13 = i12 + 1;
            this.f10449c = i13;
            if (i12 == 0) {
                this.f10450d = j;
                this.f10451e = i4;
                this.f10452f = 0;
            }
            this.f10452f += i10;
            this.f10453g = i11;
            if (i13 >= 16) {
                c(l3Var, j3Var);
            }
        }
    }

    public final void c(l3 l3Var, j3 j3Var) {
        if (this.f10449c > 0) {
            l3Var.e(this.f10450d, this.f10451e, this.f10452f, this.f10453g, j3Var);
            this.f10449c = 0;
        }
    }
}
