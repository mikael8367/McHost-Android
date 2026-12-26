package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g00 extends qe1 {
    public final ry0 C;
    public final String D;
    public final int E;
    public final boolean F;
    public InputStream G;
    public boolean H;
    public Uri I;
    public volatile jj J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public long O;
    public ListenableFuture P;
    public final AtomicLong Q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f8144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final yj1 f8145f;

    public g00(Context context, yj1 yj1Var, String str, int i4, wt1 wt1Var, ry0 ry0Var) {
        super(false);
        this.f8144e = context;
        this.f8145f = yj1Var;
        this.C = ry0Var;
        this.D = str;
        this.E = i4;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = 0L;
        this.Q = new AtomicLong(-1L);
        this.P = null;
        this.F = ((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue();
        m(wt1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v23, types: [u7.k] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v32, types: [com.google.android.gms.internal.ads.zy] */
    /* JADX WARN: Type inference failed for: r2v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.yj1
    public final long a(cm1 cm1Var) throws Throwable {
        gj gjVarI;
        boolean z2;
        long j;
        boolean z8;
        boolean z10;
        long jElapsedRealtime;
        StringBuilder sb2;
        ?? string;
        cm1 cm1Var2 = cm1Var;
        if (this.H) {
            throw new IOException("Attempt to open an already open GcacheDataSource.");
        }
        ?? r7 = 1;
        this.H = true;
        Uri uri = cm1Var2.f6921a;
        this.I = uri;
        boolean z11 = this.F;
        if (!z11) {
            g(cm1Var);
        }
        this.J = jj.e(uri);
        ul ulVar = yl.f15312z5;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            if (this.J != null) {
                this.J.D = cm1Var2.f6923c;
                jj jjVar = this.J;
                String str = this.D;
                jjVar.E = str != null ? str : "";
                this.J.F = this.E;
                gjVarI = u7.k.C.j.i(this.J);
            } else {
                gjVarI = null;
            }
            if (gjVarI != null && gjVarI.e()) {
                synchronized (gjVarI) {
                    z2 = gjVarI.f8298b;
                }
                this.K = z2;
                this.M = gjVarI.zzg();
                this.N = gjVarI.g();
                synchronized (gjVarI) {
                    j = gjVarI.f8300d;
                }
                this.O = j;
                this.L = true;
                if (!p()) {
                    this.G = gjVarI.f();
                    if (this.F) {
                        g(cm1Var);
                    }
                    return -1L;
                }
            }
        } else if (this.J != null) {
            this.J.D = cm1Var2.f6923c;
            jj jjVar2 = this.J;
            String str2 = this.D;
            jjVar2.E = str2 != null ? str2 : "";
            this.J.F = this.E;
            long jLongValue = (this.J.C ? (Long) rVar.f34169c.a(yl.B5) : (Long) rVar.f34169c.a(yl.A5)).longValue();
            ?? string2 = u7.k.C;
            string2.f33316k.getClass();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            lj ljVarL = bc1.l(this.f8144e, this.J);
            try {
                try {
                    nj njVar = (nj) ljVarL.f10714a.get(jLongValue, TimeUnit.MILLISECONDS);
                    try {
                        this.K = njVar.f10907b;
                        this.M = njVar.f10908c;
                        this.N = njVar.f10910e;
                        this.O = njVar.f10909d;
                        if (!p()) {
                            this.G = njVar.f10906a;
                            if (z11) {
                                g(cm1Var);
                            }
                            string2.f33316k.getClass();
                            long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                            zy zyVar = ((k00) this.C.f12567b).F;
                            if (zyVar != null) {
                                zyVar.d(true, jElapsedRealtime3);
                            }
                            this.L = true;
                            StringBuilder sb3 = new StringBuilder(String.valueOf(jElapsedRealtime3).length() + 24);
                            sb3.append("Cache connection took ");
                            sb3.append(jElapsedRealtime3);
                            sb3.append("ms");
                            z7.z.k(sb3.toString());
                            return -1L;
                        }
                        string2.f33316k.getClass();
                        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        zy zyVar2 = ((k00) this.C.f12567b).F;
                        if (zyVar2 != null) {
                            zyVar2.d(true, jElapsedRealtime4);
                        }
                        this.L = true;
                        StringBuilder sb4 = new StringBuilder(String.valueOf(jElapsedRealtime4).length() + 24);
                        sb4.append("Cache connection took ");
                        sb4.append(jElapsedRealtime4);
                        sb4.append("ms");
                        string = sb4.toString();
                    } catch (InterruptedException unused) {
                        z10 = true;
                        ljVarL.cancel(true);
                        Thread.currentThread().interrupt();
                        u7.k.C.f33316k.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        zy zyVar3 = ((k00) this.C.f12567b).F;
                        if (zyVar3 != null) {
                            zyVar3.d(z10, jElapsedRealtime);
                        }
                        this.L = z10;
                        sb2 = new StringBuilder(String.valueOf(jElapsedRealtime).length() + 24);
                        sb2.append("Cache connection took ");
                        sb2.append(jElapsedRealtime);
                        sb2.append("ms");
                        string2 = sb2.toString();
                        string = string2;
                    } catch (ExecutionException | TimeoutException unused2) {
                        z8 = true;
                        ljVarL.cancel(true);
                        u7.k.C.f33316k.getClass();
                        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        zy zyVar4 = ((k00) this.C.f12567b).F;
                        if (zyVar4 != null) {
                            zyVar4.d(z8, jElapsedRealtime);
                        }
                        this.L = z8;
                        sb2 = new StringBuilder(String.valueOf(jElapsedRealtime).length() + 24);
                        sb2.append("Cache connection took ");
                        sb2.append(jElapsedRealtime);
                        sb2.append("ms");
                        string2 = sb2.toString();
                        string = string2;
                    } catch (Throwable th2) {
                        th = th2;
                        u7.k.C.f33316k.getClass();
                        long jElapsedRealtime5 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        ?? r10 = ((k00) this.C.f12567b).F;
                        if (r10 != 0) {
                            r10.d(r7, jElapsedRealtime5);
                        }
                        this.L = r7;
                        StringBuilder sb5 = new StringBuilder(String.valueOf(jElapsedRealtime5).length() + 24);
                        sb5.append("Cache connection took ");
                        sb5.append(jElapsedRealtime5);
                        sb5.append("ms");
                        z7.z.k(sb5.toString());
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r7 = string2;
                }
            } catch (InterruptedException unused3) {
                z10 = false;
            } catch (ExecutionException | TimeoutException unused4) {
                z8 = false;
            } catch (Throwable th4) {
                th = th4;
                r7 = 0;
            }
            z7.z.k(string);
        }
        this.L = false;
        if (this.J != null) {
            Map map = cm1Var2.f6922b;
            long j10 = cm1Var2.f6923c;
            long j11 = cm1Var2.f6924d;
            int i4 = cm1Var2.f6925e;
            Uri uri2 = Uri.parse(this.J.f9403a);
            iz.Q(uri2, "The uri must be set.");
            cm1Var2 = new cm1(uri2, map, j10, j11, i4);
        }
        return this.f8145f.a(cm1Var2);
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public final int f(byte[] bArr, int i4, int i10) throws IOException {
        if (!this.H) {
            throw new IOException("Attempt to read closed GcacheDataSource.");
        }
        InputStream inputStream = this.G;
        int iF = inputStream != null ? inputStream.read(bArr, i4, i10) : this.f8145f.f(bArr, i4, i10);
        if (this.F && this.G == null) {
            return iF;
        }
        n(iF);
        return iF;
    }

    public final boolean p() {
        if (!this.F) {
            return false;
        }
        ul ulVar = yl.C5;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || this.M) {
            return ((Boolean) rVar.f34169c.a(yl.D5)).booleanValue() && !this.N;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final Uri zzc() {
        return this.I;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public final void zzd() throws IOException {
        if (!this.H) {
            throw new IOException("Attempt to close an already closed GcacheDataSource.");
        }
        this.H = false;
        this.I = null;
        boolean z2 = (this.F && this.G == null) ? false : true;
        InputStream inputStream = this.G;
        if (inputStream != null) {
            b9.b.d(inputStream);
            this.G = null;
        } else {
            this.f8145f.zzd();
        }
        if (z2) {
            o();
        }
    }
}
