package com.google.protobuf;

import com.google.android.gms.internal.ads.hq1;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v3 extends InputStream {
    public final /* synthetic */ w3 C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public hq1 f18598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public s f18599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18603f;

    public v3(w3 w3Var) {
        this.C = w3Var;
        hq1 hq1Var = new hq1(w3Var);
        this.f18598a = hq1Var;
        s sVarA = hq1Var.a();
        this.f18599b = sVarA;
        this.f18600c = sVarA.size();
        this.f18601d = 0;
        this.f18602e = 0;
    }

    public final int I(byte[] bArr, int i4, int i10) {
        int i11 = i10;
        while (i11 > 0) {
            k();
            if (this.f18599b == null) {
                break;
            }
            int iMin = Math.min(this.f18600c - this.f18601d, i11);
            if (bArr != null) {
                this.f18599b.copyTo(bArr, this.f18601d, i4, iMin);
                i4 += iMin;
            }
            this.f18601d += iMin;
            i11 -= iMin;
        }
        return i10 - i11;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.C.f18618a - (this.f18602e + this.f18601d);
    }

    public final void k() {
        if (this.f18599b != null) {
            int i4 = this.f18601d;
            int i10 = this.f18600c;
            if (i4 == i10) {
                this.f18602e += i10;
                this.f18601d = 0;
                if (!this.f18598a.hasNext()) {
                    this.f18599b = null;
                    this.f18600c = 0;
                } else {
                    s sVarA = this.f18598a.a();
                    this.f18599b = sVarA;
                    this.f18600c = sVarA.size();
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i4) {
        this.f18603f = this.f18602e + this.f18601d;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) {
        bArr.getClass();
        if (i4 < 0 || i10 < 0 || i10 > bArr.length - i4) {
            throw new IndexOutOfBoundsException();
        }
        int I = I(bArr, i4, i10);
        if (I != 0) {
            return I;
        }
        if (i10 <= 0) {
            if (this.C.f18618a - (this.f18602e + this.f18601d) != 0) {
                return I;
            }
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        hq1 hq1Var = new hq1(this.C);
        this.f18598a = hq1Var;
        s sVarA = hq1Var.a();
        this.f18599b = sVarA;
        this.f18600c = sVarA.size();
        this.f18601d = 0;
        this.f18602e = 0;
        I(null, 0, this.f18603f);
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        if (j < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (j > 2147483647L) {
            j = 2147483647L;
        }
        return I(null, 0, (int) j);
    }

    @Override // java.io.InputStream
    public final int read() {
        k();
        s sVar = this.f18599b;
        if (sVar == null) {
            return -1;
        }
        int i4 = this.f18601d;
        this.f18601d = i4 + 1;
        return sVar.byteAt(i4) & 255;
    }
}
