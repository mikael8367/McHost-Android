package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.be1;
import com.google.android.gms.internal.ads.qi;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i5 extends qi {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16506d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i5(byte[] bArr, int i4) {
        super(bArr, 5);
        this.f16506d = i4;
    }

    @Override // com.google.android.gms.internal.ads.qi
    public final be1 m(int i4, byte[] bArr) {
        switch (this.f16506d) {
            case 0:
                return new h5(bArr, i4, 0);
            default:
                return new h5(bArr, i4, 1);
        }
    }
}
