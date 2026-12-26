package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import s.f0;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p4 implements z2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f16715d = new byte[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set f16716e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l3 f16718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z2 f16719c;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        f16716e = Collections.unmodifiableSet(hashSet);
    }

    public p4(wd wdVar, z2 z2Var) {
        if (!f16716e.contains(wdVar.B())) {
            throw new IllegalArgumentException(f0.o("Unsupported DEK key type: ", wdVar.B(), ". Only Tink AEAD key types are supported."));
        }
        this.f16717a = wdVar.B();
        vd vdVarT = wd.t(wdVar);
        vdVarT.j(4);
        this.f16718b = b8.n(((wd) vdVarT.d()).c());
        this.f16719c = z2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i4 = byteBufferWrap.getInt();
            if (i4 <= 0 || i4 > 4096 || i4 > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i4];
            byteBufferWrap.get(bArr3, 0, i4);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrA = this.f16719c.a(bArr3, f16715d);
            String str = this.f16717a;
            i1 i1Var = f1.f16410b;
            return ((z2) h8.f16478b.a(((w8) g8.f16459b.f16460a.get()).c(d.t(str, f1.f(bArrA, 0, bArrA.length), e3.C, m3.f16644e, null)), z2.class)).a(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z2
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        g3 g3VarA = d8.f16325b.a(this.f16718b, null);
        byte[] bArrB = this.f16719c.b(((f1) ((w8) g8.f16459b.f16460a.get()).b(g3VarA).f34991c).n(), f16715d);
        if (bArrB.length > 4096) {
            throw new GeneralSecurityException("length of encrypted DEK too large");
        }
        byte[] bArrB2 = ((z2) h8.f16478b.a(g3VarA, z2.class)).b(bArr, bArr2);
        return ByteBuffer.allocate(bArrB.length + 4 + bArrB2.length).putInt(bArrB.length).put(bArrB).put(bArrB2).array();
    }
}
