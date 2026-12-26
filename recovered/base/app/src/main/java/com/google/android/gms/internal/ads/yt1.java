package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f15380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f15381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f15383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f15384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15386g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f15388i;
    public final u50 j;

    public yt1() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f15388i = cryptoInfo;
        this.j = new u50(cryptoInfo);
    }

    public final void a(int i4) {
        if (i4 == 0) {
            return;
        }
        if (this.f15383d == null) {
            int[] iArr = new int[1];
            this.f15383d = iArr;
            this.f15388i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.f15383d;
        iArr2[0] = iArr2[0] + i4;
    }
}
