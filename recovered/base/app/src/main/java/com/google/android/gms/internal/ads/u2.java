package com.google.android.gms.internal.ads;

import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13424i;
    public final long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final zu f13425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d8 f13426l;

    public u2(int i4, int i10, int i11, int i12, int i13, int i14, int i15, long j, zu zuVar, d8 d8Var) {
        this.f13416a = i4;
        this.f13417b = i10;
        this.f13418c = i11;
        this.f13419d = i12;
        this.f13420e = i13;
        this.f13421f = c(i13);
        this.f13422g = i14;
        this.f13423h = i15;
        this.f13424i = d(i15);
        this.j = j;
        this.f13425k = zuVar;
        this.f13426l = d8Var;
    }

    public static int c(int i4) {
        switch (i4) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public static int d(int i4) {
        if (i4 == 8) {
            return 1;
        }
        if (i4 == 12) {
            return 2;
        }
        if (i4 == 16) {
            return 4;
        }
        if (i4 == 20) {
            return 5;
        }
        if (i4 != 24) {
            return i4 != 32 ? -1 : 7;
        }
        return 6;
    }

    public final long a() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.f13420e);
    }

    public final jy1 b(byte[] bArr, d8 d8Var) {
        bArr[4] = -128;
        d8 d8Var2 = this.f13426l;
        if (d8Var2 != null) {
            d8Var = d8Var2.b(d8Var);
        }
        nx1 nx1Var = new nx1();
        nx1Var.e("audio/flac");
        int i4 = this.f13419d;
        if (i4 <= 0) {
            i4 = -1;
        }
        nx1Var.f11038o = i4;
        nx1Var.G = this.f13422g;
        nx1Var.I = this.f13420e;
        nx1Var.J = zr0.b(this.f13423h, ByteOrder.LITTLE_ENDIAN);
        nx1Var.f11040q = Collections.singletonList(bArr);
        nx1Var.f11034k = d8Var;
        return new jy1(nx1Var);
    }

    public u2(byte[] bArr, int i4) {
        gl0 gl0Var = new gl0(bArr, bArr.length);
        gl0Var.d(i4 * 8);
        this.f13416a = gl0Var.h(16);
        this.f13417b = gl0Var.h(16);
        this.f13418c = gl0Var.h(24);
        this.f13419d = gl0Var.h(24);
        int iH = gl0Var.h(20);
        this.f13420e = iH;
        this.f13421f = c(iH);
        this.f13422g = gl0Var.h(3) + 1;
        int iH2 = gl0Var.h(5) + 1;
        this.f13423h = iH2;
        this.f13424i = d(iH2);
        this.j = gl0Var.i(36);
        this.f13425k = null;
        this.f13426l = null;
    }
}
