package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.view.Choreographer;
import cf.l3;
import com.google.android.gms.internal.ads.dn1;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.vd1;
import com.google.android.gms.internal.measurement.fb;
import com.google.android.gms.internal.measurement.jg;
import com.google.android.gms.internal.measurement.wf;
import com.google.android.gms.internal.p000firebaseauthapi.b8;
import com.google.android.gms.internal.p000firebaseauthapi.e5;
import com.google.android.gms.internal.p000firebaseauthapi.uf;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import t1.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5998a;

    public /* synthetic */ f0(int i4) {
        this.f5998a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x0198 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        SecureRandom secureRandom;
        SecureRandom secureRandom2;
        Provider provider = null;
        switch (this.f5998a) {
            case 0:
                return Boolean.FALSE;
            case 1:
                return ByteBuffer.allocate(32);
            case 2:
                try {
                    return (Cipher) dn1.f7340b.f7346a.zza("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e10) {
                    throw new IllegalStateException(e10);
                }
            case 3:
                try {
                    Cipher cipher = (Cipher) dn1.f7340b.f7346a.zza("AES/GCM-SIV/NoPadding");
                    if (vd1.b(cipher)) {
                        return cipher;
                    }
                    return null;
                } catch (GeneralSecurityException e11) {
                    throw new IllegalStateException(e11);
                }
            case 4:
                Provider providerJ = r41.j();
                if (providerJ == null) {
                    provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    if (provider != null) {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                    } else {
                        secureRandom = new SecureRandom();
                    }
                    break;
                } else {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", providerJ);
                    } catch (GeneralSecurityException unused) {
                        try {
                            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                        } catch (Throwable unused2) {
                        }
                        if (provider != null) {
                            try {
                                secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                            } catch (GeneralSecurityException unused3) {
                                secureRandom = new SecureRandom();
                            }
                        } else {
                            secureRandom = new SecureRandom();
                        }
                    }
                    break;
                }
                secureRandom.nextLong();
                return secureRandom;
            case 5:
                try {
                    return (Cipher) dn1.f7340b.f7346a.zza("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e12) {
                    throw new IllegalStateException(e12);
                }
            case 6:
                try {
                    return (Cipher) dn1.f7340b.f7346a.zza("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e13) {
                    throw new IllegalStateException(e13);
                }
            case 7:
                try {
                    return (Cipher) dn1.f7340b.f7346a.zza("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e14) {
                    throw new IllegalStateException(e14);
                }
            case 8:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
                simpleDateFormat.setCalendar(gregorianCalendar);
                return simpleDateFormat;
            case 9:
                try {
                    return (Cipher) uf.f16880b.f16885a.a("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e15) {
                    throw new IllegalStateException(e15);
                }
            case 10:
                try {
                    Cipher cipher2 = (Cipher) uf.f16880b.f16885a.a("AES/GCM-SIV/NoPadding");
                    if (e5.c(cipher2)) {
                        return cipher2;
                    }
                    return null;
                } catch (GeneralSecurityException e16) {
                    throw new IllegalStateException(e16);
                }
            case 11:
                Provider providerA = b8.A();
                if (providerA == null) {
                    provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    if (provider != null) {
                        secureRandom2 = SecureRandom.getInstance("SHA1PRNG", provider);
                    } else {
                        secureRandom2 = new SecureRandom();
                    }
                    break;
                } else {
                    try {
                        secureRandom2 = SecureRandom.getInstance("SHA1PRNG", providerA);
                    } catch (GeneralSecurityException unused4) {
                        try {
                            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                        } catch (Throwable unused5) {
                        }
                        if (provider != null) {
                            try {
                                secureRandom2 = SecureRandom.getInstance("SHA1PRNG", provider);
                            } catch (GeneralSecurityException unused6) {
                                secureRandom2 = new SecureRandom();
                            }
                        } else {
                            secureRandom2 = new SecureRandom();
                        }
                    }
                    break;
                }
                secureRandom2.nextLong();
                return secureRandom2;
            case 12:
                try {
                    return (Cipher) uf.f16880b.f16885a.a("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e17) {
                    throw new IllegalStateException(e17);
                }
            case 13:
                try {
                    return (Cipher) uf.f16880b.f16885a.a("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e18) {
                    throw new IllegalStateException(e18);
                }
            case 14:
                try {
                    return (Cipher) uf.f16880b.f16885a.a("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e19) {
                    throw new IllegalStateException(e19);
                }
            case 15:
                try {
                    return (Cipher) uf.f16880b.f16885a.a("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e20) {
                    throw new IllegalStateException(e20);
                }
            case 16:
                com.google.android.gms.internal.measurement.e0 e0Var = new com.google.android.gms.internal.measurement.e0();
                e0Var.f17137a = 0;
                return e0Var;
            case 17:
                fb.e(Thread.currentThread());
                jg jgVar = new jg();
                jgVar.f17370a = false;
                jgVar.f17371b = null;
                Thread threadCurrentThread = Thread.currentThread();
                WeakHashMap weakHashMap = wf.f17765c;
                synchronized (weakHashMap) {
                    weakHashMap.put(threadCurrentThread, jgVar);
                    break;
                }
                return jgVar;
            case 18:
                return new Random();
            case 19:
                return new char[1024];
            case 20:
                return 0L;
            case 21:
                return new Random();
            default:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                q0 q0Var = new q0(choreographer, l3.t(looperMyLooper));
                return q0Var.plus(q0Var.G);
        }
    }
}
