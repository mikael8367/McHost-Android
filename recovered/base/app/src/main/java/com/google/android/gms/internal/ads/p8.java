package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p8 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f11555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f11558i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11551b = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11552c = -9223372036854775807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f11550a = new int[4];
    public int j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11559k = -1;

    public final void a(gl0 gl0Var, boolean z2, Rect rect, int[] iArr) {
        int i4;
        int i10;
        int i11 = !z2 ? 1 : 0;
        int iWidth = rect.width();
        int i12 = i11 * iWidth;
        int iHeight = rect.height();
        while (true) {
            int i13 = 0;
            do {
                int i14 = 1;
                int iH = 0;
                while (true) {
                    if (iH >= i14 || i14 > 64) {
                        i4 = iH & 3;
                        if (iH >= 4) {
                            i10 = iH >> 2;
                            break;
                        } else {
                            i10 = iWidth;
                            break;
                        }
                    }
                    if (gl0Var.b() < 4) {
                        i4 = -1;
                        i10 = 0;
                        break;
                    } else {
                        iH = (iH << 4) | gl0Var.h(4);
                        i14 <<= 2;
                    }
                }
                int iMin = Math.min(i10, iWidth - i13);
                if (iMin > 0) {
                    int i15 = i12 + iMin;
                    Arrays.fill(iArr, i12, i15, this.f11550a[i4]);
                    i13 += iMin;
                    i12 = i15;
                }
            } while (i13 < iWidth);
            i11 += 2;
            if (i11 >= iHeight) {
                return;
            }
            i12 = i11 * iWidth;
            gl0Var.k();
        }
    }
}
