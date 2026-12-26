package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i9 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f8951e = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f8955d;

    public final void a(byte[] bArr, int i4, int i10) {
        if (this.f8952a) {
            int i11 = i10 - i4;
            byte[] bArr2 = this.f8955d;
            int length = bArr2.length;
            int i12 = this.f8953b + i11;
            if (length < i12) {
                this.f8955d = Arrays.copyOf(bArr2, i12 + i12);
            }
            System.arraycopy(bArr, i4, this.f8955d, this.f8953b, i11);
            this.f8953b += i11;
        }
    }
}
