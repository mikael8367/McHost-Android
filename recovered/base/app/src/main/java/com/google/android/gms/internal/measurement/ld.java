package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Pair;
import cf.ii;
import com.google.android.gms.internal.ads.p20;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ld {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final m6 f17417i = new m6(14);
    public static final dd j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.google.android.gms.common.api.internal.j f17418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ib f17419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final la.i f17423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m6 f17424g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k9.e f17425h;

    static {
        a3 a3Var = a3.f17035c;
        int i4 = la.i.f26569c;
        j = new dd(a3Var, false, la.y.F);
    }

    public ld(ib ibVar, dd ddVar) {
        this.f17419b = ibVar;
        Context context = ibVar.f17325b;
        String str = ddVar.f17125d;
        if (str == null) {
            str = (String) ddVar.f17122a.apply(context);
            ddVar.f17125d = str;
        }
        this.f17420c = str;
        this.f17421d = "";
        this.f17422e = ddVar.f17123b;
        this.f17423f = ddVar.f17124c;
        this.f17418a = null;
        this.f17424g = new m6(15);
        this.f17425h = new k9.e(ibVar, str);
    }

    public final com.google.android.gms.common.api.internal.j a() {
        com.google.android.gms.common.api.internal.j jVar;
        com.google.android.gms.common.api.internal.j jVar2 = this.f17418a;
        if (jVar2 != null) {
            return jVar2;
        }
        synchronized (this) {
            try {
                jVar = this.f17418a;
                if (jVar == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                    try {
                        com.google.android.gms.common.api.internal.j jVarS = this.f17425h.s();
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        int i4 = ((com.google.android.gms.internal.ads.q3) jVarS.f6011e).f11888c - 2;
                        if (i4 == 15 || i4 == 16) {
                            jVar = jVarS;
                        } else {
                            ib ibVar = this.f17419b;
                            ibVar.f17330g.a();
                            if (this.f17422e || this.f17425h.u() || !((String) jVarS.f6008b).isEmpty()) {
                                final int i10 = 3;
                                ((pa.v0) ibVar.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.fd

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ ld f17180b;

                                    {
                                        this.f17180b = this;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        c1 c1Var;
                                        uc ucVar;
                                        pa.h0 h0VarA;
                                        pa.a aVarB;
                                        int i11 = 2;
                                        int i12 = 1;
                                        int i13 = 0;
                                        switch (i10) {
                                            case 0:
                                                this.f17180b.b();
                                                return;
                                            case 1:
                                                ld ldVar = this.f17180b;
                                                ib ibVar2 = ldVar.f17419b;
                                                String str = ldVar.f17420c;
                                                mf mfVar = qd.f17582a;
                                                c1 c1Var2 = c1.f17074c;
                                                byte b10 = (byte) (((byte) 2) | 1);
                                                Context context = ibVar2.f17325b;
                                                Pattern pattern = re.f17609a;
                                                v7.n nVar = new v7.n(context);
                                                nVar.z("phenotype");
                                                nVar.C("all_accounts.pb");
                                                Uri uriD = nVar.D();
                                                if (uriD == null) {
                                                    throw new NullPointerException("Null uri");
                                                }
                                                uc ucVarU = uc.u();
                                                if (ucVarU == null) {
                                                    throw new NullPointerException("Null schema");
                                                }
                                                mf mfVar2 = qd.f17582a;
                                                mfVar2.getClass();
                                                ka.h hVar = new ka.h(mfVar2);
                                                byte b11 = (byte) (b10 | 2);
                                                la.d dVar = la.g.f26565b;
                                                la.s sVar = la.s.f26582e;
                                                if (b11 != 3) {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    if ((b11 & 1) == 0) {
                                                        sb2.append(" useGeneratedExtensionRegistry");
                                                    }
                                                    if ((b11 & 2) == 0) {
                                                        sb2.append(" enableTracing");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                }
                                                df dfVar = new df(uriD, ucVarU, hVar, sVar);
                                                we.d dVar2 = qd.f17584c;
                                                if (dVar2 == null) {
                                                    synchronized (qd.f17583b) {
                                                        try {
                                                            dVar2 = qd.f17584c;
                                                            if (dVar2 == null) {
                                                                HashMap map = new HashMap();
                                                                pa.s0 s0VarA = ibVar2.a();
                                                                ne neVar = (ne) ibVar2.f17329f.get();
                                                                gf gfVar = gf.f17254a;
                                                                cf.th.j(!map.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                map.put("singleproc", gfVar);
                                                                we.d dVar3 = new we.d(s0VarA, neVar, map);
                                                                qd.f17584c = dVar3;
                                                                dVar2 = dVar3;
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    i12 = 1;
                                                    ibVar2 = ibVar2;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dVar2.f34990b;
                                                Pair pairCreate = (Pair) concurrentHashMap.get(uriD);
                                                if (pairCreate == null) {
                                                    cf.th.j(uriD.isHierarchical(), "Uri must be hierarchical: %s", uriD);
                                                    String lastPathSegment = uriD.getLastPathSegment();
                                                    int i14 = ka.g.f25514a;
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = "";
                                                    }
                                                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    cf.th.j((iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uriD);
                                                    gf gfVar2 = (gf) ((HashMap) dVar2.f34994f).get("singleproc");
                                                    cf.th.j(gfVar2 != null ? i12 : 0, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                    String lastPathSegment2 = uriD.getLastPathSegment();
                                                    if (lastPathSegment2 == null) {
                                                        lastPathSegment2 = "";
                                                    }
                                                    int iLastIndexOf2 = lastPathSegment2.lastIndexOf(46);
                                                    if (iLastIndexOf2 != -1) {
                                                        lastPathSegment2 = lastPathSegment2.substring(0, iLastIndexOf2);
                                                    }
                                                    pa.s sVarG = pa.m0.g(pa.m0.d(uriD), (yb) dVar2.f34993e, pa.d0.f29830a);
                                                    Executor executor = (Executor) dVar2.f34991c;
                                                    ne neVar2 = (ne) dVar2.f34992d;
                                                    gfVar2.getClass();
                                                    nf nfVar = new nf(ucVarU, x0.a());
                                                    pa.p0 p0VarD = pa.m0.d(uriD);
                                                    c1Var = c1Var2;
                                                    c1 c1Var3 = new c1(19);
                                                    p20 p20Var = new p20();
                                                    p20Var.f11501h = new Object();
                                                    ucVar = ucVarU;
                                                    p20Var.f11502i = new com.google.android.gms.internal.p000firebaseauthapi.j7(19);
                                                    p20Var.j = null;
                                                    p20Var.f11494a = lastPathSegment2;
                                                    p20Var.f11495b = pa.m0.e(p0VarD);
                                                    p20Var.f11496c = nfVar;
                                                    p20Var.f11497d = new pa.w0(executor);
                                                    p20Var.f11498e = neVar2;
                                                    p20Var.f11499f = hVar;
                                                    p20Var.f11500g = c1Var3;
                                                    ff ffVar = new ff(p20Var, sVarG);
                                                    if (!sVar.isEmpty()) {
                                                        td tdVar = new td(i12, sVar, executor);
                                                        synchronized (ffVar.f17197g) {
                                                            ffVar.f17199i.add(tdVar);
                                                        }
                                                    }
                                                    pairCreate = Pair.create(ffVar, dfVar);
                                                    Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriD, pairCreate);
                                                    if (pair != null) {
                                                        pairCreate = pair;
                                                    }
                                                    break;
                                                } else {
                                                    c1Var = c1Var2;
                                                    ucVar = ucVarU;
                                                }
                                                ff ffVar2 = (ff) pairCreate.first;
                                                df dfVar2 = (df) pairCreate.second;
                                                if (dfVar.equals(dfVar2)) {
                                                    pa.t tVarA = ffVar2.a(new jd(str, 1), ibVar2.a());
                                                    tVarA.a(new hd(ldVar, tVarA, 0), ibVar2.a());
                                                    return;
                                                }
                                                String strS = ii.s("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", uc.class.getSimpleName(), uriD);
                                                cf.th.j(uriD.equals(dfVar2.f17126a), strS, "uri");
                                                cf.th.j(ucVar.equals(dfVar2.f17127b), strS, "schema");
                                                cf.th.j(hVar.equals(dfVar2.f17128c), strS, "handler");
                                                cf.th.j(sVar.equals(dfVar2.f17129d), strS, "migrations");
                                                Object obj = c1Var;
                                                cf.th.j(obj.equals(obj), strS, "variantConfig");
                                                throw new IllegalArgumentException(ii.s(strS, "unknown"));
                                            case 2:
                                                ld ldVar2 = this.f17180b;
                                                vd vdVar = ldVar2.f17419b.f17332i;
                                                boolean z2 = ldVar2.f17422e;
                                                id idVar = id.f17336a;
                                                yd ydVar = (yd) vdVar.f17724c.get();
                                                if (ydVar == null && !z2) {
                                                    pa.p0 p0Var = pa.p0.f29868b;
                                                    return;
                                                }
                                                if ((vdVar.f17726e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = vdVar.f17727f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i15 = vdVar.f17726e;
                                                            if ((i15 & 64) == 0) {
                                                                copyOnWriteArrayList.add(idVar);
                                                                vdVar.f17726e = i15 | 64;
                                                            }
                                                        } catch (Throwable th3) {
                                                            throw th3;
                                                        }
                                                        break;
                                                    }
                                                }
                                                if (vdVar.f17729h == null) {
                                                    synchronized (vdVar.f17728g) {
                                                        try {
                                                            if (vdVar.f17729h == null) {
                                                                if (ydVar == null) {
                                                                    ydVar = ud.f17687a;
                                                                }
                                                                Context context2 = vdVar.f17722a;
                                                                if (za.i(context2)) {
                                                                    h0VarA = ((zb) vdVar.f17725d.get()).a(new d6(vdVar, ydVar));
                                                                    vdVar.f17729h = h0VarA;
                                                                } else {
                                                                    sd sdVar = sd.f17640b;
                                                                    ka.j jVar3 = vdVar.f17723b;
                                                                    h0VarA = pa.m0.g(za.h(context2, Executors.callable(sdVar, null), (Executor) jVar3.get()), new td(i13, vdVar, ydVar), (Executor) jVar3.get());
                                                                    vdVar.f17729h = h0VarA;
                                                                }
                                                                h0VarA.a(new rd(h0VarA, i11), (Executor) vdVar.f17723b.get());
                                                            }
                                                        } catch (Throwable th4) {
                                                            throw th4;
                                                        }
                                                        break;
                                                    }
                                                    return;
                                                }
                                                return;
                                            default:
                                                ld ldVar3 = this.f17180b;
                                                com.google.android.gms.common.api.internal.j jVarA = ldVar3.a();
                                                String str2 = (String) jVarA.f6008b;
                                                ib ibVar3 = ldVar3.f17419b;
                                                ka.j jVar4 = ibVar3.f17327d;
                                                zd zdVarB = ibVar3.f17330g.b();
                                                boolean z8 = zdVarB.f17872i;
                                                if (zdVarB.j) {
                                                    if (ka.g.a(str2) && !z8) {
                                                        pa.p0 p0Var2 = pa.p0.f29868b;
                                                        return;
                                                    }
                                                    pb pbVarU = sb.u();
                                                    com.google.android.gms.internal.ads.q3 q3Var = (com.google.android.gms.internal.ads.q3) jVarA.f6011e;
                                                    int i16 = q3Var.f11887b;
                                                    qb qbVarT = rb.t();
                                                    qbVarT.c();
                                                    ((rb) qbVarT.f17106b).u(i16);
                                                    int i17 = q3Var.f11888c;
                                                    qbVarT.c();
                                                    ((rb) qbVarT.f17106b).v(i17);
                                                    rb rbVar = (rb) qbVarT.f();
                                                    pbVarU.c();
                                                    ((sb) pbVarU.f17106b).w(rbVar);
                                                    if (!ka.g.a(str2)) {
                                                        pbVarU.c();
                                                        ((sb) pbVarU.f17106b).v(str2);
                                                    }
                                                    if (z8) {
                                                        String str3 = ldVar3.f17420c;
                                                        pbVarU.c();
                                                        ((sb) pbVarU.f17106b).x(str3);
                                                    }
                                                    zb zbVar = (zb) jVar4.get();
                                                    sb sbVar = (sb) pbVarU.f();
                                                    va vaVar = zbVar.f17861a;
                                                    com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                                                    mVarD.f6021d = new m6(sbVar, 7);
                                                    mVarD.f6018a = new v8.d[]{h.f17261a};
                                                    mVarD.f6019b = false;
                                                    aVarB = zb.b(vaVar.c(0, mVarD.c()).continueWithTask(pa.d0.f29830a, new d6(i12, vaVar, sbVar)));
                                                } else {
                                                    if (ka.g.a(str2)) {
                                                        pa.p0 p0Var3 = pa.p0.f29868b;
                                                        return;
                                                    }
                                                    zb zbVar2 = (zb) jVar4.get();
                                                    zbVar2.getClass();
                                                    str2.getClass();
                                                    aVarB = zb.b(zbVar2.f17861a.d(str2));
                                                }
                                                pa.m0.a(aVarB, xb.class, new gd(ldVar3, i13), ibVar3.a());
                                                return;
                                        }
                                    }
                                });
                                ibVar.f17324a.A((r0) jVarS.f6009c, this.f17423f, this.f17420c);
                                if (!this.f17421d.equals("")) {
                                    final int i11 = 1;
                                    ((pa.v0) ibVar.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.fd

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final /* synthetic */ ld f17180b;

                                        {
                                            this.f17180b = this;
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            c1 c1Var;
                                            uc ucVar;
                                            pa.h0 h0VarA;
                                            pa.a aVarB;
                                            int i12 = 2;
                                            int i13 = 1;
                                            int i14 = 0;
                                            switch (i11) {
                                                case 0:
                                                    this.f17180b.b();
                                                    return;
                                                case 1:
                                                    ld ldVar = this.f17180b;
                                                    ib ibVar2 = ldVar.f17419b;
                                                    String str = ldVar.f17420c;
                                                    mf mfVar = qd.f17582a;
                                                    c1 c1Var2 = c1.f17074c;
                                                    byte b10 = (byte) (((byte) 2) | 1);
                                                    Context context = ibVar2.f17325b;
                                                    Pattern pattern = re.f17609a;
                                                    v7.n nVar = new v7.n(context);
                                                    nVar.z("phenotype");
                                                    nVar.C("all_accounts.pb");
                                                    Uri uriD = nVar.D();
                                                    if (uriD == null) {
                                                        throw new NullPointerException("Null uri");
                                                    }
                                                    uc ucVarU = uc.u();
                                                    if (ucVarU == null) {
                                                        throw new NullPointerException("Null schema");
                                                    }
                                                    mf mfVar2 = qd.f17582a;
                                                    mfVar2.getClass();
                                                    ka.h hVar = new ka.h(mfVar2);
                                                    byte b11 = (byte) (b10 | 2);
                                                    la.d dVar = la.g.f26565b;
                                                    la.s sVar = la.s.f26582e;
                                                    if (b11 != 3) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        if ((b11 & 1) == 0) {
                                                            sb2.append(" useGeneratedExtensionRegistry");
                                                        }
                                                        if ((b11 & 2) == 0) {
                                                            sb2.append(" enableTracing");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                    }
                                                    df dfVar = new df(uriD, ucVarU, hVar, sVar);
                                                    we.d dVar2 = qd.f17584c;
                                                    if (dVar2 == null) {
                                                        synchronized (qd.f17583b) {
                                                            try {
                                                                dVar2 = qd.f17584c;
                                                                if (dVar2 == null) {
                                                                    HashMap map = new HashMap();
                                                                    pa.s0 s0VarA = ibVar2.a();
                                                                    ne neVar = (ne) ibVar2.f17329f.get();
                                                                    gf gfVar = gf.f17254a;
                                                                    cf.th.j(!map.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                    map.put("singleproc", gfVar);
                                                                    we.d dVar3 = new we.d(s0VarA, neVar, map);
                                                                    qd.f17584c = dVar3;
                                                                    dVar2 = dVar3;
                                                                }
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        i13 = 1;
                                                        ibVar2 = ibVar2;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dVar2.f34990b;
                                                    Pair pairCreate = (Pair) concurrentHashMap.get(uriD);
                                                    if (pairCreate == null) {
                                                        cf.th.j(uriD.isHierarchical(), "Uri must be hierarchical: %s", uriD);
                                                        String lastPathSegment = uriD.getLastPathSegment();
                                                        int i15 = ka.g.f25514a;
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = "";
                                                        }
                                                        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        cf.th.j((iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uriD);
                                                        gf gfVar2 = (gf) ((HashMap) dVar2.f34994f).get("singleproc");
                                                        cf.th.j(gfVar2 != null ? i13 : 0, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                        String lastPathSegment2 = uriD.getLastPathSegment();
                                                        if (lastPathSegment2 == null) {
                                                            lastPathSegment2 = "";
                                                        }
                                                        int iLastIndexOf2 = lastPathSegment2.lastIndexOf(46);
                                                        if (iLastIndexOf2 != -1) {
                                                            lastPathSegment2 = lastPathSegment2.substring(0, iLastIndexOf2);
                                                        }
                                                        pa.s sVarG = pa.m0.g(pa.m0.d(uriD), (yb) dVar2.f34993e, pa.d0.f29830a);
                                                        Executor executor = (Executor) dVar2.f34991c;
                                                        ne neVar2 = (ne) dVar2.f34992d;
                                                        gfVar2.getClass();
                                                        nf nfVar = new nf(ucVarU, x0.a());
                                                        pa.p0 p0VarD = pa.m0.d(uriD);
                                                        c1Var = c1Var2;
                                                        c1 c1Var3 = new c1(19);
                                                        p20 p20Var = new p20();
                                                        p20Var.f11501h = new Object();
                                                        ucVar = ucVarU;
                                                        p20Var.f11502i = new com.google.android.gms.internal.p000firebaseauthapi.j7(19);
                                                        p20Var.j = null;
                                                        p20Var.f11494a = lastPathSegment2;
                                                        p20Var.f11495b = pa.m0.e(p0VarD);
                                                        p20Var.f11496c = nfVar;
                                                        p20Var.f11497d = new pa.w0(executor);
                                                        p20Var.f11498e = neVar2;
                                                        p20Var.f11499f = hVar;
                                                        p20Var.f11500g = c1Var3;
                                                        ff ffVar = new ff(p20Var, sVarG);
                                                        if (!sVar.isEmpty()) {
                                                            td tdVar = new td(i13, sVar, executor);
                                                            synchronized (ffVar.f17197g) {
                                                                ffVar.f17199i.add(tdVar);
                                                            }
                                                        }
                                                        pairCreate = Pair.create(ffVar, dfVar);
                                                        Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriD, pairCreate);
                                                        if (pair != null) {
                                                            pairCreate = pair;
                                                        }
                                                        break;
                                                    } else {
                                                        c1Var = c1Var2;
                                                        ucVar = ucVarU;
                                                    }
                                                    ff ffVar2 = (ff) pairCreate.first;
                                                    df dfVar2 = (df) pairCreate.second;
                                                    if (dfVar.equals(dfVar2)) {
                                                        pa.t tVarA = ffVar2.a(new jd(str, 1), ibVar2.a());
                                                        tVarA.a(new hd(ldVar, tVarA, 0), ibVar2.a());
                                                        return;
                                                    }
                                                    String strS = ii.s("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", uc.class.getSimpleName(), uriD);
                                                    cf.th.j(uriD.equals(dfVar2.f17126a), strS, "uri");
                                                    cf.th.j(ucVar.equals(dfVar2.f17127b), strS, "schema");
                                                    cf.th.j(hVar.equals(dfVar2.f17128c), strS, "handler");
                                                    cf.th.j(sVar.equals(dfVar2.f17129d), strS, "migrations");
                                                    Object obj = c1Var;
                                                    cf.th.j(obj.equals(obj), strS, "variantConfig");
                                                    throw new IllegalArgumentException(ii.s(strS, "unknown"));
                                                case 2:
                                                    ld ldVar2 = this.f17180b;
                                                    vd vdVar = ldVar2.f17419b.f17332i;
                                                    boolean z2 = ldVar2.f17422e;
                                                    id idVar = id.f17336a;
                                                    yd ydVar = (yd) vdVar.f17724c.get();
                                                    if (ydVar == null && !z2) {
                                                        pa.p0 p0Var = pa.p0.f29868b;
                                                        return;
                                                    }
                                                    if ((vdVar.f17726e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = vdVar.f17727f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i16 = vdVar.f17726e;
                                                                if ((i16 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(idVar);
                                                                    vdVar.f17726e = i16 | 64;
                                                                }
                                                            } catch (Throwable th3) {
                                                                throw th3;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    if (vdVar.f17729h == null) {
                                                        synchronized (vdVar.f17728g) {
                                                            try {
                                                                if (vdVar.f17729h == null) {
                                                                    if (ydVar == null) {
                                                                        ydVar = ud.f17687a;
                                                                    }
                                                                    Context context2 = vdVar.f17722a;
                                                                    if (za.i(context2)) {
                                                                        h0VarA = ((zb) vdVar.f17725d.get()).a(new d6(vdVar, ydVar));
                                                                        vdVar.f17729h = h0VarA;
                                                                    } else {
                                                                        sd sdVar = sd.f17640b;
                                                                        ka.j jVar3 = vdVar.f17723b;
                                                                        h0VarA = pa.m0.g(za.h(context2, Executors.callable(sdVar, null), (Executor) jVar3.get()), new td(i14, vdVar, ydVar), (Executor) jVar3.get());
                                                                        vdVar.f17729h = h0VarA;
                                                                    }
                                                                    h0VarA.a(new rd(h0VarA, i12), (Executor) vdVar.f17723b.get());
                                                                }
                                                            } catch (Throwable th4) {
                                                                throw th4;
                                                            }
                                                            break;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ld ldVar3 = this.f17180b;
                                                    com.google.android.gms.common.api.internal.j jVarA = ldVar3.a();
                                                    String str2 = (String) jVarA.f6008b;
                                                    ib ibVar3 = ldVar3.f17419b;
                                                    ka.j jVar4 = ibVar3.f17327d;
                                                    zd zdVarB = ibVar3.f17330g.b();
                                                    boolean z8 = zdVarB.f17872i;
                                                    if (zdVarB.j) {
                                                        if (ka.g.a(str2) && !z8) {
                                                            pa.p0 p0Var2 = pa.p0.f29868b;
                                                            return;
                                                        }
                                                        pb pbVarU = sb.u();
                                                        com.google.android.gms.internal.ads.q3 q3Var = (com.google.android.gms.internal.ads.q3) jVarA.f6011e;
                                                        int i17 = q3Var.f11887b;
                                                        qb qbVarT = rb.t();
                                                        qbVarT.c();
                                                        ((rb) qbVarT.f17106b).u(i17);
                                                        int i18 = q3Var.f11888c;
                                                        qbVarT.c();
                                                        ((rb) qbVarT.f17106b).v(i18);
                                                        rb rbVar = (rb) qbVarT.f();
                                                        pbVarU.c();
                                                        ((sb) pbVarU.f17106b).w(rbVar);
                                                        if (!ka.g.a(str2)) {
                                                            pbVarU.c();
                                                            ((sb) pbVarU.f17106b).v(str2);
                                                        }
                                                        if (z8) {
                                                            String str3 = ldVar3.f17420c;
                                                            pbVarU.c();
                                                            ((sb) pbVarU.f17106b).x(str3);
                                                        }
                                                        zb zbVar = (zb) jVar4.get();
                                                        sb sbVar = (sb) pbVarU.f();
                                                        va vaVar = zbVar.f17861a;
                                                        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                                                        mVarD.f6021d = new m6(sbVar, 7);
                                                        mVarD.f6018a = new v8.d[]{h.f17261a};
                                                        mVarD.f6019b = false;
                                                        aVarB = zb.b(vaVar.c(0, mVarD.c()).continueWithTask(pa.d0.f29830a, new d6(i13, vaVar, sbVar)));
                                                    } else {
                                                        if (ka.g.a(str2)) {
                                                            pa.p0 p0Var3 = pa.p0.f29868b;
                                                            return;
                                                        }
                                                        zb zbVar2 = (zb) jVar4.get();
                                                        zbVar2.getClass();
                                                        str2.getClass();
                                                        aVarB = zb.b(zbVar2.f17861a.d(str2));
                                                    }
                                                    pa.m0.a(aVarB, xb.class, new gd(ldVar3, i14), ibVar3.a());
                                                    return;
                                            }
                                        }
                                    });
                                }
                                if (this.f17425h.u()) {
                                    final int i12 = 2;
                                    ((pa.v0) ibVar.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.fd

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final /* synthetic */ ld f17180b;

                                        {
                                            this.f17180b = this;
                                        }

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            c1 c1Var;
                                            uc ucVar;
                                            pa.h0 h0VarA;
                                            pa.a aVarB;
                                            int i13 = 2;
                                            int i14 = 1;
                                            int i15 = 0;
                                            switch (i12) {
                                                case 0:
                                                    this.f17180b.b();
                                                    return;
                                                case 1:
                                                    ld ldVar = this.f17180b;
                                                    ib ibVar2 = ldVar.f17419b;
                                                    String str = ldVar.f17420c;
                                                    mf mfVar = qd.f17582a;
                                                    c1 c1Var2 = c1.f17074c;
                                                    byte b10 = (byte) (((byte) 2) | 1);
                                                    Context context = ibVar2.f17325b;
                                                    Pattern pattern = re.f17609a;
                                                    v7.n nVar = new v7.n(context);
                                                    nVar.z("phenotype");
                                                    nVar.C("all_accounts.pb");
                                                    Uri uriD = nVar.D();
                                                    if (uriD == null) {
                                                        throw new NullPointerException("Null uri");
                                                    }
                                                    uc ucVarU = uc.u();
                                                    if (ucVarU == null) {
                                                        throw new NullPointerException("Null schema");
                                                    }
                                                    mf mfVar2 = qd.f17582a;
                                                    mfVar2.getClass();
                                                    ka.h hVar = new ka.h(mfVar2);
                                                    byte b11 = (byte) (b10 | 2);
                                                    la.d dVar = la.g.f26565b;
                                                    la.s sVar = la.s.f26582e;
                                                    if (b11 != 3) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        if ((b11 & 1) == 0) {
                                                            sb2.append(" useGeneratedExtensionRegistry");
                                                        }
                                                        if ((b11 & 2) == 0) {
                                                            sb2.append(" enableTracing");
                                                        }
                                                        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                    }
                                                    df dfVar = new df(uriD, ucVarU, hVar, sVar);
                                                    we.d dVar2 = qd.f17584c;
                                                    if (dVar2 == null) {
                                                        synchronized (qd.f17583b) {
                                                            try {
                                                                dVar2 = qd.f17584c;
                                                                if (dVar2 == null) {
                                                                    HashMap map = new HashMap();
                                                                    pa.s0 s0VarA = ibVar2.a();
                                                                    ne neVar = (ne) ibVar2.f17329f.get();
                                                                    gf gfVar = gf.f17254a;
                                                                    cf.th.j(!map.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                    map.put("singleproc", gfVar);
                                                                    we.d dVar3 = new we.d(s0VarA, neVar, map);
                                                                    qd.f17584c = dVar3;
                                                                    dVar2 = dVar3;
                                                                }
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                            break;
                                                        }
                                                    } else {
                                                        i14 = 1;
                                                        ibVar2 = ibVar2;
                                                    }
                                                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dVar2.f34990b;
                                                    Pair pairCreate = (Pair) concurrentHashMap.get(uriD);
                                                    if (pairCreate == null) {
                                                        cf.th.j(uriD.isHierarchical(), "Uri must be hierarchical: %s", uriD);
                                                        String lastPathSegment = uriD.getLastPathSegment();
                                                        int i16 = ka.g.f25514a;
                                                        if (lastPathSegment == null) {
                                                            lastPathSegment = "";
                                                        }
                                                        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                        cf.th.j((iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uriD);
                                                        gf gfVar2 = (gf) ((HashMap) dVar2.f34994f).get("singleproc");
                                                        cf.th.j(gfVar2 != null ? i14 : 0, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                        String lastPathSegment2 = uriD.getLastPathSegment();
                                                        if (lastPathSegment2 == null) {
                                                            lastPathSegment2 = "";
                                                        }
                                                        int iLastIndexOf2 = lastPathSegment2.lastIndexOf(46);
                                                        if (iLastIndexOf2 != -1) {
                                                            lastPathSegment2 = lastPathSegment2.substring(0, iLastIndexOf2);
                                                        }
                                                        pa.s sVarG = pa.m0.g(pa.m0.d(uriD), (yb) dVar2.f34993e, pa.d0.f29830a);
                                                        Executor executor = (Executor) dVar2.f34991c;
                                                        ne neVar2 = (ne) dVar2.f34992d;
                                                        gfVar2.getClass();
                                                        nf nfVar = new nf(ucVarU, x0.a());
                                                        pa.p0 p0VarD = pa.m0.d(uriD);
                                                        c1Var = c1Var2;
                                                        c1 c1Var3 = new c1(19);
                                                        p20 p20Var = new p20();
                                                        p20Var.f11501h = new Object();
                                                        ucVar = ucVarU;
                                                        p20Var.f11502i = new com.google.android.gms.internal.p000firebaseauthapi.j7(19);
                                                        p20Var.j = null;
                                                        p20Var.f11494a = lastPathSegment2;
                                                        p20Var.f11495b = pa.m0.e(p0VarD);
                                                        p20Var.f11496c = nfVar;
                                                        p20Var.f11497d = new pa.w0(executor);
                                                        p20Var.f11498e = neVar2;
                                                        p20Var.f11499f = hVar;
                                                        p20Var.f11500g = c1Var3;
                                                        ff ffVar = new ff(p20Var, sVarG);
                                                        if (!sVar.isEmpty()) {
                                                            td tdVar = new td(i14, sVar, executor);
                                                            synchronized (ffVar.f17197g) {
                                                                ffVar.f17199i.add(tdVar);
                                                            }
                                                        }
                                                        pairCreate = Pair.create(ffVar, dfVar);
                                                        Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriD, pairCreate);
                                                        if (pair != null) {
                                                            pairCreate = pair;
                                                        }
                                                        break;
                                                    } else {
                                                        c1Var = c1Var2;
                                                        ucVar = ucVarU;
                                                    }
                                                    ff ffVar2 = (ff) pairCreate.first;
                                                    df dfVar2 = (df) pairCreate.second;
                                                    if (dfVar.equals(dfVar2)) {
                                                        pa.t tVarA = ffVar2.a(new jd(str, 1), ibVar2.a());
                                                        tVarA.a(new hd(ldVar, tVarA, 0), ibVar2.a());
                                                        return;
                                                    }
                                                    String strS = ii.s("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", uc.class.getSimpleName(), uriD);
                                                    cf.th.j(uriD.equals(dfVar2.f17126a), strS, "uri");
                                                    cf.th.j(ucVar.equals(dfVar2.f17127b), strS, "schema");
                                                    cf.th.j(hVar.equals(dfVar2.f17128c), strS, "handler");
                                                    cf.th.j(sVar.equals(dfVar2.f17129d), strS, "migrations");
                                                    Object obj = c1Var;
                                                    cf.th.j(obj.equals(obj), strS, "variantConfig");
                                                    throw new IllegalArgumentException(ii.s(strS, "unknown"));
                                                case 2:
                                                    ld ldVar2 = this.f17180b;
                                                    vd vdVar = ldVar2.f17419b.f17332i;
                                                    boolean z2 = ldVar2.f17422e;
                                                    id idVar = id.f17336a;
                                                    yd ydVar = (yd) vdVar.f17724c.get();
                                                    if (ydVar == null && !z2) {
                                                        pa.p0 p0Var = pa.p0.f29868b;
                                                        return;
                                                    }
                                                    if ((vdVar.f17726e & 64) == 0) {
                                                        CopyOnWriteArrayList copyOnWriteArrayList = vdVar.f17727f;
                                                        synchronized (copyOnWriteArrayList) {
                                                            try {
                                                                int i17 = vdVar.f17726e;
                                                                if ((i17 & 64) == 0) {
                                                                    copyOnWriteArrayList.add(idVar);
                                                                    vdVar.f17726e = i17 | 64;
                                                                }
                                                            } catch (Throwable th3) {
                                                                throw th3;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    if (vdVar.f17729h == null) {
                                                        synchronized (vdVar.f17728g) {
                                                            try {
                                                                if (vdVar.f17729h == null) {
                                                                    if (ydVar == null) {
                                                                        ydVar = ud.f17687a;
                                                                    }
                                                                    Context context2 = vdVar.f17722a;
                                                                    if (za.i(context2)) {
                                                                        h0VarA = ((zb) vdVar.f17725d.get()).a(new d6(vdVar, ydVar));
                                                                        vdVar.f17729h = h0VarA;
                                                                    } else {
                                                                        sd sdVar = sd.f17640b;
                                                                        ka.j jVar3 = vdVar.f17723b;
                                                                        h0VarA = pa.m0.g(za.h(context2, Executors.callable(sdVar, null), (Executor) jVar3.get()), new td(i15, vdVar, ydVar), (Executor) jVar3.get());
                                                                        vdVar.f17729h = h0VarA;
                                                                    }
                                                                    h0VarA.a(new rd(h0VarA, i13), (Executor) vdVar.f17723b.get());
                                                                }
                                                            } catch (Throwable th4) {
                                                                throw th4;
                                                            }
                                                            break;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                default:
                                                    ld ldVar3 = this.f17180b;
                                                    com.google.android.gms.common.api.internal.j jVarA = ldVar3.a();
                                                    String str2 = (String) jVarA.f6008b;
                                                    ib ibVar3 = ldVar3.f17419b;
                                                    ka.j jVar4 = ibVar3.f17327d;
                                                    zd zdVarB = ibVar3.f17330g.b();
                                                    boolean z8 = zdVarB.f17872i;
                                                    if (zdVarB.j) {
                                                        if (ka.g.a(str2) && !z8) {
                                                            pa.p0 p0Var2 = pa.p0.f29868b;
                                                            return;
                                                        }
                                                        pb pbVarU = sb.u();
                                                        com.google.android.gms.internal.ads.q3 q3Var = (com.google.android.gms.internal.ads.q3) jVarA.f6011e;
                                                        int i18 = q3Var.f11887b;
                                                        qb qbVarT = rb.t();
                                                        qbVarT.c();
                                                        ((rb) qbVarT.f17106b).u(i18);
                                                        int i19 = q3Var.f11888c;
                                                        qbVarT.c();
                                                        ((rb) qbVarT.f17106b).v(i19);
                                                        rb rbVar = (rb) qbVarT.f();
                                                        pbVarU.c();
                                                        ((sb) pbVarU.f17106b).w(rbVar);
                                                        if (!ka.g.a(str2)) {
                                                            pbVarU.c();
                                                            ((sb) pbVarU.f17106b).v(str2);
                                                        }
                                                        if (z8) {
                                                            String str3 = ldVar3.f17420c;
                                                            pbVarU.c();
                                                            ((sb) pbVarU.f17106b).x(str3);
                                                        }
                                                        zb zbVar = (zb) jVar4.get();
                                                        sb sbVar = (sb) pbVarU.f();
                                                        va vaVar = zbVar.f17861a;
                                                        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                                                        mVarD.f6021d = new m6(sbVar, 7);
                                                        mVarD.f6018a = new v8.d[]{h.f17261a};
                                                        mVarD.f6019b = false;
                                                        aVarB = zb.b(vaVar.c(0, mVarD.c()).continueWithTask(pa.d0.f29830a, new d6(i14, vaVar, sbVar)));
                                                    } else {
                                                        if (ka.g.a(str2)) {
                                                            pa.p0 p0Var3 = pa.p0.f29868b;
                                                            return;
                                                        }
                                                        zb zbVar2 = (zb) jVar4.get();
                                                        zbVar2.getClass();
                                                        str2.getClass();
                                                        aVarB = zb.b(zbVar2.f17861a.d(str2));
                                                    }
                                                    pa.m0.a(aVarB, xb.class, new gd(ldVar3, i15), ibVar3.a());
                                                    return;
                                            }
                                        }
                                    });
                                }
                                jVar = jVarS;
                            } else {
                                final int i13 = 0;
                                ((pa.v0) ibVar.a()).execute(new Runnable(this) { // from class: com.google.android.gms.internal.measurement.fd

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ ld f17180b;

                                    {
                                        this.f17180b = this;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        c1 c1Var;
                                        uc ucVar;
                                        pa.h0 h0VarA;
                                        pa.a aVarB;
                                        int i14 = 2;
                                        int i15 = 1;
                                        int i16 = 0;
                                        switch (i13) {
                                            case 0:
                                                this.f17180b.b();
                                                return;
                                            case 1:
                                                ld ldVar = this.f17180b;
                                                ib ibVar2 = ldVar.f17419b;
                                                String str = ldVar.f17420c;
                                                mf mfVar = qd.f17582a;
                                                c1 c1Var2 = c1.f17074c;
                                                byte b10 = (byte) (((byte) 2) | 1);
                                                Context context = ibVar2.f17325b;
                                                Pattern pattern = re.f17609a;
                                                v7.n nVar = new v7.n(context);
                                                nVar.z("phenotype");
                                                nVar.C("all_accounts.pb");
                                                Uri uriD = nVar.D();
                                                if (uriD == null) {
                                                    throw new NullPointerException("Null uri");
                                                }
                                                uc ucVarU = uc.u();
                                                if (ucVarU == null) {
                                                    throw new NullPointerException("Null schema");
                                                }
                                                mf mfVar2 = qd.f17582a;
                                                mfVar2.getClass();
                                                ka.h hVar = new ka.h(mfVar2);
                                                byte b11 = (byte) (b10 | 2);
                                                la.d dVar = la.g.f26565b;
                                                la.s sVar = la.s.f26582e;
                                                if (b11 != 3) {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    if ((b11 & 1) == 0) {
                                                        sb2.append(" useGeneratedExtensionRegistry");
                                                    }
                                                    if ((b11 & 2) == 0) {
                                                        sb2.append(" enableTracing");
                                                    }
                                                    throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
                                                }
                                                df dfVar = new df(uriD, ucVarU, hVar, sVar);
                                                we.d dVar2 = qd.f17584c;
                                                if (dVar2 == null) {
                                                    synchronized (qd.f17583b) {
                                                        try {
                                                            dVar2 = qd.f17584c;
                                                            if (dVar2 == null) {
                                                                HashMap map = new HashMap();
                                                                pa.s0 s0VarA = ibVar2.a();
                                                                ne neVar = (ne) ibVar2.f17329f.get();
                                                                gf gfVar = gf.f17254a;
                                                                cf.th.j(!map.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
                                                                map.put("singleproc", gfVar);
                                                                we.d dVar3 = new we.d(s0VarA, neVar, map);
                                                                qd.f17584c = dVar3;
                                                                dVar2 = dVar3;
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                        break;
                                                    }
                                                } else {
                                                    i15 = 1;
                                                    ibVar2 = ibVar2;
                                                }
                                                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) dVar2.f34990b;
                                                Pair pairCreate = (Pair) concurrentHashMap.get(uriD);
                                                if (pairCreate == null) {
                                                    cf.th.j(uriD.isHierarchical(), "Uri must be hierarchical: %s", uriD);
                                                    String lastPathSegment = uriD.getLastPathSegment();
                                                    int i17 = ka.g.f25514a;
                                                    if (lastPathSegment == null) {
                                                        lastPathSegment = "";
                                                    }
                                                    int iLastIndexOf = lastPathSegment.lastIndexOf(46);
                                                    cf.th.j((iLastIndexOf == -1 ? "" : lastPathSegment.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uriD);
                                                    gf gfVar2 = (gf) ((HashMap) dVar2.f34994f).get("singleproc");
                                                    cf.th.j(gfVar2 != null ? i15 : 0, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                                                    String lastPathSegment2 = uriD.getLastPathSegment();
                                                    if (lastPathSegment2 == null) {
                                                        lastPathSegment2 = "";
                                                    }
                                                    int iLastIndexOf2 = lastPathSegment2.lastIndexOf(46);
                                                    if (iLastIndexOf2 != -1) {
                                                        lastPathSegment2 = lastPathSegment2.substring(0, iLastIndexOf2);
                                                    }
                                                    pa.s sVarG = pa.m0.g(pa.m0.d(uriD), (yb) dVar2.f34993e, pa.d0.f29830a);
                                                    Executor executor = (Executor) dVar2.f34991c;
                                                    ne neVar2 = (ne) dVar2.f34992d;
                                                    gfVar2.getClass();
                                                    nf nfVar = new nf(ucVarU, x0.a());
                                                    pa.p0 p0VarD = pa.m0.d(uriD);
                                                    c1Var = c1Var2;
                                                    c1 c1Var3 = new c1(19);
                                                    p20 p20Var = new p20();
                                                    p20Var.f11501h = new Object();
                                                    ucVar = ucVarU;
                                                    p20Var.f11502i = new com.google.android.gms.internal.p000firebaseauthapi.j7(19);
                                                    p20Var.j = null;
                                                    p20Var.f11494a = lastPathSegment2;
                                                    p20Var.f11495b = pa.m0.e(p0VarD);
                                                    p20Var.f11496c = nfVar;
                                                    p20Var.f11497d = new pa.w0(executor);
                                                    p20Var.f11498e = neVar2;
                                                    p20Var.f11499f = hVar;
                                                    p20Var.f11500g = c1Var3;
                                                    ff ffVar = new ff(p20Var, sVarG);
                                                    if (!sVar.isEmpty()) {
                                                        td tdVar = new td(i15, sVar, executor);
                                                        synchronized (ffVar.f17197g) {
                                                            ffVar.f17199i.add(tdVar);
                                                        }
                                                    }
                                                    pairCreate = Pair.create(ffVar, dfVar);
                                                    Pair pair = (Pair) concurrentHashMap.putIfAbsent(uriD, pairCreate);
                                                    if (pair != null) {
                                                        pairCreate = pair;
                                                    }
                                                    break;
                                                } else {
                                                    c1Var = c1Var2;
                                                    ucVar = ucVarU;
                                                }
                                                ff ffVar2 = (ff) pairCreate.first;
                                                df dfVar2 = (df) pairCreate.second;
                                                if (dfVar.equals(dfVar2)) {
                                                    pa.t tVarA = ffVar2.a(new jd(str, 1), ibVar2.a());
                                                    tVarA.a(new hd(ldVar, tVarA, 0), ibVar2.a());
                                                    return;
                                                }
                                                String strS = ii.s("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", uc.class.getSimpleName(), uriD);
                                                cf.th.j(uriD.equals(dfVar2.f17126a), strS, "uri");
                                                cf.th.j(ucVar.equals(dfVar2.f17127b), strS, "schema");
                                                cf.th.j(hVar.equals(dfVar2.f17128c), strS, "handler");
                                                cf.th.j(sVar.equals(dfVar2.f17129d), strS, "migrations");
                                                Object obj = c1Var;
                                                cf.th.j(obj.equals(obj), strS, "variantConfig");
                                                throw new IllegalArgumentException(ii.s(strS, "unknown"));
                                            case 2:
                                                ld ldVar2 = this.f17180b;
                                                vd vdVar = ldVar2.f17419b.f17332i;
                                                boolean z2 = ldVar2.f17422e;
                                                id idVar = id.f17336a;
                                                yd ydVar = (yd) vdVar.f17724c.get();
                                                if (ydVar == null && !z2) {
                                                    pa.p0 p0Var = pa.p0.f29868b;
                                                    return;
                                                }
                                                if ((vdVar.f17726e & 64) == 0) {
                                                    CopyOnWriteArrayList copyOnWriteArrayList = vdVar.f17727f;
                                                    synchronized (copyOnWriteArrayList) {
                                                        try {
                                                            int i18 = vdVar.f17726e;
                                                            if ((i18 & 64) == 0) {
                                                                copyOnWriteArrayList.add(idVar);
                                                                vdVar.f17726e = i18 | 64;
                                                            }
                                                        } catch (Throwable th3) {
                                                            throw th3;
                                                        }
                                                        break;
                                                    }
                                                }
                                                if (vdVar.f17729h == null) {
                                                    synchronized (vdVar.f17728g) {
                                                        try {
                                                            if (vdVar.f17729h == null) {
                                                                if (ydVar == null) {
                                                                    ydVar = ud.f17687a;
                                                                }
                                                                Context context2 = vdVar.f17722a;
                                                                if (za.i(context2)) {
                                                                    h0VarA = ((zb) vdVar.f17725d.get()).a(new d6(vdVar, ydVar));
                                                                    vdVar.f17729h = h0VarA;
                                                                } else {
                                                                    sd sdVar = sd.f17640b;
                                                                    ka.j jVar3 = vdVar.f17723b;
                                                                    h0VarA = pa.m0.g(za.h(context2, Executors.callable(sdVar, null), (Executor) jVar3.get()), new td(i16, vdVar, ydVar), (Executor) jVar3.get());
                                                                    vdVar.f17729h = h0VarA;
                                                                }
                                                                h0VarA.a(new rd(h0VarA, i14), (Executor) vdVar.f17723b.get());
                                                            }
                                                        } catch (Throwable th4) {
                                                            throw th4;
                                                        }
                                                        break;
                                                    }
                                                    return;
                                                }
                                                return;
                                            default:
                                                ld ldVar3 = this.f17180b;
                                                com.google.android.gms.common.api.internal.j jVarA = ldVar3.a();
                                                String str2 = (String) jVarA.f6008b;
                                                ib ibVar3 = ldVar3.f17419b;
                                                ka.j jVar4 = ibVar3.f17327d;
                                                zd zdVarB = ibVar3.f17330g.b();
                                                boolean z8 = zdVarB.f17872i;
                                                if (zdVarB.j) {
                                                    if (ka.g.a(str2) && !z8) {
                                                        pa.p0 p0Var2 = pa.p0.f29868b;
                                                        return;
                                                    }
                                                    pb pbVarU = sb.u();
                                                    com.google.android.gms.internal.ads.q3 q3Var = (com.google.android.gms.internal.ads.q3) jVarA.f6011e;
                                                    int i19 = q3Var.f11887b;
                                                    qb qbVarT = rb.t();
                                                    qbVarT.c();
                                                    ((rb) qbVarT.f17106b).u(i19);
                                                    int i110 = q3Var.f11888c;
                                                    qbVarT.c();
                                                    ((rb) qbVarT.f17106b).v(i110);
                                                    rb rbVar = (rb) qbVarT.f();
                                                    pbVarU.c();
                                                    ((sb) pbVarU.f17106b).w(rbVar);
                                                    if (!ka.g.a(str2)) {
                                                        pbVarU.c();
                                                        ((sb) pbVarU.f17106b).v(str2);
                                                    }
                                                    if (z8) {
                                                        String str3 = ldVar3.f17420c;
                                                        pbVarU.c();
                                                        ((sb) pbVarU.f17106b).x(str3);
                                                    }
                                                    zb zbVar = (zb) jVar4.get();
                                                    sb sbVar = (sb) pbVarU.f();
                                                    va vaVar = zbVar.f17861a;
                                                    com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                                                    mVarD.f6021d = new m6(sbVar, 7);
                                                    mVarD.f6018a = new v8.d[]{h.f17261a};
                                                    mVarD.f6019b = false;
                                                    aVarB = zb.b(vaVar.c(0, mVarD.c()).continueWithTask(pa.d0.f29830a, new d6(i15, vaVar, sbVar)));
                                                } else {
                                                    if (ka.g.a(str2)) {
                                                        pa.p0 p0Var3 = pa.p0.f29868b;
                                                        return;
                                                    }
                                                    zb zbVar2 = (zb) jVar4.get();
                                                    zbVar2.getClass();
                                                    str2.getClass();
                                                    aVarB = zb.b(zbVar2.f17861a.d(str2));
                                                }
                                                pa.m0.a(aVarB, xb.class, new gd(ldVar3, i16), ibVar3.a());
                                                return;
                                        }
                                    }
                                });
                                jVar = new com.google.android.gms.common.api.internal.j(ce.A(), (com.google.android.gms.internal.ads.q3) jVarS.f6011e);
                            }
                        }
                        if (!this.f17422e || ((com.google.android.gms.internal.ads.q3) jVar.f6011e).f11888c != 17) {
                            this.f17418a = jVar;
                        }
                    } catch (Throwable th2) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return jVar;
    }

    public final void b() {
        k9.e eVar = this.f17425h;
        ib ibVar = (ib) eVar.f25506b;
        zb zbVar = (zb) ibVar.f17327d.get();
        String str = (String) eVar.f25508d;
        zbVar.getClass();
        str.getClass();
        va vaVar = zbVar.f17861a;
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6021d = new od(str, 1);
        pa.t tVarF = pa.m0.f(zb.b(vaVar.c(0, mVarD.c()).continueWith(pa.d0.f29830a, new c1(13))), a3.f17036d, ibVar.a());
        gd gdVar = new gd(eVar, 1);
        ib ibVar2 = this.f17419b;
        pa.m0.g(tVarF, gdVar, ibVar2.a()).a(new hd(this, tVarF, 1), ibVar2.a());
    }
}
