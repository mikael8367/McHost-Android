package com.mcdroid.service;

import af.i1;
import af.k2;
import af.t3;
import af.x;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.room.l0;
import b5.q;
import bf.b1;
import bf.c2;
import bf.s3;
import bh.e;
import cf.f0;
import cf.g1;
import cf.j5;
import cf.kj;
import cf.kk;
import cf.n5;
import cf.p4;
import cf.p9;
import cf.qk;
import cf.rk;
import cf.sj;
import cf.th;
import cf.vj;
import cf.wa;
import cg.c;
import com.fatfrog.mchost.R;
import com.mcdroid.MainActivity;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.di.ServiceProvider;
import dagger.hilt.android.AndroidEntryPoint;
import df.f3;
import df.g2;
import df.h2;
import df.h3;
import df.i2;
import df.j3;
import df.l2;
import df.l3;
import df.l4;
import df.m2;
import df.n2;
import df.o2;
import df.o3;
import df.p2;
import df.q2;
import df.r2;
import df.s2;
import df.t2;
import df.u0;
import df.v2;
import df.v3;
import df.x3;
import df.z;
import ff.f;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.m;
import qf.r4;
import t2.l;
import t2.n;
import u2.b;
import ug.b2;
import ug.e0;
import ug.f2;
import ug.p0;
import ug.s;
import ve.d0;
import vf.h;
import vf.k;
import vf.r;
import wf.t;
import wf.u;
import wg.a;
import xe.g;
import xe.i;
import xe.j;
import xg.h1;
import xg.s0;
import xg.w0;
import ze.i0;
import ze.k0;
import ze.m0;
import zg.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
@AndroidEntryPoint
public final class ServerService extends z {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final List f18777k0 = th.F(1800L, 300L, 60L);
    public final h1 C;
    public final s0 D;
    public final ArrayList E;
    public final h1 F;
    public final s0 G;
    public final w0 H;
    public p4 I;
    public kj J;
    public qk K;
    public c2 L;
    public s3 M;
    public x N;
    public l4 O;
    public d0 P;
    public final k Q;
    public volatile boolean R;
    public NsdManager S;
    public t2 T;
    public b2 U;
    public b2 V;
    public volatile long W;
    public volatile boolean X;
    public final k Y;
    public volatile boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public volatile s f18778a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public volatile boolean f18779b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final h1 f18780c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f18781d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final s0 f18782d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h2 f18783e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public b2 f18784e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ServerProcess f18785f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public b2 f18786f0;
    public b2 g0;
    public final String h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public wa f18787i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public b2 f18788j0;

    public ServerService() {
        df.b2 b2Var = new df.b2(this);
        ug.c2 c2VarE = e0.e();
        e eVar = p0.f33590a;
        this.f18781d = e0.b(sj.q(c2VarE, bh.d.f2868b).plus(b2Var));
        this.f18783e = new h2(this);
        h1 h1VarC = xg.k.c(null);
        this.C = h1VarC;
        this.D = new s0(h1VarC);
        this.E = new ArrayList();
        h1 h1VarC2 = xg.k.c(t.f35060a);
        this.F = h1VarC2;
        this.G = new s0(h1VarC2);
        a aVar = a.f35065a;
        this.H = xg.k.b(0, 100, 1);
        this.Q = j5.z(new g2(this, 1));
        this.W = Long.MAX_VALUE;
        this.X = true;
        this.Y = j5.z(new g2(this, 2));
        h1 h1VarC3 = xg.k.c(qf.a.f30489a);
        this.f18780c0 = h1VarC3;
        this.f18782d0 = new s0(h1VarC3);
        this.h0 = "server_service_channel";
    }

    public static boolean D(ServerService serverService, g config, boolean z2, boolean z8, Long l10, long j, ug.t tVar, s sVar, int i4) {
        if ((i4 & 8) != 0) {
            l10 = null;
        }
        if ((i4 & 16) != 0) {
            j = 0;
        }
        if ((i4 & 32) != 0) {
            tVar = null;
        }
        if ((i4 & 64) != 0) {
            sVar = null;
        }
        serverService.getClass();
        m.f(config, "config");
        if (!serverService.B("STARTING", config.f35955b, l10 != null ? ServiceProvider.NAMED_REMOTE : "service")) {
            serverService.l("[McHost] Android does not allow starting a server while McHost is in the background. Open McHost to start it.");
            if (tVar != null) {
                tVar.U(new b1("BACKGROUND_START_BLOCKED"));
            }
            return false;
        }
        if (!z8 && sVar != null) {
            serverService.f18778a0 = sVar;
        }
        u0 u0Var = u0.f20196a;
        u0.c();
        e0.D(serverService.f18781d, null, null, new h3(serverService, config, tVar, z8, l10, j, z2, null), 3);
        return true;
    }

