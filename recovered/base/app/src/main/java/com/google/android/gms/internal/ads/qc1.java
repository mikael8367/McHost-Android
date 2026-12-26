package com.google.android.gms.internal.ads;

import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11992e;

    public qc1(int i4) {
        this.f11988a = i4;
        switch (i4) {
            case 1:
                this.f11989b = null;
                this.f11990c = null;
                this.f11991d = null;
                this.f11992e = wb1.G;
                break;
            case 2:
                this.f11989b = new HashMap();
                this.f11990c = new HashMap();
                this.f11991d = new HashMap();
                this.f11992e = new HashMap();
                break;
            case 3:
                this.f11989b = null;
                this.f11990c = null;
                this.f11991d = null;
                this.f11992e = mc1.L;
                break;
            case 4:
                this.f11989b = null;
                this.f11990c = null;
                this.f11991d = null;
                this.f11992e = wb1.U;
                break;
            default:
                this.f11989b = null;
                this.f11990c = null;
                this.f11991d = null;
                this.f11992e = vb1.j;
                break;
        }
    }

    public void a(int i4) throws InvalidAlgorithmParameterException {
        switch (this.f11988a) {
            case 0:
                if (i4 != 16 && i4 != 24 && i4 != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
                }
                this.f11989b = Integer.valueOf(i4);
                return;
            case 1:
                if (i4 != 16 && i4 != 24 && i4 != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
                }
                this.f11989b = Integer.valueOf(i4);
                return;
            default:
                this.f11989b = Integer.valueOf(i4);
                return;
        }
    }

    public void b() {
        this.f11990c = 12;
    }

    public void c(int i4) throws GeneralSecurityException {
        switch (this.f11988a) {
            case 0:
                if (i4 != 12 && i4 != 16) {
                    throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i4)));
                }
                this.f11990c = Integer.valueOf(i4);
                return;
            default:
                this.f11990c = Integer.valueOf(i4);
                return;
        }
    }

    public void d() {
        switch (this.f11988a) {
            case 0:
                this.f11991d = 16;
                break;
            default:
                this.f11991d = 16;
                break;
        }
    }

    public rc1 e() throws GeneralSecurityException {
        Integer num = (Integer) this.f11989b;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (((Integer) this.f11990c) == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (((Integer) this.f11991d) == null) {
            throw new GeneralSecurityException("Tag size is not set");
        }
        int iIntValue = num.intValue();
        int iIntValue2 = ((Integer) this.f11990c).intValue();
        ((Integer) this.f11991d).getClass();
        return new rc1(iIntValue, iIntValue2, (vb1) this.f11992e);
    }

    public uc1 f() throws GeneralSecurityException {
        Integer num = (Integer) this.f11989b;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (((Integer) this.f11990c) == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (((Integer) this.f11991d) == null) {
            throw new GeneralSecurityException("Tag size is not set");
        }
        int iIntValue = num.intValue();
        ((Integer) this.f11990c).getClass();
        ((Integer) this.f11991d).getClass();
        return new uc1(iIntValue, (wb1) this.f11992e);
    }

    public og1 g() throws GeneralSecurityException {
        Integer num = (Integer) this.f11989b;
        if (num == null) {
            throw new GeneralSecurityException("key size is not set");
        }
        if (((Integer) this.f11990c) == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((ng1) this.f11991d) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.f11989b));
        }
        Integer num2 = (Integer) this.f11990c;
        int iIntValue = num2.intValue();
        ng1 ng1Var = (ng1) this.f11991d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (ng1Var == ng1.f10892b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (ng1Var == ng1.f10893c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (ng1Var == ng1.f10894d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (ng1Var == ng1.f10895e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (ng1Var != ng1.f10896f) {
                throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new og1(((Integer) this.f11989b).intValue(), ((Integer) this.f11990c).intValue(), (mc1) this.f11992e, (ng1) this.f11991d);
    }

    public el1 h() throws GeneralSecurityException {
        ob1 ob1Var = ob1.f11283p;
        vb1 vb1Var = (vb1) this.f11989b;
        if (vb1Var == null) {
            throw new GeneralSecurityException("signature encoding is not set");
        }
        dl1 dl1Var = (dl1) this.f11990c;
        if (dl1Var == null) {
            throw new GeneralSecurityException("EC curve type is not set");
        }
        ob1 ob1Var2 = (ob1) this.f11991d;
        if (ob1Var2 == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        wb1 wb1Var = (wb1) this.f11992e;
        if (dl1Var == dl1.f7315c && ob1Var2 != ob1.f11281n) {
            throw new GeneralSecurityException("NIST_P256 requires SHA256");
        }
        if (dl1Var == dl1.f7316d && ob1Var2 != ob1.f11282o && ob1Var2 != ob1Var) {
            throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
        }
        if (dl1Var != dl1.f7317e || ob1Var2 == ob1Var) {
            return new el1(vb1Var, dl1Var, ob1Var2, wb1Var);
        }
        throw new GeneralSecurityException("NIST_P521 requires SHA512");
    }

    public /* synthetic */ qc1(AudioTrack audioTrack, ps0 ps0Var) {
        this.f11988a = 6;
        this.f11989b = audioTrack;
        this.f11990c = ps0Var;
        Handler handlerP = zr0.p();
        this.f11991d = handlerP;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: com.google.android.gms.internal.ads.mx1
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final /* synthetic */ void onRoutingChanged(AudioRouting audioRouting) {
                qc1 qc1Var = this.f10713a;
                if (((mx1) qc1Var.f11992e) == null) {
                    return;
                }
                s80.j().execute(new yo0(15, qc1Var, audioRouting));
            }
        };
        this.f11992e = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerP);
    }

    public qc1(jy1 jy1Var) {
        this.f11988a = 5;
        this.f11989b = jy1Var;
        this.f11990c = null;
        this.f11991d = oh.f11325a;
        this.f11992e = null;
    }

    public qc1(eg1 eg1Var) {
        this.f11988a = 2;
        this.f11989b = new HashMap(eg1Var.f7649a);
        this.f11990c = new HashMap(eg1Var.f7650b);
        this.f11991d = new HashMap(eg1Var.f7651c);
        this.f11992e = new HashMap(eg1Var.f7652d);
    }
}
