package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c1 {
    protected transient int zza;

    public final i1 a() {
        try {
            int iB = ((u1) this).b(null);
            i1 i1Var = f1.f16410b;
            byte[] bArr = new byte[iB];
            l1 l1Var = new l1(bArr, iB);
            ((u1) this).k(l1Var);
            if (l1Var.v() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (l1Var.v() >= 0) {
                return new i1(bArr);
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e10) {
            throw new RuntimeException(f0.o("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    public abstract int b(l2 l2Var);

    public final byte[] c() {
        try {
            int iB = ((u1) this).b(null);
            byte[] bArr = new byte[iB];
            l1 l1Var = new l1(bArr, iB);
            ((u1) this).k(l1Var);
            if (l1Var.v() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (l1Var.v() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e10) {
            throw new RuntimeException(f0.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e10);
        }
    }
}