    public static /* synthetic */ Object G(ServerService serverService, String str, Long l10, long j, i0 i0Var, Boolean bool, c cVar, int i4) {
        boolean z2 = (i4 & 1) == 0;
        if ((i4 & 2) != 0) {
            str = null;
        }
        if ((i4 & 4) != 0) {
            l10 = null;
        }
        if ((i4 & 8) != 0) {
            j = 0;
        }
        if ((i4 & 16) != 0) {
            i0Var = null;
        }
        return serverService.F(z2, str, l10, j, i0Var, (i4 & 32) != 0 ? null : bool, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x0210  */
    /* JADX WARN: Code duplicated, block: B:87:0x0214  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
    
        if (r3 == r6) goto L80;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x01b2, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.mcdroid.service.ServerService r25, xe.g r26, boolean r27, cg.c r28) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcdroid.service.ServerService.b(com.mcdroid.service.ServerService, xe.g, boolean, cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    public static final void c(ServerService serverService, k0 k0Var, boolean z2) {
        String str;
        Object objI;
        ze.u0 u0VarN = ze.c.n(k0Var.f37342c, z2);
        if (u0VarN == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 33 || b.a(serverService, "android.permission.POST_NOTIFICATIONS") == 0) {
            NotificationManager notificationManager = (NotificationManager) serverService.getSystemService(NotificationManager.class);
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.sr_channel);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Server stopped";
                }
            } else {
                str = "Server stopped";
            }
            notificationManager.createNotificationChannel(new NotificationChannel("server_stopped", str, 3));
            Intent launchIntentForPackage = serverService.getPackageManager().getLaunchIntentForPackage(serverService.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent(serverService, (Class<?>) MainActivity.class);
            }
            PendingIntent activity = PendingIntent.getActivity(serverService, 5, launchIntentForPackage, 201326592);
            String strA = u0VarN.a(k0Var.f37344e);
            n nVar = new n(serverService, "server_stopped");
            nVar.f32777e = n.b(u0VarN.b());
            nVar.f32778f = n.b(strA);
            l lVar = new l();
            lVar.f32772b = n.b(strA);
            nVar.e(lVar);
            nVar.f32790s.icon = R.drawable.ic_stat_mchost;
            nVar.f32786o = -8995290;
            nVar.f32779g = activity;
            nVar.c(16, true);
            notificationManager.notify(5, nVar.a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0148  */
    /* JADX WARN: Code duplicated, block: B:68:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r11.r(r1) == r2) goto L32;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:57:0x010a, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(com.mcdroid.service.ServerService r10, ag.c r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcdroid.service.ServerService.d(com.mcdroid.service.ServerService, ag.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    public static final Object e(ServerService serverService, g gVar, boolean z2, c cVar) throws Throwable {
        n2 n2Var;
        if (cVar instanceof n2) {
            n2Var = (n2) cVar;
            int i4 = n2Var.f20065f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n2Var.f20065f = i4 - Integer.MIN_VALUE;
            } else {
                n2Var = new n2(serverService, cVar);
            }
        } else {
            n2Var = new n2(serverService, cVar);
        }
        Object obj = n2Var.f20063d;
        bg.a aVar = bg.a.f2840a;
        int i10 = n2Var.f20065f;
        r rVar = r.f34459a;
        try {
            if (i10 == 0) {
                n5.y(obj);
                serverService.w().I.j(null);
                if (serverService.I == null) {
                    m.l("fileRepository");
                    throw null;
                }
                File fileW = p4.w(serverService, gVar);
                try {
                    g1.q(fileW);
                    n2Var.f20060a = gVar;
                    n2Var.f20062c = z2;
                    n2Var.f20065f = 1;
                    if (serverService.y(gVar, fileW, z2, n2Var) == aVar) {
                        return aVar;
                    }
                } catch (Exception unused) {
                    serverService.l("[Plugin network] Voice settings need review; automatic voice relay is unavailable.");
                    return rVar;
                }
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        n5.y(obj);
                        return rVar;
                    }
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = n2Var.f20061b;
                    n5.y(obj);
                    throw th2;
                }
                z2 = n2Var.f20062c;
                gVar = n2Var.f20060a;
                n5.y(obj);
            }
            n2Var.f20060a = null;
            n2Var.f20062c = z2;
            n2Var.f20065f = 2;
            serverService = serverService.x(gVar, n2Var);
            return serverService == aVar ? aVar : rVar;
        } catch (Throwable th3) {
            n2Var.f20060a = null;
            n2Var.f20061b = th3;
            n2Var.f20062c = z2;
            n2Var.f20065f = 3;
            if (serverService.x(gVar, n2Var) == aVar) {
                return aVar;
            }
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fc A[Catch: Exception -> 0x0200, CancellationException -> 0x0206, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x0206, Exception -> 0x0200, blocks: (B:12:0x003a, B:112:0x01f8, B:114:0x01fc, B:109:0x01db), top: B:126:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3 A[Catch: Exception -> 0x00b7, CancellationException -> 0x00bd, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00bd, blocks: (B:31:0x007c, B:39:0x00af, B:41:0x00b3, B:36:0x0096), top: B:126:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x010a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0136  */
    /* JADX WARN: Code duplicated, block: B:74:0x014e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:79:0x015b A[PHI: r2 r5 r13 r14
      0x015b: PHI (r2v10 boolean) = (r2v6 boolean), (r2v16 boolean) binds: [B:61:0x0111, B:78:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r5v7 ??) = (r5v38 ??), (r5v13 ??) binds: [B:61:0x0111, B:78:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r13v4 cf.vj) = (r13v13 cf.vj), (r13v6 cf.vj) binds: [B:61:0x0111, B:78:0x015a] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r14v4 xe.g) = (r14v14 xe.g), (r14v6 xe.g) binds: [B:61:0x0111, B:78:0x015a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:0x015f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x0179  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final Object f(ServerService serverService, g gVar, c cVar) throws Throwable {
        r2 r2Var;
        Object objI;
        ?? r7;
        Object obj;
        boolean zBooleanValue;
        ?? r10;
        boolean z2;
        Object objP;
        g gVar2;
        vj vjVar;
        Object objI2;
        ?? r11;
        ?? r12;
        int i4;
        boolean z8;
        int i10;
        g gVar3;
        Object objP2;
        ?? r13;
        Object obj2;
        boolean zBooleanValue2;
        Object objI3;
        ?? r14;
        String str;
        String str2;
        vj vjVar2;
        Object objY;
        Object objP3;
        String str3;
        g gVar4 = gVar;
        serverService.getClass();
        if (cVar instanceof r2) {
            r2Var = (r2) cVar;
            int i11 = r2Var.D;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                r2Var.D = i11 - Integer.MIN_VALUE;
            } else {
                r2Var = new r2(serverService, cVar);
            }
        } else {
            r2Var = new r2(serverService, cVar);
        }
        Object objQ = r2Var.f20157f;
        bg.a aVar = bg.a.f2840a;
        ?? r15 = r2Var.D;
        int i12 = 3;
        int i13 = 2;
        int i14 = 8;
        int i15 = 1;
        ag.c cVar2 = null;
        try {
            try {
                try {
                    switch (r15) {
                        case 0:
                            n5.y(objQ);
                            vjVar2 = vj.f5120a;
                            if (!vj.c(vjVar2, gVar4.f35954a, 4)) {
                                try {
                                    wa waVarS = serverService.s();
                                    String str4 = gVar4.f35954a;
                                    r2Var.f20152a = gVar4;
                                    r2Var.f20153b = vjVar2;
                                    r2Var.D = 1;
                                    objY = waVarS.y(str4, new q(waVarS, str4, cVar2, i14), r2Var);
                                    if (objY == aVar) {
                                        return aVar;
                                    }
                                    str3 = (String) objY;
                                    if (str3 != null) {
                                        serverService.l(str3);
                                    }
                                } catch (Exception unused) {
                                    serverService.l("[Bedrock] The Bedrock download could not be installed; it is tried again at the next start.");
                                }
                            }
                            wa waVarS2 = serverService.s();
                            String str5 = gVar4.f35954a;
                            r2Var.f20152a = gVar4;
                            r2Var.f20153b = vjVar2;
                            r2Var.D = 2;
                            e eVar = p0.f33590a;
                            objP3 = e0.P(bh.d.f2868b, new p9(waVarS2, str5, cVar2, i15), r2Var);
                            if (objP3 == aVar) {
                                return aVar;
                            }
                            gVar2 = gVar4;
                            vjVar = vjVar2;
                            objQ = objP3;
                            File file = (File) objQ;
                            wa waVarS3 = serverService.s();
                            String str6 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = vjVar;
                            r2Var.f20154c = file;
                            r2Var.f20155d = 0;
                            r2Var.D = 3;
                            objQ = waVarS3.k(str6, r2Var);
                            r15 = file;
                            if (objQ == aVar) {
                                return aVar;
                            }
                            objI = (Boolean) objQ;
                            objI.getClass();
                            r7 = r15;
                            obj = Boolean.FALSE;
                            if (objI instanceof h) {
                                objI = obj;
                            }
                            zBooleanValue = ((Boolean) objI).booleanValue();
                            r11 = r7;
                            if (zBooleanValue) {
                                r12 = r11;
                                i4 = 0;
                            } else {
                                try {
                                    wa waVarS4 = serverService.s();
                                    String str7 = gVar2.f35954a;
                                    r2Var.f20152a = gVar2;
                                    r2Var.f20153b = vjVar;
                                    r2Var.f20154c = r7;
                                    r2Var.f20156e = zBooleanValue;
                                    r2Var.f20155d = 0;
                                    r2Var.D = 4;
                                    e eVar2 = p0.f33590a;
                                    objP = e0.P(bh.d.f2868b, new p9(waVarS4, str7, cVar2, i13), r2Var);
                                    if (objP == aVar) {
                                        return aVar;
                                    }
                                    r10 = r7;
                                    z2 = zBooleanValue;
                                    objQ = objP;
                                    objI2 = (Boolean) objQ;
                                    objI2.getClass();
                                    r13 = r10;
                                    obj2 = Boolean.FALSE;
                                    if (objI2 instanceof h) {
                                        objI2 = obj2;
                                    }
                                    zBooleanValue2 = ((Boolean) objI2).booleanValue();
                                    zBooleanValue = z2;
                                    if (zBooleanValue2) {
                                        i4 = 1;
                                        r12 = r13;
                                    } else {
                                        r11 = r13;
                                        r12 = r11;
                                        i4 = 0;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    r10 = r7;
                                    z2 = zBooleanValue;
                                    objI2 = n5.i(th);
                                    r13 = r10;
                                }
                            }
                            if (r12 != 0 && ((zBooleanValue || i4 != 0) && !vj.c(vjVar, gVar2.f35954a, 4))) {
                                vj.b(gVar2.f35954a, "Bedrock plugins", new i1(serverService, r12, cVar2, i14));
                            }
                            if (zBooleanValue) {
                                serverService.l("[Bedrock] Bedrock players are still downloading; the server starts for Java players now, Bedrock players can join after the next start.");
                            }
                            try {
                                wa waVarS5 = serverService.s();
                                String str8 = gVar2.f35954a;
                                r2Var.f20152a = gVar2;
                                r2Var.f20153b = null;
                                r2Var.f20154c = r12;
                                r2Var.f20156e = zBooleanValue;
                                r2Var.f20155d = i4;
                                r2Var.D = 5;
                                e eVar3 = p0.f33590a;
                                objP2 = e0.P(bh.d.f2868b, new p9(waVarS5, str8, cVar2, i12), r2Var);
                                if (objP2 == aVar) {
                                    return aVar;
                                }
                                z8 = zBooleanValue;
                                i10 = i4;
                                gVar3 = gVar2;
                                objQ = objP2;
                                r12 = r12;
                                objI3 = (String) objQ;
                                r14 = r12;
                                if (objI3 instanceof h) {
                                    objI3 = null;
                                }
                                str = (String) objI3;
                                if (str != null) {
                                    serverService.l(str);
                                }
                                if (r14 != 0 && !z8) {
                                    cf.q qVar = cf.q.f4643a;
                                    if (!cf.q.i(r14, new File(serverService.getApplicationInfo().nativeLibraryDir))) {
                                        serverService.l("[Bedrock] This Geyser needs a newer McHost. Bedrock players cannot join until McHost is updated; Java players are not affected.");
                                    }
                                }
                                s2 s2Var = new s2(serverService, gVar3, cVar2, 0);
                                r2Var.f20152a = null;
                                r2Var.f20153b = null;
                                r2Var.f20154c = null;
                                r2Var.f20156e = z8;
                                r2Var.f20155d = i10;
                                r2Var.D = 6;
                                objQ = e0.Q(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, s2Var, r2Var);
                                if (objQ == aVar) {
                                    return aVar;
                                }
                                str2 = (String) objQ;
                                if (str2 != null) {
                                    serverService.l(str2);
                                    break;
                                }
                                return r.f34459a;
                            } catch (Throwable th3) {
                                th = th3;
                                z8 = zBooleanValue;
                                i10 = i4;
                                gVar3 = gVar2;
                                objI3 = n5.i(th);
                                r14 = r12;
                            }
                            break;
                        case 1:
                            vj vjVar3 = r2Var.f20153b;
                            g gVar5 = r2Var.f20152a;
                            try {
                                n5.y(objQ);
                                vjVar2 = vjVar3;
                                gVar4 = gVar5;
                                objY = objQ;
                                str3 = (String) objY;
                                if (str3 != null) {
                                    serverService.l(str3);
                                }
                                break;
                            } catch (Exception unused2) {
                                vjVar2 = vjVar3;
                                gVar4 = gVar5;
                                serverService.l("[Bedrock] The Bedrock download could not be installed; it is tried again at the next start.");
                            }
                            wa waVarS6 = serverService.s();
                            String str9 = gVar4.f35954a;
                            r2Var.f20152a = gVar4;
                            r2Var.f20153b = vjVar2;
                            r2Var.D = 2;
                            e eVar4 = p0.f33590a;
                            objP3 = e0.P(bh.d.f2868b, new p9(waVarS6, str9, cVar2, i15), r2Var);
                            if (objP3 == aVar) {
                                return aVar;
                            }
                            gVar2 = gVar4;
                            vjVar = vjVar2;
                            objQ = objP3;
                            File file2 = (File) objQ;
                            wa waVarS7 = serverService.s();
                            String str10 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = vjVar;
                            r2Var.f20154c = file2;
                            r2Var.f20155d = 0;
                            r2Var.D = 3;
                            objQ = waVarS7.k(str10, r2Var);
                            r15 = file2;
                            if (objQ == aVar) {
                                return aVar;
                            }
                            objI = (Boolean) objQ;
                            objI.getClass();
                            r7 = r15;
                            obj = Boolean.FALSE;
                            if (objI instanceof h) {
                                objI = obj;
                            }
                            zBooleanValue = ((Boolean) objI).booleanValue();
                            r11 = r7;
                            if (zBooleanValue) {
                                wa waVarS8 = serverService.s();
                                String str11 = gVar2.f35954a;
                                r2Var.f20152a = gVar2;
                                r2Var.f20153b = vjVar;
                                r2Var.f20154c = r7;
                                r2Var.f20156e = zBooleanValue;
                                r2Var.f20155d = 0;
                                r2Var.D = 4;
                                e eVar5 = p0.f33590a;
                                objP = e0.P(bh.d.f2868b, new p9(waVarS8, str11, cVar2, i13), r2Var);
                                if (objP == aVar) {
                                    return aVar;
                                }
                                r10 = r7;
                                z2 = zBooleanValue;
                                objQ = objP;
                                objI2 = (Boolean) objQ;
                                objI2.getClass();
                                r13 = r10;
                                obj2 = Boolean.FALSE;
                                if (objI2 instanceof h) {
                                    objI2 = obj2;
                                }
                                zBooleanValue2 = ((Boolean) objI2).booleanValue();
                                zBooleanValue = z2;
                                if (zBooleanValue2) {
                                    i4 = 1;
                                    r12 = r13;
                                } else {
                                    r11 = r13;
                                    r12 = r11;
                                    i4 = 0;
                                }
                            } else {
                                r12 = r11;
                                i4 = 0;
                            }
                            if (r12 != 0) {
                                vj.b(gVar2.f35954a, "Bedrock plugins", new i1(serverService, r12, cVar2, i14));
                            }
                            if (zBooleanValue) {
                                serverService.l("[Bedrock] Bedrock players are still downloading; the server starts for Java players now, Bedrock players can join after the next start.");
                            }
                            wa waVarS9 = serverService.s();
                            String str12 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = null;
                            r2Var.f20154c = r12;
                            r2Var.f20156e = zBooleanValue;
                            r2Var.f20155d = i4;
                            r2Var.D = 5;
                            e eVar6 = p0.f33590a;
                            objP2 = e0.P(bh.d.f2868b, new p9(waVarS9, str12, cVar2, i12), r2Var);
                            if (objP2 == aVar) {
                                return aVar;
                            }
                            z8 = zBooleanValue;
                            i10 = i4;
                            gVar3 = gVar2;
                            objQ = objP2;
                            r12 = r12;
                            objI3 = (String) objQ;
                            r14 = r12;
                            if (objI3 instanceof h) {
                                objI3 = null;
                            }
                            str = (String) objI3;
                            if (str != null) {
                                serverService.l(str);
                            }
                            if (r14 != 0) {
                                cf.q qVar2 = cf.q.f4643a;
                                if (!cf.q.i(r14, new File(serverService.getApplicationInfo().nativeLibraryDir))) {
                                    serverService.l("[Bedrock] This Geyser needs a newer McHost. Bedrock players cannot join until McHost is updated; Java players are not affected.");
                                }
                            }
                            s2 s2Var2 = new s2(serverService, gVar3, cVar2, 0);
                            r2Var.f20152a = null;
                            r2Var.f20153b = null;
                            r2Var.f20154c = null;
                            r2Var.f20156e = z8;
                            r2Var.f20155d = i10;
                            r2Var.D = 6;
                            objQ = e0.Q(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, s2Var2, r2Var);
                            if (objQ == aVar) {
                                return aVar;
                            }
                            str2 = (String) objQ;
                            if (str2 != null) {
                                serverService.l(str2);
                                break;
                            }
                            return r.f34459a;
                        case 2:
                            vj vjVar4 = r2Var.f20153b;
                            g gVar6 = r2Var.f20152a;
                            n5.y(objQ);
                            vjVar = vjVar4;
                            gVar2 = gVar6;
                            File file3 = (File) objQ;
                            wa waVarS10 = serverService.s();
                            String str13 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = vjVar;
                            r2Var.f20154c = file3;
                            r2Var.f20155d = 0;
                            r2Var.D = 3;
                            objQ = waVarS10.k(str13, r2Var);
                            r15 = file3;
                            if (objQ == aVar) {
                                return aVar;
                            }
                            objI = (Boolean) objQ;
                            objI.getClass();
                            r7 = r15;
                            obj = Boolean.FALSE;
                            if (objI instanceof h) {
                                objI = obj;
                            }
                            zBooleanValue = ((Boolean) objI).booleanValue();
                            r11 = r7;
                            if (zBooleanValue) {
                                wa waVarS11 = serverService.s();
                                String str14 = gVar2.f35954a;
                                r2Var.f20152a = gVar2;
                                r2Var.f20153b = vjVar;
                                r2Var.f20154c = r7;
                                r2Var.f20156e = zBooleanValue;
                                r2Var.f20155d = 0;
                                r2Var.D = 4;
                                e eVar7 = p0.f33590a;
                                objP = e0.P(bh.d.f2868b, new p9(waVarS11, str14, cVar2, i13), r2Var);
                                if (objP == aVar) {
                                    return aVar;
                                }
                                r10 = r7;
                                z2 = zBooleanValue;
                                objQ = objP;
                                objI2 = (Boolean) objQ;
                                objI2.getClass();
                                r13 = r10;
                                obj2 = Boolean.FALSE;
                                if (objI2 instanceof h) {
                                    objI2 = obj2;
                                }
                                zBooleanValue2 = ((Boolean) objI2).booleanValue();
                                zBooleanValue = z2;
                                if (zBooleanValue2) {
                                    i4 = 1;
                                    r12 = r13;
                                } else {
                                    r11 = r13;
                                    r12 = r11;
                                    i4 = 0;
                                }
                            } else {
                                r12 = r11;
                                i4 = 0;
                            }
                            if (r12 != 0) {
                                vj.b(gVar2.f35954a, "Bedrock plugins", new i1(serverService, r12, cVar2, i14));
                            }
                            if (zBooleanValue) {
                                serverService.l("[Bedrock] Bedrock players are still downloading; the server starts for Java players now, Bedrock players can join after the next start.");
                            }
                            wa waVarS12 = serverService.s();
                            String str15 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = null;
                            r2Var.f20154c = r12;
                            r2Var.f20156e = zBooleanValue;
                            r2Var.f20155d = i4;
                            r2Var.D = 5;
                            e eVar8 = p0.f33590a;
                            objP2 = e0.P(bh.d.f2868b, new p9(waVarS12, str15, cVar2, i12), r2Var);
                            if (objP2 == aVar) {
                                return aVar;
                            }
                            z8 = zBooleanValue;
                            i10 = i4;
                            gVar3 = gVar2;
                            objQ = objP2;
                            r12 = r12;
                            objI3 = (String) objQ;
                            r14 = r12;
                            if (objI3 instanceof h) {
                                objI3 = null;
                            }
                            str = (String) objI3;
                            if (str != null) {
                                serverService.l(str);
                            }
                            if (r14 != 0) {
                                cf.q qVar3 = cf.q.f4643a;
                                if (!cf.q.i(r14, new File(serverService.getApplicationInfo().nativeLibraryDir))) {
                                    serverService.l("[Bedrock] This Geyser needs a newer McHost. Bedrock players cannot join until McHost is updated; Java players are not affected.");
                                }
                            }
                            s2 s2Var3 = new s2(serverService, gVar3, cVar2, 0);
                            r2Var.f20152a = null;
                            r2Var.f20153b = null;
                            r2Var.f20154c = null;
                            r2Var.f20156e = z8;
                            r2Var.f20155d = i10;
                            r2Var.D = 6;
                            objQ = e0.Q(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, s2Var3, r2Var);
                            if (objQ == aVar) {
                                return aVar;
                            }
                            str2 = (String) objQ;
                            if (str2 != null) {
                                serverService.l(str2);
                                break;
                            }
                            return r.f34459a;
                        case 3:
                            File file4 = r2Var.f20154c;
                            vjVar = r2Var.f20153b;
                            gVar2 = r2Var.f20152a;
                            n5.y(objQ);
                            r15 = file4;
                            objI = (Boolean) objQ;
                            objI.getClass();
                            r7 = r15;
                            obj = Boolean.FALSE;
                            if (objI instanceof h) {
                                objI = obj;
                            }
                            zBooleanValue = ((Boolean) objI).booleanValue();
                            r11 = r7;
                            if (zBooleanValue) {
                                wa waVarS13 = serverService.s();
                                String str16 = gVar2.f35954a;
                                r2Var.f20152a = gVar2;
                                r2Var.f20153b = vjVar;
                                r2Var.f20154c = r7;
                                r2Var.f20156e = zBooleanValue;
                                r2Var.f20155d = 0;
                                r2Var.D = 4;
                                e eVar9 = p0.f33590a;
                                objP = e0.P(bh.d.f2868b, new p9(waVarS13, str16, cVar2, i13), r2Var);
                                if (objP == aVar) {
                                    return aVar;
                                }
                                r10 = r7;
                                z2 = zBooleanValue;
                                objQ = objP;
                                objI2 = (Boolean) objQ;
                                objI2.getClass();
                                r13 = r10;
                                obj2 = Boolean.FALSE;
                                if (objI2 instanceof h) {
                                    objI2 = obj2;
                                }
                                zBooleanValue2 = ((Boolean) objI2).booleanValue();
                                zBooleanValue = z2;
                                if (zBooleanValue2) {
                                    i4 = 1;
                                    r12 = r13;
                                } else {
                                    r11 = r13;
                                    r12 = r11;
                                    i4 = 0;
                                }
                            } else {
                                r12 = r11;
                                i4 = 0;
                            }
                            if (r12 != 0) {
                                vj.b(gVar2.f35954a, "Bedrock plugins", new i1(serverService, r12, cVar2, i14));
                            }
                            if (zBooleanValue) {
                                serverService.l("[Bedrock] Bedrock players are still downloading; the server starts for Java players now, Bedrock players can join after the next start.");
                            }
                            wa waVarS14 = serverService.s();
                            String str17 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = null;
                            r2Var.f20154c = r12;
                            r2Var.f20156e = zBooleanValue;
                            r2Var.f20155d = i4;
                            r2Var.D = 5;
                            e eVar10 = p0.f33590a;
                            objP2 = e0.P(bh.d.f2868b, new p9(waVarS14, str17, cVar2, i12), r2Var);
                            if (objP2 == aVar) {
                                return aVar;
                            }
                            z8 = zBooleanValue;
                            i10 = i4;
                            gVar3 = gVar2;
                            objQ = objP2;
                            r12 = r12;
                            objI3 = (String) objQ;
                            r14 = r12;
                            if (objI3 instanceof h) {
                                objI3 = null;
                            }
                            str = (String) objI3;
                            if (str != null) {
                                serverService.l(str);
                            }
                            if (r14 != 0) {
                                cf.q qVar4 = cf.q.f4643a;
                                if (!cf.q.i(r14, new File(serverService.getApplicationInfo().nativeLibraryDir))) {
                                    serverService.l("[Bedrock] This Geyser needs a newer McHost. Bedrock players cannot join until McHost is updated; Java players are not affected.");
                                }
                            }
                            s2 s2Var4 = new s2(serverService, gVar3, cVar2, 0);
                            r2Var.f20152a = null;
                            r2Var.f20153b = null;
                            r2Var.f20154c = null;
                            r2Var.f20156e = z8;
                            r2Var.f20155d = i10;
                            r2Var.D = 6;
                            objQ = e0.Q(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, s2Var4, r2Var);
                            if (objQ == aVar) {
                                return aVar;
                            }
                            str2 = (String) objQ;
                            if (str2 != null) {
                                serverService.l(str2);
                                break;
                            }
                            return r.f34459a;
                        case 4:
                            z2 = r2Var.f20156e;
                            r10 = r2Var.f20154c;
                            vjVar = r2Var.f20153b;
                            gVar2 = r2Var.f20152a;
                            try {
                                n5.y(objQ);
                                r10 = r10;
                                objI2 = (Boolean) objQ;
                                objI2.getClass();
                                r13 = r10;
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                objI2 = n5.i(th);
                                r13 = r10;
                            }
                            obj2 = Boolean.FALSE;
                            if (objI2 instanceof h) {
                                objI2 = obj2;
                            }
                            zBooleanValue2 = ((Boolean) objI2).booleanValue();
                            zBooleanValue = z2;
                            if (zBooleanValue2) {
                                i4 = 1;
                                r12 = r13;
                            } else {
                                r11 = r13;
                                r12 = r11;
                                i4 = 0;
                            }
                            if (r12 != 0) {
                                vj.b(gVar2.f35954a, "Bedrock plugins", new i1(serverService, r12, cVar2, i14));
                            }
                            if (zBooleanValue) {
                                serverService.l("[Bedrock] Bedrock players are still downloading; the server starts for Java players now, Bedrock players can join after the next start.");
                            }
                            wa waVarS15 = serverService.s();
                            String str18 = gVar2.f35954a;
                            r2Var.f20152a = gVar2;
                            r2Var.f20153b = null;
                            r2Var.f20154c = r12;
                            r2Var.f20156e = zBooleanValue;
                            r2Var.f20155d = i4;
                            r2Var.D = 5;
                            e eVar11 = p0.f33590a;
                            objP2 = e0.P(bh.d.f2868b, new p9(waVarS15, str18, cVar2, i12), r2Var);
                            if (objP2 == aVar) {
                                return aVar;
                            }
                            z8 = zBooleanValue;
                            i10 = i4;
                            gVar3 = gVar2;
                            objQ = objP2;
                            r12 = r12;
                            objI3 = (String) objQ;
                            r14 = r12;
                            if (objI3 instanceof h) {
                                objI3 = null;
                            }
                            str = (String) objI3;
                            if (str != null) {
                                serverService.l(str);
                            }
                            if (r14 != 0) {
                                cf.q qVar5 = cf.q.f4643a;
                                if (!cf.q.i(r14, new File(serverService.getApplicationInfo().nativeLibraryDir))) {
                                    serverService.l("[Bedrock] This Geyser needs a newer McHost. Bedrock players cannot join until McHost is updated; Java players are not affected.");
                                }
                            }
                            s2 s2Var5 = new s2(serverService, gVar3, cVar2, 0);
                            r2Var.f20152a = null;
                            r2Var.f20153b = null;
                            r2Var.f20154c = null;
                            r2Var.f20156e = z8;
                            r2Var.f20155d = i10;
                            r2Var.D = 6;
                            objQ = e0.Q(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, s2Var5, r2Var);
                            if (objQ == aVar) {
                                return aVar;
                            }
                            str2 = (String) objQ;
                            if (str2 != null) {
                                serverService.l(str2);
                                break;
                            }
                            return r.f34459a;
                        case 5:
                            i10 = r2Var.f20155d;
                            z8 = r2Var.f20156e;
                            r12 = r2Var.f20154c;
                            gVar3 = r2Var.f20152a;
                            try {
                                n5.y(objQ);
                                r12 = r12;
                                objI3 = (String) objQ;
                                r14 = r12;
                                break;
                            } catch (Throwable th5) {
                                th = th5;
                                objI3 = n5.i(th);
                                r14 = r12;
                            }
                            if (objI3 instanceof h) {
                                objI3 = null;
                            }
                            str = (String) objI3;
                            if (str != null) {
                                serverService.l(str);
                            }
                            if (r14 != 0) {
                                cf.q qVar6 = cf.q.f4643a;
                                if (!cf.q.i(r14, new File(serverService.getApplicationInfo().nativeLibraryDir))) {
                                    serverService.l("[Bedrock] This Geyser needs a newer McHost. Bedrock players cannot join until McHost is updated; Java players are not affected.");
                                }
                            }
                            s2 s2Var6 = new s2(serverService, gVar3, cVar2, 0);
                            r2Var.f20152a = null;
                            r2Var.f20153b = null;
                            r2Var.f20154c = null;
                            r2Var.f20156e = z8;
                            r2Var.f20155d = i10;
                            r2Var.D = 6;
                            objQ = e0.Q(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, s2Var6, r2Var);
                            if (objQ == aVar) {
                                return aVar;
                            }
                            str2 = (String) objQ;
                            if (str2 != null) {
                                serverService.l(str2);
                                break;
                            }
                            return r.f34459a;
                        case 6:
                            n5.y(objQ);
                            str2 = (String) objQ;
                            if (str2 != null) {
                                serverService.l(str2);
                                break;
                            }
                            return r.f34459a;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th6) {
                objI = n5.i(th6);
                r7 = r15;
            }
        } catch (CancellationException e11) {
            if (!(e11 instanceof f2)) {
                throw e11;
            }
        } catch (Exception unused3) {
            serverService.l("[Bedrock] ViaVersion could not be checked; the server starts without changes.");
        }
    }

    public static final void i(ServerService serverService, String str, String str2) {
        if (Build.VERSION.SDK_INT >= 33) {
            serverService.getClass();
            if (b.a(serverService, "android.permission.POST_NOTIFICATIONS") != 0) {
                return;
            }
        }
        ((NotificationManager) serverService.getSystemService(NotificationManager.class)).notify(1, serverService.n(str, str2));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object j(ServerService serverService, ServerProcess serverProcess, c cVar) {
        l3 l3Var;
        c0 c0Var;
        i iVar;
        long jCurrentTimeMillis;
        serverService.getClass();
        if (cVar instanceof l3) {
            l3Var = (l3) cVar;
            int i4 = l3Var.f20002e;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                l3Var.f20002e = i4 - Integer.MIN_VALUE;
            } else {
                l3Var = new l3(serverService, cVar);
            }
        } else {
            l3Var = new l3(serverService, cVar);
        }
        Object obj = l3Var.f20000c;
        bg.a aVar = bg.a.f2840a;
        int i10 = l3Var.f20002e;
        if (i10 == 0) {
            n5.y(obj);
            c0Var = new c0();
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0 c0Var2 = l3Var.f19999b;
            ServerProcess serverProcess2 = l3Var.f19998a;
            n5.y(obj);
            c0Var = c0Var2;
            serverProcess = serverProcess2;
        }
        do {
            boolean zY = e0.y(l3Var.getContext());
            r rVar = r.f34459a;
            if (!zY || (iVar = (i) serverProcess.W.f36175a.getValue()) == i.f35980a || iVar == i.f35983d) {
                return rVar;
            }
            ag.c cVar2 = null;
            if (iVar != i.f35982c || ((j) serverProcess.f18729a0.f36175a.getValue()).f35989e > 0) {
                c0Var.f26126a = null;
            } else {
                String serverId = serverProcess.f18728a.f35954a;
                m.f(serverId, "serverId");
                if (serverService.getSharedPreferences("empty_server_stop", 0).getBoolean(serverId, true)) {
                    Long l10 = (Long) c0Var.f26126a;
                    if (l10 != null) {
                        jCurrentTimeMillis = l10.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c0Var.f26126a = new Long(jCurrentTimeMillis);
                    }
                    if (System.currentTimeMillis() - jCurrentTimeMillis >= 900000) {
                        serverService.l("[McHost] No players for 15 minutes. Stopping server to save battery...");
                        e0.D(serverService.f18781d, null, null, new l2(8, cVar2, serverService), 3);
                        return rVar;
                    }
                } else {
                    c0Var.f26126a = null;
                }
            }
            l3Var.f19998a = serverProcess;
            l3Var.f19999b = c0Var;
            l3Var.f20002e = 1;
        } while (e0.n(5000L, l3Var) != aVar);
        return aVar;
    }

    public final Object A(String str, String text, c cVar) throws Throwable {
        List listE;
        String lowerCase;
        String lowerCase2;
        m.f(text, "text");
        if (!sg.k.s0(text)) {
            byte[] bytes = text.getBytes(sg.a.f32172a);
            m.e(bytes, "getBytes(...)");
            if (bytes.length <= 2048) {
                int iEnd = 0;
                for (int i4 = 0; i4 < text.length(); i4++) {
                    char cCharAt = text.charAt(i4);
                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != 0) {
                    }
                }
                ServerProcess serverProcess = this.f18785f;
                if (serverProcess == null) {
                    throw new b1("SERVER_NOT_RUNNING");
                }
                if (!m.a(serverProcess.f18728a.f35954a, str)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String input = sg.k.a1(sg.k.V0(text).toString(), '/');
                Pattern patternCompile = Pattern.compile("\\s+");
                m.e(patternCompile, "compile(...)");
                m.f(input, "input");
                sg.k.E0(0);
                Matcher matcher = patternCompile.matcher(input);
                if (matcher.find()) {
                    ArrayList arrayList = new ArrayList(10);
                    do {
                        arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                        iEnd = matcher.end();
                    } while (matcher.find());
                    arrayList.add(input.subSequence(iEnd, input.length()).toString());
                    listE = arrayList;
                } else {
                    listE = th.E(input.toString());
                }
                Set setW = wf.l.W(new String[]{"whitelist", "minecraft:whitelist"});
                String str2 = (String) wf.m.m0(listE);
                if (str2 != null) {
                    lowerCase = str2.toLowerCase(Locale.ROOT);
                    m.e(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                boolean zE0 = wf.m.e0(setW, lowerCase);
                r rVar = r.f34459a;
                if (zE0) {
                    Set setW2 = wf.l.W(new String[]{"on", "off", "add", "remove"});
                    String str3 = (String) wf.m.n0(1, listE);
                    if (str3 != null) {
                        lowerCase2 = str3.toLowerCase(Locale.ROOT);
                        m.e(lowerCase2, "toLowerCase(...)");
                    } else {
                        lowerCase2 = null;
                    }
                    if (wf.m.e0(setW2, lowerCase2)) {
                        qk qkVar = this.K;
                        if (qkVar == null) {
                            m.l("whitelistRepository");
                            throw null;
                        }
                        e eVar = p0.f33590a;
                        Object objP = e0.P(bh.d.f2868b, new kk(text, qkVar, str, null), cVar);
                        return objP == bg.a.f2840a ? objP : rVar;
                    }
                }
                serverProcess.C0(text);
                return rVar;
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final boolean B(String str, String str2, String str3) {
        Notification notificationN = n(str, str2);
        try {
            if (Build.VERSION.SDK_INT >= 34) {
                startForeground(1, notificationN, 1073741824);
                return true;
            }
            startForeground(1, notificationN);
            return true;
        } catch (IllegalStateException e10) {
            if (Build.VERSION.SDK_INT < 31 || !df.a.p(e10)) {
                throw e10;
            }
            a8.g gVar = f.f21752a;
            f.o(str3, e10);
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    public final void C(g gVar, boolean z2, long j) {
        Map mapP0;
        ServerProcess serverProcess = this.f18785f;
        ag.c cVar = null;
        if (serverProcess != null && (serverProcess.o0() || serverProcess.W.f36175a.getValue() == i.f35981b)) {
            B("RUNNING", serverProcess.f18728a.f35955b, "service");
            k();
            this.C.j(serverProcess.f18728a.f35954a);
            if (serverProcess.W.f36175a.getValue() == i.f35982c) {
                e0.D(this.f18781d, null, null, new l0(null, serverProcess, this, z2), 3);
                E(serverProcess, z2);
                return;
            }
            return;
        }
        B("STARTING", gVar.f35955b, "service");
        k();
        if (this.I == null) {
            m.l("fileRepository");
            throw null;
        }
        File fileW = p4.w(this, gVar);
        d dVar = this.f18781d;
        l4 l4VarW = w();
        String serverId = gVar.f35954a;
        m.f(serverId, "serverId");
        df.b bVar = (df.b) l4VarW.G.getValue();
        if (bVar == null) {
            mapP0 = u.f35061a;
        } else {
            if (m.a(bVar.f19755a, serverId)) {
                x3 x3Var = l4VarW.C;
                if (!m.a(x3Var != null ? x3Var.f20280a : null, serverId)) {
                    v3 v3Var = l4VarW.f20010h;
                    if (!m.a(v3Var != null ? v3Var.f20242a : null, serverId)) {
                        bVar = null;
                    }
                }
            } else {
                bVar = null;
            }
            if (bVar != null) {
                mapP0 = wf.z.p0(new vf.g("geyserAdvertiseAddresses", bVar.f19758d), new vf.g("geyserBroadcastPort", String.valueOf(bVar.f19757c)));
            } else {
                mapP0 = u.f35061a;
            }
        }
        ServerProcess serverProcess2 = new ServerProcess(gVar, fileW, this, dVar, mapP0);
        serverProcess2.f18742i = new v2(this, gVar, null);
        this.f18785f = serverProcess2;
        dh.b bVar2 = rk.f4793a;
        rk.f4794b = new WeakReference(serverProcess2);
        this.C.j(gVar.f35954a);
        m0 m0Var = m0.f37386a;
        Context applicationContext = getApplicationContext();
        m.e(applicationContext, "getApplicationContext(...)");
        m0Var.a(applicationContext, gVar.f35954a, serverProcess2.f18747l, gVar.f35958e.name());
        Context applicationContext2 = getApplicationContext();
        m.e(applicationContext2, "getApplicationContext(...)");
        f0.g(applicationContext2);
        Float fValueOf = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (gVar.E == null || m.a(gVar.F, "READY")) {
            String str = gVar.f35978z;
            if (str != null && !str.equals("READY")) {
                h1 h1Var = serverProcess2.V;
                i iVar = i.f35983d;
                h1Var.getClass();
                h1Var.k(null, iVar);
                h1 h1Var2 = serverProcess2.f18735d0;
                h1Var2.getClass();
                h1Var2.k(null, "Paper installation is not complete");
                String str2 = gVar.D;
                if (str2 == null) {
                    str2 = "Complete Paper installation before starting the server.";
                }
                serverProcess2.u0(str2);
            } else if (serverProcess2.V.getValue() == i.f35980a || serverProcess2.V.getValue() == i.f35983d) {
                serverProcess2.C = false;
                n6.d dVar2 = serverProcess2.Y;
                synchronized (dVar2) {
                    ((wf.k) dVar2.f28400a).clear();
                }
                serverProcess2.Z = 0L;
                serverProcess2.f18754o0.f17281a = false;
                serverProcess2.f18756p0.f20231a = false;
                serverProcess2.G = null;
                serverProcess2.H = null;
                serverProcess2.I = 0L;
                serverProcess2.h0 = 0;
                serverProcess2.j = 0;
                serverProcess2.N = false;
                serverProcess2.L = false;
                serverProcess2.S = null;
                serverProcess2.f18743i0 = false;
                serverProcess2.f18758q0 = null;
                synchronized (serverProcess2.f18746k0) {
                    serverProcess2.f18746k0.clear();
                }
                xe.k kVar = gVar.f35958e;
                if (kVar == xe.k.f35999e) {
                    h1 h1Var3 = serverProcess2.V;
                    i iVar2 = i.f35983d;
                    h1Var3.getClass();
                    h1Var3.k(null, iVar2);
                    h1 h1Var4 = serverProcess2.f18731b0;
                    h1Var4.getClass();
                    h1Var4.k(null, fValueOf);
                    h1 h1Var5 = serverProcess2.f18735d0;
                    h1Var5.getClass();
                    h1Var5.k(null, "Bedrock not supported");
                    Set set = cf.t.f4874a;
                    serverProcess2.s0(cf.t.b(cf.g.UNKNOWN), xe.a.f35935d);
                } else if (kVar == xe.k.f35998d) {
                    h1 h1Var6 = serverProcess2.V;
                    i iVar3 = i.f35983d;
                    h1Var6.getClass();
                    h1Var6.k(null, iVar3);
                    h1 h1Var7 = serverProcess2.f18731b0;
                    h1Var7.getClass();
                    h1Var7.k(null, fValueOf);
                    h1 h1Var8 = serverProcess2.f18735d0;
                    h1Var8.getClass();
                    h1Var8.k(null, "Cuberite removed");
                    serverProcess2.s0("Legacy Cuberite entry is no longer supported because it targets old Minecraft versions. Create a new server with complete runnable Java server files.", xe.a.f35935d);
                } else if (kVar == xe.k.f35997c) {
                    h1 h1Var9 = serverProcess2.V;
                    i iVar4 = i.f35983d;
                    h1Var9.getClass();
                    h1Var9.k(null, iVar4);
                    h1 h1Var10 = serverProcess2.f18731b0;
                    h1Var10.getClass();
                    h1Var10.k(null, fValueOf);
                    h1 h1Var11 = serverProcess2.f18735d0;
                    h1Var11.getClass();
                    h1Var11.k(null, "Minestom removed");
                    serverProcess2.s0("Legacy Minestom entry is no longer supported because it is not a full Minecraft server. Create a new server with complete runnable server files.", xe.a.f35935d);
                } else {
                    String[] SUPPORTED_64_BIT_ABIS = Build.SUPPORTED_64_BIT_ABIS;
                    m.e(SUPPORTED_64_BIT_ABIS, "SUPPORTED_64_BIT_ABIS");
                    String str3 = (String) wf.l.J(SUPPORTED_64_BIT_ABIS);
                    String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
                    m.e(SUPPORTED_ABIS, "SUPPORTED_ABIS");
                    String str4 = (String) wf.l.J(SUPPORTED_ABIS);
                    if (m.a(str3, "arm64-v8a") || m.a(str4, "arm64-v8a")) {
                        h1 h1Var12 = serverProcess2.V;
                        i iVar5 = i.f35981b;
                        h1Var12.getClass();
                        h1Var12.k(null, iVar5);
                        h1 h1Var13 = serverProcess2.f18731b0;
                        Float fValueOf2 = Float.valueOf(0.05f);
                        h1Var13.getClass();
                        h1Var13.k(null, fValueOf2);
                        h1 h1Var14 = serverProcess2.f18735d0;
                        h1Var14.getClass();
                        h1Var14.k(null, "Initializing system...");
                        ServerProcess.t0(serverProcess2, "-----------------------------------------");
                        ServerProcess.t0(serverProcess2, "McHost Starter - Version 1.2.110");
                        Object systemService = getSystemService("activity");
                        m.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        StringBuilder sb2 = new StringBuilder("\n            Device: ");
                        sb2.append(Build.MANUFACTURER);
                        sb2.append(' ');
                        sb2.append(Build.MODEL);
                        sb2.append(" (Android ");
                        sb2.append(Build.VERSION.RELEASE);
                        sb2.append(", API ");
                        sb2.append(Build.VERSION.SDK_INT);
                        sb2.append(")\n            CPU: ");
                        sb2.append(Build.HARDWARE);
                        sb2.append(" / Cores: ");
                        sb2.append(Runtime.getRuntime().availableProcessors());
                        sb2.append("\n            RAM: ");
                        long j10 = 1048576;
                        sb2.append(memoryInfo.totalMem / j10);
                        sb2.append("MB Total / ");
                        sb2.append(memoryInfo.availMem / j10);
                        sb2.append("MB Available\n            Tier: ");
                        sb2.append(qf.t.i(this));
                        sb2.append("\n        ");
                        ServerProcess.t0(serverProcess2, sg.l.I(sb2.toString()));
                        ServerProcess.t0(serverProcess2, "-----------------------------------------");
                        ServerProcess.t0(serverProcess2, "Starting server " + gVar.f35955b + "...");
                        serverProcess2.h0();
                    } else {
                        m.e(SUPPORTED_ABIS, "SUPPORTED_ABIS");
                        String strO = wf.l.O(SUPPORTED_ABIS, 63);
                        if (sg.k.s0(strO)) {
                            strO = "unknown";
                        }
                        String strB = qf.c.b(new Object[]{strO}, R.string.abi_required, "Server hosting needs a native arm64-v8a Android device. This device reports: %1$s.");
                        h1 h1Var15 = serverProcess2.V;
                        i iVar6 = i.f35983d;
                        h1Var15.getClass();
                        h1Var15.k(null, iVar6);
                        h1 h1Var16 = serverProcess2.f18731b0;
                        h1Var16.getClass();
                        h1Var16.k(null, fValueOf);
                        h1 h1Var17 = serverProcess2.f18735d0;
                        h1Var17.getClass();
                        h1Var17.k(null, "Unsupported device CPU");
                        serverProcess2.s0(strB, xe.a.f35935d);
                    }
                }
            }
        } else {
            h1 h1Var18 = serverProcess2.V;
            i iVar7 = i.f35983d;
            h1Var18.getClass();
            h1Var18.k(null, iVar7);
            h1 h1Var19 = serverProcess2.f18735d0;
            h1Var19.getClass();
            h1Var19.k(null, "Modpack installation is not complete");
            String str5 = gVar.G;
            if (str5 == null) {
                str5 = "Complete modpack installation before starting.";
            }
            serverProcess2.u0(str5);
        }
        b2 b2Var = this.V;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.V = e0.D(this.f18781d, null, null, new j3(this, serverProcess2, null), 3);
        b2 b2Var2 = this.f18788j0;
        if (b2Var2 != null) {
            b2Var2.cancel(null);
        }
        this.f18788j0 = e0.D(this.f18781d, null, null, new k2(serverProcess2, this, cVar, 23), 3);
        b2 b2Var3 = this.U;
        if (b2Var3 != null) {
            b2Var3.cancel(null);
        }
        this.U = e0.D(this.f18781d, null, null, new f3(this, serverProcess2, gVar, j, z2, null), 3);
    }

    public final void E(ServerProcess serverProcess, boolean z2) {
        if (!this.Z && serverProcess.f18728a.f35974v) {
            xe.l lVar = (xe.l) w().f20017p.f36175a.getValue();
            if ((m.a(lVar, xe.l.f36001e) || lVar.f36009d != null) && !z2) {
                return;
            }
            b2 b2Var = this.f18786f0;
            if (b2Var == null || !b2Var.isActive()) {
                this.f18786f0 = e0.D(this.f18781d, null, null, new androidx.room.k0((ag.c) null, serverProcess, this, z2), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024c A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x026f A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0296  */
    /* JADX WARN: Code duplicated, block: B:118:0x029f A[Catch: all -> 0x02a7, TryCatch #4 {all -> 0x02a7, blocks: (B:116:0x0299, B:118:0x029f, B:120:0x02a3, B:125:0x02ae), top: B:181:0x0299 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ae A[Catch: all -> 0x02a7, TRY_LEAVE, TryCatch #4 {all -> 0x02a7, blocks: (B:116:0x0299, B:118:0x029f, B:120:0x02a3, B:125:0x02ae), top: B:181:0x0299 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02d2 A[Catch: all -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0065, blocks: (B:23:0x0060, B:130:0x02d2), top: B:177:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:151:0x034d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0352  */
    /* JADX WARN: Code duplicated, block: B:157:0x0359 A[Catch: all -> 0x0268, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0268, blocks: (B:152:0x034e, B:157:0x0359, B:160:0x0362, B:104:0x0264), top: B:185:0x0264 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0362 A[Catch: all -> 0x0268, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0268, blocks: (B:152:0x034e, B:157:0x0359, B:160:0x0362, B:104:0x0264), top: B:185:0x0264 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0377 A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x038d A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0154 A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x015c A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x0167 A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0173  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0177 A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x017a A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d6 A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f0 A[Catch: all -> 0x004e, TryCatch #9 {all -> 0x004e, blocks: (B:144:0x0334, B:149:0x0349, B:155:0x0353, B:158:0x035c, B:161:0x0365, B:163:0x0377, B:165:0x038d, B:166:0x0390, B:148:0x0346, B:18:0x0049, B:28:0x0074, B:31:0x0089, B:82:0x01d0, B:84:0x01d6, B:89:0x01f0, B:93:0x0203, B:99:0x0241, B:101:0x024c, B:102:0x0253, B:108:0x026b, B:110:0x026f, B:34:0x00a8, B:53:0x0154, B:55:0x0158, B:57:0x015c, B:59:0x0160, B:62:0x0167, B:63:0x016e, B:64:0x016f, B:68:0x0177, B:69:0x017a, B:70:0x017c, B:74:0x018d, B:78:0x01aa, B:145:0x033d), top: B:191:0x0024, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0201  */
    /* JADX WARN: Code duplicated, block: B:94:0x022e  */
    /* JADX WARN: Code duplicated, block: B:98:0x023a  */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x028e, code lost:
    
        if (r0.join(r2) == r3) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02cc, code lost:
    
        if (r0.G0(r2) == r3) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02fb, code lost:
    
        if (ug.e0.P(r0, r5, r2) == r3) goto L137;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [ug.b2, ug.t1] */
    /* JADX WARN: Type inference failed for: r0v46, types: [ug.b2, ug.t1] */
    /* JADX WARN: Type inference failed for: r0v47, types: [xg.h1] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v22, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v28, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33, types: [java.lang.Object, java.util.concurrent.CancellationException, ug.b2] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v29, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r5v9, types: [kotlinx.coroutines.sync.Mutex] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(boolean r31, java.lang.String r32, java.lang.Long r33, long r34, ze.i0 r36, java.lang.Boolean r37, cg.c r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mcdroid.service.ServerService.F(boolean, java.lang.String, java.lang.Long, long, ze.i0, java.lang.Boolean, cg.c):java.lang.Object");
    }

    public final void H() {
        t2 t2Var = this.T;
        if (t2Var != null) {
            try {
                NsdManager nsdManager = this.S;
                if (nsdManager != null) {
                    nsdManager.unregisterService(t2Var);
                }
            } catch (Exception unused) {
            }
            this.T = null;
        }
    }

    public final void k() {
        o3 o3Var = (o3) this.Q.getValue();
        synchronized (o3Var) {
            try {
                PowerManager.WakeLock wakeLockNewWakeLock = o3Var.f20090c;
                if (wakeLockNewWakeLock == null) {
                    wakeLockNewWakeLock = o3Var.f20088a.newWakeLock(1, "McHost::ServerWakeLock");
                    wakeLockNewWakeLock.setReferenceCounted(false);
                    o3Var.f20090c = wakeLockNewWakeLock;
                }
                if (!wakeLockNewWakeLock.isHeld()) {
                    wakeLockNewWakeLock.acquire(36000000L);
                    o3Var.f20091d = ((Number) o3Var.f20089b.invoke()).longValue();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l(String input) {
        Pattern patternCompile = Pattern.compile("\u001b\\[[;\\d]*m");
        m.e(patternCompile, "compile(...)");
        m.f(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        m.e(strReplaceAll, "replaceAll(...)");
        m(new xe.b(strReplaceAll, xe.a.f35932a));
    }

    public final void m(xe.b bVar) {
        synchronized (this.E) {
            try {
                if (this.E.size() >= 500) {
                    ArrayList arrayList = this.E;
                    arrayList.subList(0, arrayList.size() - 499).clear();
                }
                this.E.add(bVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        b2 b2Var = this.g0;
        if (b2Var == null || !b2Var.isActive()) {
            this.g0 = e0.D(this.f18781d, null, null, new l2(1, null, this), 3);
        }
        this.H.e(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0170  */
    /* JADX WARN: Code duplicated, block: B:136:0x020c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00af  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x0121  */
    /* JADX WARN: Code duplicated, block: B:97:0x014c  */
    public final Notification n(String status, String serverName) {
        String strG;
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        String string;
        String str;
        Object objI5;
        String str2;
        String str3;
        Object objI6;
        Object objI7;
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        if (launchIntentForPackage == null) {
            launchIntentForPackage = new Intent(this, Class.forName(getPackageName() + ".MainActivity"));
        }
        PendingIntent activity = PendingIntent.getActivity(this, 0, launchIntentForPackage, 67108864);
        Intent intent = new Intent(this, (Class<?>) ServerService.class);
        intent.setAction("ACTION_STOP_SERVER");
        PendingIntent service = PendingIntent.getService(this, 1, intent, 67108864);
        String str4 = (String) w().f20013l.f36175a.getValue();
        qf.a adWait = (qf.a) this.f18780c0.getValue();
        m.f(status, "status");
        m.f(adWait, "adWait");
        if (str4 != null || (!(status.equals("RUNNING") || status.equals("STARTING")) || adWait == qf.a.f30489a)) {
            switch (status) {
                case "RUNNING":
                    Context context = qf.c.f30553c;
                    if (context == null) {
                        strG = "The server is running";
                    } else {
                        try {
                            objI = context.getString(R.string.sv_running);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof h) {
                            objI = null;
                        }
                        strG = (String) objI;
                        if (strG == null) {
                            strG = "The server is running";
                        }
                    }
                    break;
                case "STOPPED":
                    Context context2 = qf.c.f30553c;
                    if (context2 == null) {
                        strG = "Offline";
                    } else {
                        try {
                            objI2 = context2.getString(R.string.sv_offline);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        if (objI2 instanceof h) {
                            objI2 = null;
                        }
                        strG = (String) objI2;
                        if (strG == null) {
                            strG = "Offline";
                        }
                    }
                    break;
                case "CRASHED":
                    Context context3 = qf.c.f30553c;
                    if (context3 == null) {
                        strG = "The server crashed";
                    } else {
                        try {
                            objI3 = context3.getString(R.string.sv_crashed);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        if (objI3 instanceof h) {
                            objI3 = null;
                        }
                        strG = (String) objI3;
                        if (strG == null) {
                            strG = "The server crashed";
                        }
                    }
                    break;
                case "STARTING":
                    Context context4 = qf.c.f30553c;
                    if (context4 == null) {
                        strG = "Starting the server…";
                    } else {
                        try {
                            objI4 = context4.getString(R.string.sv_starting);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        if (objI4 instanceof h) {
                            objI4 = null;
                        }
                        strG = (String) objI4;
                        if (strG == null) {
                            strG = "Starting the server…";
                        }
                    }
                    break;
                default:
                    strG = status;
                    break;
            }
        } else {
            strG = qf.c.g(adWait);
            m.c(strG);
        }
        if (status.equals("RUNNING") && this.R) {
            StringBuilder sb2 = new StringBuilder();
            Context context5 = qf.c.f30553c;
            if (context5 != null) {
                try {
                    objI7 = context5.getString(R.string.overload_title);
                } catch (Throwable th6) {
                    objI7 = n5.i(th6);
                }
                if (objI7 instanceof h) {
                    objI7 = null;
                }
                str2 = (String) objI7;
                if (str2 == null) {
                    str2 = "The server is overloaded";
                }
            } else {
                str2 = "The server is overloaded";
            }
            sb2.append(str2);
            sb2.append(" – ");
            Context context6 = qf.c.f30553c;
            if (context6 != null) {
                try {
                    objI6 = context6.getString(R.string.overload_advice);
                } catch (Throwable th7) {
                    objI6 = n5.i(th7);
                }
                if (objI6 instanceof h) {
                    objI6 = null;
                }
                str3 = (String) objI6;
                if (str3 == null) {
                    str3 = "The game may slow down. Try lowering the view distance or the number of players and put the phone on a charger.";
                }
            } else {
                str3 = "The game may slow down. Try lowering the view distance or the number of players and put the phone on a charger.";
            }
            sb2.append(str3);
            string = sb2.toString();
        } else {
            string = null;
        }
        n nVar = new n(this, this.h0);
        m.f(serverName, "serverName");
        nVar.f32777e = n.b(qf.c.b(new Object[]{serverName}, R.string.sv_title, "McHost server: %1$s"));
        nVar.f32778f = n.b(string == null ? strG : string);
        if (string != null) {
            l lVar = new l();
            lVar.f32772b = n.b(strG + '\n' + string);
            nVar.e(lVar);
        } else if (strG.length() > 60) {
            l lVar2 = new l();
            lVar2.f32772b = n.b(strG);
            nVar.e(lVar2);
        }
        nVar.f32790s.icon = R.drawable.ic_stat_mchost;
        nVar.f32786o = -8995290;
        nVar.f32779g = activity;
        nVar.j = -1;
        Context context7 = qf.c.f30553c;
        if (context7 != null) {
            try {
                objI5 = context7.getString(R.string.sv_stop);
            } catch (Throwable th8) {
                objI5 = n5.i(th8);
            }
            str = (String) (objI5 instanceof h ? null : objI5);
            if (str == null) {
                str = "Stop server";
            }
        } else {
            str = "Stop server";
        }
        nVar.f32774b.add(new t2.h(android.R.drawable.ic_media_pause, str, service));
        nVar.c(2, true);
        Notification notificationA = nVar.a();
        m.e(notificationA, "build(...)");
        return notificationA;
    }

    public final void o() {
        b2 b2Var = this.g0;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.g0 = null;
        synchronized (this.E) {
            this.E.clear();
            h1 h1Var = this.F;
            t tVar = t.f35060a;
            h1Var.getClass();
            h1Var.k(null, tVar);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f18783e;
    }

    @Override // df.z, android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((NotificationManager) getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(this.h0, "Minecraft Server", 2));
        c2 c2VarT = t();
        c2VarT.f2375k = this;
        if (c2VarT.f2376l) {
            c2VarT.l();
        }
        Object systemService = getSystemService("servicediscovery");
        this.S = systemService instanceof NsdManager ? (NsdManager) systemService : null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        c2 c2VarT = t();
        if (c2VarT.f2375k == this) {
            c2VarT.f2375k = null;
        }
        r().n();
        e0.j(this.f18781d, null);
        b2 b2Var = this.f18784e0;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.f18784e0 = null;
        w().T();
        H();
        z();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002d  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i4, int i10) {
        String str;
        Object objI;
        ag.c cVar = null;
        String action = intent != null ? intent.getAction() : null;
        if (m.a(action, "REMOTE_WAKE")) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.sv_remote_check);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Checking a remote request";
                }
            } else {
                str = "Checking a remote request";
            }
            B(str, "McHost", "remote_wake");
            c2 c2VarT = t();
            c2VarT.f2377m = true;
            c2VarT.l();
            e0.D(c2VarT.f2372g, null, null, new t3(c2VarT, cVar, 2), 3);
        }
        if (m.a(action, "ACTION_STOP_SERVER")) {
            e0.D(this.f18781d, null, null, new l2(0, cVar, this), 3);
        }
        if (intent == null && this.f18785f == null) {
            e0.D(this.f18781d, null, null, new i2(i10, null, this), 3);
        }
        return 1;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i4) {
        super.onTrimMemory(i4);
        if (i4 >= 60) {
            H();
        }
    }

    public final void p() {
        ServerProcess serverProcess = this.f18785f;
        if (serverProcess == null || !serverProcess.o0()) {
            stopForeground(1);
            stopSelf();
        }
    }

    public final ServerProcess q() {
        return this.f18785f;
    }

    public final x r() {
        x xVar = this.N;
        if (xVar != null) {
            return xVar;
        }
        m.l("liveMap");
        throw null;
    }

    public final wa s() {
        wa waVar = this.f18787i0;
        if (waVar != null) {
            return waVar;
        }
        m.l("pluginRepository");
        throw null;
    }

    public final c2 t() {
        c2 c2Var = this.L;
        if (c2Var != null) {
            return c2Var;
        }
        m.l("remoteHost");
        throw null;
    }

    public final s3 u() {
        s3 s3Var = this.M;
        if (s3Var != null) {
            return s3Var;
        }
        m.l("startGuard");
        throw null;
    }

    public final d0 v() {
        d0 d0Var = this.P;
        if (d0Var != null) {
            return d0Var;
        }
        m.l("timeManager");
        throw null;
    }

    public final l4 w() {
        l4 l4Var = this.O;
        if (l4Var != null) {
            return l4Var;
        }
        m.l("tunnelManager");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object x(g gVar, c cVar) {
        m2 m2Var;
        r rVar = r.f34459a;
        if (cVar instanceof m2) {
            m2Var = (m2) cVar;
            int i4 = m2Var.f20047d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                m2Var.f20047d = i4 - Integer.MIN_VALUE;
            } else {
                m2Var = new m2(this, cVar);
            }
        } else {
            m2Var = new m2(this, cVar);
        }
        Object objL = m2Var.f20045b;
        bg.a aVar = bg.a.f2840a;
        int i10 = m2Var.f20047d;
        try {
            if (i10 == 0) {
                n5.y(objL);
                if (!this.Z && gVar.f35974v && m.a(w().f20017p.f36175a.getValue(), xe.l.f36003g) && gVar.f35958e == xe.k.f35995a) {
                    wa waVarS = s();
                    String str = gVar.f35954a;
                    m2Var.f20044a = gVar;
                    m2Var.f20047d = 1;
                    objL = waVarS.l(str, m2Var);
                    if (objL != aVar) {
                    }
                    return aVar;
                }
                return rVar;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objL);
                return rVar;
            }
            gVar = m2Var.f20044a;
            n5.y(objL);
            if (((Boolean) objL).booleanValue()) {
                l4 l4VarW = w();
                m2Var.f20044a = null;
                m2Var.f20047d = 2;
                if (l4VarW.L(this, gVar, m2Var) == aVar) {
                    return aVar;
                }
            }
            return rVar;
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
            l("[Bedrock] Router port forwarding for Bedrock players could not be prepared; server startup continues.");
            return rVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x010d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x011e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:58:0x0156  */
    /* JADX WARN: Code duplicated, block: B:61:0x0161  */
    /* JADX WARN: Code duplicated, block: B:63:0x0168  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0180 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0197  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    public final Object y(g gVar, File file, boolean z2, c cVar) throws Throwable {
        o2 o2Var;
        Object obj;
        boolean z8;
        File file2;
        boolean zBooleanValue;
        g gVar2;
        boolean z10;
        File file3;
        boolean z11;
        boolean z12;
        boolean z13;
        File file4;
        g gVar3;
        s sVar;
        boolean z14;
        int i4;
        boolean z15;
        int i10;
        Enum enumE;
        boolean z16;
        ?? r7;
        r4 r4Var;
        r4 r4Var2;
        int i11;
        Object objInvoke;
        g gVar4;
        g gVar5 = gVar;
        r rVar = r.f34459a;
        if (cVar instanceof o2) {
            o2Var = (o2) cVar;
            int i12 = o2Var.D;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                o2Var.D = i12 - Integer.MIN_VALUE;
            } else {
                o2Var = new o2(this, cVar);
            }
        } else {
            o2Var = new o2(this, cVar);
        }
        o2 o2Var2 = o2Var;
        Object obj2 = o2Var2.f20087f;
        bg.a aVar = bg.a.f2840a;
        int i13 = o2Var2.D;
        boolean z17 = false;
        ag.c cVar2 = null;
        if (i13 == 0) {
            n5.y(obj2);
            if (z2) {
                wa waVarS = s();
                String str = gVar5.f35954a;
                o2Var2.f20082a = gVar5;
                o2Var2.f20083b = file;
                o2Var2.f20084c = z2;
                o2Var2.D = 1;
                e eVar = p0.f33590a;
                Object objP = e0.P(bh.d.f2868b, new k2(waVarS, str, (ag.c) null), o2Var2);
                if (objP != aVar) {
                    obj = objP;
                    z8 = z2;
                    file2 = file;
                }
                return aVar;
            }
            return rVar;
        }
        if (i13 == 1) {
            boolean z18 = o2Var2.f20084c;
            file2 = o2Var2.f20083b;
            g gVar6 = o2Var2.f20082a;
            n5.y(obj2);
            z8 = z18;
            gVar5 = gVar6;
            obj = obj2;
        } else {
            if (i13 == 2) {
                z10 = o2Var2.f20085d;
                z11 = o2Var2.f20084c;
                file3 = o2Var2.f20083b;
                gVar2 = o2Var2.f20082a;
                n5.y(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    z12 = z11;
                    file4 = file3;
                    gVar3 = gVar2;
                    z13 = true;
                    zBooleanValue = z10;
                } else {
                    z8 = z11;
                    file2 = file3;
                    zBooleanValue = z10;
                    gVar5 = gVar2;
                    z12 = z8;
                    z13 = false;
                    file4 = file2;
                    gVar3 = gVar5;
                }
                sVar = this.f18778a0;
                if (gVar3.f35974v || wf.l.W(new xe.l[]{xe.l.f36002f, xe.l.f36003g}).contains(w().f20017p.f36175a.getValue())) {
                    sVar = null;
                }
                qf.c cVar3 = qf.c.f30552b;
                if (!zBooleanValue || z13) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (sVar != null) {
                    z17 = true;
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                i1 i1Var = new i1(this, sVar, cVar2, 6);
                i1 i1Var2 = new i1(this, gVar3, cVar2, 7);
                q2 q2Var = new q2(this, gVar3, file4, zBooleanValue, z13, null);
                o2Var2.f20082a = gVar3;
                o2Var2.f20083b = null;
                o2Var2.f20084c = z12;
                o2Var2.f20085d = zBooleanValue;
                o2Var2.f20086e = z13 ? 1 : 0;
                o2Var2.D = 3;
                z15 = z12;
                i10 = 0;
                enumE = cVar3.e(z14, z17, i1Var, i1Var2, q2Var, o2Var2);
                if (enumE != aVar) {
                    z16 = z15;
                    obj2 = enumE;
                    r7 = z13;
                    r4Var = (r4) obj2;
                    r4Var2 = r4.f30989b;
                    if (r4Var == r4Var2) {
                        l("[Plugin network] The ad is not confirmed yet; the server starts without Bedrock and voice chat over the internet.");
                    }
                    if (r7 != 0) {
                        i11 = i4;
                    } else {
                        i11 = i10;
                    }
                    p2 p2Var = new p2(i10, cVar2, this);
                    o2Var2.f20082a = gVar3;
                    o2Var2.f20083b = cVar2;
                    o2Var2.f20084c = z16;
                    o2Var2.f20085d = zBooleanValue;
                    o2Var2.f20086e = r7;
                    o2Var2.D = 4;
                    if (r4Var == r4Var2) {
                        objInvoke = Boolean.FALSE;
                    } else {
                        objInvoke = Boolean.FALSE;
                    }
                    obj2 = objInvoke;
                    if (obj2 != aVar) {
                        gVar4 = gVar3;
                    }
                }
                return aVar;
            }
            if (i13 == 3) {
                int i14 = o2Var2.f20086e;
                boolean z19 = o2Var2.f20085d;
                boolean z20 = o2Var2.f20084c;
                g gVar7 = o2Var2.f20082a;
                n5.y(obj2);
                z16 = z20;
                i4 = 1;
                zBooleanValue = z19;
                gVar3 = gVar7;
                r7 = i14;
                i10 = 0;
                r4Var = (r4) obj2;
                r4Var2 = r4.f30989b;
                if (r4Var == r4Var2) {
                    l("[Plugin network] The ad is not confirmed yet; the server starts without Bedrock and voice chat over the internet.");
                }
                if (r7 != 0) {
                    i11 = i4;
                } else {
                    i11 = i10;
                }
                p2 p2Var2 = new p2(i10, cVar2, this);
                o2Var2.f20082a = gVar3;
                o2Var2.f20083b = cVar2;
                o2Var2.f20084c = z16;
                o2Var2.f20085d = zBooleanValue;
                o2Var2.f20086e = r7;
                o2Var2.D = 4;
                if (r4Var == r4Var2 || i11 == 0) {
                    objInvoke = Boolean.FALSE;
                } else {
                    objInvoke = p2Var2.invoke(o2Var2);
                }
                obj2 = objInvoke;
                if (obj2 != aVar) {
                    gVar4 = gVar3;
                }
                return aVar;
            }
            if (i13 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gVar4 = o2Var2.f20082a;
            n5.y(obj2);
        }
        if (((Boolean) obj2).booleanValue()) {
            w().I.j(gVar4.f35954a);
        }
        return rVar;
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (gVar5.f35958e == xe.k.f35995a) {
            wa waVarS2 = s();
            String str2 = gVar5.f35954a;
            o2Var2.f20082a = gVar5;
            o2Var2.f20083b = file2;
            o2Var2.f20084c = z8;
            o2Var2.f20085d = zBooleanValue;
            o2Var2.D = 2;
            Object objL = waVarS2.l(str2, o2Var2);
            if (objL != aVar) {
                gVar2 = gVar5;
                z10 = zBooleanValue;
                file3 = file2;
                z11 = z8;
                obj2 = objL;
                if (((Boolean) obj2).booleanValue()) {
                    z12 = z11;
                    file4 = file3;
                    gVar3 = gVar2;
                    z13 = true;
                    zBooleanValue = z10;
                } else {
                    z8 = z11;
                    file2 = file3;
                    zBooleanValue = z10;
                    gVar5 = gVar2;
                    z12 = z8;
                    z13 = false;
                    file4 = file2;
                    gVar3 = gVar5;
                }
                sVar = this.f18778a0;
                if (gVar3.f35974v) {
                    sVar = null;
                } else {
                    sVar = null;
                }
                qf.c cVar4 = qf.c.f30552b;
                if (zBooleanValue) {
                    z14 = true;
                } else {
                    z14 = true;
                }
                if (sVar != null) {
                    z17 = true;
                    i4 = 1;
                } else {
                    i4 = 1;
                }
                i1 i1Var3 = new i1(this, sVar, cVar2, 6);
                i1 i1Var4 = new i1(this, gVar3, cVar2, 7);
                q2 q2Var2 = new q2(this, gVar3, file4, zBooleanValue, z13, null);
                o2Var2.f20082a = gVar3;
                o2Var2.f20083b = null;
                o2Var2.f20084c = z12;
                o2Var2.f20085d = zBooleanValue;
                o2Var2.f20086e = z13 ? 1 : 0;
                o2Var2.D = 3;
                z15 = z12;
                i10 = 0;
                enumE = cVar4.e(z14, z17, i1Var3, i1Var4, q2Var2, o2Var2);
                if (enumE != aVar) {
                    z16 = z15;
                    obj2 = enumE;
                    r7 = z13;
                    r4Var = (r4) obj2;
                    r4Var2 = r4.f30989b;
                    if (r4Var == r4Var2) {
                        l("[Plugin network] The ad is not confirmed yet; the server starts without Bedrock and voice chat over the internet.");
                    }
                    if (r7 != 0) {
                        i11 = i4;
                    } else {
                        i11 = i10;
                    }
                    p2 p2Var3 = new p2(i10, cVar2, this);
                    o2Var2.f20082a = gVar3;
                    o2Var2.f20083b = cVar2;
                    o2Var2.f20084c = z16;
                    o2Var2.f20085d = zBooleanValue;
                    o2Var2.f20086e = r7;
                    o2Var2.D = 4;
                    if (r4Var == r4Var2) {
                        objInvoke = Boolean.FALSE;
                    } else {
                        objInvoke = Boolean.FALSE;
                    }
                    obj2 = objInvoke;
                    if (obj2 != aVar) {
                        gVar4 = gVar3;
                        if (((Boolean) obj2).booleanValue()) {
                            w().I.j(gVar4.f35954a);
                        }
                        return rVar;
                    }
                }
            }
        } else {
            z12 = z8;
            z13 = false;
            file4 = file2;
            gVar3 = gVar5;
            sVar = this.f18778a0;
            if (gVar3.f35974v) {
                sVar = null;
            } else {
                sVar = null;
            }
            qf.c cVar5 = qf.c.f30552b;
            if (zBooleanValue) {
                z14 = true;
            } else {
                z14 = true;
            }
            if (sVar != null) {
                z17 = true;
                i4 = 1;
            } else {
                i4 = 1;
            }
            i1 i1Var5 = new i1(this, sVar, cVar2, 6);
            i1 i1Var6 = new i1(this, gVar3, cVar2, 7);
            q2 q2Var3 = new q2(this, gVar3, file4, zBooleanValue, z13, null);
            o2Var2.f20082a = gVar3;
            o2Var2.f20083b = null;
            o2Var2.f20084c = z12;
            o2Var2.f20085d = zBooleanValue;
            o2Var2.f20086e = z13 ? 1 : 0;
            o2Var2.D = 3;
            z15 = z12;
            i10 = 0;
            enumE = cVar5.e(z14, z17, i1Var5, i1Var6, q2Var3, o2Var2);
            if (enumE != aVar) {
                z16 = z15;
                obj2 = enumE;
                r7 = z13;
                r4Var = (r4) obj2;
                r4Var2 = r4.f30989b;
                if (r4Var == r4Var2) {
                    l("[Plugin network] The ad is not confirmed yet; the server starts without Bedrock and voice chat over the internet.");
                }
                if (r7 != 0) {
                    i11 = i4;
                } else {
                    i11 = i10;
                }
                p2 p2Var4 = new p2(i10, cVar2, this);
                o2Var2.f20082a = gVar3;
                o2Var2.f20083b = cVar2;
                o2Var2.f20084c = z16;
                o2Var2.f20085d = zBooleanValue;
                o2Var2.f20086e = r7;
                o2Var2.D = 4;
                if (r4Var == r4Var2) {
                    objInvoke = Boolean.FALSE;
                } else {
                    objInvoke = Boolean.FALSE;
                }
                obj2 = objInvoke;
                if (obj2 != aVar) {
                    gVar4 = gVar3;
                    if (((Boolean) obj2).booleanValue()) {
                        w().I.j(gVar4.f35954a);
                    }
                    return rVar;
                }
            }
        }
        return aVar;
    }

    public final void z() {
        o3 o3Var = (o3) this.Q.getValue();
        synchronized (o3Var) {
            PowerManager.WakeLock wakeLock = o3Var.f20090c;
            if (wakeLock == null) {
                return;
            }
            o3Var.f20090c = null;
            if (wakeLock.isHeld()) {
                wakeLock.release();
            }
        }
    }
}
