package com.google.android.gms.internal.ads;

import android.os.HandlerThread;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wc implements ah1, nc0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f14160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f14161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f14162d;

    public wc(rc rcVar, int i4, kc kcVar) {
        this.f14160b = rcVar;
        this.f14159a = i4;
        this.f14161c = kcVar;
    }

    public static final void i(long j) throws uc {
        long[] jArr = {141540322, 456640674, 1141397064, 993500330, 1614820873, 3337980909L, 410218731, 1716462158, 477127367};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        if (j % (((((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - j15) + jArr[6]) ^ (jArr[7] % 477127367)) != 0) {
            throw new uc();
        }
    }

    @Override // com.google.android.gms.internal.ads.ah1, com.google.android.gms.internal.p000firebaseauthapi.n9
    public byte[] a(int i4, byte[] bArr) throws InvalidAlgorithmParameterException {
        if (i4 > this.f14159a) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        in1 in1Var = (in1) this.f14160b;
        ((Mac) in1Var.get()).update(bArr);
        return Arrays.copyOf(((Mac) in1Var.get()).doFinal(), i4);
    }

    public void b(long j) {
        long[] jArr = {2139842053, 728564241, 750932242, 1403848321, 1892818418, 4558981222L, 1919655804, 1856374729, 899334107};
        long j10 = jArr[0];
        long j11 = jArr[1];
        long j12 = jArr[2];
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        i(j);
        long j18 = j / (((((((~j10) & j11) | j12) + ((j10 & j13) | j14)) - j15) + j16) ^ (j17 % 899334107));
        if (j18 < 0 || j18 > ((rc) this.f14160b).f12374a.length) {
            throw new vc();
        }
        this.f14159a = (int) j18;
    }

    public long c() {
        long[] jArr = {491705403, 818579170, 1201981453, 810223590, 1243973916, 3701563257L, 554701476, 1889947178, 1780695788};
        long j = jArr[0];
        long j10 = jArr[1];
        long j11 = jArr[2];
        long j12 = jArr[3];
        long j13 = jArr[4];
        long j14 = jArr[5];
        return ((long) this.f14159a) * (((((((~j) & j10) | j11) + ((j & j12) | j13)) - j14) + jArr[6]) ^ (jArr[7] % 1780695788));
    }

    public void d() {
        HandlerThread handlerThread;
        synchronized (this.f14160b) {
            try {
                iz.N(this.f14159a > 0);
                int i4 = this.f14159a - 1;
                this.f14159a = i4;
                if (i4 == 0 && (handlerThread = (HandlerThread) this.f14162d) != null) {
                    handlerThread.quit();
                    this.f14162d = null;
                    this.f14161c = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long e() {
        try {
            kc kcVar = (kc) this.f14161c;
            rc rcVar = (rc) this.f14160b;
            int i4 = this.f14159a;
            this.f14159a = i4 + 1;
            return kcVar.h(rcVar, i4);
        } catch (IndexOutOfBoundsException e10) {
            throw new vc(e10);
        }
    }

    public int f() {
        try {
            kc kcVar = (kc) this.f14161c;
            rc rcVar = (rc) this.f14160b;
            int i4 = this.f14159a;
            this.f14159a = i4 + 1;
            int iH = kcVar.h(rcVar, i4) & 255;
            kc kcVar2 = (kc) this.f14161c;
            rc rcVar2 = (rc) this.f14160b;
            int i10 = this.f14159a;
            this.f14159a = i10 + 1;
            int iH2 = iH | ((kcVar2.h(rcVar2, i10) & 255) << 8);
            kc kcVar3 = (kc) this.f14161c;
            rc rcVar3 = (rc) this.f14160b;
            int i11 = this.f14159a;
            this.f14159a = i11 + 1;
            int iH3 = iH2 | ((kcVar3.h(rcVar3, i11) & 255) << 16);
            kc kcVar4 = (kc) this.f14161c;
            rc rcVar4 = (rc) this.f14160b;
            int i12 = this.f14159a;
            this.f14159a = i12 + 1;
            return iH3 | (kcVar4.h(rcVar4, i12) << 24);
        } catch (IndexOutOfBoundsException e10) {
            throw new vc(e10);
        }
    }

    public long g() throws tc, vc {
        int i4 = 0;
        long j = 0;
        while (i4 < 64) {
            try {
                kc kcVar = (kc) this.f14161c;
                rc rcVar = (rc) this.f14160b;
                int i10 = this.f14159a;
                this.f14159a = i10 + 1;
                byte bH = kcVar.h(rcVar, i10);
                j |= ((long) (bH & 127)) << i4;
                if (i4 == 63) {
                    if (bH > 1) {
                        throw new tc();
                    }
                    i4 = 63;
                }
                if ((bH & 128) == 0) {
                    return (-(j & 1)) ^ (j >>> 1);
                }
                i4 += 7;
            } catch (IndexOutOfBoundsException e10) {
                throw new vc(e10);
            }
        }
        throw new tc();
    }

    public rc h(long j) throws vc, uc {
        int[] iArr = {1667674495, 1502201381, 1197125461, 478240810, 622476187, -1652496091, 840440151, 1203013321, 774318984};
        int i4 = iArr[0];
        int i10 = iArr[1];
        int i11 = iArr[2];
        int i12 = iArr[3];
        int i13 = iArr[4];
        int i14 = iArr[5];
        int i15 = iArr[6];
        int i16 = iArr[7];
        int iQ = hc.q((i10 & (~i4)) | i11, (i4 & i12) | i13, i14, i15);
        i(c() + j);
        int i17 = this.f14159a;
        long j10 = i17;
        rc rcVar = (rc) this.f14160b;
        long j11 = (j >> ((i16 % 774318984) ^ iQ)) + j10;
        if (j11 > rcVar.f12374a.length || j11 < j10) {
            throw new vc();
        }
        try {
            int i18 = (int) j11;
            rc rcVarE = ((kc) this.f14161c).e(rcVar, i17, i18);
            this.f14159a = i18;
            return rcVarE;
        } catch (IndexOutOfBoundsException e10) {
            throw new AssertionError(qc.a("CEiv6BFfPnitUE+D"), e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.nc0, com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo33zza(Object obj) {
        ((zz1) obj).b(0, (vz1) ((u50) this.f14160b).f13491b, (nz1) this.f14161c, (sz1) this.f14162d, this.f14159a);
    }

    public /* synthetic */ wc(u50 u50Var, nz1 nz1Var, sz1 sz1Var, int i4) {
        this.f14160b = u50Var;
        this.f14161c = nz1Var;
        this.f14162d = sz1Var;
        this.f14159a = i4;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public wc(String str, SecretKeySpec secretKeySpec) throws GeneralSecurityException {
        int i4;
        in1 in1Var = new in1(this, 0);
        this.f14160b = in1Var;
        if (bp1.t(2)) {
            this.f14161c = str;
            this.f14162d = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                switch (str.hashCode()) {
                    case -1823053428:
                        if (str.equals("HMACSHA1")) {
                            i4 = 20;
                            this.f14159a = i4;
                            in1Var.get();
                            return;
                        }
                        break;
                    case 392315023:
                        if (str.equals("HMACSHA224")) {
                            i4 = 28;
                            this.f14159a = i4;
                            in1Var.get();
                            return;
                        }
                        break;
                    case 392315118:
                        if (str.equals("HMACSHA256")) {
                            i4 = 32;
                            this.f14159a = i4;
                            in1Var.get();
                            return;
                        }
                        break;
                    case 392316170:
                        if (str.equals("HMACSHA384")) {
                            i4 = 48;
                            this.f14159a = i4;
                            in1Var.get();
                            return;
                        }
                        break;
                    case 392317873:
                        if (str.equals("HMACSHA512")) {
                            i4 = 64;
                            this.f14159a = i4;
                            in1Var.get();
                            return;
                        }
                        break;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }
}
