package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class in1 extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9108b;

    public /* synthetic */ in1(Object obj, int i4) {
        this.f9107a = i4;
        this.f9108b = obj;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f9107a) {
            case 0:
                try {
                    dn1 dn1Var = dn1.f7341c;
                    wc wcVar = (wc) this.f9108b;
                    Mac mac = (Mac) dn1Var.f7346a.zza((String) wcVar.f14161c);
                    mac.init((SecretKeySpec) wcVar.f14162d);
                    return mac;
                } catch (GeneralSecurityException e10) {
                    throw new IllegalStateException(e10);
                }
            default:
                com.google.android.gms.internal.p000firebaseauthapi.a aVar = (com.google.android.gms.internal.p000firebaseauthapi.a) this.f9108b;
                try {
                    com.google.android.gms.internal.p000firebaseauthapi.uf ufVar = com.google.android.gms.internal.p000firebaseauthapi.uf.f16881c;
                    Mac mac2 = (Mac) ufVar.f16885a.a(aVar.f16177b);
                    mac2.init(aVar.f16178c);
                    return mac2;
                } catch (GeneralSecurityException e11) {
                    throw new IllegalStateException(e11);
                }
        }
    }
}
