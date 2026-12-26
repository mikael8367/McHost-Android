package ng;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends d implements Serializable {
    public int C;
    public int D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28472f;

    @Override // ng.d
    public final int a(int i4) {
        return ((-i4) >> 31) & (c() >>> (32 - i4));
    }

    @Override // ng.d
    public final int c() {
        int i4 = this.f28469c;
        int i10 = i4 ^ (i4 >>> 2);
        this.f28469c = this.f28470d;
        this.f28470d = this.f28471e;
        this.f28471e = this.f28472f;
        int i11 = this.C;
        this.f28472f = i11;
        int i12 = ((i10 ^ (i10 << 1)) ^ i11) ^ (i11 << 4);
        this.C = i12;
        int i13 = this.D + 362437;
        this.D = i13;
        return i12 + i13;
    }
}
