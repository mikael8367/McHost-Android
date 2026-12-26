package gf;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.PowerManager;
import android.util.Log;
import cf.al;
import cf.bd;
import cf.be;
import cf.bl;
import cf.cd;
import cf.df;
import cf.h7;
import cf.j5;
import cf.j6;
import cf.jj;
import cf.kd;
import cf.kj;
import cf.l3;
import cf.mi;
import cf.n5;
import cf.ni;
import cf.od;
import cf.p4;
import cf.pd;
import cf.qk;
import cf.rk;
import cf.sj;
import cf.sk;
import cf.tk;
import cf.v8;
import cf.wa;
import cf.zc;
import cf.zk;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends androidx.lifecycle.z0 {
    public ug.b2 A;
    public final xg.h1 B;
    public final xg.s0 C;
    public final xg.h1 D;
    public final xg.s0 E;
    public final xg.s0 F;
    public final xg.h1 G;
    public final xg.s0 H;
    public final xg.h1 I;
    public final xg.s0 J;
    public final vf.k K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kj f22865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p4 f22866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qk f22867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jj f22868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final od f22869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bl f22870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final wa f22871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h7 f22872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ve.d0 f22873i;
    public final ve.f j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f22874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final xg.s0 f22875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final xg.h1 f22876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final xg.s0 f22877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final xg.s0 f22878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final xg.h1 f22879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final xg.s0 f22880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final xg.h1 f22881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final xg.s0 f22882s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final xg.h1 f22883t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final xg.s0 f22884u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final xg.s0 f22885v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final xg.h1 f22886w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final xg.s0 f22887x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final zg.d f22888y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ug.b2 f22889z;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public interface a {
    }

    public z(kj serverRepository, p4 fileRepository, qk whitelistRepository, jj serverPreparationRepository, od paperJarRepository, bl worldPresets, wa pluginRepository, h7 modpackInstallRepository, ve.d0 timeManager, ve.f accountManager, bf.c2 remoteHost, af.x liveMapRepository, Context context) {
        kotlin.jvm.internal.m.f(serverRepository, "serverRepository");
        kotlin.jvm.internal.m.f(fileRepository, "fileRepository");
        kotlin.jvm.internal.m.f(whitelistRepository, "whitelistRepository");
        kotlin.jvm.internal.m.f(serverPreparationRepository, "serverPreparationRepository");
        kotlin.jvm.internal.m.f(paperJarRepository, "paperJarRepository");
        kotlin.jvm.internal.m.f(worldPresets, "worldPresets");
        kotlin.jvm.internal.m.f(pluginRepository, "pluginRepository");
        kotlin.jvm.internal.m.f(modpackInstallRepository, "modpackInstallRepository");
        kotlin.jvm.internal.m.f(timeManager, "timeManager");
        kotlin.jvm.internal.m.f(accountManager, "accountManager");
        kotlin.jvm.internal.m.f(remoteHost, "remoteHost");
        kotlin.jvm.internal.m.f(liveMapRepository, "liveMapRepository");
        kotlin.jvm.internal.m.f(context, "context");
        this.f22865a = serverRepository;
        this.f22866b = fileRepository;
        this.f22867c = whitelistRepository;
        this.f22868d = serverPreparationRepository;
        this.f22869e = paperJarRepository;
        this.f22870f = worldPresets;
        this.f22871g = pluginRepository;
        this.f22872h = modpackInstallRepository;
        this.f22873i = timeManager;
        this.j = accountManager;
        this.f22874k = context;
        xg.g gVar = timeManager.f34338u;
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        xg.e1 e1VarA = xg.z0.a(2);
        Boolean bool = Boolean.FALSE;
        this.f22875l = xg.k.x(gVar, aVarJ, e1VarA, bool);
        xg.h1 h1VarC = xg.k.c(bool);
        this.f22876m = h1VarC;
        this.f22877n = new xg.s0(h1VarC);
        ag.c cVar = null;
        androidx.room.m mVar = new androidx.room.m(6, new androidx.room.m(1, serverRepository.b(), this), new o0(this, cVar, 1));
        n4.a aVarJ2 = androidx.lifecycle.t0.j(this);
        xg.b1 b1Var = xg.z0.f36222a;
        wf.t tVar = wf.t.f35060a;
        this.f22878o = xg.k.x(mVar, aVarJ2, b1Var, tVar);
        xg.h1 h1VarC2 = xg.k.c(bool);
        this.f22879p = h1VarC2;
        this.f22880q = new xg.s0(h1VarC2);
        xg.h1 h1VarC3 = xg.k.c(bool);
        this.f22881r = h1VarC3;
        this.f22882s = new xg.s0(h1VarC3);
        xg.h1 h1VarC4 = xg.k.c(bool);
        this.f22883t = h1VarC4;
        this.f22884u = new xg.s0(h1VarC4);
        xg.k.c(bool);
        this.f22885v = xg.k.x(timeManager.f34339v, androidx.lifecycle.t0.j(this), xg.z0.a(2), 1);
        xg.k.c(wf.u.f35061a);
        wf.v vVar = wf.v.f35062a;
        xg.k.c(vVar);
        xg.h1 h1VarC5 = xg.k.c(tVar);
        this.f22886w = h1VarC5;
        this.f22887x = new xg.s0(h1VarC5);
        ug.c2 c2VarE = ug.e0.e();
        bh.d dVar = bh.d.f2868b;
        this.f22888y = ug.e0.b(sj.q(c2VarE, dVar));
        xg.h1 h1VarC6 = xg.k.c(new pd(null, null, null, null, null, 63));
        this.B = h1VarC6;
        this.C = new xg.s0(h1VarC6);
        xg.h1 h1VarC7 = xg.k.c(null);
        this.D = h1VarC7;
        this.E = new xg.s0(h1VarC7);
        this.F = modpackInstallRepository.f3862f;
        xg.h1 h1VarC8 = xg.k.c(null);
        this.G = h1VarC8;
        this.H = new xg.s0(h1VarC8);
        xg.h1 h1VarC9 = xg.k.c(vVar);
        this.I = h1VarC9;
        this.J = new xg.s0(h1VarC9);
        this.K = j5.z(new w(this, 0));
        r();
        ug.e0.D(androidx.lifecycle.t0.j(this), dVar, null, new e5.a(this, cVar, 10), 2);
    }

    public static final /* synthetic */ ve.f a(z zVar) {
        return zVar.j;
    }

    public static final /* synthetic */ od b(z zVar) {
        return zVar.f22869e;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0295 A[Catch: all -> 0x02bd, TRY_LEAVE, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02c0 A[Catch: all -> 0x02bd, TRY_ENTER, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02c4 A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x02cd A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02d9 A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ee A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02f2 A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0304 A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0311 A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0314 A[Catch: all -> 0x02bd, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x036e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0371  */
    /* JADX WARN: Code duplicated, block: B:139:0x0374 A[Catch: all -> 0x02bd, TRY_LEAVE, TryCatch #20 {all -> 0x02bd, blocks: (B:139:0x0374, B:110:0x0287, B:112:0x0295, B:117:0x02c0, B:119:0x02c4, B:130:0x0311, B:132:0x0316, B:131:0x0314, B:121:0x02cd, B:123:0x02d9, B:124:0x02e2, B:125:0x02ee, B:127:0x02f2, B:128:0x0304), top: B:170:0x0287 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [cf.al, java.lang.Boolean, java.lang.Object, java.lang.String, java.util.List, kotlin.jvm.internal.c0] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    public static final Object c(z zVar, xe.g gVar, List list, String str, boolean z2, boolean z8, List list2, boolean z10, al alVar, Boolean bool, cg.c cVar) throws Throwable {
        g0 g0Var;
        int i4;
        od odVar;
        String str2;
        bg.a aVar;
        kotlin.jvm.internal.c0 c0Var;
        boolean z11;
        boolean z12;
        boolean z13;
        al alVar2;
        g0 g0Var2;
        boolean z14;
        al alVar3;
        boolean z15;
        boolean z16;
        xe.g gVar2;
        String str3;
        Boolean bool2;
        boolean z17;
        List list3;
        kotlin.jvm.internal.c0 c0Var2;
        List list4;
        xg.h1 h1Var;
        boolean z18;
        bh.d dVar;
        h0 h0Var;
        bg.a aVar2;
        kotlin.jvm.internal.c0 c0Var3;
        boolean z19;
        boolean z20;
        xg.h1 h1Var2;
        Exception exc;
        xg.h1 h1Var3;
        ?? r7;
        boolean z21;
        String message;
        String message2;
        bd bdVar;
        ag.h hVarPlus;
        af.k2 k2Var;
        int i10;
        xg.h1 h1Var4;
        Object obj;
        xg.h1 h1Var5;
        xg.h1 h1Var6 = zVar.D;
        od odVar2 = zVar.f22869e;
        if (cVar instanceof g0) {
            g0Var = (g0) cVar;
            int i11 = g0Var.K;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                g0Var.K = i11 - Integer.MIN_VALUE;
            } else {
                g0Var = new g0(zVar, cVar);
            }
        } else {
            g0Var = new g0(zVar, cVar);
        }
        Object obj2 = g0Var.I;
        bg.a aVar3 = bg.a.f2840a;
        int i12 = g0Var.K;
        vf.r rVar = vf.r.f34459a;
        if (i12 != 0) {
            if (i12 == 1) {
                boolean z22 = g0Var.G;
                boolean z23 = g0Var.F;
                z11 = g0Var.E;
                kotlin.jvm.internal.c0 c0Var4 = g0Var.C;
                Boolean bool3 = g0Var.f22425f;
                al alVar4 = g0Var.f22424e;
                List list5 = g0Var.f22423d;
                String str4 = g0Var.f22422c;
                List list6 = g0Var.f22421b;
                xe.g gVar3 = g0Var.f22420a;
                try {
                    n5.y(obj2);
                    aVar = aVar3;
                    alVar3 = alVar4;
                    h1Var = h1Var6;
                    odVar = odVar2;
                    str2 = "Creation ended: ";
                    str3 = str4;
                    z17 = z11;
                    bool2 = bool3;
                    i4 = 2;
                    g0Var2 = g0Var;
                    z15 = z23;
                    list3 = list5;
                    list4 = list6;
                    z16 = z22;
                    gVar2 = gVar3;
                    c0Var2 = c0Var4;
                    try {
                        try {
                            bh.e eVar = ug.p0.f33590a;
                            dVar = bh.d.f2868b;
                            try {
                                aVar2 = aVar;
                                int i13 = i4;
                                try {
                                    h0Var = new h0(zVar, c0Var2, z17, str3, bool2, z16, alVar3, list4, gVar2, z15, list3, null);
                                    g0Var2.f22420a = gVar2;
                                    z18 = false;
                                    obj = null;
                                    try {
                                        g0Var2.f22421b = null;
                                        g0Var2.f22422c = null;
                                        g0Var2.f22423d = null;
                                        g0Var2.f22424e = alVar3;
                                        g0Var2.f22425f = null;
                                        g0Var2.C = c0Var2;
                                        g0Var2.E = z17;
                                        g0Var2.F = z15;
                                        g0Var2.G = z16;
                                        g0Var2.K = i13;
                                        aVar = aVar2;
                                        if (ug.e0.P(dVar, h0Var, g0Var2) != aVar) {
                                            c0Var3 = c0Var2;
                                            z19 = z15;
                                            z20 = z17;
                                            h1Var4 = h1Var;
                                            cd cdVar = new cd(bd.f3309e, 0L, null, null, 14);
                                            h1Var4.getClass();
                                            h1Var5 = h1Var4;
                                            h1Var5.k(obj, cdVar);
                                            odVar.g(gVar2.f35954a);
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        aVar = aVar2;
                                        z11 = z17;
                                        odVar = odVar;
                                        c0Var = c0Var2;
                                        z14 = z18;
                                        h1Var2 = h1Var;
                                        exc = e;
                                        r7 = z14;
                                        h1Var3 = h1Var2;
                                        if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                                            z21 = exc instanceof CancellationException;
                                            if (z21) {
                                                message = zc.DOWNLOAD_CANCELLED.a();
                                            } else if (alVar3 != null) {
                                                String str5 = alVar3.f3261a.f5462a;
                                                message2 = exc.getMessage();
                                                if (message2 == null) {
                                                    message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                                                }
                                                message = qf.c.b(new Object[]{str5, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                                            } else if (exc instanceof be) {
                                                message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                                            } else {
                                                odVar.getClass();
                                                message = od.f(exc).getMessage();
                                            }
                                            if (z21) {
                                                bdVar = bd.C;
                                            } else {
                                                bdVar = bd.f3310f;
                                            }
                                            Log.w("McHostPaper", str2 + bdVar, exc);
                                            ug.x1 x1Var = ug.x1.f33620a;
                                            bh.e eVar2 = ug.p0.f33590a;
                                            hVarPlus = x1Var.plus(bh.d.f2868b);
                                            k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                                            g0Var2.f22420a = gVar2;
                                            g0Var2.f22421b = r7;
                                            g0Var2.f22422c = r7;
                                            g0Var2.f22423d = r7;
                                            g0Var2.f22424e = r7;
                                            g0Var2.f22425f = r7;
                                            g0Var2.C = r7;
                                            g0Var2.D = exc;
                                            g0Var2.E = z11;
                                            g0Var2.F = z15;
                                            g0Var2.G = z16;
                                            g0Var2.H = z21 ? 1 : 0;
                                            g0Var2.K = 3;
                                            if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                                                i10 = z21 ? 1 : 0;
                                                if (i10 != 0) {
                                                    throw exc;
                                                }
                                            }
                                            return aVar;
                                        }
                                        cd cdVar2 = new cd(bd.f3309e, 0L, null, null, 14);
                                        h1Var3.getClass();
                                        h1Var3.k(r7, cdVar2);
                                        odVar.g(gVar2.f35954a);
                                        return rVar;
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    aVar = aVar2;
                                    z18 = false;
                                    z11 = z17;
                                    odVar = odVar;
                                    c0Var = c0Var2;
                                    z14 = z18;
                                    h1Var2 = h1Var;
                                    exc = e;
                                    r7 = z14;
                                    h1Var3 = h1Var2;
                                    if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                                        z21 = exc instanceof CancellationException;
                                        if (z21) {
                                            message = zc.DOWNLOAD_CANCELLED.a();
                                        } else if (alVar3 != null) {
                                            String str6 = alVar3.f3261a.f5462a;
                                            message2 = exc.getMessage();
                                            if (message2 == null) {
                                                message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                                            }
                                            message = qf.c.b(new Object[]{str6, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                                        } else if (exc instanceof be) {
                                            message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                                        } else {
                                            odVar.getClass();
                                            message = od.f(exc).getMessage();
                                        }
                                        if (z21) {
                                            bdVar = bd.C;
                                        } else {
                                            bdVar = bd.f3310f;
                                        }
                                        Log.w("McHostPaper", str2 + bdVar, exc);
                                        ug.x1 x1Var2 = ug.x1.f33620a;
                                        bh.e eVar3 = ug.p0.f33590a;
                                        hVarPlus = x1Var2.plus(bh.d.f2868b);
                                        k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                                        g0Var2.f22420a = gVar2;
                                        g0Var2.f22421b = r7;
                                        g0Var2.f22422c = r7;
                                        g0Var2.f22423d = r7;
                                        g0Var2.f22424e = r7;
                                        g0Var2.f22425f = r7;
                                        g0Var2.C = r7;
                                        g0Var2.D = exc;
                                        g0Var2.E = z11;
                                        g0Var2.F = z15;
                                        g0Var2.G = z16;
                                        g0Var2.H = z21 ? 1 : 0;
                                        g0Var2.K = 3;
                                        if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                                            i10 = z21 ? 1 : 0;
                                            if (i10 != 0) {
                                                throw exc;
                                            }
                                        }
                                        return aVar;
                                    }
                                    cd cdVar3 = new cd(bd.f3309e, 0L, null, null, 14);
                                    h1Var3.getClass();
                                    h1Var3.k(r7, cdVar3);
                                    odVar.g(gVar2.f35954a);
                                    return rVar;
                                }
                            } catch (Exception e12) {
                                e = e12;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            odVar = odVar;
                        }
                    } catch (Exception e13) {
                        e = e13;
                    }
                } catch (Exception e14) {
                    aVar = aVar3;
                    alVar3 = alVar4;
                    gVar2 = gVar3;
                    str2 = "Creation ended: ";
                    g0Var2 = g0Var;
                    z15 = z23;
                    c0Var = c0Var4;
                    z16 = z22;
                    exc = e14;
                    h1Var3 = h1Var6;
                    odVar = odVar2;
                    r7 = 0;
                    if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                        z21 = exc instanceof CancellationException;
                        if (z21) {
                            message = zc.DOWNLOAD_CANCELLED.a();
                        } else if (alVar3 != null) {
                            String str7 = alVar3.f3261a.f5462a;
                            message2 = exc.getMessage();
                            if (message2 == null) {
                                message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                            }
                            message = qf.c.b(new Object[]{str7, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                        } else if (exc instanceof be) {
                            message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                        } else {
                            odVar.getClass();
                            message = od.f(exc).getMessage();
                        }
                        if (z21) {
                            bdVar = bd.C;
                        } else {
                            bdVar = bd.f3310f;
                        }
                        Log.w("McHostPaper", str2 + bdVar, exc);
                        ug.x1 x1Var3 = ug.x1.f33620a;
                        bh.e eVar4 = ug.p0.f33590a;
                        hVarPlus = x1Var3.plus(bh.d.f2868b);
                        k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                        g0Var2.f22420a = gVar2;
                        g0Var2.f22421b = r7;
                        g0Var2.f22422c = r7;
                        g0Var2.f22423d = r7;
                        g0Var2.f22424e = r7;
                        g0Var2.f22425f = r7;
                        g0Var2.C = r7;
                        g0Var2.D = exc;
                        g0Var2.E = z11;
                        g0Var2.F = z15;
                        g0Var2.G = z16;
                        g0Var2.H = z21 ? 1 : 0;
                        g0Var2.K = 3;
                        if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                            i10 = z21 ? 1 : 0;
                            if (i10 != 0) {
                                throw exc;
                            }
                        }
                        return aVar;
                    }
                    cd cdVar4 = new cd(bd.f3309e, 0L, null, null, 14);
                    h1Var3.getClass();
                    h1Var3.k(r7, cdVar4);
                    odVar.g(gVar2.f35954a);
                    return rVar;
                } catch (Throwable th3) {
                    th = th3;
                    gVar2 = gVar3;
                }
                return aVar;
            }
            if (i12 == 2) {
                boolean z24 = g0Var.G;
                z19 = g0Var.F;
                z20 = g0Var.E;
                c0Var3 = g0Var.C;
                al alVar5 = g0Var.f22424e;
                xe.g gVar4 = g0Var.f22420a;
                try {
                    n5.y(obj2);
                    h1Var4 = h1Var6;
                    odVar = odVar2;
                    str2 = "Creation ended: ";
                    aVar = aVar3;
                    alVar3 = alVar5;
                    gVar2 = gVar4;
                    obj = null;
                    g0Var2 = g0Var;
                    z16 = z24;
                    try {
                        cd cdVar5 = new cd(bd.f3309e, 0L, null, null, 14);
                        try {
                            h1Var4.getClass();
                            h1Var5 = h1Var4;
                            try {
                                h1Var5.k(obj, cdVar5);
                                odVar.g(gVar2.f35954a);
                            } catch (Exception e15) {
                                e = e15;
                                exc = e;
                                odVar = odVar;
                                c0Var = c0Var3;
                                z11 = z20;
                                z15 = z19;
                                r7 = obj;
                                h1Var3 = h1Var5;
                                try {
                                    if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                                        z21 = exc instanceof CancellationException;
                                        if (z21) {
                                            message = zc.DOWNLOAD_CANCELLED.a();
                                        } else if (alVar3 != null) {
                                            String str8 = alVar3.f3261a.f5462a;
                                            message2 = exc.getMessage();
                                            if (message2 == null) {
                                                message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                                            }
                                            message = qf.c.b(new Object[]{str8, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                                        } else if (exc instanceof be) {
                                            message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                                        } else {
                                            odVar.getClass();
                                            message = od.f(exc).getMessage();
                                        }
                                        if (z21) {
                                            bdVar = bd.C;
                                        } else {
                                            bdVar = bd.f3310f;
                                        }
                                        Log.w("McHostPaper", str2 + bdVar, exc);
                                        ug.x1 x1Var4 = ug.x1.f33620a;
                                        bh.e eVar5 = ug.p0.f33590a;
                                        hVarPlus = x1Var4.plus(bh.d.f2868b);
                                        k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                                        g0Var2.f22420a = gVar2;
                                        g0Var2.f22421b = r7;
                                        g0Var2.f22422c = r7;
                                        g0Var2.f22423d = r7;
                                        g0Var2.f22424e = r7;
                                        g0Var2.f22425f = r7;
                                        g0Var2.C = r7;
                                        g0Var2.D = exc;
                                        g0Var2.E = z11;
                                        g0Var2.F = z15;
                                        g0Var2.G = z16;
                                        g0Var2.H = z21 ? 1 : 0;
                                        g0Var2.K = 3;
                                        if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                                            i10 = z21 ? 1 : 0;
                                            if (i10 != 0) {
                                                throw exc;
                                            }
                                        }
                                        return aVar;
                                    }
                                    cd cdVar6 = new cd(bd.f3309e, 0L, null, null, 14);
                                    h1Var3.getClass();
                                    h1Var3.k(r7, cdVar6);
                                    odVar.g(gVar2.f35954a);
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            }
                        } catch (Exception e16) {
                            e = e16;
                            h1Var5 = h1Var4;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        h1Var5 = h1Var4;
                    }
                } catch (Exception e18) {
                    e = e18;
                    str2 = "Creation ended: ";
                    aVar = aVar3;
                    c0Var = c0Var3;
                    alVar3 = alVar5;
                    gVar2 = gVar4;
                    h1Var2 = h1Var6;
                    odVar = odVar2;
                    g0Var2 = g0Var;
                    z11 = z20;
                    z14 = false;
                    z16 = z24;
                    z15 = z19;
                    exc = e;
                    r7 = z14;
                    h1Var3 = h1Var2;
                    if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                        z21 = exc instanceof CancellationException;
                        if (z21) {
                            message = zc.DOWNLOAD_CANCELLED.a();
                        } else if (alVar3 != null) {
                            String str9 = alVar3.f3261a.f5462a;
                            message2 = exc.getMessage();
                            if (message2 == null) {
                                message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                            }
                            message = qf.c.b(new Object[]{str9, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                        } else if (exc instanceof be) {
                            message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                        } else {
                            odVar.getClass();
                            message = od.f(exc).getMessage();
                        }
                        if (z21) {
                            bdVar = bd.C;
                        } else {
                            bdVar = bd.f3310f;
                        }
                        Log.w("McHostPaper", str2 + bdVar, exc);
                        ug.x1 x1Var5 = ug.x1.f33620a;
                        bh.e eVar6 = ug.p0.f33590a;
                        hVarPlus = x1Var5.plus(bh.d.f2868b);
                        k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                        g0Var2.f22420a = gVar2;
                        g0Var2.f22421b = r7;
                        g0Var2.f22422c = r7;
                        g0Var2.f22423d = r7;
                        g0Var2.f22424e = r7;
                        g0Var2.f22425f = r7;
                        g0Var2.C = r7;
                        g0Var2.D = exc;
                        g0Var2.E = z11;
                        g0Var2.F = z15;
                        g0Var2.G = z16;
                        g0Var2.H = z21 ? 1 : 0;
                        g0Var2.K = 3;
                        if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                            i10 = z21 ? 1 : 0;
                            if (i10 != 0) {
                                throw exc;
                            }
                        }
                        return aVar;
                    }
                    cd cdVar7 = new cd(bd.f3309e, 0L, null, null, 14);
                    h1Var3.getClass();
                    h1Var3.k(r7, cdVar7);
                    odVar.g(gVar2.f35954a);
                    return rVar;
                } catch (Throwable th5) {
                    th = th5;
                    odVar = odVar2;
                    gVar2 = gVar4;
                }
            } else {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = g0Var.H;
                exc = g0Var.D;
                xe.g gVar5 = g0Var.f22420a;
                try {
                    n5.y(obj2);
                    gVar2 = gVar5;
                    odVar = odVar2;
                    if (i10 != 0) {
                        throw exc;
                    }
                    odVar.g(gVar2.f35954a);
                } catch (Throwable th6) {
                    th = th6;
                    gVar2 = gVar5;
                }
            }
            odVar = odVar2;
            odVar.g(gVar2.f35954a);
            throw th;
        }
        n5.y(obj2);
        String id2 = gVar.f35954a;
        odVar2.getClass();
        kotlin.jvm.internal.m.f(id2, "id");
        if (!odVar2.f4519f.add(id2)) {
            return rVar;
        }
        ConcurrentHashMap.KeySetView keySetView = p4.f4558a;
        String id3 = gVar.f35954a;
        kotlin.jvm.internal.m.f(id3, "id");
        p4.f4558a.add(id3);
        g0 g0Var3 = g0Var;
        xg.h1 h1Var7 = h1Var6;
        i4 = 2;
        odVar = odVar2;
        str2 = "Creation ended: ";
        aVar = aVar3;
        c0Var = new kotlin.jvm.internal.c0();
        xe.g gVarA = xe.g.a(gVar, null, 0L, 0L, xe.k.f35995a, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, "server.jar", null, true, "RESOLVING", null, null, null, null, null, null, null, null, null, null, -50855953, 63);
        c0Var.f26126a = gVarA;
        try {
            try {
                kj kjVar = zVar.f22865a;
                g0Var2 = g0Var3;
                try {
                    g0Var2.f22420a = gVar;
                    g0Var2.f22421b = list;
                    g0Var2.f22422c = str;
                    g0Var2.f22423d = list2;
                    alVar2 = alVar;
                    try {
                        g0Var2.f22424e = alVar2;
                        g0Var2.f22425f = bool;
                        g0Var2.C = c0Var;
                        z11 = z2;
                        try {
                            g0Var2.E = z11;
                            z12 = z8;
                            try {
                                g0Var2.F = z12;
                                z13 = z10;
                                try {
                                    g0Var2.G = z13;
                                    g0Var2.K = 1;
                                    try {
                                        aVar = aVar;
                                        if (kjVar.c(gVarA, g0Var2) != aVar) {
                                            str3 = str;
                                            alVar3 = alVar2;
                                            bool2 = bool;
                                            z17 = z11;
                                            z15 = z12;
                                            gVar2 = gVar;
                                            list3 = list2;
                                            c0Var2 = c0Var;
                                            list4 = list;
                                            z16 = z13;
                                            h1Var = h1Var7;
                                            bh.e eVar7 = ug.p0.f33590a;
                                            dVar = bh.d.f2868b;
                                            aVar2 = aVar;
                                            int i14 = i4;
                                            h0Var = new h0(zVar, c0Var2, z17, str3, bool2, z16, alVar3, list4, gVar2, z15, list3, null);
                                            g0Var2.f22420a = gVar2;
                                            z18 = false;
                                            obj = null;
                                            g0Var2.f22421b = null;
                                            g0Var2.f22422c = null;
                                            g0Var2.f22423d = null;
                                            g0Var2.f22424e = alVar3;
                                            g0Var2.f22425f = null;
                                            g0Var2.C = c0Var2;
                                            g0Var2.E = z17;
                                            g0Var2.F = z15;
                                            g0Var2.G = z16;
                                            g0Var2.K = i14;
                                            aVar = aVar2;
                                            if (ug.e0.P(dVar, h0Var, g0Var2) != aVar) {
                                                c0Var3 = c0Var2;
                                                z19 = z15;
                                                z20 = z17;
                                                h1Var4 = h1Var;
                                                cd cdVar8 = new cd(bd.f3309e, 0L, null, null, 14);
                                                h1Var4.getClass();
                                                h1Var5 = h1Var4;
                                                h1Var5.k(obj, cdVar8);
                                                odVar.g(gVar2.f35954a);
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        odVar = odVar;
                                        gVar2 = gVar;
                                        odVar.g(gVar2.f35954a);
                                        throw th;
                                    }
                                } catch (Exception e19) {
                                    e = e19;
                                    z14 = false;
                                    alVar3 = alVar2;
                                    z15 = z12;
                                    z16 = z13;
                                    gVar2 = gVar;
                                    h1Var2 = h1Var7;
                                    exc = e;
                                    r7 = z14;
                                    h1Var3 = h1Var2;
                                    if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                                        z21 = exc instanceof CancellationException;
                                        if (z21) {
                                            message = zc.DOWNLOAD_CANCELLED.a();
                                        } else if (alVar3 != null) {
                                            String str10 = alVar3.f3261a.f5462a;
                                            message2 = exc.getMessage();
                                            if (message2 == null) {
                                                message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                                            }
                                            message = qf.c.b(new Object[]{str10, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                                        } else if (exc instanceof be) {
                                            message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                                        } else {
                                            odVar.getClass();
                                            message = od.f(exc).getMessage();
                                        }
                                        if (z21) {
                                            bdVar = bd.C;
                                        } else {
                                            bdVar = bd.f3310f;
                                        }
                                        Log.w("McHostPaper", str2 + bdVar, exc);
                                        ug.x1 x1Var6 = ug.x1.f33620a;
                                        bh.e eVar8 = ug.p0.f33590a;
                                        hVarPlus = x1Var6.plus(bh.d.f2868b);
                                        k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                                        g0Var2.f22420a = gVar2;
                                        g0Var2.f22421b = r7;
                                        g0Var2.f22422c = r7;
                                        g0Var2.f22423d = r7;
                                        g0Var2.f22424e = r7;
                                        g0Var2.f22425f = r7;
                                        g0Var2.C = r7;
                                        g0Var2.D = exc;
                                        g0Var2.E = z11;
                                        g0Var2.F = z15;
                                        g0Var2.G = z16;
                                        g0Var2.H = z21 ? 1 : 0;
                                        g0Var2.K = 3;
                                        if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                                            i10 = z21 ? 1 : 0;
                                            if (i10 != 0) {
                                                throw exc;
                                            }
                                        }
                                        return aVar;
                                    }
                                    cd cdVar9 = new cd(bd.f3309e, 0L, null, null, 14);
                                    h1Var3.getClass();
                                    h1Var3.k(r7, cdVar9);
                                    odVar.g(gVar2.f35954a);
                                    return rVar;
                                }
                            } catch (Exception e20) {
                                e = e20;
                                z13 = z10;
                                z14 = false;
                                alVar3 = alVar2;
                                z15 = z12;
                                z16 = z13;
                                gVar2 = gVar;
                                h1Var2 = h1Var7;
                                exc = e;
                                r7 = z14;
                                h1Var3 = h1Var2;
                                if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                                    z21 = exc instanceof CancellationException;
                                    if (z21) {
                                        message = zc.DOWNLOAD_CANCELLED.a();
                                    } else if (alVar3 != null) {
                                        String str11 = alVar3.f3261a.f5462a;
                                        message2 = exc.getMessage();
                                        if (message2 == null) {
                                            message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                                        }
                                        message = qf.c.b(new Object[]{str11, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                                    } else if (exc instanceof be) {
                                        message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                                    } else {
                                        odVar.getClass();
                                        message = od.f(exc).getMessage();
                                    }
                                    if (z21) {
                                        bdVar = bd.C;
                                    } else {
                                        bdVar = bd.f3310f;
                                    }
                                    Log.w("McHostPaper", str2 + bdVar, exc);
                                    ug.x1 x1Var7 = ug.x1.f33620a;
                                    bh.e eVar9 = ug.p0.f33590a;
                                    hVarPlus = x1Var7.plus(bh.d.f2868b);
                                    k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                                    g0Var2.f22420a = gVar2;
                                    g0Var2.f22421b = r7;
                                    g0Var2.f22422c = r7;
                                    g0Var2.f22423d = r7;
                                    g0Var2.f22424e = r7;
                                    g0Var2.f22425f = r7;
                                    g0Var2.C = r7;
                                    g0Var2.D = exc;
                                    g0Var2.E = z11;
                                    g0Var2.F = z15;
                                    g0Var2.G = z16;
                                    g0Var2.H = z21 ? 1 : 0;
                                    g0Var2.K = 3;
                                    if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                                        i10 = z21 ? 1 : 0;
                                        if (i10 != 0) {
                                            throw exc;
                                        }
                                    }
                                    return aVar;
                                }
                                cd cdVar10 = new cd(bd.f3309e, 0L, null, null, 14);
                                h1Var3.getClass();
                                h1Var3.k(r7, cdVar10);
                                odVar.g(gVar2.f35954a);
                                return rVar;
                            }
                        } catch (Exception e21) {
                            e = e21;
                            z12 = z8;
                            z13 = z10;
                            z14 = false;
                            alVar3 = alVar2;
                            z15 = z12;
                            z16 = z13;
                            gVar2 = gVar;
                            h1Var2 = h1Var7;
                            exc = e;
                            r7 = z14;
                            h1Var3 = h1Var2;
                            if (kotlin.jvm.internal.m.a(((xe.g) c0Var.f26126a).f35978z, "READY")) {
                                z21 = exc instanceof CancellationException;
                                if (z21) {
                                    message = zc.DOWNLOAD_CANCELLED.a();
                                } else if (alVar3 != null) {
                                    String str12 = alVar3.f3261a.f5462a;
                                    message2 = exc.getMessage();
                                    if (message2 == null) {
                                        message2 = qf.c.f(R.string.ins_retry, "Please try again.");
                                    }
                                    message = qf.c.b(new Object[]{str12, message2}, R.string.ins_preset_failed, "%1$s could not be installed: %2$s");
                                } else if (exc instanceof be) {
                                    message = qf.c.b(new Object[]{exc.getMessage()}, R.string.t_acb8e8f345, "Plugin installation failed: %1$s");
                                } else {
                                    odVar.getClass();
                                    message = od.f(exc).getMessage();
                                }
                                if (z21) {
                                    bdVar = bd.C;
                                } else {
                                    bdVar = bd.f3310f;
                                }
                                Log.w("McHostPaper", str2 + bdVar, exc);
                                ug.x1 x1Var8 = ug.x1.f33620a;
                                bh.e eVar10 = ug.p0.f33590a;
                                hVarPlus = x1Var8.plus(bh.d.f2868b);
                                k2Var = new af.k2(zVar, c0Var, bdVar, message, null, 28);
                                g0Var2.f22420a = gVar2;
                                g0Var2.f22421b = r7;
                                g0Var2.f22422c = r7;
                                g0Var2.f22423d = r7;
                                g0Var2.f22424e = r7;
                                g0Var2.f22425f = r7;
                                g0Var2.C = r7;
                                g0Var2.D = exc;
                                g0Var2.E = z11;
                                g0Var2.F = z15;
                                g0Var2.G = z16;
                                g0Var2.H = z21 ? 1 : 0;
                                g0Var2.K = 3;
                                if (ug.e0.P(hVarPlus, k2Var, g0Var2) != aVar) {
                                    i10 = z21 ? 1 : 0;
                                    if (i10 != 0) {
                                        throw exc;
                                    }
                                }
                                return aVar;
                            }
                            cd cdVar11 = new cd(bd.f3309e, 0L, null, null, 14);
                            h1Var3.getClass();
                            h1Var3.k(r7, cdVar11);
                            odVar.g(gVar2.f35954a);
                            return rVar;
                        }
                    } catch (Exception e22) {
                        e = e22;
                        z11 = z2;
                    }
                } catch (Exception e23) {
                    e = e23;
                    z11 = z2;
                    z12 = z8;
                    z13 = z10;
                    alVar2 = alVar;
                }
            } catch (Exception e24) {
                e = e24;
                z11 = z2;
                z12 = z8;
                z13 = z10;
                alVar2 = alVar;
                g0Var2 = g0Var3;
            }
            return aVar;
        } catch (Throwable th8) {
            th = th8;
            odVar = odVar;
        }
        return rVar;
    }

    public static final xe.g d(z zVar, xe.g gVar) {
        zVar.getClass();
        String str = gVar.f35965m;
        String strU = u(str);
        return kotlin.jvm.internal.m.a(strU, str) ? gVar : xe.g.a(gVar, null, 0L, 0L, null, 0, 0, 0, 0, null, null, strU, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -4097, 63);
    }

    public static final boolean e(String str) {
        ServerProcess serverProcessB = rk.b();
        if (serverProcessB == null || !kotlin.jvm.internal.m.a(serverProcessB.f18728a.f35954a, str)) {
            return true;
        }
        return (serverProcessB.o0() || serverProcessB.W.f36175a.getValue() == xe.i.f35981b) ? false : true;
    }

    public static final void f(z zVar, String str) {
        Object objI;
        if (str != null) {
            zg.d dVar = tk.f4953a;
            Context context = zVar.f22874k;
            kotlin.jvm.internal.m.f(context, "context");
            int i4 = 0;
            ag.c cVar = null;
            try {
                Object systemService = context.getSystemService("connectivity");
                kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                int i10 = -1;
                if (intentRegisterReceiver != null) {
                    int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                    if (intExtra >= 0 && intExtra2 > 0) {
                        i10 = (intExtra * 100) / intExtra2;
                    }
                }
                boolean z2 = (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("plugged", 0) : 0) != 0;
                Object systemService2 = context.getSystemService("power");
                kotlin.jvm.internal.m.d(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                objI = Boolean.valueOf((connectivityManager.getActiveNetwork() != null && !connectivityManager.isActiveNetworkMetered()) && context.getCacheDir().getUsableSpace() >= 1073741824 && !((PowerManager) systemService2).isPowerSaveMode() && (z2 || i10 >= 30));
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            Object obj = Boolean.FALSE;
            if (objI instanceof vf.h) {
                objI = obj;
            }
            if (((Boolean) objI).booleanValue()) {
                od odVar = zVar.f22869e;
                Context context2 = zVar.f22874k;
                odVar.getClass();
                kotlin.jvm.internal.m.f(context2, "context");
                ConcurrentHashMap concurrentHashMap = odVar.f4517d;
                ug.h0 h0Var = (ug.h0) concurrentHashMap.get(str);
                if (h0Var == null || !h0Var.isActive()) {
                    concurrentHashMap.put(str, ug.e0.g(odVar.f4518e, null, new kd(str, odVar, context2, null), 3));
                }
                zg.d dVar2 = tk.f4953a;
                Context context3 = zVar.f22874k;
                kotlin.jvm.internal.m.f(context3, "context");
                ug.b2 b2Var = tk.f4954b;
                if (b2Var == null || !b2Var.isActive()) {
                    tk.f4954b = ug.e0.D(tk.f4953a, null, null, new sk(str, context3, cVar, i4), 3);
                }
            }
        }
    }

    public static final xe.g g(z zVar, xe.g gVar, boolean z2) {
        zVar.getClass();
        int i4 = gVar.f35961h;
        int iN = z2 ? l3.n(i4, 2, 10) : l3.n(i4, 2, 5);
        boolean z8 = z2 && gVar.f35969q;
        int iN2 = l3.n(gVar.f35962i, 2, Math.min(z2 ? 8 : 4, iN));
        int i10 = gVar.j;
        return xe.g.a(gVar, null, 0L, 0L, null, 0, iN, iN2, z2 ? l3.n(i10, 1, 20) : l3.n(i10, 1, 10), null, null, u(gVar.f35965m), false, false, null, z8, 0, null, gVar.f35973u, false, null, null, null, null, null, null, null, null, null, null, null, -1119105, 63);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static final String h(z zVar, String str, List list) {
        Object objI;
        zVar.getClass();
        String string = sg.k.V0(str).toString();
        if (sg.k.s0(string)) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_3de01f995d);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                string = (String) objI;
                if (string == null) {
                    string = "Minecraft Server";
                }
            } else {
                string = "Minecraft Server";
            }
        }
        String strT0 = sg.k.T0(48, string);
        ArrayList arrayList = new ArrayList(wf.n.T(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String lowerCase = ((xe.g) it.next()).f35955b.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        Set setS0 = wf.m.S0(arrayList);
        int i4 = 2;
        String str2 = strT0;
        while (true) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
            if (!setS0.contains(lowerCase2)) {
                return str2;
            }
            str2 = strT0 + ' ' + i4;
            i4++;
        }
    }

    public static final xe.g i(z zVar, xe.g gVar) {
        p4 p4Var = zVar.f22866b;
        xe.k kVar = gVar.f35958e;
        String str = gVar.f35973u;
        String str2 = gVar.f35972t;
        String strF = gVar.f35955b;
        if (kVar == xe.k.f35995a || kVar == xe.k.f35996b) {
            Context context = zVar.f22874k;
            p4Var.getClass();
            File fileW = p4.w(context, gVar);
            String str3 = str2 == null ? "server.jar" : str2;
            ni niVarE = p4Var.e(fileW, str3);
            String str4 = null;
            if (niVarE.i() || (gVar.f35977y && niVarE.b())) {
                String str5 = niVarE.f4455c;
                if (str5 != null && !sg.k.s0(str5)) {
                    str4 = str5;
                }
                String strF2 = sg.r.R(strF, "Paper server needs JAR") ? niVarE.f() : strF;
                if (!kotlin.jvm.internal.m.a(str, str4) || !kotlin.jvm.internal.m.a(strF, strF2) || !kotlin.jvm.internal.m.a(str2, str3)) {
                    return xe.g.a(gVar, strF2, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, str3, str4, false, null, null, null, null, null, null, null, null, null, null, null, -1572867, 63);
                }
            } else {
                mi miVarC = p4Var.c(fileW);
                ni niVar = miVarC.f4353c;
                if (miVarC.f4351a && niVar != null && miVarC.f4352b != null) {
                    String str6 = niVar.f4455c;
                    if (str6 != null && !sg.k.s0(str6)) {
                        str4 = str6;
                    }
                    String str7 = str4;
                    if (sg.r.R(strF, "Paper server needs JAR")) {
                        strF = niVar.f();
                    }
                    return xe.g.a(gVar, strF, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, miVarC.f4352b, str7, false, null, null, null, null, null, null, null, null, null, null, null, -1572867, 63);
                }
                String str8 = (sg.r.R(strF, "Paper server needs JAR") || x8.b.g("(?:Paper|Server JAR)\\s+\\d+(?:\\.\\d+){1,3}(?:\\s+\\d+)?", "compile(...)", strF, "input", strF)) ? "Server needs JAR" : strF;
                if (str != null || !kotlin.jvm.internal.m.a(strF, str8)) {
                    return xe.g.a(gVar, str8, 0L, 0L, null, 0, 0, 0, 0, null, null, null, false, false, null, false, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, null, -1048579, 63);
                }
            }
        }
        return gVar;
    }

    public static String u(String value) {
        xe.f fVar = xe.f.f35949a;
        kotlin.jvm.internal.m.f(value, "value");
        return sg.k.V0(xe.f.a(sg.r.U(xe.f.e(value), (char) 167, '&'))).toString();
    }

    public final void j(String id2) {
        kotlin.jvm.internal.m.f(id2, "id");
        h7 h7Var = this.f22872h;
        h7Var.getClass();
        ug.i1 i1Var = (ug.i1) h7Var.f3860d.get(id2);
        if (i1Var != null) {
            i1Var.cancel(null);
        }
    }

    public final void k() {
        Boolean bool = Boolean.FALSE;
        xg.h1 h1Var = this.f22883t;
        h1Var.getClass();
        h1Var.k(null, bool);
    }

    public final xg.s0 l() {
        return this.E;
    }

    public final xg.s0 m() {
        return this.C;
    }

    public final xg.s0 n() {
        return this.f22887x;
    }

    public final Object o(v8 v8Var, String str, int i4, xe.g gVar, List list, boolean z2, k kVar) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new f0(this, str, gVar, i4, v8Var, z2, list, null), kVar);
    }

    public final void p() {
        ug.b2 b2Var = this.A;
        ag.c cVar = null;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        pd pdVar = new pd(null, null, null, null, null, 62);
        xg.h1 h1Var = this.B;
        h1Var.getClass();
        h1Var.k(null, pdVar);
        this.A = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new a0.j(this, cVar, 28), 3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final pd q(pd paper) {
        String str;
        Object objI;
        Object obj;
        kotlin.jvm.internal.m.f(paper, "paper");
        Object obj2 = ((vf.i) this.K.getValue()).f34448a;
        Throwable thB = vf.i.b(obj2);
        if (thB == null) {
            Map pins = (Map) obj2;
            df dfVar = df.f3539a;
            kotlin.jvm.internal.m.f(pins, "pins");
            List listH0 = wf.m.H0(pins.keySet(), new j6(new bf.b(6), 2));
            String str2 = paper.f4605e;
            if (str2 == null) {
                obj = (String) wf.m.m0(listH0);
            } else {
                obj = pins.containsKey(str2) ? str2 : null;
                if (obj == null) {
                    obj = (String) wf.m.m0(listH0);
                }
            }
            return new pd(listH0, null, null, obj, wf.m.p0(paper.f4606f, pins.keySet()), 13);
        }
        Log.w("McHostPaper", "Purpur build list unreadable", thB);
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.pur_unavailable);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            str = (String) (objI instanceof vf.h ? null : objI);
            if (str == null) {
                str = "Purpur cannot be offered right now. Choose Paper instead.";
            }
        } else {
            str = "Purpur cannot be offered right now. Choose Paper instead.";
        }
        return new pd(null, str, null, null, null, 59);
    }

    public final void r() {
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        bh.e eVar = ug.p0.f33590a;
        ug.e0.D(aVarJ, bh.d.f2868b, null, new o0(this, null, 0), 2);
    }

    public final Object s(zk zkVar, lf.n2 n2Var) {
        bl blVar = this.f22870f;
        blVar.getClass();
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new af.f1(zkVar, blVar, (ag.c) null, 4), n2Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0024  */
    /* JADX WARN: Code duplicated, block: B:37:0x0056  */
    public final void t(String parentId, String str, boolean z2, kg.a aVar, kg.c cVar, boolean z8) {
        String str2;
        Object objI;
        String str3;
        Object objI2;
        kotlin.jvm.internal.m.f(parentId, "parentId");
        if (!z2) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.t_032137f24c);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                str3 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str3 == null) {
                    str3 = "Accept the Minecraft EULA before restoring a new server.";
                }
            } else {
                str3 = "Accept the Minecraft EULA before restoring a new server.";
            }
            cVar.invoke(str3);
            return;
        }
        qf.t.p(this.f22874k);
        ug.b2 b2Var = this.f22889z;
        if (b2Var == null || !b2Var.isActive()) {
            this.f22889z = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new q0(this, parentId, z8, str, aVar, cVar, null), 3);
            return;
        }
        Context context2 = qf.c.f30553c;
        if (context2 != null) {
            try {
                objI = context2.getString(R.string.t_78fbb87768);
            } catch (Throwable th3) {
                objI = n5.i(th3);
            }
            str2 = (String) (objI instanceof vf.h ? null : objI);
            if (str2 == null) {
                str2 = "Another server is being created.";
            }
        } else {
            str2 = "Another server is being created.";
        }
        cVar.invoke(str2);
    }
}
