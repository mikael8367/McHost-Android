package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f10611b;

    public mh0(int i4) {
        this.f10611b = new long[i4];
    }

    public void a(long j) {
        int i4 = this.f10610a;
        for (int i10 = 0; i10 < i4; i10++) {
            if (this.f10611b[i10] == j) {
                return;
            }
        }
        int i11 = this.f10610a;
        long[] jArr = this.f10611b;
        if (i11 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i11 + 1, jArr.length * 2));
            kotlin.jvm.internal.m.e(jArrCopyOf, "copyOf(this, newSize)");
            this.f10611b = jArrCopyOf;
        }
        this.f10611b[i11] = j;
        if (i11 >= this.f10610a) {
            this.f10610a = i11 + 1;
        }
    }

    public void b(int i4) {
        int i10 = this.f10610a;
        if (i4 < i10) {
            int i11 = i10 - 1;
            while (i4 < i11) {
                long[] jArr = this.f10611b;
                int i12 = i4 + 1;
                jArr[i4] = jArr[i12];
                i4 = i12;
            }
            this.f10610a--;
        }
    }

    public void c() {
        int i4 = this.f10610a;
        long[] jArr = this.f10611b;
        if (i4 == jArr.length) {
            this.f10611b = Arrays.copyOf(jArr, i4 + i4);
        }
        long[] jArr2 = this.f10611b;
        int i10 = this.f10610a;
        this.f10610a = i10 + 1;
        jArr2[i10] = 0;
    }

    public void d(long[] jArr) {
        int i4 = this.f10610a;
        int length = jArr.length;
        int i10 = i4 + length;
        long[] jArr2 = this.f10611b;
        int length2 = jArr2.length;
        if (i10 > length2) {
            this.f10611b = Arrays.copyOf(jArr2, Math.max(length2 + length2, i10));
        }
        System.arraycopy(jArr, 0, this.f10611b, this.f10610a, length);
        this.f10610a = i10;
    }

    public long e(int i4) {
        if (i4 >= 0 && i4 < this.f10610a) {
            return this.f10611b[i4];
        }
        int i10 = this.f10610a;
        throw new IndexOutOfBoundsException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 24 + String.valueOf(i10).length()), "Invalid index ", i4, ", size is ", i10));
    }
}
