package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ce1 extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6861d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce1(byte[] bArr, int i4) {
        super(bArr, 3);
        this.f6861d = i4;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final be1 h(int i4, byte[] bArr) {
        switch (this.f6861d) {
            case 0:
                return new ae1(bArr, i4, 0);
            default:
                return new ae1(bArr, i4, 1);
        }
    }
}
