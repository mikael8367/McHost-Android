package com.google.android.gms.internal.ads;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class po1 extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f11723f = new byte[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11726c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11728e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11724a = 128;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f11725b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f11727d = new byte[128];

    public final void I(int i4) {
        this.f11725b.add(new oo1(this.f11727d));
        int length = this.f11726c + this.f11727d.length;
        this.f11726c = length;
        this.f11727d = new byte[Math.max(this.f11724a, Math.max(i4, length >>> 1))];
        this.f11728e = 0;
    }

    public final synchronized qo1 k() {
        try {
            int i4 = this.f11728e;
            byte[] bArr = this.f11727d;
            if (i4 >= bArr.length) {
                this.f11725b.add(new oo1(this.f11727d));
                this.f11727d = f11723f;
            } else if (i4 > 0) {
                this.f11725b.add(new oo1(Arrays.copyOf(bArr, i4)));
            }
            this.f11726c += this.f11728e;
            this.f11728e = 0;
        } catch (Throwable th2) {
            throw th2;
        }
        return qo1.v(this.f11725b);
    }

    public final String toString() {
        int i4;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i4 = this.f11726c + this.f11728e;
        }
        return hc.t(i4, "<ByteString.Output@", hexString, " size=", ">");
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i4) {
        try {
            if (this.f11728e == this.f11727d.length) {
                I(1);
            }
            byte[] bArr = this.f11727d;
            int i10 = this.f11728e;
            this.f11728e = i10 + 1;
            bArr[i10] = (byte) i4;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i4, int i10) {
        byte[] bArr2 = this.f11727d;
        int length = bArr2.length;
        int i11 = this.f11728e;
        int i12 = length - i11;
        if (i10 <= i12) {
            System.arraycopy(bArr, i4, bArr2, i11, i10);
            this.f11728e += i10;
            return;
        }
        System.arraycopy(bArr, i4, bArr2, i11, i12);
        int i13 = i10 - i12;
        I(i13);
        System.arraycopy(bArr, i4 + i12, this.f11727d, 0, i13);
        this.f11728e = i13;
    }
}
