package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c00 extends yz implements zy {
    public boolean C;
    public pz D;
    public long E;
    public long F;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k00 f6730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6732f;

    public static final String s(String str) {
        return "cache:".concat(String.valueOf(a8.f.d(str, "MD5")));
    }

    public static String t(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        StringBuilder sb2 = new StringBuilder(a4.a.b(str.length(), 1, String.valueOf(canonicalName).length(), 1, String.valueOf(message).length()));
        a4.a.u(sb2, str, "/", canonicalName, ":");
        sb2.append(message);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void a() {
        k00 k00Var = this.f6730d;
        if (k00Var != null) {
            k00Var.F = null;
            dw1 dw1Var = k00Var.C;
            if (dw1Var != null) {
                dw1Var.f7445c.b();
                dw1Var.f7444b.C1(k00Var);
                dw1 dw1Var2 = k00Var.C;
                dw1Var2.f7445c.b();
                dw1Var2.f7444b.D1();
                k00Var.C = null;
                k00.R.decrementAndGet();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void c(String str, Exception exc) {
        int i4 = z7.z.f37050b;
        a8.m.g("Precache error", exc);
        u7.k.C.f33314h.e("VideoStreamExoPlayerCache.onError", exc);
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void d(boolean z2, long j) {
        u00 u00Var = (u00) this.f15471c.get();
        if (u00Var != null) {
            ky.f9968f.execute(new jz(u00Var, z2, j, 1));
        }
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void e(IOException iOException) {
        int i4 = z7.z.f37050b;
        a8.m.g("Precache exception", iOException);
        u7.k.C.f33314h.e("VideoStreamExoPlayerCache.onException", iOException);
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final boolean h(String str) {
        return j(str, new String[]{str});
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.ads.u00] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.c00, com.google.android.gms.internal.ads.yz] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.internal.ads.c00, com.google.android.gms.internal.ads.yz] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.c00, com.google.android.gms.internal.ads.yz] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [long] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.google.android.gms.internal.ads.yz
    public final boolean j(String str, String[] strArr) throws Throwable {
        boolean z2;
        ?? r7;
        ?? r10;
        ?? r11;
        long j;
        long j10;
        ?? r12 = this;
        ?? r13 = str;
        r12.f6731e = r13;
        ?? S = s(r13);
        String str2 = " ms";
        String str3 = "Timeout reached. Limit: ";
        boolean z8 = false;
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i4 = 0; i4 < strArr.length; i4++) {
                uriArr[i4] = Uri.parse(strArr[i4]);
            }
            k00 k00Var = r12.f6730d;
            k00Var.getClass();
            k00Var.t(uriArr, ByteBuffer.allocate(0), false);
            ?? r14 = (u00) r12.f15471c.get();
            if (r14 != 0) {
                r14.g0(S, r12);
            }
            u7.k.C.f33316k.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ul ulVar = yl.f15193s0;
            v7.r rVar = v7.r.f34166e;
            long jLongValue = ((Long) rVar.f34169c.a(ulVar)).longValue();
            long jLongValue2 = ((Long) rVar.f34169c.a(yl.f15177r0)).longValue() * 1000;
            long jIntValue = ((Integer) rVar.f34169c.a(yl.A)).intValue();
            boolean zBooleanValue = ((Boolean) rVar.f34169c.a(yl.J2)).booleanValue();
            long j11 = -1;
            r12 = r12;
            r13 = r13;
            S = S;
            while (true) {
                synchronized (this) {
                    try {
                        if (System.currentTimeMillis() - jCurrentTimeMillis > jLongValue2) {
                            String str4 = str3;
                            long j12 = jLongValue2;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(j12).length() + 27);
                            sb2.append(str4);
                            sb2.append(j12);
                            sb2.append(str2);
                            throw new IOException(sb2.toString());
                        }
                        if (r12.f6732f) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (r12.C) {
                            return true;
                        }
                        dw1 dw1Var = r12.f6730d.C;
                        if (!(dw1Var != null ? true : z8)) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long jB1 = dw1Var.B1();
                        if (jB1 > 0) {
                            long jD1 = r12.f6730d.C.D1();
                            if (jD1 != j11) {
                                boolean z10 = jD1 > 0 ? true : z8;
                                if (zBooleanValue) {
                                    try {
                                        k00 k00Var2 = r12.f6730d;
                                        j10 = (k00Var2.O == null || !k00Var2.O.L) ? k00Var2.G : 0L;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z2 = false;
                                        r11 = r12;
                                        r10 = r13;
                                    }
                                } else {
                                    j10 = -1;
                                }
                                long jP = zBooleanValue ? r12.f6730d.p() : -1L;
                                long jQ = zBooleanValue ? r12.f6730d.q() : -1L;
                                try {
                                    int i10 = k00.Q.get();
                                    int i11 = k00.R.get();
                                    tx0 tx0Var = a8.f.f287b;
                                    long j13 = jP;
                                    z2 = false;
                                    try {
                                        sz szVar = new sz(r12, r13, S, jD1, jB1, j10, j13, jQ, z10, i10, i11);
                                        j = jD1;
                                        S = jB1;
                                        tx0Var.post(szVar);
                                        j11 = j;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r7 = this;
                                        S = S;
                                        S = str;
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z2 = false;
                                    r7 = this;
                                    S = S;
                                    S = str;
                                    throw th;
                                }
                            } else {
                                z2 = z8;
                                S = jB1;
                                j = jD1;
                            }
                            r7 = (j > S ? 1 : (j == S ? 0 : -1));
                            if (r7 >= 0) {
                                c00 c00Var = this;
                                String str5 = str;
                                try {
                                    a8.f.f287b.post(new wz(c00Var, str5, (String) S, (long) S));
                                    return true;
                                } catch (Throwable th5) {
                                    th = th5;
                                    r11 = c00Var;
                                    r10 = str5;
                                }
                            } else {
                                try {
                                    c00 c00Var2 = this;
                                    S = str;
                                    if (c00Var2.f6730d.G >= jIntValue && j > 0) {
                                        return true;
                                    }
                                    r7 = c00Var2;
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                        } else {
                            str2 = str2;
                            str3 = str3;
                            z2 = z8;
                            jLongValue2 = jLongValue2;
                            jIntValue = jIntValue;
                            S = r13;
                            r7 = r12;
                        }
                        try {
                            r7.wait(jLongValue);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        z2 = z8;
                        r11 = r12;
                        r10 = r13;
                    }
                    S = r10;
                    r7 = r11;
                }
                try {
                    throw th;
                } catch (Exception e10) {
                    e = e10;
                    String message = e.getMessage();
                    String strQ = s.f0.q(new StringBuilder(String.valueOf((Object) S).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", S, " Exception: ", message);
                    int i12 = z7.z.f37050b;
                    a8.m.f(strQ);
                    u7.k.C.f33314h.e("VideoStreamExoPlayerCache.preload", e);
                    r7.a();
                    r7.q(S, S, "error", t("error", e));
                    return z2;
                }
                jLongValue = jLongValue;
                r12 = r7;
                r13 = S;
                S = S;
                jLongValue2 = jLongValue2;
                jIntValue = jIntValue;
                z8 = z2;
                str2 = str2;
                str3 = str3;
            }
        } catch (Exception e11) {
            e = e11;
            S = S;
            z2 = z8;
            S = r13;
            r7 = r12;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final boolean k(String str, String[] strArr, pz pzVar) {
        this.f6731e = str;
        this.D = pzVar;
        String strS = s(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i4 = 0; i4 < strArr.length; i4++) {
                uriArr[i4] = Uri.parse(strArr[i4]);
            }
            k00 k00Var = this.f6730d;
            k00Var.getClass();
            k00Var.t(uriArr, ByteBuffer.allocate(0), false);
            u00 u00Var = (u00) this.f15471c.get();
            if (u00Var != null) {
                u00Var.g0(strS, this);
            }
            u7.k.C.f33316k.getClass();
            this.E = System.currentTimeMillis();
            this.F = -1L;
            z7.d0.f36977l.postDelayed(new g(this, 23), 0L);
            return true;
        } catch (Exception e10) {
            String message = e10.getMessage();
            String strQ = s.f0.q(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str, " Exception: ", message);
            int i10 = z7.z.f37050b;
            a8.m.f(strQ);
            u7.k.C.f33314h.e("VideoStreamExoPlayerCache.preload", e10);
            a();
            q(str, strS, "error", t("error", e10));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void l(int i4) {
        f00 f00Var = this.f6730d.f9587b;
        synchronized (f00Var) {
            f00Var.f7819c = ((long) i4) * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void m(int i4) {
        f00 f00Var = this.f6730d.f9587b;
        synchronized (f00Var) {
            f00Var.f7818b = ((long) i4) * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void n(int i4) {
        f00 f00Var = this.f6730d.f9587b;
        synchronized (f00Var) {
            f00Var.f7820d = ((long) i4) * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void o(int i4) {
        f00 f00Var = this.f6730d.f9587b;
        synchronized (f00Var) {
            f00Var.f7821e = ((long) i4) * 1000;
        }
    }

    @Override // com.google.android.gms.internal.ads.yz
    public final void p() {
        synchronized (this) {
            this.f6732f = true;
            notify();
            a();
        }
        String str = this.f6731e;
        if (str != null) {
            q(this.f6731e, s(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void zzD() {
        int i4 = z7.z.f37050b;
        a8.m.f("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void x(int i4) {
    }

    @Override // com.google.android.gms.internal.ads.zy
    public final void b(int i4, int i10) {
    }
}
