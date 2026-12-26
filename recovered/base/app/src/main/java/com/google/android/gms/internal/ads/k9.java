package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k9 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f9750f = {0, 0, 1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f9755e;

    public final void a(byte[] bArr, int i4, int i10) {
        if (this.f9751a) {
            int i11 = i10 - i4;
            byte[] bArr2 = this.f9755e;
            int length = bArr2.length;
            int i12 = this.f9753c + i11;
            if (length < i12) {
                this.f9755e = Arrays.copyOf(bArr2, i12 + i12);
            }
            System.arraycopy(bArr, i4, this.f9755e, this.f9753c, i11);
            this.f9753c += i11;
        }
    }
}
