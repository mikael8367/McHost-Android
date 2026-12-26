package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f10468a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f10469b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t5 f10470c = new t5(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public vf f10471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f10474g;

    public final long a(q2 q2Var, int i4) {
        byte[] bArr = this.f10468a;
        q2Var.d(bArr, 0, i4);
        long j = 0;
        for (int i10 = 0; i10 < i4; i10++) {
            j = (j << 8) | ((long) (bArr[i10] & 255));
        }
        return j;
    }
}
