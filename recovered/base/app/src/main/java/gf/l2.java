package gf;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import cf.fd;
import cf.hj;
import cf.kj;
import cf.l3;
import cf.mk;
import cf.n5;
import cf.p4;
import cf.qk;
import cf.t5;
import cf.th;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.w00;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import com.unity3d.services.UnityAdsConstants;
import df.l4;
import java.io.File;
import java.net.ServerSocket;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.sync.Mutex;
import qf.a6;
import qf.d4;
import qf.g4;
import qf.h5;
import qf.i3;
import qf.j3;
import qf.k3;
import qf.o3;
import qf.q3;
import qf.u3;
import qf.u5;
import qf.v3;
import qf.w3;
import qf.y4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 extends androidx.lifecycle.z0 {
    public static final Set Q1;
    public ServerService A;
    public final xg.h1 A0;
    public String A1;
    public boolean B;
    public final xg.s0 B0;
    public String B1;
    public final xg.h1 C;
    public final xg.h1 C0;
    public String C1;
    public final xg.s0 D;
    public final xg.s0 D0;
    public ue.s D1;
    public final xg.h1 E;
    public final xg.h1 E0;
    public int E1;
    public final xg.s0 F;
    public final xg.s0 F0;
    public long F1;
    public final xg.h1 G;
    public final xg.h1 G0;
    public final androidx.room.o G1;
    public final xg.s0 H;
    public final xg.s0 H0;
    public final xg.h1 H1;
    public final xg.h1 I;
    public final xg.h1 I0;
    public final xg.s0 I1;
    public final xg.h1 J;
    public final xg.s0 J0;
    public final xg.h1 J1;
    public final xg.s0 K;
    public final xg.h1 K0;
    public final xg.s0 K1;
    public final xg.s0 L;
    public final xg.s0 L0;
    public ug.b2 L1;
    public final xg.s0 M;
    public final xg.h1 M0;
    public final SharedPreferences M1;
    public final xg.h1 N;
    public final xg.s0 N0;
    public final xg.h1 N1;
    public final xg.s0 O;
    public final xg.h1 O0;
    public final xg.s0 O1;
    public final xg.h1 P;
    public final xg.s0 P0;
    public rf.d P1;
    public final xg.s0 Q;
    public final xg.h1 Q0;
    public final xg.h1 R;
    public final xg.s0 R0;
    public final xg.s0 S;
    public final xg.s0 S0;
    public final xg.h1 T;
    public w00 T0;
    public final xg.s0 U;
    public vf.g U0;
    public final xg.h1 V;
    public long V0;
    public final xg.s0 W;
    public final xg.h1 W0;
    public final xg.s0 X;
    public final xg.s0 X0;
    public final xg.s0 Y;
    public final xg.h1 Y0;
    public final xg.s0 Z;
    public final xg.s0 Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22556a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final xg.s0 f22557a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final xg.h1 f22558a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ve.d0 f22559b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final xg.h1 f22560b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final xg.s0 f22561b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h5 f22562c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final xg.s0 f22563c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final xg.h1 f22564c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y4 f22565d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final xg.h1 f22566d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final xg.s0 f22567d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ve.f f22568e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final xg.s0 f22569e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final xg.h1 f22570e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qf.i0 f22571f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final xg.h1 f22572f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final xg.s0 f22573f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qf.r0 f22574g;
    public final xg.s0 g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final xg.h1 f22575g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final qf.p2 f22576h;
    public final af.y2 h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final xg.s0 f22577h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final v3 f22578i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final xg.s0 f22579i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final xg.w0 f22580i1;
    public final g4 j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final xg.s0 f22581j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final xg.r0 f22582j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p4 f22583k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final xg.h1 f22584k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final xg.h1 f22585k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kj f22586l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final xg.s0 f22587l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final xg.s0 f22588l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final bf.c2 f22589m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final xg.h1 f22590m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final xg.h1 f22591m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final af.x f22592n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final xg.s0 f22593n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final xg.s0 f22594n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final l4 f22595o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final xg.h1 f22596o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final xg.h1 f22597o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final dh.b f22598p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final xg.s0 f22599p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final xg.s0 f22600p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final dh.b f22601q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final xg.h1 f22602q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final xg.h1 f22603q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f22604r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final xg.s0 f22605r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final xg.s0 f22606r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final xg.h1 f22607s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public String f22608s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public ug.b2 f22609s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final xg.s0 f22610t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public String f22611t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final xg.s0 f22612t1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final xg.h1 f22613u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final SharedPreferences f22614u0;
    public final xg.h1 u1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final xg.s0 f22615v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final qf.x1 f22616v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public final xg.s0 f22617v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final xg.h1 f22618w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final xg.h1 f22619w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public ug.b2 f22620w1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final xg.s0 f22621x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final xg.s0 f22622x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public ug.b2 f22623x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final xg.h1 f22624y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final xg.h1 f22625y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public xe.g f22626y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final xg.s0 f22627z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final xg.s0 f22628z0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public vf.g f22629z1;

    static {
        xe.l lVar = xe.l.f36001e;
        Q1 = wf.l.W(new xe.l[]{xe.l.f36002f, xe.l.f36003g});
    }

    /* JADX WARN: Type inference failed for: r32v1, types: [ag.c, ag.h, java.lang.Object, ug.d0] */
    public l2(Context context, ve.d0 timeManager, h5 rewardedAdHelper, y4 rewardCreditManager, ve.f accountManager, qf.i0 googleAuthHelper, qf.r0 otherSignIn, qf.p2 premiumBillingManager, v3 premiumVerificationClient, g4 purchaseReconciler, p4 fileRepository, kj serverRepository, bf.c2 remoteHost, af.x liveMap, qk whitelistRepository, l4 tunnelManager) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(timeManager, "timeManager");
        kotlin.jvm.internal.m.f(rewardedAdHelper, "rewardedAdHelper");
        kotlin.jvm.internal.m.f(rewardCreditManager, "rewardCreditManager");
        kotlin.jvm.internal.m.f(accountManager, "accountManager");
        kotlin.jvm.internal.m.f(googleAuthHelper, "googleAuthHelper");
        kotlin.jvm.internal.m.f(otherSignIn, "otherSignIn");
        kotlin.jvm.internal.m.f(premiumBillingManager, "premiumBillingManager");
        kotlin.jvm.internal.m.f(premiumVerificationClient, "premiumVerificationClient");
        kotlin.jvm.internal.m.f(purchaseReconciler, "purchaseReconciler");
        kotlin.jvm.internal.m.f(fileRepository, "fileRepository");
        kotlin.jvm.internal.m.f(serverRepository, "serverRepository");
        kotlin.jvm.internal.m.f(remoteHost, "remoteHost");
        kotlin.jvm.internal.m.f(liveMap, "liveMap");
        kotlin.jvm.internal.m.f(whitelistRepository, "whitelistRepository");
        kotlin.jvm.internal.m.f(tunnelManager, "tunnelManager");
        this.f22556a = context;
        this.f22559b = timeManager;
        this.f22562c = rewardedAdHelper;
        this.f22565d = rewardCreditManager;
        this.f22568e = accountManager;
        this.f22571f = googleAuthHelper;
        this.f22574g = otherSignIn;
        this.f22576h = premiumBillingManager;
        this.f22578i = premiumVerificationClient;
        this.j = purchaseReconciler;
        this.f22583k = fileRepository;
        this.f22586l = serverRepository;
        this.f22589m = remoteHost;
        this.f22592n = liveMap;
        this.f22595o = tunnelManager;
        this.f22598p = new dh.b();
        this.f22601q = new dh.b();
        Boolean bool = Boolean.FALSE;
        xg.h1 h1VarC = xg.k.c(bool);
        this.f22607s = h1VarC;
        this.f22610t = new xg.s0(h1VarC);
        xg.h1 h1VarC2 = xg.k.c("");
        this.f22613u = h1VarC2;
        this.f22615v = new xg.s0(h1VarC2);
        Object obj = null;
        xg.h1 h1VarC3 = xg.k.c(null);
        this.f22618w = h1VarC3;
        this.f22621x = new xg.s0(h1VarC3);
        xg.h1 h1VarC4 = xg.k.c(bool);
        this.f22624y = h1VarC4;
        this.f22627z = new xg.s0(h1VarC4);
        xg.h1 h1VarC5 = xg.k.c(xe.i.f35980a);
        this.C = h1VarC5;
        xg.s0 s0Var = new xg.s0(h1VarC5);
        this.D = s0Var;
        xg.h1 h1VarC6 = xg.k.c(new xe.j());
        this.E = h1VarC6;
        this.F = new xg.s0(h1VarC6);
        xg.h1 h1VarC7 = xg.k.c(wf.t.f35060a);
        this.G = h1VarC7;
        xg.s0 s0Var2 = new xg.s0(h1VarC7);
        this.H = s0Var2;
        xg.h1 h1VarC8 = xg.k.c(Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        this.I = h1VarC8;
        this.J = xg.k.c("");
        this.K = rewardedAdHelper.f30695m;
        this.L = rewardedAdHelper.f30697o;
        this.M = xg.k.x(new df.b3(timeManager.f34338u, 3), androidx.lifecycle.t0.j(this), xg.z0.f36222a, null);
        xg.h1 h1VarC9 = xg.k.c(null);
        this.N = h1VarC9;
        this.O = new xg.s0(h1VarC9);
        xg.h1 h1VarC10 = xg.k.c(null);
        this.P = h1VarC10;
        this.Q = new xg.s0(h1VarC10);
        xg.h1 h1VarC11 = xg.k.c("Offline");
        this.R = h1VarC11;
        this.S = new xg.s0(h1VarC11);
        xg.h1 h1VarC12 = xg.k.c(qf.a.f30489a);
        this.T = h1VarC12;
        this.U = new xg.s0(h1VarC12);
        xg.h1 h1VarC13 = xg.k.c(null);
        this.V = h1VarC13;
        this.W = new xg.s0(h1VarC13);
        this.X = tunnelManager.f20017p;
        this.Y = tunnelManager.H;
        this.Z = tunnelManager.f20019r;
        this.f22557a0 = tunnelManager.f20022u;
        xg.h1 h1VarC14 = xg.k.c(0L);
        this.f22560b0 = h1VarC14;
        this.f22563c0 = new xg.s0(h1VarC14);
        xg.h1 h1VarC15 = xg.k.c(bool);
        this.f22566d0 = h1VarC15;
        this.f22569e0 = new xg.s0(h1VarC15);
        xg.h1 h1VarC16 = xg.k.c(null);
        this.f22572f0 = h1VarC16;
        this.g0 = new xg.s0(h1VarC16);
        kotlin.jvm.internal.m.f(context, "context");
        af.y2 y2Var = new af.y2();
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("play_mode", 0);
        y2Var.f943a = sharedPreferences;
        Map<String, ?> all = sharedPreferences.getAll();
        kotlin.jvm.internal.m.e(all, "getAll(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object obj2 = obj;
            if (kotlin.jvm.internal.m.a(entry.getValue(), Boolean.TRUE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            obj = obj2;
        }
        ?? r32 = obj;
        xg.h1 h1VarC17 = xg.k.c(wf.m.S0(linkedHashMap.keySet()));
        y2Var.f944b = h1VarC17;
        y2Var.f945c = new xg.s0(h1VarC17);
        SharedPreferences sharedPreferences2 = context.getApplicationContext().getSharedPreferences("play_mode_forwarding", 0);
        y2Var.f946d = sharedPreferences2;
        Map<String, ?> all2 = sharedPreferences2.getAll();
        kotlin.jvm.internal.m.e(all2, "getAll(...)");
        if (!all2.isEmpty()) {
            sharedPreferences2.edit().clear().apply();
        }
        this.h0 = y2Var;
        this.f22579i0 = (xg.s0) y2Var.f945c;
        this.f22581j0 = new xg.s0(ve.k.f34374a);
        xg.h1 h1VarC18 = xg.k.c(r32);
        this.f22584k0 = h1VarC18;
        this.f22587l0 = new xg.s0(h1VarC18);
        xg.h1 h1VarC19 = xg.k.c(r32);
        this.f22590m0 = h1VarC19;
        this.f22593n0 = new xg.s0(h1VarC19);
        xg.h1 h1VarC20 = xg.k.c(bool);
        this.f22596o0 = h1VarC20;
        this.f22599p0 = new xg.s0(h1VarC20);
        xg.h1 h1VarC21 = xg.k.c(r32);
        this.f22602q0 = h1VarC21;
        this.f22605r0 = new xg.s0(h1VarC21);
        this.f22614u0 = context.getSharedPreferences("play_window_welcome", 0);
        this.f22616v0 = new qf.x1();
        xg.h1 h1VarC22 = xg.k.c(bool);
        this.f22619w0 = h1VarC22;
        this.f22622x0 = new xg.s0(h1VarC22);
        xg.h1 h1VarC23 = xg.k.c(bool);
        this.f22625y0 = h1VarC23;
        this.f22628z0 = new xg.s0(h1VarC23);
        xg.h1 h1VarC24 = xg.k.c("");
        this.A0 = h1VarC24;
        this.B0 = new xg.s0(h1VarC24);
        xg.h1 h1VarC25 = xg.k.c(bool);
        this.C0 = h1VarC25;
        this.D0 = new xg.s0(h1VarC25);
        xg.h1 h1VarC26 = xg.k.c(bool);
        this.E0 = h1VarC26;
        this.F0 = new xg.s0(h1VarC26);
        xg.h1 h1VarC27 = xg.k.c("");
        this.G0 = h1VarC27;
        this.H0 = new xg.s0(h1VarC27);
        wf.v vVar = wf.v.f35062a;
        xg.h1 h1VarC28 = xg.k.c(vVar);
        this.I0 = h1VarC28;
        this.J0 = new xg.s0(h1VarC28);
        xg.h1 h1VarC29 = xg.k.c(bool);
        this.K0 = h1VarC29;
        this.L0 = new xg.s0(h1VarC29);
        xg.h1 h1VarC30 = xg.k.c("");
        this.M0 = h1VarC30;
        this.N0 = new xg.s0(h1VarC30);
        xg.h1 h1VarC31 = xg.k.c(bool);
        this.O0 = h1VarC31;
        this.P0 = new xg.s0(h1VarC31);
        xg.h1 h1VarC32 = xg.k.c(r32);
        this.Q0 = h1VarC32;
        this.R0 = new xg.s0(h1VarC32);
        this.S0 = premiumBillingManager.f30923w;
        xg.h1 h1VarC33 = xg.k.c(r32);
        this.W0 = h1VarC33;
        this.X0 = new xg.s0(h1VarC33);
        xg.h1 h1VarC34 = xg.k.c(r32);
        this.Y0 = h1VarC34;
        this.Z0 = new xg.s0(h1VarC34);
        ug.e0.D(androidx.lifecycle.t0.j(this), r32, r32, new b1(this, r32, 0), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), r32, r32, new c1(this, r32, 0), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), r32, r32, new b1(this, r32, 1), 3);
        xg.h1 h1VarC35 = xg.k.c(bool);
        this.f22558a1 = h1VarC35;
        this.f22561b1 = new xg.s0(h1VarC35);
        xg.h1 h1VarC36 = xg.k.c("");
        this.f22564c1 = h1VarC36;
        this.f22567d1 = new xg.s0(h1VarC36);
        xg.h1 h1VarC37 = xg.k.c(r32);
        this.f22570e1 = h1VarC37;
        this.f22573f1 = new xg.s0(h1VarC37);
        xg.h1 h1VarC38 = xg.k.c(new ve.h(ve.i.f34368a, "Guest", "", "", "", "", 50, 0, 0L));
        this.f22575g1 = h1VarC38;
        this.f22577h1 = new xg.s0(h1VarC38);
        xg.w0 w0VarB = xg.k.b(0, 4, 5);
        this.f22580i1 = w0VarB;
        this.f22582j1 = new xg.r0(w0VarB);
        wf.u uVar = wf.u.f35061a;
        xg.h1 h1VarC39 = xg.k.c(uVar);
        this.f22585k1 = h1VarC39;
        this.f22588l1 = new xg.s0(h1VarC39);
        xg.h1 h1VarC40 = xg.k.c(uVar);
        this.f22591m1 = h1VarC40;
        this.f22594n1 = new xg.s0(h1VarC40);
        xg.h1 h1VarC41 = xg.k.c(vVar);
        this.f22597o1 = h1VarC41;
        this.f22600p1 = new xg.s0(h1VarC41);
        xg.h1 h1VarC42 = xg.k.c(vVar);
        this.f22603q1 = h1VarC42;
        xg.s0 s0Var3 = new xg.s0(h1VarC42);
        this.f22606r1 = s0Var3;
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        xg.h1 h1VarC43 = xg.k.c(null);
        ug.e0.D(aVarJ, null, null, new fd(s0Var, s0Var3, h1VarC43, h1VarC8, s0Var2, (ag.c) null), 3);
        this.f22612t1 = new xg.s0(h1VarC43);
        xg.h1 h1VarC44 = xg.k.c(vVar);
        this.u1 = h1VarC44;
        this.f22617v1 = new xg.s0(h1VarC44);
        this.G1 = new androidx.room.o(this, 3);
        ag.c cVar = null;
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 1), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 2), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 3), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 4), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 5), 3);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 6), 3);
        xg.h1 h1VarC45 = xg.k.c(null);
        this.H1 = h1VarC45;
        this.I1 = new xg.s0(h1VarC45);
        xg.h1 h1VarC46 = xg.k.c(bool);
        this.J1 = h1VarC46;
        this.K1 = new xg.s0(h1VarC46);
        this.M1 = context.getSharedPreferences("web_panel", 0);
        xg.h1 h1VarC47 = xg.k.c(new h1());
        this.N1 = h1VarC47;
        this.O1 = new xg.s0(h1VarC47);
    }

    public static void T(l2 l2Var, Activity activity, String period) {
        l2Var.getClass();
        kotlin.jvm.internal.m.f(period, "period");
        xg.h1 h1Var = l2Var.O0;
        if (((Boolean) h1Var.getValue()).booleanValue()) {
            return;
        }
        h1Var.k(null, Boolean.TRUE);
        l2Var.Q0.j(null);
        l2Var.V("plan_tapped", ef.m.SUB);
        ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new bf.v1(l2Var, period, activity, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(l2 l2Var, cg.c cVar) {
        n1 n1Var;
        Object objI;
        ve.d0 d0Var;
        if (cVar instanceof n1) {
            n1Var = (n1) cVar;
            int i4 = n1Var.f22671c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n1Var.f22671c = i4 - Integer.MIN_VALUE;
            } else {
                n1Var = new n1(l2Var, cVar);
            }
        } else {
            n1Var = new n1(l2Var, cVar);
        }
        Object objA = n1Var.f22669a;
        Object obj = bg.a.f2840a;
        int i10 = n1Var.f22671c;
        try {
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        n5.y(objA);
                    } else if (i10 == 2) {
                        n5.y(objA);
                        d0Var = l2Var.f22559b;
                        n1Var.f22671c = 3;
                        if (d0Var.r(n1Var) == obj) {
                            return obj;
                        }
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(objA);
                    }
                    return vf.r.f34459a;
                }
                n5.y(objA);
                g4 g4Var = l2Var.j;
                n1Var.f22671c = 1;
                objA = g4Var.a(false, n1Var);
                if (objA == obj) {
                    return obj;
                }
                objI = (qf.p4) objA;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            qf.p4 p4Var = (qf.p4) objI;
            if (p4Var == null || p4Var.f30934d) {
                d4.f30589a.a(l2Var.f22556a, 60L);
            }
            if (p4Var != null && (p4Var.f30931a > 0 || p4Var.f30933c > 0)) {
                l2Var.i("[McHost] Confirmed open Google Play purchases: " + p4Var.b());
                n1Var.f22671c = 2;
                if (l2Var.U(false, false, n1Var) == obj) {
                    return obj;
                }
                d0Var = l2Var.f22559b;
                n1Var.f22671c = 3;
                if (d0Var.r(n1Var) == obj) {
                    return obj;
                }
            }
        } catch (Throwable th3) {
            n5.i(th3);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:105:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:109:0x031d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0325  */
    /* JADX WARN: Code duplicated, block: B:114:0x032b  */
    /* JADX WARN: Code duplicated, block: B:116:0x033d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0369  */
    /* JADX WARN: Code duplicated, block: B:124:0x038b  */
    /* JADX WARN: Code duplicated, block: B:127:0x039e  */
    /* JADX WARN: Code duplicated, block: B:131:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:133:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:135:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:137:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:139:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:146:0x0400  */
    /* JADX WARN: Code duplicated, block: B:149:0x0405  */
    /* JADX WARN: Code duplicated, block: B:150:0x0408 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x040a  */
    /* JADX WARN: Code duplicated, block: B:153:0x040e  */
    /* JADX WARN: Code duplicated, block: B:160:0x041f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0424  */
    /* JADX WARN: Code duplicated, block: B:164:0x0427  */
    /* JADX WARN: Code duplicated, block: B:166:0x042b  */
    /* JADX WARN: Code duplicated, block: B:173:0x043c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0441  */
    /* JADX WARN: Code duplicated, block: B:179:0x044b  */
    /* JADX WARN: Code duplicated, block: B:180:0x044e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0458  */
    /* JADX WARN: Code duplicated, block: B:184:0x045b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0482  */
    /* JADX WARN: Code duplicated, block: B:192:0x0491  */
    /* JADX WARN: Code duplicated, block: B:195:0x049a  */
    /* JADX WARN: Code duplicated, block: B:197:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:204:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:207:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:209:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:212:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:215:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:217:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:220:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:221:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:223:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:225:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:232:0x050c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0511  */
    /* JADX WARN: Code duplicated, block: B:237:0x0517  */
    /* JADX WARN: Code duplicated, block: B:240:0x0522  */
    /* JADX WARN: Code duplicated, block: B:245:0x0543  */
    /* JADX WARN: Code duplicated, block: B:248:0x0558 A[PHI: r4 r9 r10 r11 r12 r14
      0x0558: PHI (r4v38 boolean) = (r4v15 boolean), (r4v39 boolean), (r4v39 boolean), (r4v39 boolean) binds: [B:82:0x0277, B:244:0x0541, B:246:0x054b, B:247:0x054d] A[DONT_GENERATE, DONT_INLINE]
      0x0558: PHI (r9v37 boolean) = (r9v17 boolean), (r9v39 boolean), (r9v39 boolean), (r9v39 boolean) binds: [B:82:0x0277, B:244:0x0541, B:246:0x054b, B:247:0x054d] A[DONT_GENERATE, DONT_INLINE]
      0x0558: PHI (r10v37 boolean) = (r10v17 boolean), (r10v39 boolean), (r10v39 boolean), (r10v39 boolean) binds: [B:82:0x0277, B:244:0x0541, B:246:0x054b, B:247:0x054d] A[DONT_GENERATE, DONT_INLINE]
      0x0558: PHI (r11v48 boolean) = (r11v24 boolean), (r11v49 boolean), (r11v49 boolean), (r11v49 boolean) binds: [B:82:0x0277, B:244:0x0541, B:246:0x054b, B:247:0x054d] A[DONT_GENERATE, DONT_INLINE]
      0x0558: PHI (r12v33 boolean) = (r12v15 boolean), (r12v34 boolean), (r12v34 boolean), (r12v34 boolean) binds: [B:82:0x0277, B:244:0x0541, B:246:0x054b, B:247:0x054d] A[DONT_GENERATE, DONT_INLINE]
      0x0558: PHI (r14v24 java.lang.Object) = (r14v8 java.lang.Object), (r14v25 java.lang.Object), (r14v25 java.lang.Object), (r14v25 java.lang.Object) binds: [B:82:0x0277, B:244:0x0541, B:246:0x054b, B:247:0x054d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:249:0x055d A[PHI: r0 r4 r6 r8 r9 r10
      0x055d: PHI (r0v116 java.lang.Object) = (r0v32 java.lang.Object), (r0v114 java.lang.Object), (r0v120 java.lang.Object) binds: [B:76:0x0238, B:134:0x03d1, B:248:0x0558] A[DONT_GENERATE, DONT_INLINE]
      0x055d: PHI (r4v37 boolean) = (r4v12 boolean), (r4v34 boolean), (r4v38 boolean) binds: [B:76:0x0238, B:134:0x03d1, B:248:0x0558] A[DONT_GENERATE, DONT_INLINE]
      0x055d: PHI (r6v45 boolean) = (r6v18 boolean), (r6v43 boolean), (r6v46 boolean) binds: [B:76:0x0238, B:134:0x03d1, B:248:0x0558] A[DONT_GENERATE, DONT_INLINE]
      0x055d: PHI (r8v31 boolean) = (r8v14 boolean), (r8v29 boolean), (r8v32 boolean) binds: [B:76:0x0238, B:134:0x03d1, B:248:0x0558] A[DONT_GENERATE, DONT_INLINE]
      0x055d: PHI (r9v36 boolean) = (r9v13 boolean), (r9v32 boolean), (r9v38 boolean) binds: [B:76:0x0238, B:134:0x03d1, B:248:0x0558] A[DONT_GENERATE, DONT_INLINE]
      0x055d: PHI (r10v36 boolean) = (r10v13 boolean), (r10v32 boolean), (r10v38 boolean) binds: [B:76:0x0238, B:134:0x03d1, B:248:0x0558] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:251:0x0563  */
    /* JADX WARN: Code duplicated, block: B:253:0x056e  */
    /* JADX WARN: Code duplicated, block: B:256:0x0596  */
    /* JADX WARN: Code duplicated, block: B:259:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:261:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:268:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:269:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:273:0x05bd A[PHI: r8
      0x05bd: PHI (r8v37 java.lang.String) = (r8v35 java.lang.String), (r8v40 java.lang.String) binds: [B:286:0x05d9, B:271:0x05ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:274:0x05bf  */
    /* JADX WARN: Code duplicated, block: B:276:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:283:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:284:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:291:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:316:0x02a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b9 A[Catch: all -> 0x0202, TRY_LEAVE, TryCatch #1 {all -> 0x0202, blocks: (B:45:0x01b1, B:47:0x01b9, B:56:0x0204, B:63:0x0217, B:66:0x021c, B:69:0x0221, B:70:0x0224, B:62:0x0213, B:59:0x020d), top: B:297:0x01b1, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:56:0x0204 A[Catch: all -> 0x0202, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0202, blocks: (B:45:0x01b1, B:47:0x01b9, B:56:0x0204, B:63:0x0217, B:66:0x021c, B:69:0x0221, B:70:0x0224, B:62:0x0213, B:59:0x020d), top: B:297:0x01b1, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x020a  */
    /* JADX WARN: Code duplicated, block: B:65:0x021b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0220  */
    /* JADX WARN: Code duplicated, block: B:77:0x023a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0264  */
    /* JADX WARN: Code duplicated, block: B:83:0x0279  */
    /* JADX WARN: Code duplicated, block: B:85:0x0282 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0294  */
    /* JADX WARN: Code duplicated, block: B:92:0x029f  */
    /* JADX WARN: Code duplicated, block: B:97:0x02cd  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x02f9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:189:0x0482, please report this as an issue */
    public static final Object b(l2 l2Var, String str, boolean z2, boolean z8, boolean z10, boolean z11, boolean z12, cg.c cVar) throws Throwable {
        q1 q1Var;
        boolean z13;
        boolean z14;
        String str2;
        boolean z15;
        boolean z16;
        boolean z17;
        String str3;
        boolean z18;
        boolean z19;
        String str4;
        String str5;
        l2 l2Var2;
        String str6;
        boolean z20;
        boolean z21;
        boolean z22;
        int i4;
        ve.h hVar;
        Context context;
        String str7;
        Object objI;
        Object objI2;
        w3 w3Var;
        Object objO;
        boolean z23;
        String str8;
        boolean z24;
        Object obj;
        String str9;
        w3 w3Var2;
        boolean z25;
        boolean z26;
        int i10;
        boolean z27;
        int i11;
        Object objI3;
        Throwable thB;
        String message;
        BillingResult billingResult;
        boolean z28;
        String str10;
        Object obj2;
        int i12;
        String str11;
        w3 w3Var3;
        Context context2;
        String str12;
        Object objI4;
        Context context3;
        Object objI5;
        String str13;
        Context context4;
        Object objI6;
        Throwable thB2;
        Object obj3;
        l2 l2Var3;
        Throwable th2;
        j3 g3Var;
        Context context5;
        String str14;
        Object objI7;
        Object obj4;
        Context context6;
        String str15;
        Object objI8;
        Object obj5;
        String message2;
        Context context7;
        Object objI9;
        Object obj6;
        String str16;
        Context context8;
        Object objI10;
        Object obj7;
        l2Var.getClass();
        if (cVar instanceof q1) {
            q1Var = (q1) cVar;
            int i13 = q1Var.J;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                q1Var.J = i13 - Integer.MIN_VALUE;
            } else {
                q1Var = new q1(l2Var, cVar);
            }
        } else {
            q1Var = new q1(l2Var, cVar);
        }
        Object objO2 = q1Var.H;
        bg.a aVar = bg.a.f2840a;
        String str17 = "Sign in before activating Premium.";
        switch (q1Var.J) {
            case 0:
                n5.y(objO2);
                ve.f fVar = l2Var.f22568e;
                q1Var.f22713a = str;
                q1Var.f22718f = z2;
                z13 = z8;
                q1Var.C = z13;
                z14 = z10;
                q1Var.D = z14;
                q1Var.E = z11;
                q1Var.F = z12;
                q1Var.J = 1;
                objO2 = xg.k.o(fVar.f34356m, q1Var);
                if (objO2 == aVar) {
                    return aVar;
                }
                str2 = str;
                z15 = z12;
                z16 = z2;
                z17 = z11;
                str3 = ((ve.h) objO2).f34363e;
                try {
                    ve.f fVar2 = l2Var.f22568e;
                    q1Var.f22713a = str2;
                    q1Var.f22714b = str3;
                    q1Var.f22715c = l2Var;
                    q1Var.f22718f = z16;
                    q1Var.C = z13;
                    q1Var.D = z14;
                    q1Var.E = z17;
                    q1Var.F = z15;
                    q1Var.G = 0;
                    q1Var.J = 2;
                    objO2 = xg.k.o(fVar2.f34356m, q1Var);
                    if (objO2 == aVar) {
                        return aVar;
                    }
                    l2Var2 = l2Var;
                    str6 = str2;
                    z20 = z16;
                    z21 = z13;
                    z22 = z17;
                    i4 = 0;
                    try {
                        hVar = (ve.h) objO2;
                        if (!hVar.a()) {
                            context = qf.c.f30553c;
                            if (context != null) {
                                try {
                                    objI = context.getString(R.string.si_premium_sign_in);
                                } catch (Throwable th3) {
                                    objI = n5.i(th3);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str7 = (String) objI;
                                if (str7 == null) {
                                    str7 = "Sign in before activating Premium.";
                                }
                                break;
                            } else {
                                str7 = "Sign in before activating Premium.";
                            }
                            throw new IllegalStateException(str7);
                        }
                        List list = qf.p2.A;
                        String strB = qf.t.b(hVar.f34363e);
                        v3 v3Var = l2Var2.f22578i;
                        q1Var.f22713a = str6;
                        q1Var.f22714b = str3;
                        q1Var.f22715c = null;
                        q1Var.f22716d = null;
                        q1Var.f22717e = null;
                        q1Var.f22718f = z20;
                        q1Var.C = z21;
                        q1Var.D = z14;
                        q1Var.E = z22;
                        q1Var.F = z15;
                        q1Var.G = i4;
                        q1Var.J = 3;
                        v3Var.getClass();
                        bh.e eVar = ug.p0.f33590a;
                        objO2 = ug.e0.P(bh.d.f2868b, new u3(v3Var, str6, strB, null), q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        z17 = z22;
                        z19 = z14;
                        z18 = z21;
                        z16 = z20;
                        str5 = str3;
                        str4 = str6;
                        objI2 = (w3) objO2;
                        break;
                    } catch (Throwable th4) {
                        th = th4;
                        z17 = z22;
                        z19 = z14;
                        z18 = z21;
                        z16 = z20;
                        str5 = str3;
                        str4 = str6;
                        objI2 = n5.i(th);
                    }
                    if (!(objI2 instanceof vf.h)) {
                        w3Var = (w3) objI2;
                        ve.f fVar3 = l2Var.f22568e;
                        q1Var.f22713a = str4;
                        q1Var.f22714b = str5;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = w3Var;
                        q1Var.f22717e = null;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 4;
                        objO = xg.k.o(fVar3.f34356m, q1Var);
                        if (objO == aVar) {
                            return aVar;
                        }
                        boolean z29 = z16;
                        z23 = z19;
                        str8 = str4;
                        z24 = z29;
                        obj = objI2;
                        str9 = str5;
                        objO2 = objO;
                        w3Var2 = w3Var;
                        z25 = z18;
                        z26 = z17;
                        i10 = 0;
                        if (((ve.h) objO2).f34363e.equals(str9)) {
                            l2Var.f22576h.v(w3Var2, str8);
                            if (w3Var2.f31089a && !z24) {
                                l2Var.V("premium_verified", null);
                            }
                            if (kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                                l2Var.f22576h.f30903b.F(str8);
                            }
                            if (w3Var2.f31089a) {
                                if (l2Var.f22576h.f30903b.G(str8, z23)) {
                                    try {
                                        qf.p2 p2Var = l2Var.f22576h;
                                        q1Var.f22713a = str8;
                                        q1Var.f22714b = str9;
                                        q1Var.f22715c = obj;
                                        q1Var.f22716d = w3Var2;
                                        q1Var.f22717e = null;
                                        q1Var.f22718f = z24;
                                        q1Var.C = z25;
                                        q1Var.D = z23;
                                        q1Var.E = z26;
                                        q1Var.F = z15;
                                        q1Var.G = i10;
                                        q1Var.J = 5;
                                        objO2 = p2Var.b(str8, q1Var);
                                        if (objO2 == aVar) {
                                            return aVar;
                                        }
                                        int i14 = i10;
                                        z27 = z15;
                                        i11 = i14;
                                        objI3 = (BillingResult) objO2;
                                        if (!(objI3 instanceof vf.h)) {
                                            billingResult = (BillingResult) objI3;
                                            if (billingResult.getResponseCode() == 0) {
                                                l2Var.f22576h.f30903b.F(str8);
                                                l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                                            } else {
                                                l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                                            }
                                        }
                                        thB = vf.i.b(objI3);
                                        if (thB != null) {
                                            message = thB.getMessage();
                                            if (message == null) {
                                                message = thB.getClass().getSimpleName();
                                            }
                                            l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        int i15 = i10;
                                        z27 = z15;
                                        i11 = i15;
                                        objI3 = n5.i(th);
                                    }
                                } else {
                                    int i16 = i10;
                                    z27 = z15;
                                    i11 = i16;
                                }
                                q1Var.f22713a = null;
                                q1Var.f22714b = str9;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22717e = null;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z27;
                                q1Var.G = i11;
                                q1Var.J = 6;
                                objO2 = l2Var.U(false, !z26, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                z28 = z27;
                                str10 = str9;
                                if (objO2 == null) {
                                    ve.d0 d0Var = l2Var.f22559b;
                                    q1Var.f22713a = null;
                                    q1Var.f22714b = str10;
                                    q1Var.f22715c = obj;
                                    q1Var.f22716d = w3Var2;
                                    q1Var.f22718f = z24;
                                    q1Var.C = z25;
                                    q1Var.D = z23;
                                    q1Var.E = z26;
                                    q1Var.F = z28;
                                    q1Var.G = i11;
                                    q1Var.J = 7;
                                    objO2 = d0Var.k();
                                    if (objO2 == aVar) {
                                        return aVar;
                                    }
                                    i12 = i11;
                                    z15 = z28;
                                    str11 = str10;
                                    Object obj8 = obj;
                                    w3Var3 = w3Var2;
                                    obj2 = obj8;
                                    if (!((Boolean) objO2).booleanValue()) {
                                        q1Var.f22713a = null;
                                        q1Var.f22714b = null;
                                        q1Var.f22715c = obj2;
                                        q1Var.f22716d = null;
                                        q1Var.f22718f = z24;
                                        q1Var.C = z25;
                                        q1Var.D = z23;
                                        q1Var.E = z26;
                                        q1Var.F = z15;
                                        q1Var.G = i12;
                                        q1Var.J = 8;
                                        if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                                            return aVar;
                                        }
                                    }
                                    z17 = z26;
                                    z19 = z23;
                                    z18 = z25;
                                    z16 = z24;
                                } else {
                                    z15 = z28;
                                    z17 = z26;
                                    z19 = z23;
                                    z18 = z25;
                                    z16 = z24;
                                    obj2 = obj;
                                }
                                if (z17) {
                                    l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                                } else {
                                    xg.h1 h1Var = l2Var.f22596o0;
                                    Boolean bool = Boolean.FALSE;
                                    h1Var.getClass();
                                    h1Var.k(null, bool);
                                    xg.h1 h1Var2 = l2Var.K0;
                                    h1Var2.getClass();
                                    h1Var2.k(null, bool);
                                    if (z16) {
                                        context4 = qf.c.f30553c;
                                        if (context4 != null) {
                                            try {
                                                objI6 = context4.getString(R.string.t_c201d332eb);
                                            } catch (Throwable th6) {
                                                objI6 = n5.i(th6);
                                            }
                                            if (objI6 instanceof vf.h) {
                                                objI6 = null;
                                            }
                                            str12 = (String) objI6;
                                            if (str12 == null) {
                                                str12 = "Premium restored successfully.";
                                            }
                                        } else {
                                            str12 = "Premium restored successfully.";
                                        }
                                    } else if (z15) {
                                        context3 = qf.c.f30553c;
                                        if (context3 != null) {
                                            try {
                                                objI5 = context3.getString(R.string.p112_switch_ok);
                                            } catch (Throwable th7) {
                                                objI5 = n5.i(th7);
                                            }
                                            if (objI5 instanceof vf.h) {
                                                objI5 = null;
                                            }
                                            str12 = (String) objI5;
                                            if (str12 == null) {
                                                str12 = "Plan changed. Premium stays active.";
                                            }
                                        } else {
                                            str12 = "Plan changed. Premium stays active.";
                                        }
                                    } else {
                                        context2 = qf.c.f30553c;
                                        if (context2 != null) {
                                            try {
                                                objI4 = context2.getString(R.string.t_faf5b35c5e);
                                            } catch (Throwable th8) {
                                                objI4 = n5.i(th8);
                                            }
                                            if (objI4 instanceof vf.h) {
                                                objI4 = null;
                                            }
                                            str12 = (String) objI4;
                                            if (str12 == null) {
                                                str12 = "Premium activated successfully.";
                                            }
                                        } else {
                                            str12 = "Premium activated successfully.";
                                        }
                                    }
                                    l2Var.X(new qf.h3(str12));
                                    if (z16) {
                                        str13 = "[McHost] Premium restored and verified by server.";
                                    } else {
                                        str13 = "[McHost] Premium purchase verified by server.";
                                    }
                                    l2Var.i(str13);
                                    l2Var.d0();
                                }
                                objI2 = obj2;
                            } else {
                                if (!z26) {
                                    l2Var.U0 = null;
                                }
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z15;
                                q1Var.G = i10;
                                q1Var.J = 9;
                                if (l2Var.U(false, !z26, q1Var) == aVar) {
                                    return aVar;
                                }
                                if (z25) {
                                    sg.i iVar = qf.q2.f30958a;
                                    switch (w3Var2.f31090b) {
                                        case "SUBSCRIPTION_STATE_ON_HOLD":
                                            String strB2 = qf.q2.b(qf.c3.f30566d);
                                            g3Var = new qf.g3(strB2 != null ? strB2 : "");
                                            break;
                                        case "SUBSCRIPTION_STATE_PENDING":
                                            g3Var = new i3(qf.q2.c());
                                            break;
                                        case "SUBSCRIPTION_STATE_PAUSED":
                                            String strB3 = qf.q2.b(qf.c3.f30567e);
                                            g3Var = new qf.g3(strB3 != null ? strB3 : "");
                                            break;
                                        case "ACCOUNT_MISMATCH_OR_UNLINKED":
                                            context6 = qf.c.f30553c;
                                            if (context6 != null) {
                                                try {
                                                    objI8 = context6.getString(R.string.t_d135c2a937);
                                                } catch (Throwable th9) {
                                                    objI8 = n5.i(th9);
                                                }
                                                obj5 = objI8;
                                                if (obj5 instanceof vf.h) {
                                                    obj5 = null;
                                                }
                                                str15 = (String) obj5;
                                                if (str15 == null) {
                                                    str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                                }
                                                break;
                                            } else {
                                                str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                            }
                                            g3Var = new qf.g3(str15);
                                            break;
                                        default:
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                try {
                                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                                } catch (Throwable th10) {
                                                    objI7 = n5.i(th10);
                                                }
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                                break;
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                            break;
                                    }
                                    l2Var.X(g3Var);
                                }
                                l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                                if (!z23 && !kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                                    d4 d4Var = d4.f30589a;
                                    d4.f30589a.a(l2Var.f22556a, 0L);
                                }
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                                objI2 = obj;
                            }
                        } else {
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                            objI2 = obj;
                        }
                        thB2 = vf.i.b(objI2);
                        if (thB2 != null) {
                            d4.f30589a.a(l2Var.f22556a, 30L);
                            if (z18) {
                                ve.f fVar4 = l2Var.f22568e;
                                obj3 = null;
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = objI2;
                                q1Var.f22716d = thB2;
                                q1Var.f22717e = l2Var;
                                q1Var.f22718f = z16;
                                q1Var.C = z18;
                                q1Var.D = z19;
                                q1Var.E = z17;
                                q1Var.F = z15;
                                q1Var.G = 0;
                                q1Var.J = 10;
                                objO2 = xg.k.o(fVar4.f34356m, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                l2Var3 = l2Var;
                                th2 = thB2;
                                if (((ve.h) objO2).a()) {
                                    context8 = qf.c.f30553c;
                                    if (context8 != null) {
                                        try {
                                            objI10 = context8.getString(R.string.si_premium_sign_in);
                                        } catch (Throwable th11) {
                                            objI10 = n5.i(th11);
                                        }
                                        if (objI10 instanceof vf.h) {
                                            obj7 = obj3;
                                        } else {
                                            obj7 = objI10;
                                        }
                                        str16 = (String) obj7;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                } else {
                                    context7 = qf.c.f30553c;
                                    if (context7 != null) {
                                        try {
                                            objI9 = context7.getString(R.string.b109_err_verify);
                                        } catch (Throwable th12) {
                                            objI9 = n5.i(th12);
                                        }
                                        if (objI9 instanceof vf.h) {
                                            obj6 = obj3;
                                        } else {
                                            obj6 = objI9;
                                        }
                                        str16 = (String) obj6;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                    str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                                }
                                l2Var3.X(new qf.g3(str17));
                                thB2 = th2;
                            }
                            message2 = thB2.getMessage();
                            if (message2 == null) {
                                message2 = thB2.getClass().getSimpleName();
                            }
                            l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                        }
                        break;
                    } else {
                        thB2 = vf.i.b(objI2);
                        if (thB2 != null) {
                            d4.f30589a.a(l2Var.f22556a, 30L);
                            if (z18) {
                                ve.f fVar5 = l2Var.f22568e;
                                obj3 = null;
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = objI2;
                                q1Var.f22716d = thB2;
                                q1Var.f22717e = l2Var;
                                q1Var.f22718f = z16;
                                q1Var.C = z18;
                                q1Var.D = z19;
                                q1Var.E = z17;
                                q1Var.F = z15;
                                q1Var.G = 0;
                                q1Var.J = 10;
                                objO2 = xg.k.o(fVar5.f34356m, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                l2Var3 = l2Var;
                                th2 = thB2;
                                if (((ve.h) objO2).a()) {
                                    context7 = qf.c.f30553c;
                                    if (context7 != null) {
                                        objI9 = context7.getString(R.string.b109_err_verify);
                                        if (objI9 instanceof vf.h) {
                                            obj6 = obj3;
                                        } else {
                                            obj6 = objI9;
                                        }
                                        str16 = (String) obj6;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                    str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                                } else {
                                    context8 = qf.c.f30553c;
                                    if (context8 != null) {
                                        objI10 = context8.getString(R.string.si_premium_sign_in);
                                        if (objI10 instanceof vf.h) {
                                            obj7 = obj3;
                                        } else {
                                            obj7 = objI10;
                                        }
                                        str16 = (String) obj7;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                }
                                l2Var3.X(new qf.g3(str17));
                                thB2 = th2;
                            }
                            message2 = thB2.getMessage();
                            if (message2 == null) {
                                message2 = thB2.getClass().getSimpleName();
                            }
                            l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                        }
                    }
                    return vf.r.f34459a;
                } catch (Throwable th13) {
                    th = th13;
                    boolean z30 = z14;
                    z18 = z13;
                    z19 = z30;
                    str4 = str2;
                    str5 = str3;
                    objI2 = n5.i(th);
                }
                break;
            case 1:
                z15 = q1Var.F;
                z17 = q1Var.E;
                boolean z31 = q1Var.D;
                boolean z32 = q1Var.C;
                z16 = q1Var.f22718f;
                str2 = q1Var.f22713a;
                n5.y(objO2);
                z14 = z31;
                z13 = z32;
                str3 = ((ve.h) objO2).f34363e;
                ve.f fVar6 = l2Var.f22568e;
                q1Var.f22713a = str2;
                q1Var.f22714b = str3;
                q1Var.f22715c = l2Var;
                q1Var.f22718f = z16;
                q1Var.C = z13;
                q1Var.D = z14;
                q1Var.E = z17;
                q1Var.F = z15;
                q1Var.G = 0;
                q1Var.J = 2;
                objO2 = xg.k.o(fVar6.f34356m, q1Var);
                if (objO2 == aVar) {
                    return aVar;
                }
                l2Var2 = l2Var;
                str6 = str2;
                z20 = z16;
                z21 = z13;
                z22 = z17;
                i4 = 0;
                hVar = (ve.h) objO2;
                if (!hVar.a()) {
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI = context.getString(R.string.si_premium_sign_in);
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str7 = (String) objI;
                        if (str7 == null) {
                            str7 = "Sign in before activating Premium.";
                        }
                    } else {
                        str7 = "Sign in before activating Premium.";
                    }
                    throw new IllegalStateException(str7);
                }
                List list2 = qf.p2.A;
                String strB4 = qf.t.b(hVar.f34363e);
                v3 v3Var2 = l2Var2.f22578i;
                q1Var.f22713a = str6;
                q1Var.f22714b = str3;
                q1Var.f22715c = null;
                q1Var.f22716d = null;
                q1Var.f22717e = null;
                q1Var.f22718f = z20;
                q1Var.C = z21;
                q1Var.D = z14;
                q1Var.E = z22;
                q1Var.F = z15;
                q1Var.G = i4;
                q1Var.J = 3;
                v3Var2.getClass();
                bh.e eVar2 = ug.p0.f33590a;
                objO2 = ug.e0.P(bh.d.f2868b, new u3(v3Var2, str6, strB4, null), q1Var);
                if (objO2 == aVar) {
                    return aVar;
                }
                z17 = z22;
                z19 = z14;
                z18 = z21;
                z16 = z20;
                str5 = str3;
                str4 = str6;
                objI2 = (w3) objO2;
                break;
                if (!(objI2 instanceof vf.h)) {
                    w3Var = (w3) objI2;
                    ve.f fVar7 = l2Var.f22568e;
                    q1Var.f22713a = str4;
                    q1Var.f22714b = str5;
                    q1Var.f22715c = objI2;
                    q1Var.f22716d = w3Var;
                    q1Var.f22717e = null;
                    q1Var.f22718f = z16;
                    q1Var.C = z18;
                    q1Var.D = z19;
                    q1Var.E = z17;
                    q1Var.F = z15;
                    q1Var.G = 0;
                    q1Var.J = 4;
                    objO = xg.k.o(fVar7.f34356m, q1Var);
                    if (objO == aVar) {
                        return aVar;
                    }
                    boolean z210 = z16;
                    z23 = z19;
                    str8 = str4;
                    z24 = z210;
                    obj = objI2;
                    str9 = str5;
                    objO2 = objO;
                    w3Var2 = w3Var;
                    z25 = z18;
                    z26 = z17;
                    i10 = 0;
                    if (((ve.h) objO2).f34363e.equals(str9)) {
                        l2Var.f22576h.v(w3Var2, str8);
                        if (w3Var2.f31089a) {
                            l2Var.V("premium_verified", null);
                        }
                        if (kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                            l2Var.f22576h.f30903b.F(str8);
                        }
                        if (w3Var2.f31089a) {
                            if (l2Var.f22576h.f30903b.G(str8, z23)) {
                                qf.p2 p2Var2 = l2Var.f22576h;
                                q1Var.f22713a = str8;
                                q1Var.f22714b = str9;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22717e = null;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z15;
                                q1Var.G = i10;
                                q1Var.J = 5;
                                objO2 = p2Var2.b(str8, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                int i17 = i10;
                                z27 = z15;
                                i11 = i17;
                                objI3 = (BillingResult) objO2;
                                if (!(objI3 instanceof vf.h)) {
                                    billingResult = (BillingResult) objI3;
                                    if (billingResult.getResponseCode() == 0) {
                                        l2Var.f22576h.f30903b.F(str8);
                                        l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                                    } else {
                                        l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                                    }
                                }
                                thB = vf.i.b(objI3);
                                if (thB != null) {
                                    message = thB.getMessage();
                                    if (message == null) {
                                        message = thB.getClass().getSimpleName();
                                    }
                                    l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                                }
                            } else {
                                int i18 = i10;
                                z27 = z15;
                                i11 = i18;
                            }
                            q1Var.f22713a = null;
                            q1Var.f22714b = str9;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22717e = null;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z27;
                            q1Var.G = i11;
                            q1Var.J = 6;
                            objO2 = l2Var.U(false, !z26, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            z28 = z27;
                            str10 = str9;
                            if (objO2 == null) {
                                ve.d0 d0Var2 = l2Var.f22559b;
                                q1Var.f22713a = null;
                                q1Var.f22714b = str10;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z28;
                                q1Var.G = i11;
                                q1Var.J = 7;
                                objO2 = d0Var2.k();
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                i12 = i11;
                                z15 = z28;
                                str11 = str10;
                                Object obj9 = obj;
                                w3Var3 = w3Var2;
                                obj2 = obj9;
                                if (!((Boolean) objO2).booleanValue()) {
                                    q1Var.f22713a = null;
                                    q1Var.f22714b = null;
                                    q1Var.f22715c = obj2;
                                    q1Var.f22716d = null;
                                    q1Var.f22718f = z24;
                                    q1Var.C = z25;
                                    q1Var.D = z23;
                                    q1Var.E = z26;
                                    q1Var.F = z15;
                                    q1Var.G = i12;
                                    q1Var.J = 8;
                                    if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                                        return aVar;
                                    }
                                }
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                            } else {
                                z15 = z28;
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                                obj2 = obj;
                            }
                            if (z17) {
                                l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                            } else {
                                xg.h1 h1Var3 = l2Var.f22596o0;
                                Boolean bool2 = Boolean.FALSE;
                                h1Var3.getClass();
                                h1Var3.k(null, bool2);
                                xg.h1 h1Var4 = l2Var.K0;
                                h1Var4.getClass();
                                h1Var4.k(null, bool2);
                                if (z16) {
                                    context4 = qf.c.f30553c;
                                    if (context4 != null) {
                                        objI6 = context4.getString(R.string.t_c201d332eb);
                                        if (objI6 instanceof vf.h) {
                                            objI6 = null;
                                        }
                                        str12 = (String) objI6;
                                        if (str12 == null) {
                                            str12 = "Premium restored successfully.";
                                        }
                                    } else {
                                        str12 = "Premium restored successfully.";
                                    }
                                } else if (z15) {
                                    context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        objI5 = context3.getString(R.string.p112_switch_ok);
                                        if (objI5 instanceof vf.h) {
                                            objI5 = null;
                                        }
                                        str12 = (String) objI5;
                                        if (str12 == null) {
                                            str12 = "Plan changed. Premium stays active.";
                                        }
                                    } else {
                                        str12 = "Plan changed. Premium stays active.";
                                    }
                                } else {
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        objI4 = context2.getString(R.string.t_faf5b35c5e);
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str12 = (String) objI4;
                                        if (str12 == null) {
                                            str12 = "Premium activated successfully.";
                                        }
                                    } else {
                                        str12 = "Premium activated successfully.";
                                    }
                                }
                                l2Var.X(new qf.h3(str12));
                                if (z16) {
                                    str13 = "[McHost] Premium restored and verified by server.";
                                } else {
                                    str13 = "[McHost] Premium purchase verified by server.";
                                }
                                l2Var.i(str13);
                                l2Var.d0();
                            }
                            objI2 = obj2;
                        } else {
                            if (!z26) {
                                l2Var.U0 = null;
                            }
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z15;
                            q1Var.G = i10;
                            q1Var.J = 9;
                            if (l2Var.U(false, !z26, q1Var) == aVar) {
                                return aVar;
                            }
                            if (z25) {
                                sg.i iVar2 = qf.q2.f30958a;
                                switch (w3Var2.f31090b) {
                                    case -1806910033:
                                        if (!r0.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                                            String strB5 = qf.q2.b(qf.c3.f30566d);
                                            g3Var = new qf.g3(strB5 != null ? strB5 : "");
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -1192893433:
                                        if (!r0.equals("SUBSCRIPTION_STATE_PENDING")) {
                                            g3Var = new i3(qf.q2.c());
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -457593698:
                                        if (!r0.equals("SUBSCRIPTION_STATE_PAUSED")) {
                                            String strB6 = qf.q2.b(qf.c3.f30567e);
                                            g3Var = new qf.g3(strB6 != null ? strB6 : "");
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -65274161:
                                        if (!r0.equals("ACCOUNT_MISMATCH_OR_UNLINKED")) {
                                            context6 = qf.c.f30553c;
                                            if (context6 != null) {
                                                objI8 = context6.getString(R.string.t_d135c2a937);
                                                obj5 = objI8;
                                                if (obj5 instanceof vf.h) {
                                                    obj5 = null;
                                                }
                                                str15 = (String) obj5;
                                                if (str15 == null) {
                                                    str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                                }
                                            } else {
                                                str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                            }
                                            g3Var = new qf.g3(str15);
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    default:
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                        break;
                                }
                                l2Var.X(g3Var);
                            }
                            l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                            if (!z23) {
                                d4 d4Var2 = d4.f30589a;
                                d4.f30589a.a(l2Var.f22556a, 0L);
                            }
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                            objI2 = obj;
                        }
                    } else {
                        z17 = z26;
                        z19 = z23;
                        z18 = z25;
                        z16 = z24;
                        objI2 = obj;
                    }
                    thB2 = vf.i.b(objI2);
                    if (thB2 != null) {
                        d4.f30589a.a(l2Var.f22556a, 30L);
                        if (z18) {
                            ve.f fVar8 = l2Var.f22568e;
                            obj3 = null;
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = objI2;
                            q1Var.f22716d = thB2;
                            q1Var.f22717e = l2Var;
                            q1Var.f22718f = z16;
                            q1Var.C = z18;
                            q1Var.D = z19;
                            q1Var.E = z17;
                            q1Var.F = z15;
                            q1Var.G = 0;
                            q1Var.J = 10;
                            objO2 = xg.k.o(fVar8.f34356m, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            l2Var3 = l2Var;
                            th2 = thB2;
                            if (((ve.h) objO2).a()) {
                                context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    objI10 = context8.getString(R.string.si_premium_sign_in);
                                    if (objI10 instanceof vf.h) {
                                        obj7 = obj3;
                                    } else {
                                        obj7 = objI10;
                                    }
                                    str16 = (String) obj7;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                            } else {
                                context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    objI9 = context7.getString(R.string.b109_err_verify);
                                    if (objI9 instanceof vf.h) {
                                        obj6 = obj3;
                                    } else {
                                        obj6 = objI9;
                                    }
                                    str16 = (String) obj6;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                                str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                            }
                            l2Var3.X(new qf.g3(str17));
                            thB2 = th2;
                        }
                        message2 = thB2.getMessage();
                        if (message2 == null) {
                            message2 = thB2.getClass().getSimpleName();
                        }
                        l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                    }
                } else {
                    thB2 = vf.i.b(objI2);
                    if (thB2 != null) {
                        d4.f30589a.a(l2Var.f22556a, 30L);
                        if (z18) {
                            ve.f fVar9 = l2Var.f22568e;
                            obj3 = null;
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = objI2;
                            q1Var.f22716d = thB2;
                            q1Var.f22717e = l2Var;
                            q1Var.f22718f = z16;
                            q1Var.C = z18;
                            q1Var.D = z19;
                            q1Var.E = z17;
                            q1Var.F = z15;
                            q1Var.G = 0;
                            q1Var.J = 10;
                            objO2 = xg.k.o(fVar9.f34356m, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            l2Var3 = l2Var;
                            th2 = thB2;
                            if (((ve.h) objO2).a()) {
                                context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    objI10 = context8.getString(R.string.si_premium_sign_in);
                                    if (objI10 instanceof vf.h) {
                                        obj7 = obj3;
                                    } else {
                                        obj7 = objI10;
                                    }
                                    str16 = (String) obj7;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                            } else {
                                context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    objI9 = context7.getString(R.string.b109_err_verify);
                                    if (objI9 instanceof vf.h) {
                                        obj6 = obj3;
                                    } else {
                                        obj6 = objI9;
                                    }
                                    str16 = (String) obj6;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                                str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                            }
                            l2Var3.X(new qf.g3(str17));
                            thB2 = th2;
                        }
                        message2 = thB2.getMessage();
                        if (message2 == null) {
                            message2 = thB2.getClass().getSimpleName();
                        }
                        l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                    }
                }
                return vf.r.f34459a;
            case 2:
                int i19 = q1Var.G;
                boolean z33 = q1Var.F;
                z22 = q1Var.E;
                z14 = q1Var.D;
                z21 = q1Var.C;
                z20 = q1Var.f22718f;
                l2 l2Var4 = (l2) q1Var.f22715c;
                String str18 = q1Var.f22714b;
                str6 = q1Var.f22713a;
                try {
                    n5.y(objO2);
                    i4 = i19;
                    z15 = z33;
                    l2Var2 = l2Var4;
                    str3 = str18;
                    hVar = (ve.h) objO2;
                    if (!hVar.a()) {
                        context = qf.c.f30553c;
                        if (context != null) {
                            objI = context.getString(R.string.si_premium_sign_in);
                            if (objI instanceof vf.h) {
                                objI = null;
                            }
                            str7 = (String) objI;
                            if (str7 == null) {
                                str7 = "Sign in before activating Premium.";
                            }
                        } else {
                            str7 = "Sign in before activating Premium.";
                        }
                        throw new IllegalStateException(str7);
                    }
                    List list3 = qf.p2.A;
                    String strB7 = qf.t.b(hVar.f34363e);
                    v3 v3Var3 = l2Var2.f22578i;
                    q1Var.f22713a = str6;
                    q1Var.f22714b = str3;
                    q1Var.f22715c = null;
                    q1Var.f22716d = null;
                    q1Var.f22717e = null;
                    q1Var.f22718f = z20;
                    q1Var.C = z21;
                    q1Var.D = z14;
                    q1Var.E = z22;
                    q1Var.F = z15;
                    q1Var.G = i4;
                    q1Var.J = 3;
                    v3Var3.getClass();
                    bh.e eVar3 = ug.p0.f33590a;
                    objO2 = ug.e0.P(bh.d.f2868b, new u3(v3Var3, str6, strB7, null), q1Var);
                    if (objO2 == aVar) {
                        return aVar;
                    }
                    z17 = z22;
                    z19 = z14;
                    z18 = z21;
                    z16 = z20;
                    str5 = str3;
                    str4 = str6;
                    objI2 = (w3) objO2;
                    break;
                } catch (Throwable th14) {
                    th = th14;
                    z15 = z33;
                    z17 = z22;
                    z19 = z14;
                    z18 = z21;
                    z16 = z20;
                    str5 = str18;
                    str4 = str6;
                    objI2 = n5.i(th);
                    if (!(objI2 instanceof vf.h)) {
                        w3Var = (w3) objI2;
                        ve.f fVar10 = l2Var.f22568e;
                        q1Var.f22713a = str4;
                        q1Var.f22714b = str5;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = w3Var;
                        q1Var.f22717e = null;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 4;
                        objO = xg.k.o(fVar10.f34356m, q1Var);
                        if (objO == aVar) {
                            return aVar;
                        }
                        boolean z211 = z16;
                        z23 = z19;
                        str8 = str4;
                        z24 = z211;
                        obj = objI2;
                        str9 = str5;
                        objO2 = objO;
                        w3Var2 = w3Var;
                        z25 = z18;
                        z26 = z17;
                        i10 = 0;
                        if (((ve.h) objO2).f34363e.equals(str9)) {
                            l2Var.f22576h.v(w3Var2, str8);
                            if (w3Var2.f31089a) {
                                l2Var.V("premium_verified", null);
                            }
                            if (kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                                l2Var.f22576h.f30903b.F(str8);
                            }
                            if (w3Var2.f31089a) {
                                if (l2Var.f22576h.f30903b.G(str8, z23)) {
                                    qf.p2 p2Var3 = l2Var.f22576h;
                                    q1Var.f22713a = str8;
                                    q1Var.f22714b = str9;
                                    q1Var.f22715c = obj;
                                    q1Var.f22716d = w3Var2;
                                    q1Var.f22717e = null;
                                    q1Var.f22718f = z24;
                                    q1Var.C = z25;
                                    q1Var.D = z23;
                                    q1Var.E = z26;
                                    q1Var.F = z15;
                                    q1Var.G = i10;
                                    q1Var.J = 5;
                                    objO2 = p2Var3.b(str8, q1Var);
                                    if (objO2 == aVar) {
                                        return aVar;
                                    }
                                    int i110 = i10;
                                    z27 = z15;
                                    i11 = i110;
                                    objI3 = (BillingResult) objO2;
                                    if (!(objI3 instanceof vf.h)) {
                                        billingResult = (BillingResult) objI3;
                                        if (billingResult.getResponseCode() == 0) {
                                            l2Var.f22576h.f30903b.F(str8);
                                            l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                                        } else {
                                            l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                                        }
                                    }
                                    thB = vf.i.b(objI3);
                                    if (thB != null) {
                                        message = thB.getMessage();
                                        if (message == null) {
                                            message = thB.getClass().getSimpleName();
                                        }
                                        l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                                    }
                                } else {
                                    int i111 = i10;
                                    z27 = z15;
                                    i11 = i111;
                                }
                                q1Var.f22713a = null;
                                q1Var.f22714b = str9;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22717e = null;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z27;
                                q1Var.G = i11;
                                q1Var.J = 6;
                                objO2 = l2Var.U(false, !z26, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                z28 = z27;
                                str10 = str9;
                                if (objO2 == null) {
                                    ve.d0 d0Var3 = l2Var.f22559b;
                                    q1Var.f22713a = null;
                                    q1Var.f22714b = str10;
                                    q1Var.f22715c = obj;
                                    q1Var.f22716d = w3Var2;
                                    q1Var.f22718f = z24;
                                    q1Var.C = z25;
                                    q1Var.D = z23;
                                    q1Var.E = z26;
                                    q1Var.F = z28;
                                    q1Var.G = i11;
                                    q1Var.J = 7;
                                    objO2 = d0Var3.k();
                                    if (objO2 == aVar) {
                                        return aVar;
                                    }
                                    i12 = i11;
                                    z15 = z28;
                                    str11 = str10;
                                    Object obj10 = obj;
                                    w3Var3 = w3Var2;
                                    obj2 = obj10;
                                    if (!((Boolean) objO2).booleanValue()) {
                                        q1Var.f22713a = null;
                                        q1Var.f22714b = null;
                                        q1Var.f22715c = obj2;
                                        q1Var.f22716d = null;
                                        q1Var.f22718f = z24;
                                        q1Var.C = z25;
                                        q1Var.D = z23;
                                        q1Var.E = z26;
                                        q1Var.F = z15;
                                        q1Var.G = i12;
                                        q1Var.J = 8;
                                        if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                                            return aVar;
                                        }
                                    }
                                    z17 = z26;
                                    z19 = z23;
                                    z18 = z25;
                                    z16 = z24;
                                } else {
                                    z15 = z28;
                                    z17 = z26;
                                    z19 = z23;
                                    z18 = z25;
                                    z16 = z24;
                                    obj2 = obj;
                                }
                                if (z17) {
                                    l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                                } else {
                                    xg.h1 h1Var5 = l2Var.f22596o0;
                                    Boolean bool3 = Boolean.FALSE;
                                    h1Var5.getClass();
                                    h1Var5.k(null, bool3);
                                    xg.h1 h1Var6 = l2Var.K0;
                                    h1Var6.getClass();
                                    h1Var6.k(null, bool3);
                                    if (z16) {
                                        context4 = qf.c.f30553c;
                                        if (context4 != null) {
                                            objI6 = context4.getString(R.string.t_c201d332eb);
                                            if (objI6 instanceof vf.h) {
                                                objI6 = null;
                                            }
                                            str12 = (String) objI6;
                                            if (str12 == null) {
                                                str12 = "Premium restored successfully.";
                                            }
                                        } else {
                                            str12 = "Premium restored successfully.";
                                        }
                                    } else if (z15) {
                                        context3 = qf.c.f30553c;
                                        if (context3 != null) {
                                            objI5 = context3.getString(R.string.p112_switch_ok);
                                            if (objI5 instanceof vf.h) {
                                                objI5 = null;
                                            }
                                            str12 = (String) objI5;
                                            if (str12 == null) {
                                                str12 = "Plan changed. Premium stays active.";
                                            }
                                        } else {
                                            str12 = "Plan changed. Premium stays active.";
                                        }
                                    } else {
                                        context2 = qf.c.f30553c;
                                        if (context2 != null) {
                                            objI4 = context2.getString(R.string.t_faf5b35c5e);
                                            if (objI4 instanceof vf.h) {
                                                objI4 = null;
                                            }
                                            str12 = (String) objI4;
                                            if (str12 == null) {
                                                str12 = "Premium activated successfully.";
                                            }
                                        } else {
                                            str12 = "Premium activated successfully.";
                                        }
                                    }
                                    l2Var.X(new qf.h3(str12));
                                    if (z16) {
                                        str13 = "[McHost] Premium restored and verified by server.";
                                    } else {
                                        str13 = "[McHost] Premium purchase verified by server.";
                                    }
                                    l2Var.i(str13);
                                    l2Var.d0();
                                }
                                objI2 = obj2;
                            } else {
                                if (!z26) {
                                    l2Var.U0 = null;
                                }
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z15;
                                q1Var.G = i10;
                                q1Var.J = 9;
                                if (l2Var.U(false, !z26, q1Var) == aVar) {
                                    return aVar;
                                }
                                if (z25) {
                                    sg.i iVar3 = qf.q2.f30958a;
                                    switch (w3Var2.f31090b) {
                                        case -1806910033:
                                            if (!r0.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                                                String strB8 = qf.q2.b(qf.c3.f30566d);
                                                g3Var = new qf.g3(strB8 != null ? strB8 : "");
                                            } else {
                                                context5 = qf.c.f30553c;
                                                if (context5 != null) {
                                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                                    obj4 = objI7;
                                                    if (obj4 instanceof vf.h) {
                                                        obj4 = null;
                                                    }
                                                    str14 = (String) obj4;
                                                    if (str14 == null) {
                                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                    }
                                                } else {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                                g3Var = new qf.g3(str14);
                                            }
                                            break;
                                        case -1192893433:
                                            if (!r0.equals("SUBSCRIPTION_STATE_PENDING")) {
                                                g3Var = new i3(qf.q2.c());
                                            } else {
                                                context5 = qf.c.f30553c;
                                                if (context5 != null) {
                                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                                    obj4 = objI7;
                                                    if (obj4 instanceof vf.h) {
                                                        obj4 = null;
                                                    }
                                                    str14 = (String) obj4;
                                                    if (str14 == null) {
                                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                    }
                                                } else {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                                g3Var = new qf.g3(str14);
                                            }
                                            break;
                                        case -457593698:
                                            if (!r0.equals("SUBSCRIPTION_STATE_PAUSED")) {
                                                String strB9 = qf.q2.b(qf.c3.f30567e);
                                                g3Var = new qf.g3(strB9 != null ? strB9 : "");
                                            } else {
                                                context5 = qf.c.f30553c;
                                                if (context5 != null) {
                                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                                    obj4 = objI7;
                                                    if (obj4 instanceof vf.h) {
                                                        obj4 = null;
                                                    }
                                                    str14 = (String) obj4;
                                                    if (str14 == null) {
                                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                    }
                                                } else {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                                g3Var = new qf.g3(str14);
                                            }
                                            break;
                                        case -65274161:
                                            if (!r0.equals("ACCOUNT_MISMATCH_OR_UNLINKED")) {
                                                context6 = qf.c.f30553c;
                                                if (context6 != null) {
                                                    objI8 = context6.getString(R.string.t_d135c2a937);
                                                    obj5 = objI8;
                                                    if (obj5 instanceof vf.h) {
                                                        obj5 = null;
                                                    }
                                                    str15 = (String) obj5;
                                                    if (str15 == null) {
                                                        str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                                    }
                                                } else {
                                                    str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                                }
                                                g3Var = new qf.g3(str15);
                                            } else {
                                                context5 = qf.c.f30553c;
                                                if (context5 != null) {
                                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                                    obj4 = objI7;
                                                    if (obj4 instanceof vf.h) {
                                                        obj4 = null;
                                                    }
                                                    str14 = (String) obj4;
                                                    if (str14 == null) {
                                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                    }
                                                } else {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                                g3Var = new qf.g3(str14);
                                            }
                                            break;
                                        default:
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                            break;
                                    }
                                    l2Var.X(g3Var);
                                }
                                l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                                if (!z23) {
                                    d4 d4Var3 = d4.f30589a;
                                    d4.f30589a.a(l2Var.f22556a, 0L);
                                }
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                                objI2 = obj;
                            }
                        } else {
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                            objI2 = obj;
                        }
                        thB2 = vf.i.b(objI2);
                        if (thB2 != null) {
                            d4.f30589a.a(l2Var.f22556a, 30L);
                            if (z18) {
                                ve.f fVar11 = l2Var.f22568e;
                                obj3 = null;
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = objI2;
                                q1Var.f22716d = thB2;
                                q1Var.f22717e = l2Var;
                                q1Var.f22718f = z16;
                                q1Var.C = z18;
                                q1Var.D = z19;
                                q1Var.E = z17;
                                q1Var.F = z15;
                                q1Var.G = 0;
                                q1Var.J = 10;
                                objO2 = xg.k.o(fVar11.f34356m, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                l2Var3 = l2Var;
                                th2 = thB2;
                                if (((ve.h) objO2).a()) {
                                    context8 = qf.c.f30553c;
                                    if (context8 != null) {
                                        objI10 = context8.getString(R.string.si_premium_sign_in);
                                        if (objI10 instanceof vf.h) {
                                            obj7 = obj3;
                                        } else {
                                            obj7 = objI10;
                                        }
                                        str16 = (String) obj7;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                } else {
                                    context7 = qf.c.f30553c;
                                    if (context7 != null) {
                                        objI9 = context7.getString(R.string.b109_err_verify);
                                        if (objI9 instanceof vf.h) {
                                            obj6 = obj3;
                                        } else {
                                            obj6 = objI9;
                                        }
                                        str16 = (String) obj6;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                    str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                                }
                                l2Var3.X(new qf.g3(str17));
                                thB2 = th2;
                            }
                            message2 = thB2.getMessage();
                            if (message2 == null) {
                                message2 = thB2.getClass().getSimpleName();
                            }
                            l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                        }
                    } else {
                        thB2 = vf.i.b(objI2);
                        if (thB2 != null) {
                            d4.f30589a.a(l2Var.f22556a, 30L);
                            if (z18) {
                                ve.f fVar12 = l2Var.f22568e;
                                obj3 = null;
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = objI2;
                                q1Var.f22716d = thB2;
                                q1Var.f22717e = l2Var;
                                q1Var.f22718f = z16;
                                q1Var.C = z18;
                                q1Var.D = z19;
                                q1Var.E = z17;
                                q1Var.F = z15;
                                q1Var.G = 0;
                                q1Var.J = 10;
                                objO2 = xg.k.o(fVar12.f34356m, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                l2Var3 = l2Var;
                                th2 = thB2;
                                if (((ve.h) objO2).a()) {
                                    context8 = qf.c.f30553c;
                                    if (context8 != null) {
                                        objI10 = context8.getString(R.string.si_premium_sign_in);
                                        if (objI10 instanceof vf.h) {
                                            obj7 = obj3;
                                        } else {
                                            obj7 = objI10;
                                        }
                                        str16 = (String) obj7;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                } else {
                                    context7 = qf.c.f30553c;
                                    if (context7 != null) {
                                        objI9 = context7.getString(R.string.b109_err_verify);
                                        if (objI9 instanceof vf.h) {
                                            obj6 = obj3;
                                        } else {
                                            obj6 = objI9;
                                        }
                                        str16 = (String) obj6;
                                        if (str16 != null) {
                                            str17 = str16;
                                        }
                                    }
                                    str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                                }
                                l2Var3.X(new qf.g3(str17));
                                thB2 = th2;
                            }
                            message2 = thB2.getMessage();
                            if (message2 == null) {
                                message2 = thB2.getClass().getSimpleName();
                            }
                            l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                        }
                    }
                    return vf.r.f34459a;
                }
                if (!(objI2 instanceof vf.h)) {
                    w3Var = (w3) objI2;
                    ve.f fVar13 = l2Var.f22568e;
                    q1Var.f22713a = str4;
                    q1Var.f22714b = str5;
                    q1Var.f22715c = objI2;
                    q1Var.f22716d = w3Var;
                    q1Var.f22717e = null;
                    q1Var.f22718f = z16;
                    q1Var.C = z18;
                    q1Var.D = z19;
                    q1Var.E = z17;
                    q1Var.F = z15;
                    q1Var.G = 0;
                    q1Var.J = 4;
                    objO = xg.k.o(fVar13.f34356m, q1Var);
                    if (objO == aVar) {
                        return aVar;
                    }
                    boolean z212 = z16;
                    z23 = z19;
                    str8 = str4;
                    z24 = z212;
                    obj = objI2;
                    str9 = str5;
                    objO2 = objO;
                    w3Var2 = w3Var;
                    z25 = z18;
                    z26 = z17;
                    i10 = 0;
                    if (((ve.h) objO2).f34363e.equals(str9)) {
                        l2Var.f22576h.v(w3Var2, str8);
                        if (w3Var2.f31089a) {
                            l2Var.V("premium_verified", null);
                        }
                        if (kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                            l2Var.f22576h.f30903b.F(str8);
                        }
                        if (w3Var2.f31089a) {
                            if (l2Var.f22576h.f30903b.G(str8, z23)) {
                                qf.p2 p2Var4 = l2Var.f22576h;
                                q1Var.f22713a = str8;
                                q1Var.f22714b = str9;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22717e = null;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z15;
                                q1Var.G = i10;
                                q1Var.J = 5;
                                objO2 = p2Var4.b(str8, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                int i112 = i10;
                                z27 = z15;
                                i11 = i112;
                                objI3 = (BillingResult) objO2;
                                if (!(objI3 instanceof vf.h)) {
                                    billingResult = (BillingResult) objI3;
                                    if (billingResult.getResponseCode() == 0) {
                                        l2Var.f22576h.f30903b.F(str8);
                                        l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                                    } else {
                                        l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                                    }
                                }
                                thB = vf.i.b(objI3);
                                if (thB != null) {
                                    message = thB.getMessage();
                                    if (message == null) {
                                        message = thB.getClass().getSimpleName();
                                    }
                                    l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                                }
                            } else {
                                int i113 = i10;
                                z27 = z15;
                                i11 = i113;
                            }
                            q1Var.f22713a = null;
                            q1Var.f22714b = str9;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22717e = null;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z27;
                            q1Var.G = i11;
                            q1Var.J = 6;
                            objO2 = l2Var.U(false, !z26, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            z28 = z27;
                            str10 = str9;
                            if (objO2 == null) {
                                ve.d0 d0Var4 = l2Var.f22559b;
                                q1Var.f22713a = null;
                                q1Var.f22714b = str10;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z28;
                                q1Var.G = i11;
                                q1Var.J = 7;
                                objO2 = d0Var4.k();
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                i12 = i11;
                                z15 = z28;
                                str11 = str10;
                                Object obj11 = obj;
                                w3Var3 = w3Var2;
                                obj2 = obj11;
                                if (!((Boolean) objO2).booleanValue()) {
                                    q1Var.f22713a = null;
                                    q1Var.f22714b = null;
                                    q1Var.f22715c = obj2;
                                    q1Var.f22716d = null;
                                    q1Var.f22718f = z24;
                                    q1Var.C = z25;
                                    q1Var.D = z23;
                                    q1Var.E = z26;
                                    q1Var.F = z15;
                                    q1Var.G = i12;
                                    q1Var.J = 8;
                                    if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                                        return aVar;
                                    }
                                }
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                            } else {
                                z15 = z28;
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                                obj2 = obj;
                            }
                            if (z17) {
                                l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                            } else {
                                xg.h1 h1Var7 = l2Var.f22596o0;
                                Boolean bool4 = Boolean.FALSE;
                                h1Var7.getClass();
                                h1Var7.k(null, bool4);
                                xg.h1 h1Var8 = l2Var.K0;
                                h1Var8.getClass();
                                h1Var8.k(null, bool4);
                                if (z16) {
                                    context4 = qf.c.f30553c;
                                    if (context4 != null) {
                                        objI6 = context4.getString(R.string.t_c201d332eb);
                                        if (objI6 instanceof vf.h) {
                                            objI6 = null;
                                        }
                                        str12 = (String) objI6;
                                        if (str12 == null) {
                                            str12 = "Premium restored successfully.";
                                        }
                                    } else {
                                        str12 = "Premium restored successfully.";
                                    }
                                } else if (z15) {
                                    context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        objI5 = context3.getString(R.string.p112_switch_ok);
                                        if (objI5 instanceof vf.h) {
                                            objI5 = null;
                                        }
                                        str12 = (String) objI5;
                                        if (str12 == null) {
                                            str12 = "Plan changed. Premium stays active.";
                                        }
                                    } else {
                                        str12 = "Plan changed. Premium stays active.";
                                    }
                                } else {
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        objI4 = context2.getString(R.string.t_faf5b35c5e);
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str12 = (String) objI4;
                                        if (str12 == null) {
                                            str12 = "Premium activated successfully.";
                                        }
                                    } else {
                                        str12 = "Premium activated successfully.";
                                    }
                                }
                                l2Var.X(new qf.h3(str12));
                                if (z16) {
                                    str13 = "[McHost] Premium restored and verified by server.";
                                } else {
                                    str13 = "[McHost] Premium purchase verified by server.";
                                }
                                l2Var.i(str13);
                                l2Var.d0();
                            }
                            objI2 = obj2;
                        } else {
                            if (!z26) {
                                l2Var.U0 = null;
                            }
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z15;
                            q1Var.G = i10;
                            q1Var.J = 9;
                            if (l2Var.U(false, !z26, q1Var) == aVar) {
                                return aVar;
                            }
                            if (z25) {
                                sg.i iVar4 = qf.q2.f30958a;
                                switch (w3Var2.f31090b) {
                                    case -1806910033:
                                        if (!r0.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                                            String strB10 = qf.q2.b(qf.c3.f30566d);
                                            g3Var = new qf.g3(strB10 != null ? strB10 : "");
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -1192893433:
                                        if (!r0.equals("SUBSCRIPTION_STATE_PENDING")) {
                                            g3Var = new i3(qf.q2.c());
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -457593698:
                                        if (!r0.equals("SUBSCRIPTION_STATE_PAUSED")) {
                                            String strB11 = qf.q2.b(qf.c3.f30567e);
                                            g3Var = new qf.g3(strB11 != null ? strB11 : "");
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -65274161:
                                        if (!r0.equals("ACCOUNT_MISMATCH_OR_UNLINKED")) {
                                            context6 = qf.c.f30553c;
                                            if (context6 != null) {
                                                objI8 = context6.getString(R.string.t_d135c2a937);
                                                obj5 = objI8;
                                                if (obj5 instanceof vf.h) {
                                                    obj5 = null;
                                                }
                                                str15 = (String) obj5;
                                                if (str15 == null) {
                                                    str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                                }
                                            } else {
                                                str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                            }
                                            g3Var = new qf.g3(str15);
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    default:
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                        break;
                                }
                                l2Var.X(g3Var);
                            }
                            l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                            if (!z23) {
                                d4 d4Var4 = d4.f30589a;
                                d4.f30589a.a(l2Var.f22556a, 0L);
                            }
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                            objI2 = obj;
                        }
                    } else {
                        z17 = z26;
                        z19 = z23;
                        z18 = z25;
                        z16 = z24;
                        objI2 = obj;
                    }
                    thB2 = vf.i.b(objI2);
                    if (thB2 != null) {
                        d4.f30589a.a(l2Var.f22556a, 30L);
                        if (z18) {
                            ve.f fVar14 = l2Var.f22568e;
                            obj3 = null;
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = objI2;
                            q1Var.f22716d = thB2;
                            q1Var.f22717e = l2Var;
                            q1Var.f22718f = z16;
                            q1Var.C = z18;
                            q1Var.D = z19;
                            q1Var.E = z17;
                            q1Var.F = z15;
                            q1Var.G = 0;
                            q1Var.J = 10;
                            objO2 = xg.k.o(fVar14.f34356m, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            l2Var3 = l2Var;
                            th2 = thB2;
                            if (((ve.h) objO2).a()) {
                                context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    objI10 = context8.getString(R.string.si_premium_sign_in);
                                    if (objI10 instanceof vf.h) {
                                        obj7 = obj3;
                                    } else {
                                        obj7 = objI10;
                                    }
                                    str16 = (String) obj7;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                            } else {
                                context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    objI9 = context7.getString(R.string.b109_err_verify);
                                    if (objI9 instanceof vf.h) {
                                        obj6 = obj3;
                                    } else {
                                        obj6 = objI9;
                                    }
                                    str16 = (String) obj6;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                                str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                            }
                            l2Var3.X(new qf.g3(str17));
                            thB2 = th2;
                        }
                        message2 = thB2.getMessage();
                        if (message2 == null) {
                            message2 = thB2.getClass().getSimpleName();
                        }
                        l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                    }
                } else {
                    thB2 = vf.i.b(objI2);
                    if (thB2 != null) {
                        d4.f30589a.a(l2Var.f22556a, 30L);
                        if (z18) {
                            ve.f fVar15 = l2Var.f22568e;
                            obj3 = null;
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = objI2;
                            q1Var.f22716d = thB2;
                            q1Var.f22717e = l2Var;
                            q1Var.f22718f = z16;
                            q1Var.C = z18;
                            q1Var.D = z19;
                            q1Var.E = z17;
                            q1Var.F = z15;
                            q1Var.G = 0;
                            q1Var.J = 10;
                            objO2 = xg.k.o(fVar15.f34356m, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            l2Var3 = l2Var;
                            th2 = thB2;
                            if (((ve.h) objO2).a()) {
                                context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    objI10 = context8.getString(R.string.si_premium_sign_in);
                                    if (objI10 instanceof vf.h) {
                                        obj7 = obj3;
                                    } else {
                                        obj7 = objI10;
                                    }
                                    str16 = (String) obj7;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                            } else {
                                context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    objI9 = context7.getString(R.string.b109_err_verify);
                                    if (objI9 instanceof vf.h) {
                                        obj6 = obj3;
                                    } else {
                                        obj6 = objI9;
                                    }
                                    str16 = (String) obj6;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                                str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                            }
                            l2Var3.X(new qf.g3(str17));
                            thB2 = th2;
                        }
                        message2 = thB2.getMessage();
                        if (message2 == null) {
                            message2 = thB2.getClass().getSimpleName();
                        }
                        l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                    }
                }
                return vf.r.f34459a;
            case 3:
                z15 = q1Var.F;
                z17 = q1Var.E;
                z19 = q1Var.D;
                z18 = q1Var.C;
                z16 = q1Var.f22718f;
                str5 = q1Var.f22714b;
                str4 = q1Var.f22713a;
                try {
                    n5.y(objO2);
                    objI2 = (w3) objO2;
                    break;
                } catch (Throwable th15) {
                    th = th15;
                    objI2 = n5.i(th);
                }
                if (!(objI2 instanceof vf.h)) {
                    w3Var = (w3) objI2;
                    ve.f fVar16 = l2Var.f22568e;
                    q1Var.f22713a = str4;
                    q1Var.f22714b = str5;
                    q1Var.f22715c = objI2;
                    q1Var.f22716d = w3Var;
                    q1Var.f22717e = null;
                    q1Var.f22718f = z16;
                    q1Var.C = z18;
                    q1Var.D = z19;
                    q1Var.E = z17;
                    q1Var.F = z15;
                    q1Var.G = 0;
                    q1Var.J = 4;
                    objO = xg.k.o(fVar16.f34356m, q1Var);
                    if (objO == aVar) {
                        return aVar;
                    }
                    boolean z213 = z16;
                    z23 = z19;
                    str8 = str4;
                    z24 = z213;
                    obj = objI2;
                    str9 = str5;
                    objO2 = objO;
                    w3Var2 = w3Var;
                    z25 = z18;
                    z26 = z17;
                    i10 = 0;
                    if (((ve.h) objO2).f34363e.equals(str9)) {
                        l2Var.f22576h.v(w3Var2, str8);
                        if (w3Var2.f31089a) {
                            l2Var.V("premium_verified", null);
                        }
                        if (kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                            l2Var.f22576h.f30903b.F(str8);
                        }
                        if (w3Var2.f31089a) {
                            if (l2Var.f22576h.f30903b.G(str8, z23)) {
                                qf.p2 p2Var5 = l2Var.f22576h;
                                q1Var.f22713a = str8;
                                q1Var.f22714b = str9;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22717e = null;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z15;
                                q1Var.G = i10;
                                q1Var.J = 5;
                                objO2 = p2Var5.b(str8, q1Var);
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                int i114 = i10;
                                z27 = z15;
                                i11 = i114;
                                objI3 = (BillingResult) objO2;
                                if (!(objI3 instanceof vf.h)) {
                                    billingResult = (BillingResult) objI3;
                                    if (billingResult.getResponseCode() == 0) {
                                        l2Var.f22576h.f30903b.F(str8);
                                        l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                                    } else {
                                        l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                                    }
                                }
                                thB = vf.i.b(objI3);
                                if (thB != null) {
                                    message = thB.getMessage();
                                    if (message == null) {
                                        message = thB.getClass().getSimpleName();
                                    }
                                    l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                                }
                            } else {
                                int i115 = i10;
                                z27 = z15;
                                i11 = i115;
                            }
                            q1Var.f22713a = null;
                            q1Var.f22714b = str9;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22717e = null;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z27;
                            q1Var.G = i11;
                            q1Var.J = 6;
                            objO2 = l2Var.U(false, !z26, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            z28 = z27;
                            str10 = str9;
                            if (objO2 == null) {
                                ve.d0 d0Var5 = l2Var.f22559b;
                                q1Var.f22713a = null;
                                q1Var.f22714b = str10;
                                q1Var.f22715c = obj;
                                q1Var.f22716d = w3Var2;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z28;
                                q1Var.G = i11;
                                q1Var.J = 7;
                                objO2 = d0Var5.k();
                                if (objO2 == aVar) {
                                    return aVar;
                                }
                                i12 = i11;
                                z15 = z28;
                                str11 = str10;
                                Object obj12 = obj;
                                w3Var3 = w3Var2;
                                obj2 = obj12;
                                if (!((Boolean) objO2).booleanValue()) {
                                    q1Var.f22713a = null;
                                    q1Var.f22714b = null;
                                    q1Var.f22715c = obj2;
                                    q1Var.f22716d = null;
                                    q1Var.f22718f = z24;
                                    q1Var.C = z25;
                                    q1Var.D = z23;
                                    q1Var.E = z26;
                                    q1Var.F = z15;
                                    q1Var.G = i12;
                                    q1Var.J = 8;
                                    if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                                        return aVar;
                                    }
                                }
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                            } else {
                                z15 = z28;
                                z17 = z26;
                                z19 = z23;
                                z18 = z25;
                                z16 = z24;
                                obj2 = obj;
                            }
                            if (z17) {
                                l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                            } else {
                                xg.h1 h1Var9 = l2Var.f22596o0;
                                Boolean bool5 = Boolean.FALSE;
                                h1Var9.getClass();
                                h1Var9.k(null, bool5);
                                xg.h1 h1Var10 = l2Var.K0;
                                h1Var10.getClass();
                                h1Var10.k(null, bool5);
                                if (z16) {
                                    context4 = qf.c.f30553c;
                                    if (context4 != null) {
                                        objI6 = context4.getString(R.string.t_c201d332eb);
                                        if (objI6 instanceof vf.h) {
                                            objI6 = null;
                                        }
                                        str12 = (String) objI6;
                                        if (str12 == null) {
                                            str12 = "Premium restored successfully.";
                                        }
                                    } else {
                                        str12 = "Premium restored successfully.";
                                    }
                                } else if (z15) {
                                    context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        objI5 = context3.getString(R.string.p112_switch_ok);
                                        if (objI5 instanceof vf.h) {
                                            objI5 = null;
                                        }
                                        str12 = (String) objI5;
                                        if (str12 == null) {
                                            str12 = "Plan changed. Premium stays active.";
                                        }
                                    } else {
                                        str12 = "Plan changed. Premium stays active.";
                                    }
                                } else {
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        objI4 = context2.getString(R.string.t_faf5b35c5e);
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str12 = (String) objI4;
                                        if (str12 == null) {
                                            str12 = "Premium activated successfully.";
                                        }
                                    } else {
                                        str12 = "Premium activated successfully.";
                                    }
                                }
                                l2Var.X(new qf.h3(str12));
                                if (z16) {
                                    str13 = "[McHost] Premium restored and verified by server.";
                                } else {
                                    str13 = "[McHost] Premium purchase verified by server.";
                                }
                                l2Var.i(str13);
                                l2Var.d0();
                            }
                            objI2 = obj2;
                        } else {
                            if (!z26) {
                                l2Var.U0 = null;
                            }
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z15;
                            q1Var.G = i10;
                            q1Var.J = 9;
                            if (l2Var.U(false, !z26, q1Var) == aVar) {
                                return aVar;
                            }
                            if (z25) {
                                sg.i iVar5 = qf.q2.f30958a;
                                switch (w3Var2.f31090b) {
                                    case -1806910033:
                                        if (!r0.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                                            String strB12 = qf.q2.b(qf.c3.f30566d);
                                            g3Var = new qf.g3(strB12 != null ? strB12 : "");
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -1192893433:
                                        if (!r0.equals("SUBSCRIPTION_STATE_PENDING")) {
                                            g3Var = new i3(qf.q2.c());
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -457593698:
                                        if (!r0.equals("SUBSCRIPTION_STATE_PAUSED")) {
                                            String strB13 = qf.q2.b(qf.c3.f30567e);
                                            g3Var = new qf.g3(strB13 != null ? strB13 : "");
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    case -65274161:
                                        if (!r0.equals("ACCOUNT_MISMATCH_OR_UNLINKED")) {
                                            context6 = qf.c.f30553c;
                                            if (context6 != null) {
                                                objI8 = context6.getString(R.string.t_d135c2a937);
                                                obj5 = objI8;
                                                if (obj5 instanceof vf.h) {
                                                    obj5 = null;
                                                }
                                                str15 = (String) obj5;
                                                if (str15 == null) {
                                                    str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                                }
                                            } else {
                                                str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                            }
                                            g3Var = new qf.g3(str15);
                                        } else {
                                            context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                                obj4 = objI7;
                                                if (obj4 instanceof vf.h) {
                                                    obj4 = null;
                                                }
                                                str14 = (String) obj4;
                                                if (str14 == null) {
                                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                                }
                                            } else {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                            g3Var = new qf.g3(str14);
                                        }
                                        break;
                                    default:
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                        break;
                                }
                                l2Var.X(g3Var);
                            }
                            l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                            if (!z23) {
                                d4 d4Var5 = d4.f30589a;
                                d4.f30589a.a(l2Var.f22556a, 0L);
                            }
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                            objI2 = obj;
                        }
                    } else {
                        z17 = z26;
                        z19 = z23;
                        z18 = z25;
                        z16 = z24;
                        objI2 = obj;
                    }
                    thB2 = vf.i.b(objI2);
                    if (thB2 != null) {
                        d4.f30589a.a(l2Var.f22556a, 30L);
                        if (z18) {
                            ve.f fVar17 = l2Var.f22568e;
                            obj3 = null;
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = objI2;
                            q1Var.f22716d = thB2;
                            q1Var.f22717e = l2Var;
                            q1Var.f22718f = z16;
                            q1Var.C = z18;
                            q1Var.D = z19;
                            q1Var.E = z17;
                            q1Var.F = z15;
                            q1Var.G = 0;
                            q1Var.J = 10;
                            objO2 = xg.k.o(fVar17.f34356m, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            l2Var3 = l2Var;
                            th2 = thB2;
                            if (((ve.h) objO2).a()) {
                                context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    objI10 = context8.getString(R.string.si_premium_sign_in);
                                    if (objI10 instanceof vf.h) {
                                        obj7 = obj3;
                                    } else {
                                        obj7 = objI10;
                                    }
                                    str16 = (String) obj7;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                            } else {
                                context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    objI9 = context7.getString(R.string.b109_err_verify);
                                    if (objI9 instanceof vf.h) {
                                        obj6 = obj3;
                                    } else {
                                        obj6 = objI9;
                                    }
                                    str16 = (String) obj6;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                                str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                            }
                            l2Var3.X(new qf.g3(str17));
                            thB2 = th2;
                        }
                        message2 = thB2.getMessage();
                        if (message2 == null) {
                            message2 = thB2.getClass().getSimpleName();
                        }
                        l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                    }
                } else {
                    thB2 = vf.i.b(objI2);
                    if (thB2 != null) {
                        d4.f30589a.a(l2Var.f22556a, 30L);
                        if (z18) {
                            ve.f fVar18 = l2Var.f22568e;
                            obj3 = null;
                            q1Var.f22713a = null;
                            q1Var.f22714b = null;
                            q1Var.f22715c = objI2;
                            q1Var.f22716d = thB2;
                            q1Var.f22717e = l2Var;
                            q1Var.f22718f = z16;
                            q1Var.C = z18;
                            q1Var.D = z19;
                            q1Var.E = z17;
                            q1Var.F = z15;
                            q1Var.G = 0;
                            q1Var.J = 10;
                            objO2 = xg.k.o(fVar18.f34356m, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            l2Var3 = l2Var;
                            th2 = thB2;
                            if (((ve.h) objO2).a()) {
                                context8 = qf.c.f30553c;
                                if (context8 != null) {
                                    objI10 = context8.getString(R.string.si_premium_sign_in);
                                    if (objI10 instanceof vf.h) {
                                        obj7 = obj3;
                                    } else {
                                        obj7 = objI10;
                                    }
                                    str16 = (String) obj7;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                            } else {
                                context7 = qf.c.f30553c;
                                if (context7 != null) {
                                    objI9 = context7.getString(R.string.b109_err_verify);
                                    if (objI9 instanceof vf.h) {
                                        obj6 = obj3;
                                    } else {
                                        obj6 = objI9;
                                    }
                                    str16 = (String) obj6;
                                    if (str16 != null) {
                                        str17 = str16;
                                    }
                                }
                                str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                            }
                            l2Var3.X(new qf.g3(str17));
                            thB2 = th2;
                        }
                        message2 = thB2.getMessage();
                        if (message2 == null) {
                            message2 = thB2.getClass().getSimpleName();
                        }
                        l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                    }
                }
                return vf.r.f34459a;
            case 4:
                int i20 = q1Var.G;
                boolean z34 = q1Var.F;
                boolean z35 = q1Var.E;
                boolean z36 = q1Var.D;
                boolean z37 = q1Var.C;
                boolean z38 = q1Var.f22718f;
                w3 w3Var4 = (w3) q1Var.f22716d;
                Object obj13 = q1Var.f22715c;
                String str19 = q1Var.f22714b;
                String str20 = q1Var.f22713a;
                n5.y(objO2);
                i10 = i20;
                z15 = z34;
                z26 = z35;
                str8 = str20;
                str9 = str19;
                obj = obj13;
                w3Var2 = w3Var4;
                z24 = z38;
                z25 = z37;
                z23 = z36;
                if (((ve.h) objO2).f34363e.equals(str9)) {
                    l2Var.f22576h.v(w3Var2, str8);
                    if (w3Var2.f31089a) {
                        l2Var.V("premium_verified", null);
                    }
                    if (kotlin.jvm.internal.m.a(w3Var2.f31096h, Boolean.TRUE)) {
                        l2Var.f22576h.f30903b.F(str8);
                    }
                    if (w3Var2.f31089a) {
                        if (l2Var.f22576h.f30903b.G(str8, z23)) {
                            qf.p2 p2Var6 = l2Var.f22576h;
                            q1Var.f22713a = str8;
                            q1Var.f22714b = str9;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22717e = null;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z15;
                            q1Var.G = i10;
                            q1Var.J = 5;
                            objO2 = p2Var6.b(str8, q1Var);
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            int i116 = i10;
                            z27 = z15;
                            i11 = i116;
                            objI3 = (BillingResult) objO2;
                            if (!(objI3 instanceof vf.h)) {
                                billingResult = (BillingResult) objI3;
                                if (billingResult.getResponseCode() == 0) {
                                    l2Var.f22576h.f30903b.F(str8);
                                    l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                                } else {
                                    l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                                }
                            }
                            thB = vf.i.b(objI3);
                            if (thB != null) {
                                message = thB.getMessage();
                                if (message == null) {
                                    message = thB.getClass().getSimpleName();
                                }
                                l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                            }
                        } else {
                            int i117 = i10;
                            z27 = z15;
                            i11 = i117;
                        }
                        q1Var.f22713a = null;
                        q1Var.f22714b = str9;
                        q1Var.f22715c = obj;
                        q1Var.f22716d = w3Var2;
                        q1Var.f22717e = null;
                        q1Var.f22718f = z24;
                        q1Var.C = z25;
                        q1Var.D = z23;
                        q1Var.E = z26;
                        q1Var.F = z27;
                        q1Var.G = i11;
                        q1Var.J = 6;
                        objO2 = l2Var.U(false, !z26, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        z28 = z27;
                        str10 = str9;
                        if (objO2 == null) {
                            ve.d0 d0Var6 = l2Var.f22559b;
                            q1Var.f22713a = null;
                            q1Var.f22714b = str10;
                            q1Var.f22715c = obj;
                            q1Var.f22716d = w3Var2;
                            q1Var.f22718f = z24;
                            q1Var.C = z25;
                            q1Var.D = z23;
                            q1Var.E = z26;
                            q1Var.F = z28;
                            q1Var.G = i11;
                            q1Var.J = 7;
                            objO2 = d0Var6.k();
                            if (objO2 == aVar) {
                                return aVar;
                            }
                            i12 = i11;
                            z15 = z28;
                            str11 = str10;
                            Object obj14 = obj;
                            w3Var3 = w3Var2;
                            obj2 = obj14;
                            if (!((Boolean) objO2).booleanValue()) {
                                q1Var.f22713a = null;
                                q1Var.f22714b = null;
                                q1Var.f22715c = obj2;
                                q1Var.f22716d = null;
                                q1Var.f22718f = z24;
                                q1Var.C = z25;
                                q1Var.D = z23;
                                q1Var.E = z26;
                                q1Var.F = z15;
                                q1Var.G = i12;
                                q1Var.J = 8;
                                if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                                    return aVar;
                                }
                            }
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                        } else {
                            z15 = z28;
                            z17 = z26;
                            z19 = z23;
                            z18 = z25;
                            z16 = z24;
                            obj2 = obj;
                        }
                        if (z17) {
                            l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                        } else {
                            xg.h1 h1Var11 = l2Var.f22596o0;
                            Boolean bool6 = Boolean.FALSE;
                            h1Var11.getClass();
                            h1Var11.k(null, bool6);
                            xg.h1 h1Var12 = l2Var.K0;
                            h1Var12.getClass();
                            h1Var12.k(null, bool6);
                            if (z16) {
                                context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    objI6 = context4.getString(R.string.t_c201d332eb);
                                    if (objI6 instanceof vf.h) {
                                        objI6 = null;
                                    }
                                    str12 = (String) objI6;
                                    if (str12 == null) {
                                        str12 = "Premium restored successfully.";
                                    }
                                } else {
                                    str12 = "Premium restored successfully.";
                                }
                            } else if (z15) {
                                context3 = qf.c.f30553c;
                                if (context3 != null) {
                                    objI5 = context3.getString(R.string.p112_switch_ok);
                                    if (objI5 instanceof vf.h) {
                                        objI5 = null;
                                    }
                                    str12 = (String) objI5;
                                    if (str12 == null) {
                                        str12 = "Plan changed. Premium stays active.";
                                    }
                                } else {
                                    str12 = "Plan changed. Premium stays active.";
                                }
                            } else {
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI4 = context2.getString(R.string.t_faf5b35c5e);
                                    if (objI4 instanceof vf.h) {
                                        objI4 = null;
                                    }
                                    str12 = (String) objI4;
                                    if (str12 == null) {
                                        str12 = "Premium activated successfully.";
                                    }
                                } else {
                                    str12 = "Premium activated successfully.";
                                }
                            }
                            l2Var.X(new qf.h3(str12));
                            if (z16) {
                                str13 = "[McHost] Premium restored and verified by server.";
                            } else {
                                str13 = "[McHost] Premium purchase verified by server.";
                            }
                            l2Var.i(str13);
                            l2Var.d0();
                        }
                        objI2 = obj2;
                    } else {
                        if (!z26) {
                            l2Var.U0 = null;
                        }
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = obj;
                        q1Var.f22716d = w3Var2;
                        q1Var.f22718f = z24;
                        q1Var.C = z25;
                        q1Var.D = z23;
                        q1Var.E = z26;
                        q1Var.F = z15;
                        q1Var.G = i10;
                        q1Var.J = 9;
                        if (l2Var.U(false, !z26, q1Var) == aVar) {
                            return aVar;
                        }
                        if (z25) {
                            sg.i iVar6 = qf.q2.f30958a;
                            switch (w3Var2.f31090b) {
                                case -1806910033:
                                    if (!r0.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                                        String strB14 = qf.q2.b(qf.c3.f30566d);
                                        g3Var = new qf.g3(strB14 != null ? strB14 : "");
                                    } else {
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                    }
                                    break;
                                case -1192893433:
                                    if (!r0.equals("SUBSCRIPTION_STATE_PENDING")) {
                                        g3Var = new i3(qf.q2.c());
                                    } else {
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                    }
                                    break;
                                case -457593698:
                                    if (!r0.equals("SUBSCRIPTION_STATE_PAUSED")) {
                                        String strB15 = qf.q2.b(qf.c3.f30567e);
                                        g3Var = new qf.g3(strB15 != null ? strB15 : "");
                                    } else {
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                    }
                                    break;
                                case -65274161:
                                    if (!r0.equals("ACCOUNT_MISMATCH_OR_UNLINKED")) {
                                        context6 = qf.c.f30553c;
                                        if (context6 != null) {
                                            objI8 = context6.getString(R.string.t_d135c2a937);
                                            obj5 = objI8;
                                            if (obj5 instanceof vf.h) {
                                                obj5 = null;
                                            }
                                            str15 = (String) obj5;
                                            if (str15 == null) {
                                                str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                            }
                                        } else {
                                            str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                        }
                                        g3Var = new qf.g3(str15);
                                    } else {
                                        context5 = qf.c.f30553c;
                                        if (context5 != null) {
                                            objI7 = context5.getString(R.string.b109_sub_inactive);
                                            obj4 = objI7;
                                            if (obj4 instanceof vf.h) {
                                                obj4 = null;
                                            }
                                            str14 = (String) obj4;
                                            if (str14 == null) {
                                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                            }
                                        } else {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                        g3Var = new qf.g3(str14);
                                    }
                                    break;
                                default:
                                    context5 = qf.c.f30553c;
                                    if (context5 != null) {
                                        objI7 = context5.getString(R.string.b109_sub_inactive);
                                        obj4 = objI7;
                                        if (obj4 instanceof vf.h) {
                                            obj4 = null;
                                        }
                                        str14 = (String) obj4;
                                        if (str14 == null) {
                                            str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                        }
                                    } else {
                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                    }
                                    g3Var = new qf.g3(str14);
                                    break;
                            }
                            l2Var.X(g3Var);
                        }
                        l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                        if (!z23) {
                            d4 d4Var6 = d4.f30589a;
                            d4.f30589a.a(l2Var.f22556a, 0L);
                        }
                        z17 = z26;
                        z19 = z23;
                        z18 = z25;
                        z16 = z24;
                        objI2 = obj;
                    }
                } else {
                    z17 = z26;
                    z19 = z23;
                    z18 = z25;
                    z16 = z24;
                    objI2 = obj;
                }
                thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    d4.f30589a.a(l2Var.f22556a, 30L);
                    if (z18) {
                        ve.f fVar19 = l2Var.f22568e;
                        obj3 = null;
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = thB2;
                        q1Var.f22717e = l2Var;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 10;
                        objO2 = xg.k.o(fVar19.f34356m, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        l2Var3 = l2Var;
                        th2 = thB2;
                        if (((ve.h) objO2).a()) {
                            context8 = qf.c.f30553c;
                            if (context8 != null) {
                                objI10 = context8.getString(R.string.si_premium_sign_in);
                                if (objI10 instanceof vf.h) {
                                    obj7 = obj3;
                                } else {
                                    obj7 = objI10;
                                }
                                str16 = (String) obj7;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                        } else {
                            context7 = qf.c.f30553c;
                            if (context7 != null) {
                                objI9 = context7.getString(R.string.b109_err_verify);
                                if (objI9 instanceof vf.h) {
                                    obj6 = obj3;
                                } else {
                                    obj6 = objI9;
                                }
                                str16 = (String) obj6;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                            str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                        }
                        l2Var3.X(new qf.g3(str17));
                        thB2 = th2;
                    }
                    message2 = thB2.getMessage();
                    if (message2 == null) {
                        message2 = thB2.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                }
                return vf.r.f34459a;
            case 5:
                i11 = q1Var.G;
                z27 = q1Var.F;
                z26 = q1Var.E;
                z23 = q1Var.D;
                z25 = q1Var.C;
                z24 = q1Var.f22718f;
                w3Var2 = (w3) q1Var.f22716d;
                obj = q1Var.f22715c;
                str9 = q1Var.f22714b;
                str8 = q1Var.f22713a;
                try {
                    n5.y(objO2);
                    objI3 = (BillingResult) objO2;
                    break;
                } catch (Throwable th16) {
                    th = th16;
                    objI3 = n5.i(th);
                }
                if (!(objI3 instanceof vf.h)) {
                    billingResult = (BillingResult) objI3;
                    if (billingResult.getResponseCode() == 0) {
                        l2Var.f22576h.f30903b.F(str8);
                        l2Var.i("[McHost] Google Play purchase acknowledged after server verification.");
                    } else {
                        l2Var.i("[McHost] Premium verified, but Google Play acknowledge returned " + billingResult.getResponseCode() + ": " + billingResult.getDebugMessage());
                    }
                }
                thB = vf.i.b(objI3);
                if (thB != null) {
                    message = thB.getMessage();
                    if (message == null) {
                        message = thB.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium verified, but Google Play acknowledge failed: ".concat(message));
                }
                q1Var.f22713a = null;
                q1Var.f22714b = str9;
                q1Var.f22715c = obj;
                q1Var.f22716d = w3Var2;
                q1Var.f22717e = null;
                q1Var.f22718f = z24;
                q1Var.C = z25;
                q1Var.D = z23;
                q1Var.E = z26;
                q1Var.F = z27;
                q1Var.G = i11;
                q1Var.J = 6;
                objO2 = l2Var.U(false, !z26, q1Var);
                if (objO2 == aVar) {
                    return aVar;
                }
                z28 = z27;
                str10 = str9;
                if (objO2 == null) {
                    ve.d0 d0Var7 = l2Var.f22559b;
                    q1Var.f22713a = null;
                    q1Var.f22714b = str10;
                    q1Var.f22715c = obj;
                    q1Var.f22716d = w3Var2;
                    q1Var.f22718f = z24;
                    q1Var.C = z25;
                    q1Var.D = z23;
                    q1Var.E = z26;
                    q1Var.F = z28;
                    q1Var.G = i11;
                    q1Var.J = 7;
                    objO2 = d0Var7.k();
                    if (objO2 == aVar) {
                        return aVar;
                    }
                    i12 = i11;
                    z15 = z28;
                    str11 = str10;
                    Object obj15 = obj;
                    w3Var3 = w3Var2;
                    obj2 = obj15;
                    if (!((Boolean) objO2).booleanValue()) {
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = obj2;
                        q1Var.f22716d = null;
                        q1Var.f22718f = z24;
                        q1Var.C = z25;
                        q1Var.D = z23;
                        q1Var.E = z26;
                        q1Var.F = z15;
                        q1Var.G = i12;
                        q1Var.J = 8;
                        if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                            return aVar;
                        }
                    }
                    z17 = z26;
                    z19 = z23;
                    z18 = z25;
                    z16 = z24;
                } else {
                    z15 = z28;
                    z17 = z26;
                    z19 = z23;
                    z18 = z25;
                    z16 = z24;
                    obj2 = obj;
                }
                if (z17) {
                    l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                } else {
                    xg.h1 h1Var13 = l2Var.f22596o0;
                    Boolean bool7 = Boolean.FALSE;
                    h1Var13.getClass();
                    h1Var13.k(null, bool7);
                    xg.h1 h1Var14 = l2Var.K0;
                    h1Var14.getClass();
                    h1Var14.k(null, bool7);
                    if (z16) {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI6 = context4.getString(R.string.t_c201d332eb);
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            str12 = (String) objI6;
                            if (str12 == null) {
                                str12 = "Premium restored successfully.";
                            }
                        } else {
                            str12 = "Premium restored successfully.";
                        }
                    } else if (z15) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI5 = context3.getString(R.string.p112_switch_ok);
                            if (objI5 instanceof vf.h) {
                                objI5 = null;
                            }
                            str12 = (String) objI5;
                            if (str12 == null) {
                                str12 = "Plan changed. Premium stays active.";
                            }
                        } else {
                            str12 = "Plan changed. Premium stays active.";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI4 = context2.getString(R.string.t_faf5b35c5e);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str12 = (String) objI4;
                            if (str12 == null) {
                                str12 = "Premium activated successfully.";
                            }
                        } else {
                            str12 = "Premium activated successfully.";
                        }
                    }
                    l2Var.X(new qf.h3(str12));
                    if (z16) {
                        str13 = "[McHost] Premium restored and verified by server.";
                    } else {
                        str13 = "[McHost] Premium purchase verified by server.";
                    }
                    l2Var.i(str13);
                    l2Var.d0();
                }
                objI2 = obj2;
                thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    d4.f30589a.a(l2Var.f22556a, 30L);
                    if (z18) {
                        ve.f fVar110 = l2Var.f22568e;
                        obj3 = null;
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = thB2;
                        q1Var.f22717e = l2Var;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 10;
                        objO2 = xg.k.o(fVar110.f34356m, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        l2Var3 = l2Var;
                        th2 = thB2;
                        if (((ve.h) objO2).a()) {
                            context8 = qf.c.f30553c;
                            if (context8 != null) {
                                objI10 = context8.getString(R.string.si_premium_sign_in);
                                if (objI10 instanceof vf.h) {
                                    obj7 = obj3;
                                } else {
                                    obj7 = objI10;
                                }
                                str16 = (String) obj7;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                        } else {
                            context7 = qf.c.f30553c;
                            if (context7 != null) {
                                objI9 = context7.getString(R.string.b109_err_verify);
                                if (objI9 instanceof vf.h) {
                                    obj6 = obj3;
                                } else {
                                    obj6 = objI9;
                                }
                                str16 = (String) obj6;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                            str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                        }
                        l2Var3.X(new qf.g3(str17));
                        thB2 = th2;
                    }
                    message2 = thB2.getMessage();
                    if (message2 == null) {
                        message2 = thB2.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                }
                return vf.r.f34459a;
            case 6:
                i11 = q1Var.G;
                z27 = q1Var.F;
                z26 = q1Var.E;
                z23 = q1Var.D;
                z25 = q1Var.C;
                z24 = q1Var.f22718f;
                w3Var2 = (w3) q1Var.f22716d;
                obj = q1Var.f22715c;
                str9 = q1Var.f22714b;
                n5.y(objO2);
                z28 = z27;
                str10 = str9;
                if (objO2 == null) {
                    ve.d0 d0Var8 = l2Var.f22559b;
                    q1Var.f22713a = null;
                    q1Var.f22714b = str10;
                    q1Var.f22715c = obj;
                    q1Var.f22716d = w3Var2;
                    q1Var.f22718f = z24;
                    q1Var.C = z25;
                    q1Var.D = z23;
                    q1Var.E = z26;
                    q1Var.F = z28;
                    q1Var.G = i11;
                    q1Var.J = 7;
                    objO2 = d0Var8.k();
                    if (objO2 == aVar) {
                        return aVar;
                    }
                    i12 = i11;
                    z15 = z28;
                    str11 = str10;
                    Object obj16 = obj;
                    w3Var3 = w3Var2;
                    obj2 = obj16;
                    if (!((Boolean) objO2).booleanValue()) {
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = obj2;
                        q1Var.f22716d = null;
                        q1Var.f22718f = z24;
                        q1Var.C = z25;
                        q1Var.D = z23;
                        q1Var.E = z26;
                        q1Var.F = z15;
                        q1Var.G = i12;
                        q1Var.J = 8;
                        if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                            return aVar;
                        }
                    }
                    z17 = z26;
                    z19 = z23;
                    z18 = z25;
                    z16 = z24;
                } else {
                    z15 = z28;
                    z17 = z26;
                    z19 = z23;
                    z18 = z25;
                    z16 = z24;
                    obj2 = obj;
                }
                if (z17) {
                    l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                } else {
                    xg.h1 h1Var15 = l2Var.f22596o0;
                    Boolean bool8 = Boolean.FALSE;
                    h1Var15.getClass();
                    h1Var15.k(null, bool8);
                    xg.h1 h1Var16 = l2Var.K0;
                    h1Var16.getClass();
                    h1Var16.k(null, bool8);
                    if (z16) {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI6 = context4.getString(R.string.t_c201d332eb);
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            str12 = (String) objI6;
                            if (str12 == null) {
                                str12 = "Premium restored successfully.";
                            }
                        } else {
                            str12 = "Premium restored successfully.";
                        }
                    } else if (z15) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI5 = context3.getString(R.string.p112_switch_ok);
                            if (objI5 instanceof vf.h) {
                                objI5 = null;
                            }
                            str12 = (String) objI5;
                            if (str12 == null) {
                                str12 = "Plan changed. Premium stays active.";
                            }
                        } else {
                            str12 = "Plan changed. Premium stays active.";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI4 = context2.getString(R.string.t_faf5b35c5e);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str12 = (String) objI4;
                            if (str12 == null) {
                                str12 = "Premium activated successfully.";
                            }
                        } else {
                            str12 = "Premium activated successfully.";
                        }
                    }
                    l2Var.X(new qf.h3(str12));
                    if (z16) {
                        str13 = "[McHost] Premium restored and verified by server.";
                    } else {
                        str13 = "[McHost] Premium purchase verified by server.";
                    }
                    l2Var.i(str13);
                    l2Var.d0();
                }
                objI2 = obj2;
                thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    d4.f30589a.a(l2Var.f22556a, 30L);
                    if (z18) {
                        ve.f fVar111 = l2Var.f22568e;
                        obj3 = null;
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = thB2;
                        q1Var.f22717e = l2Var;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 10;
                        objO2 = xg.k.o(fVar111.f34356m, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        l2Var3 = l2Var;
                        th2 = thB2;
                        if (((ve.h) objO2).a()) {
                            context8 = qf.c.f30553c;
                            if (context8 != null) {
                                objI10 = context8.getString(R.string.si_premium_sign_in);
                                if (objI10 instanceof vf.h) {
                                    obj7 = obj3;
                                } else {
                                    obj7 = objI10;
                                }
                                str16 = (String) obj7;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                        } else {
                            context7 = qf.c.f30553c;
                            if (context7 != null) {
                                objI9 = context7.getString(R.string.b109_err_verify);
                                if (objI9 instanceof vf.h) {
                                    obj6 = obj3;
                                } else {
                                    obj6 = objI9;
                                }
                                str16 = (String) obj6;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                            str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                        }
                        l2Var3.X(new qf.g3(str17));
                        thB2 = th2;
                    }
                    message2 = thB2.getMessage();
                    if (message2 == null) {
                        message2 = thB2.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                }
                return vf.r.f34459a;
            case 7:
                int i21 = q1Var.G;
                boolean z39 = q1Var.F;
                boolean z40 = q1Var.E;
                boolean z41 = q1Var.D;
                boolean z42 = q1Var.C;
                boolean z43 = q1Var.f22718f;
                w3Var3 = (w3) q1Var.f22716d;
                Object obj17 = q1Var.f22715c;
                String str21 = q1Var.f22714b;
                n5.y(objO2);
                str11 = str21;
                i12 = i21;
                z15 = z39;
                z26 = z40;
                z23 = z41;
                z25 = z42;
                z24 = z43;
                obj2 = obj17;
                if (!((Boolean) objO2).booleanValue()) {
                    q1Var.f22713a = null;
                    q1Var.f22714b = null;
                    q1Var.f22715c = obj2;
                    q1Var.f22716d = null;
                    q1Var.f22718f = z24;
                    q1Var.C = z25;
                    q1Var.D = z23;
                    q1Var.E = z26;
                    q1Var.F = z15;
                    q1Var.G = i12;
                    q1Var.J = 8;
                    if (l2Var.k(w3Var3, str11, q1Var) == aVar) {
                        return aVar;
                    }
                }
                z17 = z26;
                z19 = z23;
                z18 = z25;
                z16 = z24;
                if (z17) {
                    l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                } else {
                    xg.h1 h1Var17 = l2Var.f22596o0;
                    Boolean bool9 = Boolean.FALSE;
                    h1Var17.getClass();
                    h1Var17.k(null, bool9);
                    xg.h1 h1Var18 = l2Var.K0;
                    h1Var18.getClass();
                    h1Var18.k(null, bool9);
                    if (z16) {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI6 = context4.getString(R.string.t_c201d332eb);
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            str12 = (String) objI6;
                            if (str12 == null) {
                                str12 = "Premium restored successfully.";
                            }
                        } else {
                            str12 = "Premium restored successfully.";
                        }
                    } else if (z15) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI5 = context3.getString(R.string.p112_switch_ok);
                            if (objI5 instanceof vf.h) {
                                objI5 = null;
                            }
                            str12 = (String) objI5;
                            if (str12 == null) {
                                str12 = "Plan changed. Premium stays active.";
                            }
                        } else {
                            str12 = "Plan changed. Premium stays active.";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI4 = context2.getString(R.string.t_faf5b35c5e);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str12 = (String) objI4;
                            if (str12 == null) {
                                str12 = "Premium activated successfully.";
                            }
                        } else {
                            str12 = "Premium activated successfully.";
                        }
                    }
                    l2Var.X(new qf.h3(str12));
                    if (z16) {
                        str13 = "[McHost] Premium restored and verified by server.";
                    } else {
                        str13 = "[McHost] Premium purchase verified by server.";
                    }
                    l2Var.i(str13);
                    l2Var.d0();
                }
                objI2 = obj2;
                thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    d4.f30589a.a(l2Var.f22556a, 30L);
                    if (z18) {
                        ve.f fVar112 = l2Var.f22568e;
                        obj3 = null;
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = thB2;
                        q1Var.f22717e = l2Var;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 10;
                        objO2 = xg.k.o(fVar112.f34356m, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        l2Var3 = l2Var;
                        th2 = thB2;
                        if (((ve.h) objO2).a()) {
                            context8 = qf.c.f30553c;
                            if (context8 != null) {
                                objI10 = context8.getString(R.string.si_premium_sign_in);
                                if (objI10 instanceof vf.h) {
                                    obj7 = obj3;
                                } else {
                                    obj7 = objI10;
                                }
                                str16 = (String) obj7;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                        } else {
                            context7 = qf.c.f30553c;
                            if (context7 != null) {
                                objI9 = context7.getString(R.string.b109_err_verify);
                                if (objI9 instanceof vf.h) {
                                    obj6 = obj3;
                                } else {
                                    obj6 = objI9;
                                }
                                str16 = (String) obj6;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                            str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                        }
                        l2Var3.X(new qf.g3(str17));
                        thB2 = th2;
                    }
                    message2 = thB2.getMessage();
                    if (message2 == null) {
                        message2 = thB2.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                }
                return vf.r.f34459a;
            case 8:
                z15 = q1Var.F;
                z26 = q1Var.E;
                z23 = q1Var.D;
                z25 = q1Var.C;
                z24 = q1Var.f22718f;
                obj2 = q1Var.f22715c;
                n5.y(objO2);
                z17 = z26;
                z19 = z23;
                z18 = z25;
                z16 = z24;
                if (z17) {
                    l2Var.i("[McHost] Google Play Premium purchase confirmed in the background.");
                } else {
                    xg.h1 h1Var19 = l2Var.f22596o0;
                    Boolean bool10 = Boolean.FALSE;
                    h1Var19.getClass();
                    h1Var19.k(null, bool10);
                    xg.h1 h1Var110 = l2Var.K0;
                    h1Var110.getClass();
                    h1Var110.k(null, bool10);
                    if (z16) {
                        context4 = qf.c.f30553c;
                        if (context4 != null) {
                            objI6 = context4.getString(R.string.t_c201d332eb);
                            if (objI6 instanceof vf.h) {
                                objI6 = null;
                            }
                            str12 = (String) objI6;
                            if (str12 == null) {
                                str12 = "Premium restored successfully.";
                            }
                        } else {
                            str12 = "Premium restored successfully.";
                        }
                    } else if (z15) {
                        context3 = qf.c.f30553c;
                        if (context3 != null) {
                            objI5 = context3.getString(R.string.p112_switch_ok);
                            if (objI5 instanceof vf.h) {
                                objI5 = null;
                            }
                            str12 = (String) objI5;
                            if (str12 == null) {
                                str12 = "Plan changed. Premium stays active.";
                            }
                        } else {
                            str12 = "Plan changed. Premium stays active.";
                        }
                    } else {
                        context2 = qf.c.f30553c;
                        if (context2 != null) {
                            objI4 = context2.getString(R.string.t_faf5b35c5e);
                            if (objI4 instanceof vf.h) {
                                objI4 = null;
                            }
                            str12 = (String) objI4;
                            if (str12 == null) {
                                str12 = "Premium activated successfully.";
                            }
                        } else {
                            str12 = "Premium activated successfully.";
                        }
                    }
                    l2Var.X(new qf.h3(str12));
                    if (z16) {
                        str13 = "[McHost] Premium restored and verified by server.";
                    } else {
                        str13 = "[McHost] Premium purchase verified by server.";
                    }
                    l2Var.i(str13);
                    l2Var.d0();
                }
                objI2 = obj2;
                thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    d4.f30589a.a(l2Var.f22556a, 30L);
                    if (z18) {
                        ve.f fVar113 = l2Var.f22568e;
                        obj3 = null;
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = thB2;
                        q1Var.f22717e = l2Var;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 10;
                        objO2 = xg.k.o(fVar113.f34356m, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        l2Var3 = l2Var;
                        th2 = thB2;
                        if (((ve.h) objO2).a()) {
                            context8 = qf.c.f30553c;
                            if (context8 != null) {
                                objI10 = context8.getString(R.string.si_premium_sign_in);
                                if (objI10 instanceof vf.h) {
                                    obj7 = obj3;
                                } else {
                                    obj7 = objI10;
                                }
                                str16 = (String) obj7;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                        } else {
                            context7 = qf.c.f30553c;
                            if (context7 != null) {
                                objI9 = context7.getString(R.string.b109_err_verify);
                                if (objI9 instanceof vf.h) {
                                    obj6 = obj3;
                                } else {
                                    obj6 = objI9;
                                }
                                str16 = (String) obj6;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                            str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                        }
                        l2Var3.X(new qf.g3(str17));
                        thB2 = th2;
                    }
                    message2 = thB2.getMessage();
                    if (message2 == null) {
                        message2 = thB2.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                }
                return vf.r.f34459a;
            case 9:
                z15 = q1Var.F;
                z26 = q1Var.E;
                z23 = q1Var.D;
                z25 = q1Var.C;
                z24 = q1Var.f22718f;
                w3Var2 = (w3) q1Var.f22716d;
                obj = q1Var.f22715c;
                n5.y(objO2);
                if (z25) {
                    sg.i iVar7 = qf.q2.f30958a;
                    switch (w3Var2.f31090b) {
                        case -1806910033:
                            if (!r0.equals("SUBSCRIPTION_STATE_ON_HOLD")) {
                                String strB16 = qf.q2.b(qf.c3.f30566d);
                                g3Var = new qf.g3(strB16 != null ? strB16 : "");
                            } else {
                                context5 = qf.c.f30553c;
                                if (context5 != null) {
                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                    obj4 = objI7;
                                    if (obj4 instanceof vf.h) {
                                        obj4 = null;
                                    }
                                    str14 = (String) obj4;
                                    if (str14 == null) {
                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                    }
                                } else {
                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                }
                                g3Var = new qf.g3(str14);
                            }
                            break;
                        case -1192893433:
                            if (!r0.equals("SUBSCRIPTION_STATE_PENDING")) {
                                g3Var = new i3(qf.q2.c());
                            } else {
                                context5 = qf.c.f30553c;
                                if (context5 != null) {
                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                    obj4 = objI7;
                                    if (obj4 instanceof vf.h) {
                                        obj4 = null;
                                    }
                                    str14 = (String) obj4;
                                    if (str14 == null) {
                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                    }
                                } else {
                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                }
                                g3Var = new qf.g3(str14);
                            }
                            break;
                        case -457593698:
                            if (!r0.equals("SUBSCRIPTION_STATE_PAUSED")) {
                                String strB17 = qf.q2.b(qf.c3.f30567e);
                                g3Var = new qf.g3(strB17 != null ? strB17 : "");
                            } else {
                                context5 = qf.c.f30553c;
                                if (context5 != null) {
                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                    obj4 = objI7;
                                    if (obj4 instanceof vf.h) {
                                        obj4 = null;
                                    }
                                    str14 = (String) obj4;
                                    if (str14 == null) {
                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                    }
                                } else {
                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                }
                                g3Var = new qf.g3(str14);
                            }
                            break;
                        case -65274161:
                            if (!r0.equals("ACCOUNT_MISMATCH_OR_UNLINKED")) {
                                context6 = qf.c.f30553c;
                                if (context6 != null) {
                                    objI8 = context6.getString(R.string.t_d135c2a937);
                                    obj5 = objI8;
                                    if (obj5 instanceof vf.h) {
                                        obj5 = null;
                                    }
                                    str15 = (String) obj5;
                                    if (str15 == null) {
                                        str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                    }
                                } else {
                                    str15 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                }
                                g3Var = new qf.g3(str15);
                            } else {
                                context5 = qf.c.f30553c;
                                if (context5 != null) {
                                    objI7 = context5.getString(R.string.b109_sub_inactive);
                                    obj4 = objI7;
                                    if (obj4 instanceof vf.h) {
                                        obj4 = null;
                                    }
                                    str14 = (String) obj4;
                                    if (str14 == null) {
                                        str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                    }
                                } else {
                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                }
                                g3Var = new qf.g3(str14);
                            }
                            break;
                        default:
                            context5 = qf.c.f30553c;
                            if (context5 != null) {
                                objI7 = context5.getString(R.string.b109_sub_inactive);
                                obj4 = objI7;
                                if (obj4 instanceof vf.h) {
                                    obj4 = null;
                                }
                                str14 = (String) obj4;
                                if (str14 == null) {
                                    str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                                }
                            } else {
                                str14 = "Google Play says this subscription is no longer active. You can check it in Google Play › Subscriptions.";
                            }
                            g3Var = new qf.g3(str14);
                            break;
                    }
                    l2Var.X(g3Var);
                }
                l2Var.i("[McHost] Premium is not active: " + w3Var2.f31090b + '.');
                if (!z23) {
                    d4 d4Var7 = d4.f30589a;
                    d4.f30589a.a(l2Var.f22556a, 0L);
                }
                z17 = z26;
                z19 = z23;
                z18 = z25;
                z16 = z24;
                objI2 = obj;
                thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    d4.f30589a.a(l2Var.f22556a, 30L);
                    if (z18) {
                        ve.f fVar114 = l2Var.f22568e;
                        obj3 = null;
                        q1Var.f22713a = null;
                        q1Var.f22714b = null;
                        q1Var.f22715c = objI2;
                        q1Var.f22716d = thB2;
                        q1Var.f22717e = l2Var;
                        q1Var.f22718f = z16;
                        q1Var.C = z18;
                        q1Var.D = z19;
                        q1Var.E = z17;
                        q1Var.F = z15;
                        q1Var.G = 0;
                        q1Var.J = 10;
                        objO2 = xg.k.o(fVar114.f34356m, q1Var);
                        if (objO2 == aVar) {
                            return aVar;
                        }
                        l2Var3 = l2Var;
                        th2 = thB2;
                        if (((ve.h) objO2).a()) {
                            context8 = qf.c.f30553c;
                            if (context8 != null) {
                                objI10 = context8.getString(R.string.si_premium_sign_in);
                                if (objI10 instanceof vf.h) {
                                    obj7 = obj3;
                                } else {
                                    obj7 = objI10;
                                }
                                str16 = (String) obj7;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                        } else {
                            context7 = qf.c.f30553c;
                            if (context7 != null) {
                                objI9 = context7.getString(R.string.b109_err_verify);
                                if (objI9 instanceof vf.h) {
                                    obj6 = obj3;
                                } else {
                                    obj6 = objI9;
                                }
                                str16 = (String) obj6;
                                if (str16 != null) {
                                    str17 = str16;
                                }
                            }
                            str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                        }
                        l2Var3.X(new qf.g3(str17));
                        thB2 = th2;
                    }
                    message2 = thB2.getMessage();
                    if (message2 == null) {
                        message2 = thB2.getClass().getSimpleName();
                    }
                    l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                }
                return vf.r.f34459a;
            case 10:
                l2Var3 = q1Var.f22717e;
                th2 = (Throwable) q1Var.f22716d;
                n5.y(objO2);
                obj3 = null;
                if (((ve.h) objO2).a()) {
                    context8 = qf.c.f30553c;
                    if (context8 != null) {
                        objI10 = context8.getString(R.string.si_premium_sign_in);
                        if (objI10 instanceof vf.h) {
                            obj7 = obj3;
                        } else {
                            obj7 = objI10;
                        }
                        str16 = (String) obj7;
                        if (str16 != null) {
                            str17 = str16;
                        }
                    }
                } else {
                    context7 = qf.c.f30553c;
                    if (context7 != null) {
                        objI9 = context7.getString(R.string.b109_err_verify);
                        if (objI9 instanceof vf.h) {
                            obj6 = obj3;
                        } else {
                            obj6 = objI9;
                        }
                        str16 = (String) obj6;
                        if (str16 != null) {
                            str17 = str16;
                        }
                    }
                    str17 = "Your purchase is safe, but McHost could not confirm it yet. It will try again when you come back to the app.";
                }
                l2Var3.X(new qf.g3(str17));
                thB2 = th2;
                message2 = thB2.getMessage();
                if (message2 == null) {
                    message2 = thB2.getClass().getSimpleName();
                }
                l2Var.i("[McHost] Premium server verification failed: ".concat(message2));
                return vf.r.f34459a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0028  */
    /* JADX WARN: Code duplicated, block: B:35:0x0046  */
    public static final String c(l2 l2Var, Throwable th2, String str) {
        String str2;
        Object objI;
        Object objI2;
        if ((th2 != null ? th2.getCause() : null) instanceof j3.f) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.si_err_no_google);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str2 == null) {
                    str2 = "There is no Google account on this phone. Add one in Android settings, then try again.";
                }
            } else {
                str2 = "There is no Google account on this phone. Add one in Android settings, then try again.";
            }
        } else {
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.si_err_unknown);
                } catch (Throwable th4) {
                    objI = n5.i(th4);
                }
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "Sign-in did not finish. Try again.";
                }
            } else {
                str2 = "Sign-in did not finish. Try again.";
            }
        }
        return l.c.i(str2, "\n\n", str);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object d(l2 l2Var, qf.j0 j0Var, cg.c cVar) {
        s1 s1Var;
        Object objI;
        String str;
        Object objI2;
        vf.r rVar = vf.r.f34459a;
        if (cVar instanceof s1) {
            s1Var = (s1) cVar;
            int i4 = s1Var.f22749c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                s1Var.f22749c = i4 - Integer.MIN_VALUE;
            } else {
                s1Var = new s1(l2Var, cVar);
            }
        } else {
            s1Var = new s1(l2Var, cVar);
        }
        Object obj = s1Var.f22747a;
        Object obj2 = bg.a.f2840a;
        int i10 = s1Var.f22749c;
        try {
            if (i10 == 0) {
                n5.y(obj);
                s1Var.f22749c = 1;
                if (l2Var.o(j0Var, s1Var) == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            objI = rVar;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB != null) {
            String message = thB.getMessage();
            if (message == null) {
                message = thB.getClass().getSimpleName();
            }
            l2Var.i("[McHost] Google account was returned, but local account setup failed: ".concat(message));
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.si_setup_failed);
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "Signed in, but McHost could not finish setting up the account. Try again.";
                }
            } else {
                str = "Signed in, but McHost could not finish setting up the account. Try again.";
            }
            l2Var.g0(str);
        }
        return rVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    public static final void e(l2 l2Var, xe.g gVar) {
        ug.s sVar;
        af.y2 y2Var = l2Var.h0;
        Context context = l2Var.f22556a;
        ServerService serverService = l2Var.A;
        if (serverService == null) {
            l2Var.f22626y1 = gVar;
            return;
        }
        ag.c cVar = null;
        l2Var.f22626y1 = null;
        try {
            context.startForegroundService(new Intent(context, (Class<?>) ServerService.class));
            String str = gVar.f35954a;
            boolean zA = kotlin.jvm.internal.m.a(y2Var.e(str), Boolean.TRUE);
            if (!zA) {
                ((SharedPreferences) y2Var.f946d).getBoolean(str, false);
            }
            qf.x1 x1Var = l2Var.f22616v0;
            x1Var.getClass();
            vf.g gVar2 = (vf.g) x1Var.f31117b;
            if (gVar2 == null) {
                sVar = null;
            } else {
                if (!kotlin.jvm.internal.m.a(gVar2.f34445a, str)) {
                    gVar2 = null;
                }
                if (gVar2 != null) {
                    sVar = (ug.s) gVar2.f34446b;
                } else {
                    sVar = null;
                }
            }
            x1Var.f31117b = null;
            if (!ServerService.D(serverService, gVar, !zA, zA, null, 0L, null, sVar, 56)) {
                l2Var.f22629z1 = new vf.g(gVar, Long.valueOf(SystemClock.elapsedRealtime()));
                l2Var.i("[McHost] Android paused the start because McHost was in the background. It continues when you open McHost.");
                return;
            }
            xg.h1 h1Var = l2Var.P;
            h1Var.getClass();
            h1Var.k(null, gVar);
            ug.b2 b2Var = l2Var.f22620w1;
            if (b2Var != null) {
                b2Var.cancel(null);
            }
            l2Var.f22620w1 = ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new m1(l2Var, cVar, 5), 3);
        } catch (IllegalStateException e10) {
            if (Build.VERSION.SDK_INT < 31 || !df.a.p(e10)) {
                throw e10;
            }
            a8.g gVar3 = ff.f.f21752a;
            ff.f.o("app", e10);
            l2Var.f22629z1 = new vf.g(gVar, Long.valueOf(SystemClock.elapsedRealtime()));
            l2Var.i("[McHost] Android paused the start because McHost was in the background. It continues when you open McHost.");
        }
    }

    public static final void f(l2 l2Var) {
        xg.h1 h1Var = l2Var.C0;
        Boolean bool = Boolean.FALSE;
        h1Var.getClass();
        h1Var.k(null, bool);
        l2Var.F1 = 0L;
        l2Var.E1++;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(l2 l2Var, cg.c cVar) {
        a2 a2Var;
        ve.h hVar;
        String str;
        Object objI;
        if (cVar instanceof a2) {
            a2Var = (a2) cVar;
            int i4 = a2Var.f22300d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a2Var.f22300d = i4 - Integer.MIN_VALUE;
            } else {
                a2Var = new a2(l2Var, cVar);
            }
        } else {
            a2Var = new a2(l2Var, cVar);
        }
        Object obj = a2Var.f22298b;
        bg.a aVar = bg.a.f2840a;
        int i10 = a2Var.f22300d;
        if (i10 == 0) {
            n5.y(obj);
            return Boolean.FALSE;
        }
        if (i10 == 1) {
            n5.y(obj);
            ve.h hVar2 = (ve.h) obj;
            ve.d0 d0Var = l2Var.f22559b;
            String str2 = hVar2.f34363e;
            a2Var.f22297a = hVar2;
            a2Var.f22300d = 2;
            if (d0Var.q(str2, 1800L, a2Var) == aVar) {
                return aVar;
            }
            hVar = hVar2;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = a2Var.f22297a;
            n5.y(obj);
        }
        l2Var.f22575g1.j(hVar);
        xg.h1 h1Var = l2Var.f22619w0;
        Boolean bool = Boolean.FALSE;
        h1Var.getClass();
        h1Var.k(null, bool);
        xg.h1 h1Var2 = l2Var.f22625y0;
        h1Var2.getClass();
        h1Var2.k(null, bool);
        xg.h1 h1Var3 = l2Var.A0;
        h1Var3.getClass();
        h1Var3.k(null, "");
        l2Var.i("[McHost] Debug QA sign-in active. " + ((String) null));
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.t_12c07736a9);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            str = (String) (objI instanceof vf.h ? null : objI);
            if (str == null) {
                str = "Signed in with debug account.";
            }
        } else {
            str = "Signed in with debug account.";
        }
        l2Var.h0(str);
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0091, please report this as an issue */
    public static final Object h(l2 l2Var, cg.c cVar) {
        k2 k2Var;
        Throwable th2;
        String str;
        Object objI;
        Boolean bool;
        SharedPreferences sharedPreferences = l2Var.f22614u0;
        if (cVar instanceof k2) {
            k2Var = (k2) cVar;
            int i4 = k2Var.f22533d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                k2Var.f22533d = i4 - Integer.MIN_VALUE;
            } else {
                k2Var = new k2(l2Var, cVar);
            }
        } else {
            k2Var = new k2(l2Var, cVar);
        }
        Object objO = k2Var.f22531b;
        bg.a aVar = bg.a.f2840a;
        int i10 = k2Var.f22533d;
        if (i10 == 0) {
            n5.y(objO);
            ve.f fVar = l2Var.f22568e;
            k2Var.f22533d = 1;
            objO = xg.k.o(fVar.f34356m, k2Var);
            if (objO != aVar) {
            }
            return aVar;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = k2Var.f22530a;
            try {
                n5.y(objO);
                objI = (Boolean) objO;
                objI.getClass();
            } catch (Throwable th3) {
                th2 = th3;
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            bool = (Boolean) objI;
            if (bool != null) {
                return Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return bool;
            }
            sharedPreferences.edit().putBoolean("done." + str, true).apply();
            return bool;
        }
        n5.y(objO);
        String str2 = ((ve.h) objO).f34363e;
        if (sg.k.s0(str2) || sharedPreferences.getBoolean("done.".concat(str2), false)) {
            return Boolean.FALSE;
        }
        try {
            ve.d0 d0Var = l2Var.f22559b;
            k2Var.f22530a = str2;
            k2Var.f22533d = 2;
            Object objT = d0Var.t(k2Var);
            if (objT != aVar) {
                objO = objT;
                str = str2;
                objI = (Boolean) objO;
                objI.getClass();
                if (objI instanceof vf.h) {
                    objI = null;
                }
                bool = (Boolean) objI;
                if (bool != null) {
                    return Boolean.FALSE;
                }
                if (!bool.booleanValue()) {
                    return bool;
                }
                sharedPreferences.edit().putBoolean("done." + str, true).apply();
                return bool;
            }
            return aVar;
        } catch (Throwable th4) {
            th2 = th4;
            str = str2;
            objI = n5.i(th2);
        }
    }

    public static String i0(u5 u5Var) {
        Object objI;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        Object objI6;
        Object objI7;
        Object objI8;
        Object objI9;
        Object objI10;
        Object objI11;
        switch (u5Var.ordinal()) {
            case 0:
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.si_err_login);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    String str = (String) (objI instanceof vf.h ? null : objI);
                    if (str != null) {
                        return str;
                    }
                    break;
                }
                return "Wrong e-mail or password. If you signed up another way (for example with Google), use that button.";
            case 1:
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.si_err_email);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    String str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str2 != null) {
                        return str2;
                    }
                    break;
                }
                return "Check the e-mail address.";
            case 2:
                return qf.c.b(new Object[]{8}, R.string.si_err_password, "Choose a password with at least %1$d characters.");
            case 3:
                Context context3 = qf.c.f30553c;
                if (context3 != null) {
                    try {
                        objI3 = context3.getString(R.string.si_err_taken);
                    } catch (Throwable th4) {
                        objI3 = n5.i(th4);
                    }
                    String str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                    if (str3 != null) {
                        return str3;
                    }
                    break;
                }
                return "This e-mail already has a McHost account. Sign in, or use the way you signed up before (for example Google).";
            case 4:
                Context context4 = qf.c.f30553c;
                if (context4 != null) {
                    try {
                        objI4 = context4.getString(R.string.si_err_other);
                    } catch (Throwable th5) {
                        objI4 = n5.i(th5);
                    }
                    String str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                    if (str4 != null) {
                        return str4;
                    }
                    break;
                }
                return "This e-mail already has a McHost account. Sign in the way you did before (for example with Google). Microsoft will then be added to it.";
            case 5:
                Context context5 = qf.c.f30553c;
                if (context5 != null) {
                    try {
                        objI5 = context5.getString(R.string.si_err_linked);
                    } catch (Throwable th6) {
                        objI5 = n5.i(th6);
                    }
                    String str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                    if (str5 != null) {
                        return str5;
                    }
                    break;
                }
                return "This account already belongs to another McHost account.";
            case 6:
                Context context6 = qf.c.f30553c;
                if (context6 != null) {
                    try {
                        objI6 = context6.getString(R.string.si_err_many);
                    } catch (Throwable th7) {
                        objI6 = n5.i(th7);
                    }
                    String str6 = (String) (objI6 instanceof vf.h ? null : objI6);
                    if (str6 != null) {
                        return str6;
                    }
                    break;
                }
                return "Too many attempts. Wait a few minutes and try again.";
            case 7:
                Context context7 = qf.c.f30553c;
                if (context7 != null) {
                    try {
                        objI7 = context7.getString(R.string.si_err_network);
                    } catch (Throwable th8) {
                        objI7 = n5.i(th8);
                    }
                    String str7 = (String) (objI7 instanceof vf.h ? null : objI7);
                    if (str7 != null) {
                        return str7;
                    }
                    break;
                }
                return "No connection to the sign-in service. Check the internet and try again.";
            case 8:
            case 12:
                Context context8 = qf.c.f30553c;
                if (context8 != null) {
                    try {
                        objI8 = context8.getString(R.string.si_err_unknown);
                    } catch (Throwable th9) {
                        objI8 = n5.i(th9);
                    }
                    String str8 = (String) (objI8 instanceof vf.h ? null : objI8);
                    if (str8 != null) {
                        return str8;
                    }
                    break;
                }
                return "Sign-in did not finish. Try again.";
            case 9:
                Context context9 = qf.c.f30553c;
                if (context9 != null) {
                    try {
                        objI9 = context9.getString(R.string.si_err_unavailable);
                    } catch (Throwable th10) {
                        objI9 = n5.i(th10);
                    }
                    String str9 = (String) (objI9 instanceof vf.h ? null : objI9);
                    if (str9 != null) {
                        return str9;
                    }
                    break;
                }
                return "This sign-in method is not available right now. Use another one.";
            case 10:
                Context context10 = qf.c.f30553c;
                if (context10 != null) {
                    try {
                        objI10 = context10.getString(R.string.si_err_disabled);
                    } catch (Throwable th11) {
                        objI10 = n5.i(th11);
                    }
                    String str10 = (String) (objI10 instanceof vf.h ? null : objI10);
                    if (str10 != null) {
                        return str10;
                    }
                    break;
                }
                return "This account is blocked. Write to McHost support.";
            case 11:
                Context context11 = qf.c.f30553c;
                if (context11 != null) {
                    try {
                        objI11 = context11.getString(R.string.si_err_recent);
                    } catch (Throwable th12) {
                        objI11 = n5.i(th12);
                    }
                    String str11 = (String) (objI11 instanceof vf.h ? null : objI11);
                    if (str11 != null) {
                        return str11;
                    }
                    break;
                }
                return "For safety, sign out and sign in again, then repeat this.";
            default:
                throw new bb.m(false);
        }
    }

    public static String l() {
        Object objI;
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.b109_err_check);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            String str = (String) objI;
            if (str != null) {
                return str;
            }
        }
        return "Could not check Premium right now. Check your internet connection and try again.";
    }

    public static void m(l2 l2Var, xe.g config, boolean z2) {
        l2Var.getClass();
        kotlin.jvm.internal.m.f(config, "config");
        af.y2 y2Var = l2Var.h0;
        String serverId = config.f35954a;
        y2Var.getClass();
        kotlin.jvm.internal.m.f(serverId, "serverId");
        ((SharedPreferences) y2Var.f943a).edit().putBoolean(serverId, z2).apply();
        xg.h1 h1Var = (xg.h1) y2Var.f944b;
        Set set = (Set) h1Var.getValue();
        LinkedHashSet linkedHashSetI = z2 ? wf.d0.I(set, serverId) : wf.d0.F(set, serverId);
        h1Var.getClass();
        h1Var.k(null, linkedHashSetI);
        l2Var.f22584k0.j(null);
        a8.g gVar = ff.f.f21752a;
        ff.f.h("play_mode_".concat(z2 ? "home" : "internet"));
        l2Var.k0(config);
    }

    public static void o0(l2 l2Var, Activity activity, xe.g gVar, kg.c cVar, int i4) {
        xe.g gVar2 = (i4 & 2) != 0 ? null : gVar;
        kg.c cVar2 = (i4 & 4) != 0 ? null : cVar;
        l2Var.getClass();
        kotlin.jvm.internal.m.f(activity, "activity");
        ug.e0.D(androidx.lifecycle.t0.j(l2Var), null, null, new h2(l2Var, gVar2, cVar2, activity, (ag.c) null), 3);
    }

    public static /* synthetic */ Object q(l2 l2Var, String str, boolean z2, boolean z8, boolean z10, cg.c cVar, int i4) {
        return l2Var.p(str, (i4 & 2) == 0, (i4 & 4) != 0 ? true : z2, z8, (i4 & 16) == 0, (i4 & 32) != 0 ? false : z10, cVar);
    }

    public final xg.s0 A() {
        return this.B0;
    }

    public final xg.s0 B() {
        return this.f22573f1;
    }

    public final xg.s0 C() {
        return this.g0;
    }

    public final xg.s0 D() {
        return this.f22563c0;
    }

    public final h5 E() {
        return this.f22562c;
    }

    public final xg.s0 F() {
        return this.f22622x0;
    }

    public final xg.s0 G() {
        return this.f22561b1;
    }

    public final xg.s0 H() {
        return this.L0;
    }

    public final xg.s0 I() {
        return this.f22628z0;
    }

    public final xg.s0 J() {
        return this.f22599p0;
    }

    public final xg.s0 K() {
        return this.X0;
    }

    public final xg.s0 L() {
        return this.Z;
    }

    public final xg.s0 M() {
        return this.X;
    }

    public final xg.s0 N() {
        return this.f22557a0;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0107  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:72:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object O(cg.c cVar, String str, boolean z2, boolean z8, boolean z10) {
        r1 r1Var;
        boolean z11;
        String str2;
        boolean z12;
        boolean z13;
        String str3;
        String str4;
        Object objI;
        Context context;
        String str5;
        Object objI2;
        boolean z14 = z2;
        boolean z15 = z8;
        vf.r rVar = vf.r.f34459a;
        if (cVar instanceof r1) {
            r1Var = (r1) cVar;
            int i4 = r1Var.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r1Var.C = i4 - Integer.MIN_VALUE;
            } else {
                r1Var = new r1(this, cVar);
            }
        } else {
            r1Var = new r1(this, cVar);
        }
        Object objK = r1Var.f22736e;
        Object obj = bg.a.f2840a;
        int i10 = r1Var.C;
        if (i10 != 0) {
            if (i10 == 1) {
                boolean z16 = r1Var.f22735d;
                z15 = r1Var.f22734c;
                boolean z17 = r1Var.f22733b;
                str2 = r1Var.f22732a;
                n5.y(objK);
                z11 = z16;
                z14 = z17;
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(objK);
                    return rVar;
                }
                z13 = r1Var.f22735d;
                z15 = r1Var.f22734c;
                z12 = r1Var.f22733b;
                str3 = r1Var.f22732a;
                n5.y(objK);
            }
            if (!((Boolean) objK).booleanValue()) {
                i("[McHost] Premium already owned in Google Play. Restoring subscription.");
                r1Var.f22732a = null;
                r1Var.f22733b = z12;
                r1Var.f22734c = z15;
                r1Var.f22735d = z13;
                r1Var.C = 3;
                if (a0(r1Var, str3, true, false, true) == obj) {
                    return obj;
                }
                return rVar;
            }
            context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.b109_already_subscribed);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                str5 = (String) (objI2 instanceof vf.h ? null : objI2);
                if (str5 == null) {
                    str5 = "You already have Premium or a free trial in Google Play, so a second plan is not needed. You can manage or cancel it in Google Play › Subscriptions.";
                }
            } else {
                str5 = "You already have Premium or a free trial in Google Play, so a second plan is not needed. You can manage or cancel it in Google Play › Subscriptions.";
            }
            X(new qf.h3(str5));
            i("[McHost] Premium subscription already active; no second purchase.");
            d0();
            return rVar;
        }
        n5.y(objK);
        if (z15 || !z14) {
            r1Var.f22732a = str;
            r1Var.f22733b = z14;
            r1Var.f22734c = z15;
            z11 = z10;
            r1Var.f22735d = z11;
            r1Var.C = 1;
            if (c0(true, r1Var) != obj) {
                str2 = str;
            }
        } else {
            str2 = str;
            z11 = z10;
            if (z14) {
                this.U0 = null;
                X(new qf.g3(m0()));
                i("[McHost] Premium subscription is on hold or paused in Google Play; no second purchase.");
                return rVar;
            }
            if (!z15 && z11) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI = context2.getString(R.string.p113_switch_confirming);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    str4 = (String) (objI instanceof vf.h ? null : objI);
                    if (str4 == null) {
                        str4 = "McHost is still confirming your current plan with Google Play. Try changing the plan again in a minute.";
                    }
                } else {
                    str4 = "McHost is still confirming your current plan with Google Play. Try changing the plan again in a minute.";
                }
                X(new qf.h3(str4));
                i("[McHost] Plan change waits: the running Premium purchase is not confirmed yet.");
                return rVar;
            }
            ve.d0 d0Var = this.f22559b;
            r1Var.f22732a = str2;
            r1Var.f22733b = z14;
            r1Var.f22734c = z15;
            r1Var.f22735d = z11;
            r1Var.C = 2;
            objK = d0Var.k();
            if (objK != obj) {
                boolean z18 = z11;
                z12 = z14;
                z13 = z18;
                str3 = str2;
                if (!((Boolean) objK).booleanValue()) {
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI2 = context.getString(R.string.b109_already_subscribed);
                        str5 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str5 == null) {
                            str5 = "You already have Premium or a free trial in Google Play, so a second plan is not needed. You can manage or cancel it in Google Play › Subscriptions.";
                        }
                    } else {
                        str5 = "You already have Premium or a free trial in Google Play, so a second plan is not needed. You can manage or cancel it in Google Play › Subscriptions.";
                    }
                    X(new qf.h3(str5));
                    i("[McHost] Premium subscription already active; no second purchase.");
                    d0();
                    return rVar;
                }
                i("[McHost] Premium already owned in Google Play. Restoring subscription.");
                r1Var.f22732a = null;
                r1Var.f22733b = z12;
                r1Var.f22734c = z15;
                r1Var.f22735d = z13;
                r1Var.C = 3;
                if (a0(r1Var, str3, true, false, true) == obj) {
                    return rVar;
                }
            }
        }
        return obj;
        d4 d4Var = d4.f30589a;
        d4.f30589a.a(this.f22556a, 0L);
        if (z14) {
            this.U0 = null;
            X(new qf.g3(m0()));
            i("[McHost] Premium subscription is on hold or paused in Google Play; no second purchase.");
            return rVar;
        }
        if (!z15) {
        }
        ve.d0 d0Var2 = this.f22559b;
        r1Var.f22732a = str2;
        r1Var.f22733b = z14;
        r1Var.f22734c = z15;
        r1Var.f22735d = z11;
        r1Var.C = 2;
        objK = d0Var2.k();
        if (objK != obj) {
            boolean z19 = z11;
            z12 = z14;
            z13 = z19;
            str3 = str2;
            if (!((Boolean) objK).booleanValue()) {
                context = qf.c.f30553c;
                if (context != null) {
                    objI2 = context.getString(R.string.b109_already_subscribed);
                    str5 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str5 == null) {
                        str5 = "You already have Premium or a free trial in Google Play, so a second plan is not needed. You can manage or cancel it in Google Play › Subscriptions.";
                    }
                } else {
                    str5 = "You already have Premium or a free trial in Google Play, so a second plan is not needed. You can manage or cancel it in Google Play › Subscriptions.";
                }
                X(new qf.h3(str5));
                i("[McHost] Premium subscription already active; no second purchase.");
                d0();
                return rVar;
            }
            i("[McHost] Premium already owned in Google Play. Restoring subscription.");
            r1Var.f22732a = null;
            r1Var.f22733b = z12;
            r1Var.f22734c = z15;
            r1Var.f22735d = z13;
            r1Var.C = 3;
            if (a0(r1Var, str3, true, false, true) == obj) {
                return rVar;
            }
        }
        return obj;
    }

    public final void P(kg.c cVar) {
        xg.h1 h1Var = this.C0;
        if (((Boolean) h1Var.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        h1Var.getClass();
        h1Var.k(null, bool);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new m1(this, cVar, (ag.c) null), 3);
    }

    public final void Q(Context from) {
        String str;
        Object objI;
        kotlin.jvm.internal.m.f(from, "from");
        qf.p2 p2Var = this.f22576h;
        p2Var.getClass();
        sg.i iVar = qf.q2.f30958a;
        String str2 = ((o3) p2Var.f30922v.getValue()).f30872b;
        if (str2 == null || sg.k.s0(str2)) {
            str = "https://play.google.com/store/account/subscriptions";
        } else {
            str = "https://play.google.com/store/account/subscriptions?sku=" + URLEncoder.encode(str2, "UTF-8") + "&package=" + URLEncoder.encode("com.fatfrog.mchost", "UTF-8");
        }
        List listF0 = wf.m.f0(th.F(str, "https://play.google.com/store/account/subscriptions"));
        if (listF0.isEmpty()) {
            return;
        }
        Iterator it = listF0.iterator();
        while (it.hasNext()) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((String) it.next()));
                if (!(from instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                from.startActivity(intent);
                objI = Boolean.TRUE;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            Object obj = Boolean.FALSE;
            if (objI instanceof vf.h) {
                objI = obj;
            }
            if (((Boolean) objI).booleanValue()) {
                return;
            }
        }
    }

    public final void R() {
        Boolean bool = Boolean.FALSE;
        xg.h1 h1Var = this.f22619w0;
        h1Var.getClass();
        h1Var.k(null, bool);
        xg.h1 h1Var2 = this.G0;
        h1Var2.getClass();
        h1Var2.k(null, "");
        Boolean bool2 = Boolean.TRUE;
        xg.h1 h1Var3 = this.E0;
        h1Var3.getClass();
        h1Var3.k(null, bool2);
    }

    public final void S(String str, kg.c cVar) {
        xg.h1 h1Var = this.C0;
        if (((Boolean) h1Var.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        h1Var.getClass();
        h1Var.k(null, bool);
        xg.h1 h1Var2 = this.G0;
        h1Var2.getClass();
        h1Var2.k(null, "");
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new af.k2(this, str, cVar, (ag.c) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f2 A[Catch: all -> 0x0098, TRY_ENTER, TryCatch #3 {all -> 0x0098, blocks: (B:65:0x0155, B:68:0x0160, B:59:0x0128, B:61:0x012e, B:100:0x01f2, B:101:0x01fe, B:103:0x0204, B:104:0x020c, B:58:0x0123, B:33:0x0094, B:46:0x00e1, B:42:0x00c6), top: B:116:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0204 A[Catch: all -> 0x0098, TryCatch #3 {all -> 0x0098, blocks: (B:65:0x0155, B:68:0x0160, B:59:0x0128, B:61:0x012e, B:100:0x01f2, B:101:0x01fe, B:103:0x0204, B:104:0x020c, B:58:0x0123, B:33:0x0094, B:46:0x00e1, B:42:0x00c6), top: B:116:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:110:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb A[PHI: r15
      0x00eb: PHI (r15v8 kotlinx.coroutines.sync.Mutex) = (r15v3 kotlinx.coroutines.sync.Mutex), (r15v6 kotlinx.coroutines.sync.Mutex), (r15v9 kotlinx.coroutines.sync.Mutex) binds: [B:47:0x00e9, B:104:0x020c, B:67:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e A[Catch: all -> 0x0098, TryCatch #3 {all -> 0x0098, blocks: (B:65:0x0155, B:68:0x0160, B:59:0x0128, B:61:0x012e, B:100:0x01f2, B:101:0x01fe, B:103:0x0204, B:104:0x020c, B:58:0x0123, B:33:0x0094, B:46:0x00e1, B:42:0x00c6), top: B:116:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #3 {all -> 0x0098, blocks: (B:65:0x0155, B:68:0x0160, B:59:0x0128, B:61:0x012e, B:100:0x01f2, B:101:0x01fe, B:103:0x0204, B:104:0x020c, B:58:0x0123, B:33:0x0094, B:46:0x00e1, B:42:0x00c6), top: B:116:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:71:0x017a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x018a A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:16:0x0041, B:72:0x017d, B:75:0x018a, B:77:0x019e, B:84:0x01b3, B:87:0x01b8, B:83:0x01af, B:91:0x01be, B:92:0x01c4, B:97:0x01ea, B:93:0x01cb, B:96:0x01da, B:80:0x01a9), top: B:112:0x0041, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x019e A[Catch: all -> 0x0046, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:16:0x0041, B:72:0x017d, B:75:0x018a, B:77:0x019e, B:84:0x01b3, B:87:0x01b8, B:83:0x01af, B:91:0x01be, B:92:0x01c4, B:97:0x01ea, B:93:0x01cb, B:96:0x01da, B:80:0x01a9), top: B:112:0x0041, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:90:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cb A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:16:0x0041, B:72:0x017d, B:75:0x018a, B:77:0x019e, B:84:0x01b3, B:87:0x01b8, B:83:0x01af, B:91:0x01be, B:92:0x01c4, B:97:0x01ea, B:93:0x01cb, B:96:0x01da, B:80:0x01a9), top: B:112:0x0041, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0099: MOVE (r4 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:154), block:B:36:0x0099 */
    public final Object U(boolean z2, boolean z8, ag.c cVar) throws Throwable {
        v1 v1Var;
        Mutex mutex;
        Mutex mutex2;
        boolean z10;
        Mutex mutex3;
        boolean z11;
        int i4;
        boolean z12;
        int i10;
        int i11;
        String str;
        boolean z13;
        boolean z14;
        String str2;
        Object objI;
        int i12;
        Throwable thB;
        String message;
        w3 w3Var;
        Object objO;
        w3 w3Var2;
        boolean z15;
        String str3;
        int i13;
        int i14;
        Boolean boolValueOf;
        boolean z16;
        w3 w3Var3;
        String str4;
        boolean z17;
        String str5;
        Context context;
        Object objI2;
        String str6;
        if (cVar instanceof v1) {
            v1Var = (v1) cVar;
            int i15 = v1Var.G;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                v1Var.G = i15 - Integer.MIN_VALUE;
            } else {
                v1Var = new v1(this, cVar);
            }
        } else {
            v1Var = new v1(this, cVar);
        }
        Object objO2 = v1Var.E;
        Object obj = bg.a.f2840a;
        int i16 = v1Var.G;
        try {
            if (i16 == 0) {
                n5.y(objO2);
                dh.b bVar = this.f22598p;
                v1Var.f22814c = bVar;
                v1Var.f22812a = z2;
                z10 = z8;
                v1Var.f22813b = z10;
                v1Var.f22817f = 0;
                v1Var.G = 1;
                if (bVar.I(v1Var) != obj) {
                    mutex3 = bVar;
                    z11 = z2;
                    i4 = 0;
                }
                return obj;
            }
            if (i16 != 1) {
                if (i16 == 2) {
                    i11 = v1Var.C;
                    i10 = v1Var.f22817f;
                    z12 = v1Var.f22813b;
                    z11 = v1Var.f22812a;
                    mutex3 = v1Var.f22814c;
                    n5.y(objO2);
                    str = ((ve.h) objO2).f34363e;
                    if (!sg.k.s0(str)) {
                        try {
                            v3 v3Var = this.f22578i;
                            v1Var.f22814c = mutex3;
                            v1Var.f22815d = str;
                            v1Var.f22816e = null;
                            v1Var.f22812a = z11;
                            v1Var.f22813b = z12;
                            v1Var.f22817f = i10;
                            v1Var.C = i11;
                            v1Var.D = 0;
                            v1Var.G = 3;
                            v3Var.getClass();
                            bh.e eVar = ug.p0.f33590a;
                            objO2 = ug.e0.P(bh.d.f2868b, new q3(v3Var, str, null), v1Var);
                            if (objO2 != obj) {
                                z13 = z12;
                                z14 = z11;
                                str2 = str;
                                objI = (w3) objO2;
                                i12 = i10;
                                thB = vf.i.b(objI);
                                if (thB == null) {
                                    w3Var = (w3) objI;
                                    ve.f fVar = this.f22568e;
                                    v1Var.f22814c = mutex3;
                                    v1Var.f22815d = str2;
                                    v1Var.f22816e = w3Var;
                                    v1Var.f22812a = z14;
                                    v1Var.f22813b = z13;
                                    v1Var.f22817f = i12;
                                    v1Var.C = i11;
                                    v1Var.D = 0;
                                    v1Var.G = 4;
                                    objO = xg.k.o(fVar.f34356m, v1Var);
                                    if (objO != obj) {
                                        String str7 = str2;
                                        w3Var2 = w3Var;
                                        objO2 = objO;
                                        z15 = z13;
                                        str3 = str7;
                                        i13 = i11;
                                        i14 = 0;
                                        if (((ve.h) objO2).f34363e.equals(str3)) {
                                            v1Var.f22814c = mutex3;
                                            v1Var.f22815d = null;
                                            v1Var.f22816e = w3Var2;
                                            v1Var.f22812a = z14;
                                            v1Var.f22813b = z15;
                                            v1Var.f22817f = i12;
                                            v1Var.C = i13;
                                            v1Var.D = i14;
                                            v1Var.G = 5;
                                            if (k(w3Var2, str3, v1Var) != obj) {
                                                z16 = z14;
                                                w3Var3 = w3Var2;
                                                mutex2 = mutex3;
                                                qf.p2 p2Var = this.f22576h;
                                                List list = qf.p2.A;
                                                p2Var.v(w3Var3, null);
                                                if (w3Var3.f31089a) {
                                                    if (z15) {
                                                        xg.h1 h1Var = this.f22596o0;
                                                        Boolean bool = Boolean.FALSE;
                                                        h1Var.getClass();
                                                        h1Var.k(null, bool);
                                                        xg.h1 h1Var2 = this.K0;
                                                        h1Var2.getClass();
                                                        h1Var2.k(null, bool);
                                                    }
                                                    if (z16) {
                                                        str5 = "Premium restored successfully.";
                                                        context = qf.c.f30553c;
                                                        if (context != null) {
                                                            objI2 = context.getString(R.string.t_c201d332eb);
                                                            if (objI2 instanceof vf.h) {
                                                                objI2 = null;
                                                            }
                                                            str6 = (String) objI2;
                                                            if (str6 != null) {
                                                                str5 = str6;
                                                            }
                                                        }
                                                        X(new qf.h3(str5));
                                                    }
                                                    i("[McHost] Premium account status confirmed by server.");
                                                    z17 = true;
                                                } else {
                                                    StringBuilder sb2 = new StringBuilder("[McHost] Server Premium account status is ");
                                                    str4 = w3Var3.f31090b;
                                                    if (sg.k.s0(str4)) {
                                                        str4 = "not active";
                                                    }
                                                    sb2.append(str4);
                                                    sb2.append('.');
                                                    i(sb2.toString());
                                                    z17 = false;
                                                }
                                                boolValueOf = Boolean.valueOf(z17);
                                                mutex3 = mutex2;
                                            }
                                        }
                                    }
                                } else {
                                    if (z14) {
                                        X(new qf.g3(l()));
                                    }
                                    message = thB.getMessage();
                                    if (message == null) {
                                        message = thB.getClass().getSimpleName();
                                    }
                                    i("[McHost] Premium account status check failed: ".concat(message));
                                }
                                boolValueOf = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z13 = z12;
                            z14 = z11;
                            str2 = str;
                            objI = n5.i(th);
                        }
                        return obj;
                    }
                    boolValueOf = null;
                    mutex3.Q(null);
                    return boolValueOf;
                }
                if (i16 == 3) {
                    i11 = v1Var.C;
                    i10 = v1Var.f22817f;
                    z13 = v1Var.f22813b;
                    z14 = v1Var.f22812a;
                    str2 = v1Var.f22815d;
                    mutex3 = v1Var.f22814c;
                    try {
                        n5.y(objO2);
                        objI = (w3) objO2;
                    } catch (Throwable th3) {
                        th = th3;
                        objI = n5.i(th);
                    }
                    i12 = i10;
                    thB = vf.i.b(objI);
                    if (thB == null) {
                        w3Var = (w3) objI;
                        ve.f fVar2 = this.f22568e;
                        v1Var.f22814c = mutex3;
                        v1Var.f22815d = str2;
                        v1Var.f22816e = w3Var;
                        v1Var.f22812a = z14;
                        v1Var.f22813b = z13;
                        v1Var.f22817f = i12;
                        v1Var.C = i11;
                        v1Var.D = 0;
                        v1Var.G = 4;
                        objO = xg.k.o(fVar2.f34356m, v1Var);
                        if (objO != obj) {
                            String str8 = str2;
                            w3Var2 = w3Var;
                            objO2 = objO;
                            z15 = z13;
                            str3 = str8;
                            i13 = i11;
                            i14 = 0;
                            if (((ve.h) objO2).f34363e.equals(str3)) {
                                v1Var.f22814c = mutex3;
                                v1Var.f22815d = null;
                                v1Var.f22816e = w3Var2;
                                v1Var.f22812a = z14;
                                v1Var.f22813b = z15;
                                v1Var.f22817f = i12;
                                v1Var.C = i13;
                                v1Var.D = i14;
                                v1Var.G = 5;
                                if (k(w3Var2, str3, v1Var) != obj) {
                                    z16 = z14;
                                    w3Var3 = w3Var2;
                                    mutex2 = mutex3;
                                    qf.p2 p2Var2 = this.f22576h;
                                    List list2 = qf.p2.A;
                                    p2Var2.v(w3Var3, null);
                                    if (w3Var3.f31089a) {
                                        if (z15) {
                                            xg.h1 h1Var3 = this.f22596o0;
                                            Boolean bool2 = Boolean.FALSE;
                                            h1Var3.getClass();
                                            h1Var3.k(null, bool2);
                                            xg.h1 h1Var4 = this.K0;
                                            h1Var4.getClass();
                                            h1Var4.k(null, bool2);
                                        }
                                        if (z16) {
                                            str5 = "Premium restored successfully.";
                                            context = qf.c.f30553c;
                                            if (context != null) {
                                                objI2 = context.getString(R.string.t_c201d332eb);
                                                if (objI2 instanceof vf.h) {
                                                    objI2 = null;
                                                }
                                                str6 = (String) objI2;
                                                if (str6 != null) {
                                                    str5 = str6;
                                                }
                                            }
                                            X(new qf.h3(str5));
                                        }
                                        i("[McHost] Premium account status confirmed by server.");
                                        z17 = true;
                                    } else {
                                        StringBuilder sb3 = new StringBuilder("[McHost] Server Premium account status is ");
                                        str4 = w3Var3.f31090b;
                                        if (sg.k.s0(str4)) {
                                            str4 = "not active";
                                        }
                                        sb3.append(str4);
                                        sb3.append('.');
                                        i(sb3.toString());
                                        z17 = false;
                                    }
                                    boolValueOf = Boolean.valueOf(z17);
                                    mutex3 = mutex2;
                                    mutex3.Q(null);
                                    return boolValueOf;
                                }
                            }
                        }
                        return obj;
                    }
                    if (z14) {
                        X(new qf.g3(l()));
                    }
                    message = thB.getMessage();
                    if (message == null) {
                        message = thB.getClass().getSimpleName();
                    }
                    i("[McHost] Premium account status check failed: ".concat(message));
                    boolValueOf = null;
                    mutex3.Q(null);
                    return boolValueOf;
                }
                if (i16 != 4) {
                    if (i16 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z15 = v1Var.f22813b;
                    z16 = v1Var.f22812a;
                    w3Var3 = v1Var.f22816e;
                    mutex2 = v1Var.f22814c;
                    try {
                        n5.y(objO2);
                        qf.p2 p2Var3 = this.f22576h;
                        List list3 = qf.p2.A;
                        p2Var3.v(w3Var3, null);
                        if (w3Var3.f31089a) {
                            if (z15) {
                                xg.h1 h1Var5 = this.f22596o0;
                                Boolean bool3 = Boolean.FALSE;
                                h1Var5.getClass();
                                h1Var5.k(null, bool3);
                                xg.h1 h1Var6 = this.K0;
                                h1Var6.getClass();
                                h1Var6.k(null, bool3);
                            }
                            if (z16) {
                                str5 = "Premium restored successfully.";
                                context = qf.c.f30553c;
                                if (context != null) {
                                    try {
                                        objI2 = context.getString(R.string.t_c201d332eb);
                                    } catch (Throwable th4) {
                                        objI2 = n5.i(th4);
                                    }
                                    if (objI2 instanceof vf.h) {
                                        objI2 = null;
                                    }
                                    str6 = (String) objI2;
                                    if (str6 != null) {
                                        str5 = str6;
                                    }
                                }
                                X(new qf.h3(str5));
                            }
                            i("[McHost] Premium account status confirmed by server.");
                            z17 = true;
                        } else {
                            StringBuilder sb4 = new StringBuilder("[McHost] Server Premium account status is ");
                            str4 = w3Var3.f31090b;
                            if (sg.k.s0(str4)) {
                                str4 = "not active";
                            }
                            sb4.append(str4);
                            sb4.append('.');
                            i(sb4.toString());
                            z17 = false;
                        }
                        boolValueOf = Boolean.valueOf(z17);
                        mutex3 = mutex2;
                        mutex3.Q(null);
                        return boolValueOf;
                    } catch (Throwable th5) {
                        th = th5;
                        mutex2.Q(null);
                        throw th;
                    }
                }
                int i17 = v1Var.D;
                int i18 = v1Var.C;
                i12 = v1Var.f22817f;
                boolean z18 = v1Var.f22813b;
                z14 = v1Var.f22812a;
                w3Var2 = v1Var.f22816e;
                String str9 = v1Var.f22815d;
                Mutex mutex4 = v1Var.f22814c;
                try {
                    n5.y(objO2);
                    i14 = i17;
                    z15 = z18;
                    str3 = str9;
                    mutex3 = mutex4;
                    i13 = i18;
                    if (((ve.h) objO2).f34363e.equals(str3)) {
                        boolValueOf = null;
                        mutex3.Q(null);
                        return boolValueOf;
                    }
                    v1Var.f22814c = mutex3;
                    v1Var.f22815d = null;
                    v1Var.f22816e = w3Var2;
                    v1Var.f22812a = z14;
                    v1Var.f22813b = z15;
                    v1Var.f22817f = i12;
                    v1Var.C = i13;
                    v1Var.D = i14;
                    v1Var.G = 5;
                    if (k(w3Var2, str3, v1Var) != obj) {
                        z16 = z14;
                        w3Var3 = w3Var2;
                        mutex2 = mutex3;
                        qf.p2 p2Var4 = this.f22576h;
                        List list4 = qf.p2.A;
                        p2Var4.v(w3Var3, null);
                        if (w3Var3.f31089a) {
                            if (z15) {
                                xg.h1 h1Var7 = this.f22596o0;
                                Boolean bool4 = Boolean.FALSE;
                                h1Var7.getClass();
                                h1Var7.k(null, bool4);
                                xg.h1 h1Var8 = this.K0;
                                h1Var8.getClass();
                                h1Var8.k(null, bool4);
                            }
                            if (z16) {
                                str5 = "Premium restored successfully.";
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI2 = context.getString(R.string.t_c201d332eb);
                                    if (objI2 instanceof vf.h) {
                                        objI2 = null;
                                    }
                                    str6 = (String) objI2;
                                    if (str6 != null) {
                                        str5 = str6;
                                    }
                                }
                                X(new qf.h3(str5));
                            }
                            i("[McHost] Premium account status confirmed by server.");
                            z17 = true;
                        } else {
                            StringBuilder sb5 = new StringBuilder("[McHost] Server Premium account status is ");
                            str4 = w3Var3.f31090b;
                            if (sg.k.s0(str4)) {
                                str4 = "not active";
                            }
                            sb5.append(str4);
                            sb5.append('.');
                            i(sb5.toString());
                            z17 = false;
                        }
                        boolValueOf = Boolean.valueOf(z17);
                        mutex3 = mutex2;
                        mutex3.Q(null);
                        return boolValueOf;
                    }
                    return obj;
                } catch (Throwable th6) {
                    th = th6;
                    mutex2 = mutex4;
                    mutex2.Q(null);
                    throw th;
                }
            }
            i4 = v1Var.f22817f;
            z10 = v1Var.f22813b;
            z11 = v1Var.f22812a;
            mutex3 = v1Var.f22814c;
            n5.y(objO2);
            ve.f fVar3 = this.f22568e;
            v1Var.f22814c = mutex3;
            v1Var.f22812a = z11;
            v1Var.f22813b = z10;
            v1Var.f22817f = i4;
            v1Var.C = 0;
            v1Var.G = 2;
            objO2 = xg.k.o(fVar3.f34356m, v1Var);
            if (objO2 != obj) {
                z12 = z10;
                i10 = i4;
                i11 = 0;
                str = ((ve.h) objO2).f34363e;
                if (!sg.k.s0(str)) {
                    boolValueOf = null;
                } else {
                    v3 v3Var2 = this.f22578i;
                    v1Var.f22814c = mutex3;
                    v1Var.f22815d = str;
                    v1Var.f22816e = null;
                    v1Var.f22812a = z11;
                    v1Var.f22813b = z12;
                    v1Var.f22817f = i10;
                    v1Var.C = i11;
                    v1Var.D = 0;
                    v1Var.G = 3;
                    v3Var2.getClass();
                    bh.e eVar2 = ug.p0.f33590a;
                    objO2 = ug.e0.P(bh.d.f2868b, new q3(v3Var2, str, null), v1Var);
                    if (objO2 != obj) {
                        z13 = z12;
                        z14 = z11;
                        str2 = str;
                        objI = (w3) objO2;
                        i12 = i10;
                        thB = vf.i.b(objI);
                        if (thB == null) {
                            w3Var = (w3) objI;
                            ve.f fVar4 = this.f22568e;
                            v1Var.f22814c = mutex3;
                            v1Var.f22815d = str2;
                            v1Var.f22816e = w3Var;
                            v1Var.f22812a = z14;
                            v1Var.f22813b = z13;
                            v1Var.f22817f = i12;
                            v1Var.C = i11;
                            v1Var.D = 0;
                            v1Var.G = 4;
                            objO = xg.k.o(fVar4.f34356m, v1Var);
                            if (objO != obj) {
                                String str10 = str2;
                                w3Var2 = w3Var;
                                objO2 = objO;
                                z15 = z13;
                                str3 = str10;
                                i13 = i11;
                                i14 = 0;
                                if (((ve.h) objO2).f34363e.equals(str3)) {
                                    v1Var.f22814c = mutex3;
                                    v1Var.f22815d = null;
                                    v1Var.f22816e = w3Var2;
                                    v1Var.f22812a = z14;
                                    v1Var.f22813b = z15;
                                    v1Var.f22817f = i12;
                                    v1Var.C = i13;
                                    v1Var.D = i14;
                                    v1Var.G = 5;
                                    if (k(w3Var2, str3, v1Var) != obj) {
                                        z16 = z14;
                                        w3Var3 = w3Var2;
                                        mutex2 = mutex3;
                                        qf.p2 p2Var5 = this.f22576h;
                                        List list5 = qf.p2.A;
                                        p2Var5.v(w3Var3, null);
                                        if (w3Var3.f31089a) {
                                            if (z15) {
                                                xg.h1 h1Var9 = this.f22596o0;
                                                Boolean bool5 = Boolean.FALSE;
                                                h1Var9.getClass();
                                                h1Var9.k(null, bool5);
                                                xg.h1 h1Var10 = this.K0;
                                                h1Var10.getClass();
                                                h1Var10.k(null, bool5);
                                            }
                                            if (z16) {
                                                str5 = "Premium restored successfully.";
                                                context = qf.c.f30553c;
                                                if (context != null) {
                                                    objI2 = context.getString(R.string.t_c201d332eb);
                                                    if (objI2 instanceof vf.h) {
                                                        objI2 = null;
                                                    }
                                                    str6 = (String) objI2;
                                                    if (str6 != null) {
                                                        str5 = str6;
                                                    }
                                                }
                                                X(new qf.h3(str5));
                                            }
                                            i("[McHost] Premium account status confirmed by server.");
                                            z17 = true;
                                        } else {
                                            StringBuilder sb6 = new StringBuilder("[McHost] Server Premium account status is ");
                                            str4 = w3Var3.f31090b;
                                            if (sg.k.s0(str4)) {
                                                str4 = "not active";
                                            }
                                            sb6.append(str4);
                                            sb6.append('.');
                                            i(sb6.toString());
                                            z17 = false;
                                        }
                                        boolValueOf = Boolean.valueOf(z17);
                                        mutex3 = mutex2;
                                    }
                                }
                            }
                        } else {
                            if (z14) {
                                X(new qf.g3(l()));
                            }
                            message = thB.getMessage();
                            if (message == null) {
                                message = thB.getClass().getSimpleName();
                            }
                            i("[McHost] Premium account status check failed: ".concat(message));
                        }
                        boolValueOf = null;
                    }
                }
                mutex3.Q(null);
                return boolValueOf;
            }
            return obj;
        } catch (Throwable th7) {
            th = th7;
            mutex2 = mutex;
        }
    }

    public final void V(String str, ef.m mVar) {
        Set set = ef.k.f21006a;
        ArrayList arrayListC = ef.k.c(str, mVar, ef.k.a(this.f22576h.g()));
        int size = arrayListC.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListC.get(i4);
            i4++;
            W((String) obj);
        }
    }

    public final void W(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new w1(this, name, null, 0), 3);
    }

    public final void X(j3 j3Var) {
        xg.h1 h1Var = this.Q0;
        h1Var.getClass();
        h1Var.k(null, j3Var);
        if ((j3Var instanceof qf.g3) || (j3Var instanceof i3)) {
            this.M0.j(j3Var.getMessage());
            Boolean bool = Boolean.TRUE;
            xg.h1 h1Var2 = this.K0;
            h1Var2.getClass();
            h1Var2.k(null, bool);
            return;
        }
        if (j3Var instanceof qf.h3) {
            h0(((qf.h3) j3Var).f30682a);
        } else if (!(j3Var instanceof qf.f3)) {
            throw new bb.m(false);
        }
    }

    public final void Y(xe.g gVar) {
        String str = gVar.f35954a;
        if (((Boolean) this.J1.getValue()).booleanValue()) {
            return;
        }
        this.f22589m.n(str);
        ug.b2 b2Var = this.L1;
        if ((b2Var == null || !b2Var.isActive()) && kotlin.jvm.internal.m.a(this.N.getValue(), str)) {
            this.L1 = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new m1(this, gVar, (ag.c) null), 3);
        }
    }

    public final void Z(String str) {
        if (sg.k.s0(str) || kotlin.jvm.internal.m.a(this.A1, str) || kotlin.jvm.internal.m.a(this.B1, str)) {
            return;
        }
        this.B1 = str;
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new af.u1(str, this, (ag.c) null, 13), 3);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0179  */
    /* JADX WARN: Code duplicated, block: B:102:0x017a  */
    /* JADX WARN: Code duplicated, block: B:107:0x0186 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x018d A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ae A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01b8 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01ed A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0216  */
    /* JADX WARN: Code duplicated, block: B:124:0x0224 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0226  */
    /* JADX WARN: Code duplicated, block: B:128:0x0238  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0113 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0117 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0122 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0126 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0130 A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0134 A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x013c  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d  */
    /* JADX WARN: Code duplicated, block: B:81:0x014e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x0154  */
    /* JADX WARN: Code duplicated, block: B:88:0x015a A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:58:0x0106, B:63:0x0113, B:65:0x0117, B:104:0x017f, B:66:0x0122, B:68:0x0126, B:69:0x0130, B:71:0x0134, B:78:0x0149, B:82:0x014f, B:77:0x0145, B:86:0x0155, B:88:0x015a, B:95:0x016f, B:99:0x0175, B:94:0x016b, B:103:0x017b, B:105:0x0182, B:107:0x0186, B:108:0x018d, B:50:0x00d9, B:54:0x00e9, B:109:0x01ae, B:112:0x01b8, B:113:0x01c7, B:115:0x01ed, B:31:0x007f, B:42:0x00aa, B:46:0x00be, B:74:0x013f, B:91:0x0165), top: B:131:0x007f, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Code duplicated, block: B:90:0x0162  */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    /* JADX WARN: Code duplicated, block: B:98:0x0174  */
    /* JADX WARN: Instruction removed from duplicated block: B:108:0x018d, please report this as an issue */
    public final Object a0(cg.c cVar, String str, boolean z2, boolean z8, boolean z10) {
        x1 x1Var;
        boolean z11;
        Object objI;
        Throwable thB;
        String message;
        boolean z12;
        String str2;
        l2 l2Var;
        int i4;
        boolean z13;
        l2 l2Var2;
        k3 k3Var;
        Purchase purchase;
        String purchaseToken;
        boolean zIsAcknowledged;
        boolean z14;
        k3 k3Var2;
        l2 l2Var3;
        qf.g3 g3Var;
        String str3;
        Context context;
        Object objI2;
        String str4;
        j3 g3Var2;
        String str5;
        Context context2;
        Object objI3;
        String str6;
        boolean z15 = z10;
        vf.r rVar = vf.r.f34459a;
        if (cVar instanceof x1) {
            x1Var = (x1) cVar;
            int i10 = x1Var.F;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                x1Var.F = i10 - Integer.MIN_VALUE;
            } else {
                x1Var = new x1(this, cVar);
            }
        } else {
            x1Var = new x1(this, cVar);
        }
        x1 x1Var2 = x1Var;
        Object objW = x1Var2.D;
        bg.a aVar = bg.a.f2840a;
        int i11 = x1Var2.F;
        Object obj = null;
        try {
            if (i11 == 0) {
                n5.y(objW);
                if (z15) {
                    x1Var2.f22838d = str;
                    x1Var2.f22839e = this;
                    x1Var2.f22835a = z2;
                    z12 = z8;
                    x1Var2.f22836b = z12;
                    x1Var2.f22837c = z15;
                    x1Var2.C = 0;
                    x1Var2.F = 1;
                    Object objU = U(z2, true, x1Var2);
                    if (objU != aVar) {
                        str2 = str;
                        l2Var = this;
                        objW = objU;
                        z11 = z2;
                        i4 = 0;
                    }
                } else {
                    z12 = z8;
                    str2 = str;
                    l2Var = this;
                    z11 = z2;
                    i4 = 0;
                    qf.p2 p2Var = l2Var.f22576h;
                    x1Var2.f22838d = null;
                    x1Var2.f22839e = l2Var;
                    x1Var2.f22835a = z11;
                    x1Var2.f22836b = z12;
                    x1Var2.f22837c = z15;
                    x1Var2.C = i4;
                    x1Var2.F = 2;
                    objW = p2Var.w(str2, x1Var2);
                    if (objW == aVar) {
                        z13 = z12;
                        l2Var2 = l2Var;
                        k3Var = (k3) objW;
                        purchase = k3Var.f30773b;
                        if (k3Var.f30772a.getResponseCode() == 0) {
                            if (k3Var.f30772a.getResponseCode() != 0) {
                                if (z11) {
                                    sg.i iVar = qf.q2.f30958a;
                                    l2Var2.X(qf.q2.g(k3Var.f30772a.getResponseCode()));
                                }
                                l2Var2.i("[McHost] Premium restore failed: " + k3Var.f30772a.getResponseCode() + ' ' + k3Var.f30772a.getDebugMessage());
                            } else if (purchase != null) {
                                purchaseToken = purchase.getPurchaseToken();
                                kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                                zIsAcknowledged = purchase.isAcknowledged();
                                x1Var2.f22838d = null;
                                x1Var2.f22839e = null;
                                x1Var2.f22840f = null;
                                x1Var2.f22835a = z11;
                                x1Var2.f22836b = z13;
                                x1Var2.f22837c = z15;
                                x1Var2.C = i4;
                                x1Var2.F = 4;
                                if (q(l2Var2, purchaseToken, z11, zIsAcknowledged, false, x1Var2, 48) != aVar) {
                                    z14 = z11;
                                    z11 = z14;
                                }
                            }
                            objI = rVar;
                        } else {
                            if (k3Var.f30772a.getResponseCode() != 0) {
                                if (z11) {
                                    sg.i iVar2 = qf.q2.f30958a;
                                    l2Var2.X(qf.q2.g(k3Var.f30772a.getResponseCode()));
                                }
                                l2Var2.i("[McHost] Premium restore failed: " + k3Var.f30772a.getResponseCode() + ' ' + k3Var.f30772a.getDebugMessage());
                            } else if (purchase != null) {
                                purchaseToken = purchase.getPurchaseToken();
                                kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                                zIsAcknowledged = purchase.isAcknowledged();
                                x1Var2.f22838d = null;
                                x1Var2.f22839e = null;
                                x1Var2.f22840f = null;
                                x1Var2.f22835a = z11;
                                x1Var2.f22836b = z13;
                                x1Var2.f22837c = z15;
                                x1Var2.C = i4;
                                x1Var2.F = 4;
                                if (q(l2Var2, purchaseToken, z11, zIsAcknowledged, false, x1Var2, 48) != aVar) {
                                    z14 = z11;
                                    z11 = z14;
                                }
                            }
                            objI = rVar;
                        }
                        thB = vf.i.b(objI);
                        if (thB != null) {
                            if (z11) {
                                X(new qf.g3(l()));
                            }
                            message = thB.getMessage();
                            if (message == null) {
                                message = thB.getClass().getSimpleName();
                            }
                            i("[McHost] Premium restore check failed: ".concat(message));
                        }
                        return rVar;
                    }
                }
                return aVar;
            }
            if (i11 == 1) {
                i4 = x1Var2.C;
                z15 = x1Var2.f22837c;
                z12 = x1Var2.f22836b;
                z11 = x1Var2.f22835a;
                l2Var = x1Var2.f22839e;
                str2 = x1Var2.f22838d;
                try {
                    n5.y(objW);
                } catch (Throwable th2) {
                    th = th2;
                    objI = n5.i(th);
                }
            } else {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z14 = x1Var2.f22835a;
                        n5.y(objW);
                        z11 = z14;
                        objI = rVar;
                        thB = vf.i.b(objI);
                        if (thB != null) {
                            if (z11) {
                                X(new qf.g3(l()));
                            }
                            message = thB.getMessage();
                            if (message == null) {
                                message = thB.getClass().getSimpleName();
                            }
                            i("[McHost] Premium restore check failed: ".concat(message));
                        }
                        return rVar;
                    }
                    boolean z16 = x1Var2.f22835a;
                    k3Var2 = x1Var2.f22840f;
                    l2Var3 = x1Var2.f22839e;
                    n5.y(objW);
                    z11 = z16;
                    if (!kotlin.jvm.internal.m.a(objW, Boolean.TRUE)) {
                        l2Var2 = l2Var3;
                        if (z11) {
                            if (k3Var2.f30775d) {
                                g3Var2 = new i3(qf.q2.c());
                            } else if (k3Var2.f30776e) {
                                g3Var2 = new qf.g3(l2Var2.m0());
                            } else {
                                if (k3Var2.f30774c) {
                                    str5 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                    context2 = qf.c.f30553c;
                                    if (context2 != null) {
                                        try {
                                            objI3 = context2.getString(R.string.t_d135c2a937);
                                        } catch (Throwable th3) {
                                            objI3 = n5.i(th3);
                                        }
                                        if (objI3 instanceof vf.h) {
                                            obj = objI3;
                                        }
                                        str6 = (String) obj;
                                        if (str6 == null) {
                                            str5 = str6;
                                        }
                                    }
                                    g3Var = new qf.g3(str5);
                                } else {
                                    str3 = "Google Play did not return an active Premium subscription for this account.";
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        try {
                                            objI2 = context.getString(R.string.t_477ab51bd1);
                                        } catch (Throwable th4) {
                                            objI2 = n5.i(th4);
                                        }
                                        if (objI2 instanceof vf.h) {
                                            obj = objI2;
                                        }
                                        str4 = (String) obj;
                                        if (str4 == null) {
                                            str3 = str4;
                                        }
                                    }
                                    g3Var = new qf.g3(str3);
                                }
                                g3Var2 = g3Var;
                            }
                            l2Var2.X(g3Var2);
                        }
                        if (k3Var2.f30774c) {
                            l2Var2.i("[McHost] Google Play has Premium on this device, but it is not linked to this McHost account.");
                        } else {
                            l2Var2.i("[McHost] No active linked Google Play Premium subscription found (pending=" + k3Var2.f30775d + ", on hold=" + k3Var2.f30776e + ").");
                        }
                    }
                    objI = rVar;
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        if (z11) {
                            X(new qf.g3(l()));
                        }
                        message = thB.getMessage();
                        if (message == null) {
                            message = thB.getClass().getSimpleName();
                        }
                        i("[McHost] Premium restore check failed: ".concat(message));
                    }
                    return rVar;
                }
                i4 = x1Var2.C;
                z15 = x1Var2.f22837c;
                boolean z17 = x1Var2.f22836b;
                boolean z18 = x1Var2.f22835a;
                l2 l2Var4 = x1Var2.f22839e;
                try {
                    n5.y(objW);
                    z13 = z17;
                    l2Var2 = l2Var4;
                    z11 = z18;
                    k3Var = (k3) objW;
                    purchase = k3Var.f30773b;
                    if (k3Var.f30772a.getResponseCode() == 0 || purchase != null) {
                        if (k3Var.f30772a.getResponseCode() != 0) {
                            if (z11) {
                                sg.i iVar3 = qf.q2.f30958a;
                                l2Var2.X(qf.q2.g(k3Var.f30772a.getResponseCode()));
                            }
                            l2Var2.i("[McHost] Premium restore failed: " + k3Var.f30772a.getResponseCode() + ' ' + k3Var.f30772a.getDebugMessage());
                        } else if (purchase != null) {
                            purchaseToken = purchase.getPurchaseToken();
                            kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                            zIsAcknowledged = purchase.isAcknowledged();
                            x1Var2.f22838d = null;
                            x1Var2.f22839e = null;
                            x1Var2.f22840f = null;
                            x1Var2.f22835a = z11;
                            x1Var2.f22836b = z13;
                            x1Var2.f22837c = z15;
                            x1Var2.C = i4;
                            x1Var2.F = 4;
                            if (q(l2Var2, purchaseToken, z11, zIsAcknowledged, false, x1Var2, 48) != aVar) {
                                z14 = z11;
                                z11 = z14;
                            }
                        }
                        objI = rVar;
                        thB = vf.i.b(objI);
                        if (thB != null) {
                            if (z11) {
                                X(new qf.g3(l()));
                            }
                            message = thB.getMessage();
                            if (message == null) {
                                message = thB.getClass().getSimpleName();
                            }
                            i("[McHost] Premium restore check failed: ".concat(message));
                        }
                        return rVar;
                    }
                    if (z13) {
                        x1Var2.f22838d = null;
                        x1Var2.f22839e = l2Var2;
                        x1Var2.f22840f = k3Var;
                        x1Var2.f22835a = z11;
                        x1Var2.f22836b = z13;
                        x1Var2.f22837c = z15;
                        x1Var2.C = i4;
                        x1Var2.F = 3;
                        Object objU2 = l2Var2.U(false, true, x1Var2);
                        if (objU2 != aVar) {
                            k3Var2 = k3Var;
                            objW = objU2;
                            l2Var3 = l2Var2;
                            if (!kotlin.jvm.internal.m.a(objW, Boolean.TRUE)) {
                                l2Var2 = l2Var3;
                            }
                            objI = rVar;
                            thB = vf.i.b(objI);
                            if (thB != null) {
                                if (z11) {
                                    X(new qf.g3(l()));
                                }
                                message = thB.getMessage();
                                if (message == null) {
                                    message = thB.getClass().getSimpleName();
                                }
                                i("[McHost] Premium restore check failed: ".concat(message));
                            }
                            return rVar;
                        }
                    } else {
                        k3Var2 = k3Var;
                    }
                    if (z11) {
                        if (k3Var2.f30775d) {
                            g3Var2 = new i3(qf.q2.c());
                        } else if (k3Var2.f30776e) {
                            g3Var2 = new qf.g3(l2Var2.m0());
                        } else {
                            if (k3Var2.f30774c) {
                                str5 = "Google Play found Premium on this device, but it is linked to another McHost account.";
                                context2 = qf.c.f30553c;
                                if (context2 != null) {
                                    objI3 = context2.getString(R.string.t_d135c2a937);
                                    if (objI3 instanceof vf.h) {
                                        obj = objI3;
                                    }
                                    str6 = (String) obj;
                                    if (str6 == null) {
                                        str5 = str6;
                                    }
                                }
                                g3Var = new qf.g3(str5);
                            } else {
                                str3 = "Google Play did not return an active Premium subscription for this account.";
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI2 = context.getString(R.string.t_477ab51bd1);
                                    if (objI2 instanceof vf.h) {
                                        obj = objI2;
                                    }
                                    str4 = (String) obj;
                                    if (str4 == null) {
                                        str3 = str4;
                                    }
                                }
                                g3Var = new qf.g3(str3);
                            }
                            g3Var2 = g3Var;
                        }
                        l2Var2.X(g3Var2);
                    }
                    if (k3Var2.f30774c) {
                        l2Var2.i("[McHost] Google Play has Premium on this device, but it is not linked to this McHost account.");
                    } else {
                        l2Var2.i("[McHost] No active linked Google Play Premium subscription found (pending=" + k3Var2.f30775d + ", on hold=" + k3Var2.f30776e + ").");
                    }
                    objI = rVar;
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        if (z11) {
                            X(new qf.g3(l()));
                        }
                        message = thB.getMessage();
                        if (message == null) {
                            message = thB.getClass().getSimpleName();
                        }
                        i("[McHost] Premium restore check failed: ".concat(message));
                    }
                    return rVar;
                    return aVar;
                } catch (Throwable th5) {
                    th = th5;
                    z11 = z18;
                    objI = n5.i(th);
                }
            }
            if (!kotlin.jvm.internal.m.a((Boolean) objW, Boolean.TRUE)) {
                qf.p2 p2Var2 = l2Var.f22576h;
                x1Var2.f22838d = null;
                x1Var2.f22839e = l2Var;
                x1Var2.f22835a = z11;
                x1Var2.f22836b = z12;
                x1Var2.f22837c = z15;
                x1Var2.C = i4;
                x1Var2.F = 2;
                objW = p2Var2.w(str2, x1Var2);
                if (objW == aVar) {
                    z13 = z12;
                    l2Var2 = l2Var;
                    k3Var = (k3) objW;
                    purchase = k3Var.f30773b;
                    if (k3Var.f30772a.getResponseCode() == 0) {
                        if (k3Var.f30772a.getResponseCode() != 0) {
                            if (z11) {
                                sg.i iVar4 = qf.q2.f30958a;
                                l2Var2.X(qf.q2.g(k3Var.f30772a.getResponseCode()));
                            }
                            l2Var2.i("[McHost] Premium restore failed: " + k3Var.f30772a.getResponseCode() + ' ' + k3Var.f30772a.getDebugMessage());
                        } else if (purchase != null) {
                            purchaseToken = purchase.getPurchaseToken();
                            kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                            zIsAcknowledged = purchase.isAcknowledged();
                            x1Var2.f22838d = null;
                            x1Var2.f22839e = null;
                            x1Var2.f22840f = null;
                            x1Var2.f22835a = z11;
                            x1Var2.f22836b = z13;
                            x1Var2.f22837c = z15;
                            x1Var2.C = i4;
                            x1Var2.F = 4;
                            if (q(l2Var2, purchaseToken, z11, zIsAcknowledged, false, x1Var2, 48) != aVar) {
                                z14 = z11;
                                z11 = z14;
                            }
                        }
                    } else if (k3Var.f30772a.getResponseCode() != 0) {
                        if (z11) {
                            sg.i iVar5 = qf.q2.f30958a;
                            l2Var2.X(qf.q2.g(k3Var.f30772a.getResponseCode()));
                        }
                        l2Var2.i("[McHost] Premium restore failed: " + k3Var.f30772a.getResponseCode() + ' ' + k3Var.f30772a.getDebugMessage());
                    } else if (purchase != null) {
                        purchaseToken = purchase.getPurchaseToken();
                        kotlin.jvm.internal.m.e(purchaseToken, "getPurchaseToken(...)");
                        zIsAcknowledged = purchase.isAcknowledged();
                        x1Var2.f22838d = null;
                        x1Var2.f22839e = null;
                        x1Var2.f22840f = null;
                        x1Var2.f22835a = z11;
                        x1Var2.f22836b = z13;
                        x1Var2.f22837c = z15;
                        x1Var2.C = i4;
                        x1Var2.F = 4;
                        if (q(l2Var2, purchaseToken, z11, zIsAcknowledged, false, x1Var2, 48) != aVar) {
                            z14 = z11;
                            z11 = z14;
                        }
                    }
                    thB = vf.i.b(objI);
                    if (thB != null) {
                        if (z11) {
                            X(new qf.g3(l()));
                        }
                        message = thB.getMessage();
                        if (message == null) {
                            message = thB.getClass().getSimpleName();
                        }
                        i("[McHost] Premium restore check failed: ".concat(message));
                    }
                    return rVar;
                }
                return aVar;
            }
            objI = rVar;
        } catch (Throwable th6) {
            th = th6;
            z11 = z2;
        }
        thB = vf.i.b(objI);
        if (thB != null) {
            if (z11) {
                X(new qf.g3(l()));
            }
            message = thB.getMessage();
            if (message == null) {
                message = thB.getClass().getSimpleName();
            }
            i("[McHost] Premium restore check failed: ".concat(message));
        }
        return rVar;
    }

    public final void b0(String id2, boolean z2) {
        kotlin.jvm.internal.m.f(id2, "id");
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new y1(this, id2, z2, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ea A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:15:0x003f, B:62:0x00e4, B:64:0x00ea, B:66:0x00f2, B:68:0x00fe, B:72:0x011d, B:76:0x012d, B:22:0x0059, B:58:0x00d7, B:61:0x00de, B:57:0x00d3, B:30:0x0071, B:40:0x0094, B:43:0x009f, B:45:0x00ab, B:36:0x0081), top: B:89:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f2 A[Catch: all -> 0x0046, TryCatch #1 {all -> 0x0046, blocks: (B:15:0x003f, B:62:0x00e4, B:64:0x00ea, B:66:0x00f2, B:68:0x00fe, B:72:0x011d, B:76:0x012d, B:22:0x0059, B:58:0x00d7, B:61:0x00de, B:57:0x00d3, B:30:0x0071, B:40:0x0094, B:43:0x009f, B:45:0x00ab, B:36:0x0081), top: B:89:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    /* JADX WARN: Code duplicated, block: B:71:0x0111  */
    /* JADX WARN: Code duplicated, block: B:76:0x012d A[Catch: all -> 0x0046, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0046, blocks: (B:15:0x003f, B:62:0x00e4, B:64:0x00ea, B:66:0x00f2, B:68:0x00fe, B:72:0x011d, B:76:0x012d, B:22:0x0059, B:58:0x00d7, B:61:0x00de, B:57:0x00d3, B:30:0x0071, B:40:0x0094, B:43:0x009f, B:45:0x00ab, B:36:0x0081), top: B:89:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:79:0x015e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x015e -> B:80:0x0164). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c0(boolean r20, cg.c r21) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.l2.c0(boolean, cg.c):java.lang.Object");
    }

    public final void d0() {
        vf.g gVar = this.U0;
        if (gVar == null) {
            return;
        }
        xe.g gVar2 = (xe.g) gVar.f34445a;
        long jLongValue = ((Number) gVar.f34446b).longValue();
        this.U0 = null;
        if (SystemClock.elapsedRealtime() - jLongValue > 1800000) {
            return;
        }
        i("[McHost] Premium active: starting the server chosen before the purchase.");
        k0(gVar2);
    }

    public final void e0(String cmd) {
        ServerProcess serverProcess;
        kotlin.jvm.internal.m.f(cmd, "cmd");
        ServerService serverService = this.A;
        if (serverService == null || (serverProcess = serverService.f18785f) == null) {
            return;
        }
        if (sg.r.R(sg.k.a1(sg.k.V0(cmd).toString(), '/'), "stop")) {
            this.f22589m.n(serverProcess.f18728a.f35954a);
        }
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new af.u1(serverService, serverProcess, cmd, this, (ag.c) null, 14), 3);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    public final void f0(boolean z2) {
        rf.d dVar = this.P1;
        if (dVar != null) {
            try {
                ServerSocket serverSocket = (ServerSocket) dVar.f31593f;
                if (serverSocket != null) {
                    serverSocket.close();
                }
            } catch (Throwable th2) {
                n5.i(th2);
            }
            dVar.f31593f = null;
        }
        this.P1 = null;
        boolean z8 = false;
        if (!z2) {
            this.M1.edit().putBoolean("on", false).remove("code").apply();
            xg.h1 h1Var = this.N1;
            h1 h1Var2 = new h1();
            h1Var.getClass();
            h1Var.k(null, h1Var2);
            return;
        }
        String string = this.M1.getString("code", null);
        if (string == null) {
            string = String.format(Locale.US, "%06d", Arrays.copyOf(new Object[]{Integer.valueOf(new SecureRandom().nextInt(1000000))}, 1));
        } else {
            if (string.length() != 6) {
                string = null;
            }
            if (string == null) {
                string = String.format(Locale.US, "%06d", Arrays.copyOf(new Object[]{Integer.valueOf(new SecureRandom().nextInt(1000000))}, 1));
            }
        }
        rf.d dVar2 = new rf.d(new com.unity3d.ads.adplayer.g(string, 2), new com.unity3d.services.core.di.k(12), new y0(this, 0));
        try {
            ServerSocket serverSocket2 = new ServerSocket(8765);
            dVar2.f31593f = serverSocket2;
            Thread thread = new Thread(new pc.b(2, serverSocket2, dVar2), "mchost-web-accept");
            thread.setDaemon(true);
            thread.start();
            z8 = true;
        } catch (Exception unused) {
        }
        if (z8) {
            this.P1 = dVar2;
            this.M1.edit().putBoolean("on", true).putString("code", string).apply();
        }
        xg.h1 h1Var3 = this.N1;
        String strM = l3.M(8765);
        h1 h1Var4 = new h1(string, strM != null ? a4.a.f('/', "http://", strM) : null, z8, !z8);
        h1Var3.getClass();
        h1Var3.k(null, h1Var4);
    }

    public final void g0(String str) {
        if (((Boolean) this.E0.getValue()).booleanValue()) {
            this.G0.j(str);
            return;
        }
        this.A0.j(str);
        Boolean bool = Boolean.TRUE;
        xg.h1 h1Var = this.f22625y0;
        h1Var.getClass();
        h1Var.k(null, bool);
        Boolean bool2 = Boolean.FALSE;
        xg.h1 h1Var2 = this.f22619w0;
        h1Var2.getClass();
        h1Var2.k(null, bool2);
    }

    public final void h0(String str) {
        this.f22580i1.e(str);
    }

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
    public final void i(String str) {
        xg.h1 h1Var = this.G;
        ArrayList arrayListB0 = wf.m.B0((Collection) h1Var.getValue(), new xe.b(str, xe.a.f35932a));
        int size = arrayListB0.size();
        List listJ0 = arrayListB0;
        if (size > 500) {
            listJ0 = wf.m.J0(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, arrayListB0);
        }
        h1Var.getClass();
        h1Var.k(null, listJ0);
    }

    public final boolean j(xe.l lVar) {
        ServerProcess serverProcess;
        if (!this.f22595o.S(lVar)) {
            return false;
        }
        ServerService serverService = this.A;
        if (serverService == null || !serverService.w().S(lVar) || serverService.Z || (serverProcess = serverService.f18785f) == null || serverProcess.W.f36175a.getValue() != xe.i.f35982c) {
            return true;
        }
        ug.e0.D(serverService.f18781d, null, null, new a0.j(serverService, lVar, serverProcess, null, 17), 3);
        return true;
    }

    public final void j0(Activity activity) {
        xg.h1 h1Var = this.C0;
        if (((Boolean) h1Var.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        h1Var.getClass();
        ag.c cVar = null;
        h1Var.k(null, bool);
        this.E1++;
        this.F1 = activity == null ? System.currentTimeMillis() : 0L;
        if (activity != null) {
            ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new af.u1(this, activity, cVar, 15), 3);
        } else {
            ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new b1(this, cVar, 4), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:68:0x010a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(w3 w3Var, String str, cg.c cVar) {
        j1 j1Var;
        Object objI;
        Long l10;
        Object objR;
        int i4;
        Object objG;
        if (cVar instanceof j1) {
            j1Var = (j1) cVar;
            int i10 = j1Var.f22512f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                j1Var.f22512f = i10 - Integer.MIN_VALUE;
            } else {
                j1Var = new j1(this, cVar);
            }
        } else {
            j1Var = new j1(this, cVar);
        }
        Object objO = j1Var.f22510d;
        bg.a aVar = bg.a.f2840a;
        int i11 = j1Var.f22512f;
        ve.f fVar = this.f22568e;
        vf.r rVar = vf.r.f34459a;
        if (i11 == 0) {
            n5.y(objO);
            if (!sg.k.s0(str)) {
                j1Var.f22507a = w3Var;
                j1Var.f22508b = str;
                j1Var.f22512f = 1;
                objO = xg.k.o(fVar.f34356m, j1Var);
                if (objO != aVar) {
                }
            }
        }
        if (i11 == 1) {
            str = j1Var.f22508b;
            w3Var = j1Var.f22507a;
            n5.y(objO);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objO);
                return rVar;
            }
            i4 = j1Var.f22509c;
            str = j1Var.f22508b;
            n5.y(objO);
        }
        boolean z2 = i4 != 0;
        j1Var.f22507a = null;
        j1Var.f22508b = null;
        j1Var.f22509c = i4;
        j1Var.f22512f = 3;
        objG = t5.g(ve.g.a(fVar.f34345a), new mk(fVar, str, z2, null), j1Var);
        if (objG != bg.a.f2840a) {
            objG = rVar;
        }
        return objG == aVar ? aVar : rVar;
        if (((ve.h) objO).f34363e.equals(str)) {
            if (w3Var.f31092d) {
                l10 = null;
            } else {
                try {
                    objI = new Long(Instant.parse(w3Var.f31091c).toEpochMilli());
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                l10 = (Long) objI;
            }
            int i12 = (!w3Var.f31089a || (!w3Var.f31092d && l10 == null)) ? 0 : 1;
            if (l10 == null || i12 == 0 || w3Var.f31093e.equals("google_play")) {
                l10 = null;
            }
            this.f22572f0.j(l10);
            j1Var.f22507a = null;
            j1Var.f22508b = str;
            j1Var.f22509c = i12;
            j1Var.f22512f = 2;
            ve.d0 d0Var = this.f22559b;
            if (str != null) {
                d0Var.f34320b.getClass();
                if (str.equals(a6.b())) {
                    if (i12 == 0) {
                        xg.h1 h1Var = d0Var.f34324f;
                        Boolean bool = Boolean.FALSE;
                        h1Var.getClass();
                        h1Var.k(null, bool);
                    } else {
                        objR = d0Var.r(j1Var);
                        if (objR != bg.a.f2840a) {
                        }
                    }
                    objR = rVar;
                } else {
                    objR = rVar;
                }
            } else {
                if (i12 == 0) {
                    xg.h1 h1Var2 = d0Var.f34324f;
                    Boolean bool2 = Boolean.FALSE;
                    h1Var2.getClass();
                    h1Var2.k(null, bool2);
                } else {
                    objR = d0Var.r(j1Var);
                    if (objR != bg.a.f2840a) {
                    }
                }
                objR = rVar;
            }
            if (objR != aVar) {
                i4 = i12;
                if (i4 != 0) {
                }
                j1Var.f22507a = null;
                j1Var.f22508b = null;
                j1Var.f22509c = i4;
                j1Var.f22512f = 3;
                objG = t5.g(ve.g.a(fVar.f34345a), new mk(fVar, str, z2, null), j1Var);
                if (objG != bg.a.f2840a) {
                    objG = rVar;
                }
                if (objG == aVar) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    public final void k0(xe.g config) {
        Object objI;
        kotlin.jvm.internal.m.f(config, "config");
        if (((Boolean) this.J1.getValue()).booleanValue()) {
            this.f22616v0.a(config.f35954a);
            return;
        }
        this.f22589m.n(config.f35954a);
        String str = config.f35978z;
        boolean z2 = false;
        if (str == null || str.equals("READY")) {
            if (((Set) this.f22603q1.getValue()).contains(config.f35954a)) {
                this.f22616v0.a(config.f35954a);
                return;
            }
            xg.h1 h1Var = this.f22603q1;
            LinkedHashSet linkedHashSetI = wf.d0.I((Set) h1Var.getValue(), config.f35954a);
            h1Var.getClass();
            h1Var.k(null, linkedHashSetI);
            a8.g gVar = ff.f.f21752a;
            ff.f.f("server start requested");
            this.f22609s1 = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new l1(this, config, z2 ? 1 : 0, 4), 3);
            return;
        }
        this.f22616v0.a(config.f35954a);
        String str2 = config.D;
        if (str2 == null) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI = context.getString(R.string.t_7ad456e7ed);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                String str3 = (String) (objI instanceof vf.h ? null : objI);
                if (str3 == null) {
                    str2 = "Wait for Paper installation to finish.";
                } else {
                    str2 = str3;
                }
            } else {
                str2 = "Wait for Paper installation to finish.";
            }
        }
        i("[McHost] ".concat(str2));
    }

    public final void l0() {
        xg.h1 h1Var = this.N;
        String str = (String) h1Var.getValue();
        if (str != null) {
            this.f22589m.n(str);
        }
        ag.c cVar = null;
        this.f22626y1 = null;
        this.f22629z1 = null;
        ug.b2 b2Var = this.f22609s1;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        String str2 = (String) h1Var.getValue();
        if (str2 != null) {
            Set setR = hj.r(str2);
            xg.h1 h1Var2 = this.f22597o1;
            h1Var2.getClass();
            h1Var2.k(null, setR);
        }
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new c1(this, cVar, 11), 3);
    }

    public final String m0() {
        sg.i iVar = qf.q2.f30958a;
        qf.c3 c3Var = ((o3) this.f22576h.f30923w.f36175a.getValue()).f30871a;
        qf.c3 c3Var2 = qf.c3.f30566d;
        if (c3Var != c3Var2) {
            c3Var2 = qf.c3.f30567e;
        }
        String strB = qf.q2.b(c3Var2);
        return strB == null ? "" : strB;
    }

    public final void n(String str) {
        xg.h1 h1Var = this.f22585k1;
        LinkedHashMap linkedHashMapZ0 = wf.z.z0((Map) h1Var.getValue());
        linkedHashMapZ0.remove(str);
        h1Var.getClass();
        h1Var.k(null, linkedHashMapZ0);
        xg.h1 h1Var2 = this.f22591m1;
        LinkedHashMap linkedHashMapZ1 = wf.z.z0((Map) h1Var2.getValue());
        linkedHashMapZ1.remove(str);
        h1Var2.getClass();
        h1Var2.k(null, linkedHashMapZ1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n0(String str, long j, cg.c cVar) {
        i2 i2Var;
        String str2;
        long jCurrentTimeMillis;
        long j10;
        xe.g gVar;
        xg.s0 s0Var;
        if (cVar instanceof i2) {
            i2Var = (i2) cVar;
            int i4 = i2Var.f22488f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                i2Var.f22488f = i4 - Integer.MIN_VALUE;
            } else {
                i2Var = new i2(this, cVar);
            }
        } else {
            i2Var = new i2(this, cVar);
        }
        Object obj = i2Var.f22486d;
        bg.a aVar = bg.a.f2840a;
        int i10 = i2Var.f22488f;
        if (i10 == 0) {
            n5.y(obj);
            str2 = str;
            jCurrentTimeMillis = System.currentTimeMillis() + j;
            j10 = j;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = i2Var.f22485c;
            j10 = i2Var.f22484b;
            str2 = i2Var.f22483a;
            n5.y(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            ServerService serverService = this.A;
            String str3 = (String) this.N.getValue();
            String str4 = null;
            if (str3 == null) {
                str3 = (serverService == null || (s0Var = serverService.D) == null) ? null : (String) s0Var.f36175a.getValue();
            }
            ServerProcess serverProcess = serverService != null ? serverService.f18785f : null;
            if (serverProcess != null && (gVar = serverProcess.f18728a) != null) {
                str4 = gVar.f35954a;
            }
            boolean z2 = kotlin.jvm.internal.m.a(str4, str2) && serverProcess.o0();
            if (!kotlin.jvm.internal.m.a(str3, str2) && !z2) {
                break;
            }
            i2Var.f22483a = str2;
            i2Var.f22484b = j10;
            i2Var.f22485c = jCurrentTimeMillis;
            i2Var.f22488f = 1;
            if (ug.e0.n(250L, i2Var) == aVar) {
                return aVar;
            }
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (r12 == r0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(qf.j0 r11, cg.c r12) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gf.l2.o(qf.j0, cg.c):java.lang.Object");
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        rf.d dVar = this.P1;
        if (dVar != null) {
            try {
                ServerSocket serverSocket = (ServerSocket) dVar.f31593f;
                if (serverSocket != null) {
                    serverSocket.close();
                }
            } catch (Throwable th2) {
                n5.i(th2);
            }
            dVar.f31593f = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object p(String str, boolean z2, boolean z8, boolean z10, boolean z11, boolean z12, cg.c cVar) {
        o1 o1Var;
        if (cVar instanceof o1) {
            o1Var = (o1) cVar;
            int i4 = o1Var.f22682c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o1Var.f22682c = i4 - Integer.MIN_VALUE;
            } else {
                o1Var = new o1(this, cVar);
            }
        } else {
            o1Var = new o1(this, cVar);
        }
        o1 o1Var2 = o1Var;
        Object objH = o1Var2.f22680a;
        bg.a aVar = bg.a.f2840a;
        int i10 = o1Var2.f22682c;
        if (i10 == 0) {
            n5.y(objH);
            j7 j7Var = this.f22576h.f30903b;
            p1 p1Var = new p1(this, str, z2, z8, z11, z10, z12, null);
            o1Var2.f22682c = 1;
            objH = j7Var.h(str, z11, p1Var, o1Var2);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objH);
        }
        if (!((Boolean) objH).booleanValue()) {
            i("[McHost] This Google Play purchase is already being confirmed.");
        }
        return vf.r.f34459a;
    }

    public final void r() {
        ve.d0 d0Var = this.f22559b;
        if (d0Var.f34320b.f30518f) {
            return;
        }
        d0Var.f34320b.f30518f = true;
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new b1(this, null, 2), 3);
    }

    public final void s() {
        Boolean bool = Boolean.FALSE;
        xg.h1 h1Var = this.f22619w0;
        h1Var.getClass();
        h1Var.k(null, bool);
        if (((Boolean) this.E0.getValue()).booleanValue() || ((Boolean) this.C0.getValue()).booleanValue()) {
            return;
        }
        this.T0 = null;
    }

    public final void t() {
        Boolean bool = Boolean.FALSE;
        xg.h1 h1Var = this.f22558a1;
        h1Var.getClass();
        h1Var.k(null, bool);
    }

    public final void u() {
        Boolean bool = Boolean.FALSE;
        xg.h1 h1Var = this.K0;
        h1Var.getClass();
        h1Var.k(null, bool);
        xg.h1 h1Var2 = this.M0;
        h1Var2.getClass();
        h1Var2.k(null, "");
        this.Q0.j(null);
    }

    public final boolean v(xe.g config) {
        Object objI;
        kotlin.jvm.internal.m.f(config, "config");
        if (config.f35958e == xe.k.f35998d) {
            return true;
        }
        Context ctx = this.f22556a;
        kotlin.jvm.internal.m.f(ctx, "ctx");
        boolean zN = qf.t.n(qf.t.v(ctx));
        p4 p4Var = this.f22583k;
        if (zN) {
            p4Var.getClass();
            if (qf.t.f(new File(p4.w(ctx, config), "eula.txt"))) {
                return true;
            }
        }
        try {
            p4Var.getClass();
            objI = Boolean.valueOf(qf.t.C(ctx, p4.w(ctx, config)));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Object obj = Boolean.FALSE;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return ((Boolean) objI).booleanValue();
    }

    public final xg.s0 w() {
        return this.f22567d1;
    }

    public final xg.s0 x() {
        return this.N0;
    }

    public final xg.s0 y() {
        return this.Z0;
    }

    public final xg.s0 z() {
        return this.I1;
    }
}
