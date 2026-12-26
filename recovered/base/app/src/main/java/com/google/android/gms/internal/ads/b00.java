package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b00 extends yz implements wt1 {
    public static final AtomicInteger K = new AtomicInteger(0);
    public final h3 C;
    public final cf.e4 D;
    public ByteBuffer E;
    public boolean F;
    public final Object G;
    public final String H;
    public final int I;
    public boolean J;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dz f6389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6390f;

    public b00(u00 u00Var, dz dzVar) {
        super(u00Var);
        this.f6389e = dzVar;
        h3 h3Var = new h3();
        h3Var.f8520b = new ArrayList();
        this.C = h3Var;
        this.D = new cf.e4();
        this.G = new Object();
        String strZzn = u00Var.zzn();
        this.H = (String) (strZzn == null ? s41.f12615a : new e51(strZzn)).a();
        this.I = u00Var.zzp();
        K.incrementAndGet();
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void a() {
        K.decrementAndGet();
    }

    @Override // com.google.android.gms.internal.ads.wt1
    public final void f(qe1 qe1Var, cm1 cm1Var, boolean z2) {
        if (qe1Var instanceof ep1) {
            ((ArrayList) this.C.f8520b).add((ep1) qe1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean] */
    @Override // com.google.android.gms.internal.ads.yz
    public final boolean h(String str) {
        String str2;
        String str3;
        yj1 yj1Var;
        String str4 = str;
        this.f6388d = str4;
        String str5 = "error";
        String strConcat = "cache:".concat(String.valueOf(a8.f.d(str4, "MD5")));
        try {
            u50 u50Var = new u50(21);
            String str6 = this.f15470b;
            dz dzVar = this.f6389e;
            ep1 ep1Var = new ep1(str6, dzVar.f7468d, dzVar.f7469e, true, u50Var);
            ep1Var.m(this);
            boolean z2 = dzVar.f7473i;
            yj1 lzVar = ep1Var;
            if (z2) {
                lzVar = new lz(this.f15469a, ep1Var, this.H, this.I);
            }
            lzVar.a(new cm1(Uri.parse(str4), 0L, -1L));
            u00 u00Var = (u00) this.f15471c.get();
            if (u00Var != null) {
                u00Var.g0(strConcat, this);
            }
            u7.k.C.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ul ulVar = yl.f15193s0;
            v7.r rVar = v7.r.f34166e;
            long jLongValue = ((Long) rVar.f34169c.a(ulVar)).longValue();
            long jLongValue2 = ((Long) rVar.f34169c.a(yl.f15177r0)).longValue();
            this.E = ByteBuffer.allocate(dzVar.f7467c);
            byte[] bArr = new byte[8192];
            long j = jCurrentTimeMillis;
            yj1 yj1Var2 = lzVar;
            while (true) {
                try {
                    int iF = yj1Var2.f(bArr, 0, Math.min(this.E.remaining(), 8192));
                    if (iF == -1) {
                        this.J = true;
                        str4 = str;
                        a8.f.f287b.post(new wz(this, str4, strConcat, (int) this.D.a(this.E)));
                        return true;
                    }
                    str4 = str;
                    str2 = str5;
                    try {
                        synchronized (this.G) {
                            yj1Var = yj1Var2;
                            try {
                                if (!this.f6390f) {
                                    this.E.put(bArr, 0, iF);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (this.E.remaining() <= 0) {
                            s();
                            return true;
                        }
                        str3 = this.f6390f;
                        try {
                            if (str3 != 0) {
                                int iLimit = this.E.limit();
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iLimit).length() + 24);
                                sb2.append("Precache abort at ");
                                sb2.append(iLimit);
                                sb2.append(" bytes");
                                throw new IOException(sb2.toString());
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            if (jCurrentTimeMillis2 - j >= jLongValue) {
                                s();
                                j = jCurrentTimeMillis2;
                            }
                            if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000 * jLongValue2) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(jLongValue2).length() + 29);
                                sb3.append("Timeout exceeded. Limit: ");
                                sb3.append(jLongValue2);
                                sb3.append(" sec");
                                throw new IOException(sb3.toString());
                            }
                            str5 = str2;
                            yj1Var2 = yj1Var;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        str3 = str2;
                    }
                } catch (Exception e12) {
                    e = e12;
                    str4 = str;
                    str2 = str5;
                }
                str3 = str2;
                String canonicalName = e.getClass().getCanonicalName();
                String message = e.getMessage();
                String strJ = a4.a.j(new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length()), canonicalName, ":", message);
                String strQ = s.f0.q(new StringBuilder(strJ.length() + String.valueOf(str4).length() + 34), "Failed to preload url ", str4, " Exception: ", strJ);
                int i4 = z7.z.f37050b;
                a8.m.f(strQ);
                q(str4, strConcat, str3, strJ);
                return false;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void p() {
        this.f6390f = true;
    }

    public final void s() {
        h3 h3Var = this.C;
        Iterator it = ((ArrayList) h3Var.f8520b).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((ep1) it.next()).zzj().entrySet()) {
                try {
                    if ("content-length".equalsIgnoreCase((String) entry.getKey())) {
                        h3Var.f8519a = Math.max(h3Var.f8519a, Long.parseLong((String) ((List) entry.getValue()).get(0)));
                    }
                } catch (RuntimeException unused) {
                }
            }
            it.remove();
        }
        int i4 = (int) h3Var.f8519a;
        int iA = (int) this.D.a(this.E);
        int iPosition = this.E.position();
        int iRound = Math.round((iPosition / i4) * iA);
        int i10 = k00.Q.get();
        int i11 = k00.R.get();
        String str = this.f6388d;
        a8.f.f287b.post(new uz(this, str, "cache:".concat(String.valueOf(a8.f.d(str, "MD5"))), iPosition, i4, iRound, iA, iRound > 0, i10, i11));
    }

    @Override // com.google.android.gms.internal.ads.wt1
    public final void g(cm1 cm1Var, boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.wt1
    public final void i(cm1 cm1Var, boolean z2, int i4) {
    }
}
