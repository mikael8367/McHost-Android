package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.util.SparseBooleanArray;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k00 implements wt1, gw1 {
    public static final AtomicInteger Q = new AtomicInteger(0);
    public static final AtomicInteger R = new AtomicInteger(0);
    public dw1 C;
    public ByteBuffer D;
    public boolean E;
    public zy F;
    public int G;
    public int H;
    public long I;
    public final String J;
    public final int K;
    public Integer M;
    public final ArrayList N;
    public volatile g00 O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f00 f9587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f9588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dz f9589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f9590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final wc f9591f;
    public final Object L = new Object();
    public final HashSet P = new HashSet();

    /* JADX WARN: Code duplicated, block: B:24:0x0112  */
    /* JADX WARN: Code duplicated, block: B:27:0x0117  */
    public k00(Context context, dz dzVar, u00 u00Var, Integer num) {
        zi1 zi1Var;
        zi1 zuVar;
        this.f9586a = context;
        this.f9589d = dzVar;
        this.M = num;
        this.f9590e = new WeakReference(u00Var);
        f00 f00Var = new f00();
        this.f9587b = f00Var;
        q qVar = new q(context);
        this.f9588c = qVar;
        if (z7.z.m()) {
            z7.z.k("SimpleExoPlayerAdapter initialize ".concat(toString()));
        }
        Q.incrementAndGet();
        lu1 lu1Var = new lu1(context, new dl0(this, 14));
        final boolean z2 = true;
        iz.N(!lu1Var.f10340v);
        lu1Var.f10324e = new tk0(qVar, 14);
        iz.N(!lu1Var.f10340v);
        lu1Var.f10325f = new ps0(f00Var, 10);
        iz.N(!lu1Var.f10340v);
        lu1Var.f10340v = true;
        dw1 dw1Var = new dw1(lu1Var);
        this.C = dw1Var;
        dw1Var.f7445c.b();
        dw1Var.f7444b.B1(this);
        this.G = 0;
        this.I = 0L;
        this.H = 0;
        this.N = new ArrayList();
        this.O = null;
        String strZzn = u00Var != null ? u00Var.zzn() : null;
        this.J = (String) (strZzn == null ? s41.f12615a : new e51(strZzn)).a();
        this.K = u00Var != null ? u00Var.zzp() : 0;
        final String strE = u7.k.C.f33309c.E(context, u00Var.zzs().f274a);
        if (!this.E || this.D.limit() <= 0) {
            ul ulVar = yl.R2;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                if (!((Boolean) rVar.f34169c.a(yl.J2)).booleanValue()) {
                    if (dzVar.f7473i) {
                        z2 = false;
                    }
                }
            } else if (dzVar.f7473i) {
                z2 = false;
            }
            if (dzVar.f7475l) {
                final int i4 = 0;
                zi1Var = new zi1(this) { // from class: com.google.android.gms.internal.ads.i00

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ k00 f8859b;

                    {
                        this.f8859b = this;
                    }

                    @Override // com.google.android.gms.internal.ads.zi1
                    /* JADX INFO: renamed from: zza */
                    public final yj1 mo47zza() {
                        switch (i4) {
                            case 0:
                                boolean z8 = z2;
                                k00 k00Var = this.f8859b;
                                k00 k00Var2 = true != z8 ? null : k00Var;
                                dz dzVar2 = k00Var.f9589d;
                                return new m00(strE, k00Var2, dzVar2.f7468d, dzVar2.f7469e, dzVar2.f7476m, dzVar2.f7477n);
                            case 1:
                                u50 u50Var = new u50(21);
                                k00 k00Var3 = this.f8859b;
                                k00 k00Var4 = true != z2 ? null : k00Var3;
                                dz dzVar3 = k00Var3.f9589d;
                                ep1 ep1Var = new ep1(strE, dzVar3.f7468d, dzVar3.f7469e, true, u50Var);
                                if (k00Var4 != null) {
                                    ep1Var.m(k00Var4);
                                }
                                return ep1Var;
                            default:
                                boolean z10 = z2;
                                k00 k00Var5 = this.f8859b;
                                k00 k00Var6 = true != z10 ? null : k00Var5;
                                dz dzVar4 = k00Var5.f9589d;
                                e00 e00Var = new e00(strE, k00Var6, dzVar4.f7468d, dzVar4.f7469e, dzVar4.f7472h);
                                k00Var5.P.add(new WeakReference(e00Var));
                                return e00Var;
                        }
                    }
                };
            } else if (dzVar.f7472h > 0) {
                final int i10 = 2;
                zi1Var = new zi1(this) { // from class: com.google.android.gms.internal.ads.i00

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ k00 f8859b;

                    {
                        this.f8859b = this;
                    }

                    @Override // com.google.android.gms.internal.ads.zi1
                    /* JADX INFO: renamed from: zza */
                    public final yj1 mo47zza() {
                        switch (i10) {
                            case 0:
                                boolean z8 = z2;
                                k00 k00Var = this.f8859b;
                                k00 k00Var2 = true != z8 ? null : k00Var;
                                dz dzVar2 = k00Var.f9589d;
                                return new m00(strE, k00Var2, dzVar2.f7468d, dzVar2.f7469e, dzVar2.f7476m, dzVar2.f7477n);
                            case 1:
                                u50 u50Var = new u50(21);
                                k00 k00Var3 = this.f8859b;
                                k00 k00Var4 = true != z2 ? null : k00Var3;
                                dz dzVar3 = k00Var3.f9589d;
                                ep1 ep1Var = new ep1(strE, dzVar3.f7468d, dzVar3.f7469e, true, u50Var);
                                if (k00Var4 != null) {
                                    ep1Var.m(k00Var4);
                                }
                                return ep1Var;
                            default:
                                boolean z10 = z2;
                                k00 k00Var5 = this.f8859b;
                                k00 k00Var6 = true != z10 ? null : k00Var5;
                                dz dzVar4 = k00Var5.f9589d;
                                e00 e00Var = new e00(strE, k00Var6, dzVar4.f7468d, dzVar4.f7469e, dzVar4.f7472h);
                                k00Var5.P.add(new WeakReference(e00Var));
                                return e00Var;
                        }
                    }
                };
            } else {
                final int i11 = 1;
                zi1Var = new zi1(this) { // from class: com.google.android.gms.internal.ads.i00

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ k00 f8859b;

                    {
                        this.f8859b = this;
                    }

                    @Override // com.google.android.gms.internal.ads.zi1
                    /* JADX INFO: renamed from: zza */
                    public final yj1 mo47zza() {
                        switch (i11) {
                            case 0:
                                boolean z8 = z2;
                                k00 k00Var = this.f8859b;
                                k00 k00Var2 = true != z8 ? null : k00Var;
                                dz dzVar2 = k00Var.f9589d;
                                return new m00(strE, k00Var2, dzVar2.f7468d, dzVar2.f7469e, dzVar2.f7476m, dzVar2.f7477n);
                            case 1:
                                u50 u50Var = new u50(21);
                                k00 k00Var3 = this.f8859b;
                                k00 k00Var4 = true != z2 ? null : k00Var3;
                                dz dzVar3 = k00Var3.f9589d;
                                ep1 ep1Var = new ep1(strE, dzVar3.f7468d, dzVar3.f7469e, true, u50Var);
                                if (k00Var4 != null) {
                                    ep1Var.m(k00Var4);
                                }
                                return ep1Var;
                            default:
                                boolean z10 = z2;
                                k00 k00Var5 = this.f8859b;
                                k00 k00Var6 = true != z10 ? null : k00Var5;
                                dz dzVar4 = k00Var5.f9589d;
                                e00 e00Var = new e00(strE, k00Var6, dzVar4.f7468d, dzVar4.f7469e, dzVar4.f7472h);
                                k00Var5.P.add(new WeakReference(e00Var));
                                return e00Var;
                        }
                    }
                };
            }
            zuVar = dzVar.f7473i ? new zu(this, zi1Var) : zi1Var;
            ByteBuffer byteBuffer = this.D;
            if (byteBuffer != null && byteBuffer.limit() > 0) {
                byte[] bArr = new byte[this.D.limit()];
                this.D.get(bArr);
                zuVar = new oa0(25, zuVar, bArr);
            }
        } else {
            byte[] bArr2 = new byte[this.D.limit()];
            this.D.get(bArr2);
            zuVar = new vf(bArr2, 14);
        }
        sq0 sq0Var = new sq0(((Boolean) v7.r.f34166e.f34169c.a(yl.f15158q)).booleanValue() ? mr.f10682e : mr.f10681d, 16);
        bc1 bc1Var = new bc1(8);
        wc wcVar = new wc();
        wcVar.f14160b = zuVar;
        wcVar.f14161c = sq0Var;
        wcVar.f14162d = bc1Var;
        wcVar.f14159a = 1048576;
        this.f9591f = wcVar;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void a(int i4) {
        this.H += i4;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void b(int i4) {
        zy zyVar = this.F;
        if (zyVar != null) {
            zyVar.x(i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.wt1
    public final void f(qe1 qe1Var, cm1 cm1Var, boolean z2) {
        if (qe1Var instanceof kt1) {
            synchronized (this.L) {
                this.N.add((kt1) qe1Var);
            }
        } else if (qe1Var instanceof g00) {
            this.O = (g00) qe1Var;
            u00 u00Var = (u00) this.f9590e.get();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue() && u00Var != null && this.O.K) {
                HashMap map = new HashMap();
                map.put("gcacheHit", String.valueOf(this.O.M));
                map.put("gcacheDownloaded", String.valueOf(this.O.N));
                z7.d0.f36977l.post(new ka1(13, u00Var, map));
            }
        }
    }

    public final void finalize() {
        Q.decrementAndGet();
        if (z7.z.m()) {
            z7.z.k("SimpleExoPlayerAdapter finalize ".concat(toString()));
        }
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void h(ku1 ku1Var) {
        zy zyVar = this.F;
        if (zyVar != null) {
            zyVar.c("onPlayerError", ku1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.wt1
    public final void i(cm1 cm1Var, boolean z2, int i4) {
        this.G += i4;
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void j(sr srVar) {
        zy zyVar = this.F;
        if (zyVar != null) {
            zyVar.b(srVar.f12911a, srVar.f12912b);
        }
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void k(jy1 jy1Var) {
        u00 u00Var = (u00) this.f9590e.get();
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue() || u00Var == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = jy1Var.f9559n;
        if (str != null) {
            map.put("audioMime", str);
        }
        String str2 = jy1Var.f9560o;
        if (str2 != null) {
            map.put("audioSampleMime", str2);
        }
        String str3 = jy1Var.f9556k;
        if (str3 != null) {
            map.put("audioCodec", str3);
        }
        u00Var.c("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void m(jy1 jy1Var) {
        u00 u00Var = (u00) this.f9590e.get();
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.J2)).booleanValue() || u00Var == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("frameRate", String.valueOf(jy1Var.f9571z));
        map.put("bitRate", String.valueOf(jy1Var.j));
        int i4 = jy1Var.f9567v;
        int i10 = jy1Var.f9568w;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 1 + String.valueOf(i10).length());
        sb2.append(i4);
        sb2.append("x");
        sb2.append(i10);
        map.put("resolution", sb2.toString());
        String str = jy1Var.f9559n;
        if (str != null) {
            map.put("videoMime", str);
        }
        String str2 = jy1Var.f9560o;
        if (str2 != null) {
            map.put("videoSampleMime", str2);
        }
        String str3 = jy1Var.f9556k;
        if (str3 != null) {
            map.put("videoCodec", str3);
        }
        u00Var.c("onMetadataEvent", map);
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void o(IOException iOException) {
        zy zyVar = this.F;
        if (zyVar != null) {
            if (this.f9589d.j) {
                zyVar.e(iOException);
            } else {
                zyVar.c("onLoadError", iOException);
            }
        }
    }

    public final long p() {
        if (this.O != null && this.O.L && this.O.M) {
            return Math.min(this.G, this.O.O);
        }
        return 0L;
    }

    public final long q() {
        if (this.O != null && this.O.L) {
            g00 g00Var = this.O;
            if (g00Var.J != null) {
                AtomicLong atomicLong = g00Var.Q;
                if (atomicLong.get() != -1) {
                    return atomicLong.get();
                }
                synchronized (g00Var) {
                    try {
                        if (g00Var.P == null) {
                            g00Var.P = ky.f9963a.I(new sf(g00Var, 3));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (g00Var.P.isDone()) {
                    try {
                        g00Var.Q.compareAndSet(-1L, ((Long) g00Var.P.get()).longValue());
                        return g00Var.Q.get();
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
            }
            return -1L;
        }
        synchronized (this.L) {
            while (true) {
                ArrayList arrayList = this.N;
                if (!arrayList.isEmpty()) {
                    long j = this.I;
                    Map mapZzj = ((kt1) arrayList.remove(0)).zzj();
                    long j10 = 0;
                    if (mapZzj != null) {
                        for (Map.Entry entry : mapZzj.entrySet()) {
                            if (entry != null) {
                                try {
                                    if (entry.getKey() != null && r41.J((CharSequence) entry.getKey(), "content-length") && entry.getValue() != null && ((List) entry.getValue()).get(0) != null) {
                                        j10 = Long.parseLong((String) ((List) entry.getValue()).get(0));
                                        break;
                                    }
                                } catch (NumberFormatException unused2) {
                                    continue;
                                }
                            }
                        }
                    }
                    this.I = j + j10;
                }
            }
        }
        return this.I;
    }

    public final void r(boolean z2) {
        if (this.C == null) {
            return;
        }
        int i4 = 0;
        while (true) {
            dw1 dw1Var = this.C;
            dw1Var.f7445c.b();
            wu1 wu1Var = dw1Var.f7444b;
            wu1Var.Q1();
            int length = wu1Var.C.length;
            if (i4 >= 2) {
                return;
            }
            q qVar = this.f9588c;
            k kVar = qVar.f11808d;
            kVar.getClass();
            j jVar = new j(kVar);
            boolean z8 = !z2;
            SparseBooleanArray sparseBooleanArray = jVar.E;
            if (sparseBooleanArray.get(i4) != z8) {
                if (z2) {
                    sparseBooleanArray.delete(i4);
                } else {
                    sparseBooleanArray.put(i4, true);
                }
            }
            k kVar2 = new k(jVar);
            boolean zEquals = qVar.f11808d.equals(kVar2);
            qVar.f11808d = kVar2;
            if (!zEquals) {
                if (kVar2.A && qVar.f11807c == null) {
                    yv0.A("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
                }
                dv1 dv1Var = qVar.f11805a;
                if (dv1Var != null) {
                    dv1Var.C.c(10, kVar2).a();
                }
            }
            i4++;
        }
    }

    public final o02 s(Uri uri) {
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        List list = Collections.EMPTY_LIST;
        r71 r71Var2 = r71.f12346e;
        k3 k3Var = k3.f9657a;
        x4 x4Var = new x4("", new z(), uri != null ? new i2(uri, r71Var2) : null, new v1(), t6.C);
        int i4 = this.f9589d.f7470f;
        wc wcVar = this.f9591f;
        wcVar.f14159a = i4;
        x4Var.f14424b.getClass();
        return new o02(x4Var, (zi1) wcVar.f14160b, (sq0) wcVar.f14161c, (bc1) wcVar.f14162d, wcVar.f14159a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t(Uri[] uriArr, ByteBuffer byteBuffer, boolean z2) {
        Object d02Var;
        if (this.C != null) {
            this.D = byteBuffer;
            this.E = z2;
            int length = uriArr.length;
            if (length == 1) {
                d02Var = s(uriArr[0]);
            } else {
                ez1[] ez1VarArr = new ez1[length];
                for (int i4 = 0; i4 < uriArr.length; i4++) {
                    ez1VarArr[i4] = s(uriArr[i4]);
                }
                d02Var = new d02(new qx1(5), ez1VarArr);
            }
            dw1 dw1Var = this.C;
            dw1Var.f7445c.b();
            wu1 wu1Var = dw1Var.f7444b;
            wu1Var.Q1();
            List listSingletonList = Collections.singletonList(d02Var);
            wu1Var.Q1();
            wu1Var.Q1();
            wu1Var.F1(wu1Var.f14324s0);
            wu1Var.W1();
            wu1Var.f14303a0++;
            ArrayList arrayList = wu1Var.K;
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < listSingletonList.size(); i10++) {
                rv1 rv1Var = new rv1((ez1) listSingletonList.get(i10), wu1Var.L);
                arrayList2.add(rv1Var);
                arrayList.add(i10, new uu1(rv1Var.f12543b, rv1Var.f12542a));
            }
            wu1Var.f14328w0 = new u02(new Random(wu1Var.f14328w0.f13401a.nextLong())).a(arrayList2.size());
            yv1 yv1Var = new yv1(arrayList, wu1Var.f14328w0);
            boolean zG = yv1Var.g();
            int i11 = yv1Var.f15414d;
            if (!zG && i11 < 0) {
                throw new vy1();
            }
            int iK = yv1Var.k(false);
            tv1 tv1VarK1 = wu1Var.K1(wu1Var.f14324s0, yv1Var, wu1Var.N1(yv1Var, iK, -9223372036854775807L));
            int i12 = tv1VarK1.f13343e;
            if (i12 == 1) {
                i12 = 1;
            } else if (yv1Var.g()) {
                i12 = 4;
            } else if (iK != -1) {
                if (iK >= i11) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            tv1 tv1VarL1 = wu1.L1(tv1VarK1, i12);
            dv1 dv1Var = wu1Var.H;
            long jU = zr0.u(-9223372036854775807L);
            u02 u02Var = wu1Var.f14328w0;
            dv1Var.getClass();
            dv1Var.C.c(17, new av1(arrayList2, u02Var, iK, jU)).a();
            wu1Var.I1(tv1VarL1, 0, (wu1Var.f14324s0.f13340b.f14018a.equals(tv1VarL1.f13340b.f14018a) || wu1Var.f14324s0.f13339a.g()) ? false : true, 4, wu1Var.H1(tv1VarL1), -1);
            dw1 dw1Var2 = this.C;
            dw1Var2.f7445c.b();
            wu1 wu1Var2 = dw1Var2.f7444b;
            wu1Var2.Q1();
            tv1 tv1Var = wu1Var2.f14324s0;
            if (tv1Var.f13343e == 1) {
                tv1 tv1VarE = tv1Var.e(null);
                tv1 tv1VarL2 = wu1.L1(tv1VarE, true != tv1VarE.f13339a.g() ? 2 : 4);
                wu1Var2.f14303a0++;
                wu1Var2.H.C.b(29).a();
                wu1Var2.I1(tv1VarL2, 1, false, 5, -9223372036854775807L, -1);
            }
            R.incrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.gw1
    public final void zzo() {
        zy zyVar = this.F;
        if (zyVar != null) {
            zyVar.zzD();
        }
    }

    @Override // com.google.android.gms.internal.ads.wt1
    public final void g(cm1 cm1Var, boolean z2) {
    }
}
