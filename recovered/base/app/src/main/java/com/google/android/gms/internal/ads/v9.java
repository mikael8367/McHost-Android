package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f13832e;

    public v9(tv1 tv1Var) {
        this.f13832e = tv1Var;
    }

    public void a() {
        this.f13828a = false;
        this.f13830c = false;
    }

    public void b(int i4) {
        this.f13828a = 1 == ((this.f13828a ? 1 : 0) | i4);
        this.f13829b += i4;
    }

    public void c(int i4) {
        iz.N(!this.f13828a);
        boolean z2 = i4 == this.f13829b;
        this.f13828a = z2;
        if (z2) {
            this.f13831d = 3;
            this.f13830c = false;
        }
    }

    public void d(byte[] bArr, int i4, int i10) {
        if (this.f13828a) {
            int i11 = i10 - i4;
            byte[] bArr2 = (byte[]) this.f13832e;
            int length = bArr2.length;
            int i12 = this.f13831d + i11;
            if (length < i12) {
                this.f13832e = Arrays.copyOf(bArr2, i12 + i12);
            }
            System.arraycopy(bArr, i4, (byte[]) this.f13832e, this.f13831d, i11);
            this.f13831d += i11;
        }
    }

    public boolean e(int i4) {
        if (!this.f13828a) {
            return false;
        }
        this.f13831d -= i4;
        this.f13828a = false;
        this.f13830c = true;
        return true;
    }

    public v9(int i4) {
        this.f13829b = i4;
        byte[] bArr = new byte[131];
        this.f13832e = bArr;
        bArr[2] = 1;
    }
}
