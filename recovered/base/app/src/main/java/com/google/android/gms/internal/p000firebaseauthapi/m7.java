package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.spec.EncodedKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m7 extends EncodedKeySpec {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16652a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m7(byte[] bArr, int i4) {
        super(bArr);
        this.f16652a = i4;
    }

    @Override // java.security.spec.EncodedKeySpec
    public final String getFormat() {
        switch (this.f16652a) {
        }
        return "raw";
    }
}
