package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wu1 extends xo1 {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f14302x0 = 0;
    public final yy1[] C;
    public final yy1[] D;
    public final q E;
    public final aq0 F;
    public final tk0 G;
    public final dv1 H;
    public final zg0 I;
    public final og J;
    public final ArrayList K;
    public final boolean L;
    public final jw1 M;
    public final Looper N;
    public final a0 O;
    public final bc1 P;
    public final pu1 Q;
    public final p0 R;
    public final ru0 S;
    public final p6 T;
    public final long U;
    public final ba0 V;
    public final com.google.android.gms.internal.consent_sdk.d W;
    public final ju0 X;
    public final bc0 Y;
    public final bc0 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f14303a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f14304b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f14305b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dd f14306c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f14307c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dc0 f14308d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final bw1 f14309d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f14310e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public dd f14311e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dw1 f14312f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public t6 f14313f0;
    public Object g0;
    public Surface h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final int f14314i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public jn0 f14315j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final a60 f14316k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f14317l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f14318m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final boolean f14319n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f14320o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int f14321p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean f14322q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public t6 f14323r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public tv1 f14324s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f14325t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public long f14326u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public long f14327v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public u02 f14328w0;

    static {
        r5.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public wu1(lu1 lu1Var, dw1 dw1Var) {
        lu1 lu1Var2;
        Handler.Callback callback;
        Looper looper = lu1Var.f10327h;
        this.f14308d = new dc0();
        try {
            String hexString = Integer.toHexString(System.identityHashCode(this));
            String str = zr0.f15760a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(hexString).length() + 31 + String.valueOf(str).length() + 1);
            sb2.append("Init ");
            sb2.append(hexString);
            sb2.append(" [AndroidXMedia3/1.11.0] [");
            sb2.append(str);
            sb2.append("]");
            yv0.y("ExoPlayerImpl", sb2.toString());
            Context context = lu1Var.f10320a;
            bc1 bc1Var = lu1Var.f10321b;
            this.f14310e = context.getApplicationContext();
            this.M = new jw1(bc1Var);
            this.f14321p0 = lu1Var.f10328i;
            this.f14316k0 = lu1Var.j;
            this.f14314i0 = lu1Var.f10329k;
            this.f14318m0 = false;
            this.U = lu1Var.f10334p;
            pu1 pu1Var = new pu1(this);
            this.Q = pu1Var;
            this.R = new p0(1);
            Handler handler = new Handler(looper);
            fl0 fl0Var = lu1Var.f10322c;
            int i4 = lu1.A;
            this.C = ((dl0) fl0Var.f8039b).f(handler, pu1Var, pu1Var);
            this.D = new yy1[2];
            int i10 = 0;
            while (true) {
                yy1[] yy1VarArr = this.D;
                int length = yy1VarArr.length;
                if (i10 >= 2) {
                    break;
                }
                yy1 yy1Var = this.C[i10];
                yy1VarArr[i10] = null;
                i10++;
            }
            q qVar = (q) lu1Var.f10324e.mo48zza();
            this.E = qVar;
            lu1Var.f10323d.zza();
            a0 a0Var = (a0) lu1Var.f10326g.mo48zza();
            this.O = a0Var;
            this.L = lu1Var.f10330l;
            cw1 cw1Var = lu1Var.f10331m;
            this.f14309d0 = lu1Var.f10332n;
            this.N = looper;
            this.P = bc1Var;
            this.f14312f = dw1Var;
            this.f14327v0 = -9223372036854775807L;
            this.I = new zg0(new CopyOnWriteArraySet(), looper, looper.getThread(), bc1Var, new en1(this, 15), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.K = new ArrayList();
            this.f14328w0 = new u02();
            int length2 = this.C.length;
            u uVar = new u(new zv1[2], new s[2], bo.f6624b, null);
            this.f14304b = uVar;
            this.J = new og();
            ic icVar = new ic();
            ab.g gVar = icVar.f9006a;
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            gVar.getClass();
            int i11 = 0;
            for (int i12 = 20; i11 < i12; i12 = 20) {
                gVar.j(iArr[i11]);
                i11++;
            }
            qVar.getClass();
            icVar.a(29, true);
            fx1 fx1VarO = gVar.o();
            this.f14306c = new dd(fx1VarO);
            ab.g gVar2 = new ic().f9006a;
            SparseBooleanArray sparseBooleanArray = fx1VarO.f8123a;
            for (int i13 = 0; i13 < sparseBooleanArray.size(); i13++) {
                iz.U(i13, sparseBooleanArray.size());
                gVar2.j(sparseBooleanArray.keyAt(i13));
            }
            gVar2.j(4);
            gVar2.j(10);
            this.f14311e0 = new dd(gVar2.o());
            this.F = bc1Var.r(looper, null);
            tk0 tk0Var = new tk0(this, 15);
            this.G = tk0Var;
            this.f14324s0 = tv1.a(uVar);
            this.M.n(dw1Var, looper);
            qw1 qw1Var = new qw1(lu1Var.f10341w);
            dv1 dv1Var = new dv1(this.f14310e, this.C, this.D, qVar, uVar, (fv1) lu1Var.f10325f.mo48zza(), a0Var, this.M, cw1Var, lu1Var.f10344z, lu1Var.f10333o, lu1Var.f10342x, looper, bc1Var, tk0Var, qw1Var, lu1Var.f10343y);
            Looper looper2 = dv1Var.E;
            aq0 aq0Var = dv1Var.C;
            this.H = dv1Var;
            this.f14317l0 = 1.0f;
            t6 t6Var = t6.C;
            this.f14313f0 = t6Var;
            this.f14323r0 = t6Var;
            this.f14325t0 = -1;
            e61 e61Var = b60.f6483a;
            this.f14319n0 = true;
            jw1 jw1Var = this.M;
            jw1Var.getClass();
            this.I.a(jw1Var);
            Handler handler2 = new Handler(looper);
            jw1 jw1Var2 = this.M;
            c0 c0Var = (c0) a0Var;
            c0Var.getClass();
            jw1Var2.getClass();
            ry0 ry0Var = c0Var.f6726c;
            CopyOnWriteArrayList<y> copyOnWriteArrayList = (CopyOnWriteArrayList) ry0Var.f12567b;
            for (y yVar : copyOnWriteArrayList) {
                if (yVar.f14683b == jw1Var2) {
                    yVar.f14684c = true;
                    copyOnWriteArrayList.remove(yVar);
                }
            }
            ((CopyOnWriteArrayList) ry0Var.f12567b).add(new y(handler2, jw1Var2));
            copyOnWriteArraySet.add(this.Q);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 31) {
                lu1Var2 = lu1Var;
                callback = null;
                bc1Var.r(looper2, null).g(new nu1(this.f14310e, lu1Var2.f10339u, this, qw1Var));
            } else {
                lu1Var2 = lu1Var;
                callback = null;
            }
            ba0 ba0Var = new ba0(looper2, looper, bc1Var, new fl0(this, 17));
            this.V = ba0Var;
            wr0 wr0Var = new wr0(this, 15);
            aq0 aq0Var2 = (aq0) ba0Var.f6521b;
            if (aq0Var2.f6314a.getLooper().getThread().isAlive()) {
                aq0Var2.g(wr0Var);
            }
            mr mrVar = new mr(8);
            context.getApplicationContext();
            bc1Var.r(looper2, callback);
            new lg(mrVar, bc1Var.r(looper, callback));
            boolean z2 = (lu1Var2.f10336r == Integer.MAX_VALUE || lu1Var2.f10337s == Integer.MAX_VALUE) ? false : true;
            ru0 ru0Var = new ru0(context, looper2, bc1Var);
            this.S = ru0Var;
            if (ru0Var.f12519b != z2) {
                ru0Var.f12519b = z2;
                ru0Var.e(z2, ru0Var.f12520c);
            }
            p6 p6Var = new p6(4);
            context.getApplicationContext();
            bc1Var.r(looper2, callback);
            bc1Var.r(Looper.getMainLooper(), callback);
            this.T = p6Var;
            int i15 = bv1.f6683a;
            sr srVar = sr.f12910d;
            this.f14315j0 = jn0.f9445c;
            this.X = i14 >= 34 ? new ju0(this, context) : callback;
            this.Y = new bc0(this);
            this.Z = new bc0(this);
            this.W = new com.google.android.gms.internal.consent_sdk.d(this, this.Q, bc1Var, lu1Var2.f10335q, lu1Var2.f10336r, lu1Var2.f10337s, lu1Var2.f10338t);
            aq0Var.c(38, this.f14309d0).a();
            a60 a60Var = this.f14316k0;
            Handler handler3 = aq0Var.f6314a;
            xp0 xp0VarI = aq0.i();
            xp0VarI.f14615a = handler3.obtainMessage(31, 0, 0, a60Var);
            xp0VarI.a();
            R1(1, this.f14316k0, 3);
            R1(2, Integer.valueOf(this.f14314i0), 4);
            R1(2, 0, 5);
            R1(1, Boolean.valueOf(this.f14318m0), 9);
            R1(6, this.R, 8);
            R1(-1, Integer.valueOf(this.f14321p0), 16);
        } finally {
            this.f14308d.a();
        }
    }

    public static long J1(tv1 tv1Var) {
        zg zgVar = new zg();
        og ogVar = new og();
        oh ohVar = tv1Var.f13339a;
        ohVar.o(tv1Var.f13340b.f14018a, ogVar);
        long j = tv1Var.f13341c;
        if (j != -9223372036854775807L) {
            return j;
        }
        ohVar.b(ogVar.f11311c, zgVar, 0L).getClass();
        return 0L;
    }

    public static tv1 L1(tv1 tv1Var, int i4) {
        tv1 tv1VarD = tv1Var.d(i4);
        return (i4 == 1 || i4 == 4) ? tv1VarD.f(false) : tv1VarD;
    }

    public final void A1(float f10) {
        Q1();
        String str = zr0.f15760a;
        float fMax = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(f10, 1.0f));
        if (this.f14317l0 == fMax) {
            return;
        }
        this.f14317l0 = fMax;
        this.H.C.c(32, Float.valueOf(fMax)).a();
        en1 en1Var = new en1(fMax);
        zg0 zg0Var = this.I;
        zg0Var.c(22, en1Var);
        zg0Var.d();
    }

    public final void B1(gw1 gw1Var) {
        this.M.f9522f.a(gw1Var);
    }

    public final void C1(k00 k00Var) {
        Q1();
        this.M.f9522f.b(k00Var);
    }

    public final void D1() {
        String str;
        boolean zC;
        Context context;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = zr0.f15760a;
        HashSet hashSet = r5.f12318a;
        synchronized (r5.class) {
            str = r5.f12319b;
        }
        StringBuilder sb2 = new StringBuilder(a4.a.b(String.valueOf(hexString).length(), 34, String.valueOf(str2).length(), 3, String.valueOf(str).length()) + 1);
        a4.a.u(sb2, "Release ", hexString, " [AndroidXMedia3/1.11.0] [", str2);
        sb2.append("] [");
        sb2.append(str);
        sb2.append("]");
        yv0.y("ExoPlayerImpl", sb2.toString());
        Q1();
        this.S.b(false);
        p6 p6Var = this.T;
        if (p6Var.f11534b) {
            p6Var.f11534b = false;
        }
        ju0 ju0Var = this.X;
        if (ju0Var != null && Build.VERSION.SDK_INT >= 34 && (context = (Context) ((WeakReference) ju0Var.f9494b).get()) != null) {
            context.unregisterDeviceIdChangeListener((vu1) ju0Var.f9495c);
        }
        com.google.android.gms.internal.consent_sdk.d dVar = this.W;
        ((aq0) dVar.f15911e).f6314a.removeCallbacksAndMessages(null);
        wu1 wu1Var = (wu1) dVar.f15907a;
        nn0 nn0Var = (nn0) dVar.f15908b;
        wu1Var.Q1();
        nn0Var.getClass();
        wu1Var.I.b(nn0Var);
        dv1 dv1Var = this.H;
        if (dv1Var.f7421e0 || !dv1Var.E.getThread().isAlive()) {
            zC = true;
        } else {
            dv1Var.f7421e0 = true;
            dc0 dc0Var = new dc0();
            dv1Var.C.c(7, dc0Var).a();
            zC = dc0Var.c(dv1Var.O);
        }
        if (!zC) {
            zg0 zg0Var = this.I;
            zg0Var.c(10, en1.f7682d);
            zg0Var.d();
        }
        this.I.e();
        this.F.f6314a.removeCallbacksAndMessages(null);
        a0 a0Var = this.O;
        jw1 jw1Var = this.M;
        CopyOnWriteArrayList<y> copyOnWriteArrayList = (CopyOnWriteArrayList) ((c0) a0Var).f6726c.f12567b;
        for (y yVar : copyOnWriteArrayList) {
            if (yVar.f14683b == jw1Var) {
                yVar.f14684c = true;
                copyOnWriteArrayList.remove(yVar);
            }
        }
        tv1 tv1VarI = this.f14324s0;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (tv1VarI.f13353p) {
            tv1VarI = tv1VarI.i(jElapsedRealtime);
        }
        this.f14324s0 = tv1VarI;
        tv1 tv1VarL1 = L1(tv1VarI, 1);
        this.f14324s0 = tv1VarL1;
        tv1 tv1VarG = tv1VarL1.g(tv1VarL1.f13340b);
        this.f14324s0 = tv1VarG;
        tv1VarG.f13354q = tv1VarG.f13356s;
        this.f14324s0.f13355r = 0L;
        aq0 aq0Var = jw1Var.f9524h;
        aq0Var.getClass();
        aq0Var.g(new wr0(jw1Var, 18));
        Surface surface = this.h0;
        if (surface != null) {
            surface.release();
            this.h0 = null;
        }
        e61 e61Var = b60.f6483a;
        this.f14322q0 = true;
        if (this.f14324s0.f13339a.g()) {
            return;
        }
        tv1 tv1Var = this.f14324s0;
        boolean z2 = tv1Var.f13339a.e(tv1Var.f13340b.f14018a) != -1;
        Locale locale = Locale.US;
        tv1 tv1Var2 = this.f14324s0;
        iz.P(String.format(locale, "periodUid %s not found in timeline %s with size %d", tv1Var2.f13340b.f14018a, tv1Var2.f13339a.getClass().getName(), Integer.valueOf(this.f14324s0.f13339a.a())), z2);
    }

    public final void E1(ku1 ku1Var) {
        tv1 tv1Var = this.f14324s0;
        tv1 tv1VarG = tv1Var.g(tv1Var.f13340b);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (tv1VarG.f13353p) {
            tv1VarG = tv1VarG.i(jElapsedRealtime);
        }
        tv1VarG.f13354q = tv1VarG.f13356s;
        tv1VarG.f13355r = 0L;
        tv1 tv1VarL1 = L1(tv1VarG, 1);
        if (ku1Var != null) {
            tv1VarL1 = tv1VarL1.e(ku1Var);
        }
        this.f14303a0++;
        this.H.C.b(6).a();
        I1(tv1VarL1, 0, false, 5, -9223372036854775807L, -1);
    }

    public final int F1(tv1 tv1Var) {
        oh ohVar = tv1Var.f13339a;
        return ohVar.g() ? this.f14325t0 : ohVar.o(tv1Var.f13340b.f14018a, this.J).f11311c;
    }

    public final long G1(tv1 tv1Var) {
        long jT = zr0.t(0L);
        vz1 vz1Var = tv1Var.f13340b;
        if (!vz1Var.b()) {
            return zr0.t(H1(tv1Var));
        }
        oh ohVar = tv1Var.f13339a;
        ohVar.o(vz1Var.f14018a, this.J);
        long j = tv1Var.f13341c;
        if (j != -9223372036854775807L) {
            return zr0.t(j) + jT;
        }
        ohVar.b(F1(tv1Var), (zg) this.f14613a, 0L).getClass();
        return jT;
    }

    public final long H1(tv1 tv1Var) {
        oh ohVar = tv1Var.f13339a;
        if (ohVar.g()) {
            return zr0.u(this.f14326u0);
        }
        long j = tv1Var.f13353p ? tv1Var.j(SystemClock.elapsedRealtime()) : tv1Var.f13356s;
        if (tv1Var == this.f14324s0) {
            long j10 = this.f14327v0;
            if (j10 == -9223372036854775807L || j >= j10) {
                this.f14327v0 = j;
            } else {
                j = j10;
            }
        }
        vz1 vz1Var = tv1Var.f13340b;
        if (vz1Var.b()) {
            return j;
        }
        ohVar.o(vz1Var.f14018a, this.J);
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:103:0x0201  */
    /* JADX WARN: Code duplicated, block: B:106:0x0207  */
    /* JADX WARN: Code duplicated, block: B:109:0x020d  */
    /* JADX WARN: Code duplicated, block: B:112:0x0213  */
    /* JADX WARN: Code duplicated, block: B:115:0x0219  */
    /* JADX WARN: Code duplicated, block: B:118:0x021f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0225  */
    /* JADX WARN: Code duplicated, block: B:124:0x022b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0231  */
    /* JADX WARN: Code duplicated, block: B:130:0x0237  */
    /* JADX WARN: Code duplicated, block: B:133:0x023d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0243  */
    /* JADX WARN: Code duplicated, block: B:139:0x0249  */
    /* JADX WARN: Code duplicated, block: B:142:0x024f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0255  */
    /* JADX WARN: Code duplicated, block: B:148:0x025b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0042  */
    /* JADX WARN: Code duplicated, block: B:151:0x0261  */
    /* JADX WARN: Code duplicated, block: B:154:0x0267  */
    /* JADX WARN: Code duplicated, block: B:157:0x0271  */
    /* JADX WARN: Code duplicated, block: B:161:0x028a  */
    /* JADX WARN: Code duplicated, block: B:162:0x028c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0294  */
    /* JADX WARN: Code duplicated, block: B:166:0x0296  */
    /* JADX WARN: Code duplicated, block: B:169:0x029c  */
    /* JADX WARN: Code duplicated, block: B:171:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:177:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:180:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:186:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:188:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:190:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0320  */
    /* JADX WARN: Code duplicated, block: B:193:0x0330  */
    /* JADX WARN: Code duplicated, block: B:195:0x0338  */
    /* JADX WARN: Code duplicated, block: B:196:0x0345  */
    /* JADX WARN: Code duplicated, block: B:198:0x034a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0352  */
    /* JADX WARN: Code duplicated, block: B:201:0x0355  */
    /* JADX WARN: Code duplicated, block: B:203:0x035d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0364  */
    /* JADX WARN: Code duplicated, block: B:207:0x0394  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:211:0x03df  */
    /* JADX WARN: Code duplicated, block: B:212:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:214:0x0414  */
    /* JADX WARN: Code duplicated, block: B:216:0x041a  */
    /* JADX WARN: Code duplicated, block: B:219:0x042d  */
    /* JADX WARN: Code duplicated, block: B:221:0x043a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0449  */
    /* JADX WARN: Code duplicated, block: B:227:0x0462  */
    /* JADX WARN: Code duplicated, block: B:229:0x0472  */
    /* JADX WARN: Code duplicated, block: B:230:0x047f  */
    /* JADX WARN: Code duplicated, block: B:233:0x0484  */
    /* JADX WARN: Code duplicated, block: B:236:0x0492  */
    /* JADX WARN: Code duplicated, block: B:243:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:246:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:249:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:252:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:255:0x0508  */
    /* JADX WARN: Code duplicated, block: B:257:0x051c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0520  */
    /* JADX WARN: Code duplicated, block: B:262:0x052d  */
    /* JADX WARN: Code duplicated, block: B:263:0x0530  */
    /* JADX WARN: Code duplicated, block: B:265:0x0541  */
    /* JADX WARN: Code duplicated, block: B:266:0x0543  */
    /* JADX WARN: Code duplicated, block: B:269:0x054e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0552  */
    /* JADX WARN: Code duplicated, block: B:272:0x0563  */
    /* JADX WARN: Code duplicated, block: B:273:0x0566  */
    /* JADX WARN: Code duplicated, block: B:276:0x0572  */
    /* JADX WARN: Code duplicated, block: B:279:0x0588  */
    /* JADX WARN: Code duplicated, block: B:282:0x0593  */
    /* JADX WARN: Code duplicated, block: B:284:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:286:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:290:0x05c4 A[LOOP:0: B:288:0x05be->B:290:0x05c4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:293:0x05de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:295:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:298:0x05e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:301:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:304:0x05f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:314:0x0607 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:316:0x060b  */
    /* JADX WARN: Code duplicated, block: B:319:0x0611 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x0618  */
    /* JADX WARN: Code duplicated, block: B:328:0x0629 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:331:0x062f  */
    /* JADX WARN: Code duplicated, block: B:334:0x0636 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:336:0x063a  */
    /* JADX WARN: Code duplicated, block: B:339:0x0651  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0168  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:68:0x0185 A[LOOP:2: B:66:0x0180->B:68:0x0185, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:91:0x01df  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01f5  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final void I1(final tv1 tv1Var, int i4, boolean z2, int i10, long j, int i11) {
        int i12;
        Pair pair;
        int i13;
        boolean zBooleanValue;
        int iIntValue;
        x4 x4Var;
        h6 h6VarA;
        List list;
        int i14;
        d8 d8Var;
        int i15;
        m7[] m7VarArr;
        oh ohVarP1;
        h6 h6VarA2;
        t6 t6Var;
        t6 t6Var2;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        byte[] bArr;
        Integer num;
        Integer num2;
        Integer num3;
        Boolean bool;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        CharSequence charSequence6;
        CharSequence charSequence7;
        CharSequence charSequence8;
        CharSequence charSequence9;
        Integer num11;
        Integer num12;
        CharSequence charSequence10;
        CharSequence charSequence11;
        Integer num13;
        v61 v61Var;
        boolean zEquals;
        int i16;
        int i17;
        p6 p6Var;
        ru0 ru0Var;
        int iD1;
        boolean zK1;
        boolean z8;
        ku1 ku1Var;
        ku1 ku1Var2;
        u uVar;
        u uVar2;
        int i18;
        final int i19;
        final int i20;
        dd ddVar;
        dw1 dw1Var;
        boolean zE1;
        oh ohVarP2;
        boolean z10;
        int i21;
        oh ohVarP3;
        int i22;
        int i23;
        int i24;
        oh ohVarP4;
        int iT1;
        boolean z11;
        oh ohVarP5;
        boolean z12;
        oh ohVarP6;
        dw1 dw1Var2;
        boolean zG;
        ic icVar;
        SparseBooleanArray sparseBooleanArray;
        int i25;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i26;
        boolean z18;
        boolean z19;
        dd ddVar2;
        zg0 zg0Var;
        og ogVar;
        int i27;
        int i28;
        Object obj;
        x4 x4Var2;
        Object obj2;
        long jJ1;
        long jJ2;
        int iT2;
        int iU1;
        int i29;
        Object obj3;
        x4 x4Var3;
        Object obj4;
        long jT;
        long jT2;
        vz1 vz1Var;
        int i30 = i10;
        tv1 tv1Var2 = this.f14324s0;
        this.f14324s0 = tv1Var;
        if (z2) {
            this.f14327v0 = -9223372036854775807L;
        } else {
            vz1 vz1Var2 = tv1Var2.f13340b;
            vz1 vz1Var3 = tv1Var.f13340b;
            if (vz1Var2.equals(vz1Var3)) {
                oh ohVar = tv1Var2.f13339a;
                if (!ohVar.g()) {
                    oh ohVar2 = tv1Var.f13339a;
                    if (!ohVar2.g()) {
                        Object obj5 = vz1Var2.f14018a;
                        og ogVar2 = this.J;
                        boolean z20 = ohVar.o(obj5, ogVar2).f11313e;
                        boolean z21 = ohVar2.o(vz1Var3.f14018a, ogVar2).f11313e;
                        if (z20 && !z21) {
                            this.f14327v0 = -9223372036854775807L;
                        }
                    }
                }
            } else {
                this.f14327v0 = -9223372036854775807L;
            }
        }
        oh ohVar3 = tv1Var.f13339a;
        if (!ohVar3.g()) {
            Object obj6 = tv1Var.f13340b.f14018a;
            iz.P(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", obj6, ohVar3.getClass().getName(), Integer.valueOf(ohVar3.a())), ohVar3.e(obj6) != -1);
        }
        oh ohVar4 = tv1Var2.f13339a;
        boolean zEquals2 = ohVar4.equals(ohVar3);
        if (!ohVar3.g() || !ohVar4.g()) {
            if (ohVar3.g() != ohVar4.g()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else {
                vz1 vz1Var4 = tv1Var2.f13340b;
                Object obj7 = vz1Var4.f14018a;
                i12 = 0;
                og ogVar3 = this.J;
                int i31 = ohVar4.o(obj7, ogVar3).f11311c;
                zg zgVar = (zg) this.f14613a;
                Object obj8 = ohVar4.b(i31, zgVar, 0L).f15656a;
                vz1 vz1Var5 = tv1Var.f13340b;
                if (!obj8.equals(ohVar3.b(ohVar3.o(vz1Var5.f14018a, ogVar3).f11311c, zgVar, 0L).f15656a)) {
                    if (!z2) {
                        if (!zEquals2) {
                            throw new IllegalStateException();
                        }
                        i13 = 3;
                    } else if (i30 == 0) {
                        i30 = 0;
                        i13 = 1;
                    } else if (i30 == 1) {
                        i13 = 2;
                    } else {
                        if (!zEquals2) {
                            throw new IllegalStateException();
                        }
                        i13 = 3;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i13));
                } else if (!z2 || i30 != 0) {
                    pair = new Pair(Boolean.FALSE, -1);
                } else if (vz1Var4.f14021d < vz1Var5.f14021d) {
                    pair = new Pair(Boolean.TRUE, 0);
                    i30 = 0;
                } else {
                    i30 = 0;
                    pair = new Pair(Boolean.FALSE, -1);
                }
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (ohVar3.g()) {
                    x4Var = null;
                } else {
                    x4Var = ohVar3.b(ohVar3.o(tv1Var.f13340b.f14018a, this.J).f11311c, (zg) this.f14613a, 0L).f15657b;
                }
                this.f14323r0 = t6.C;
            } else {
                x4Var = null;
            }
            if (zBooleanValue || !tv1Var2.j.equals(tv1Var.j)) {
                h6VarA = this.f14323r0.a();
                list = tv1Var.j;
                for (i14 = i12; i14 < list.size(); i14++) {
                    d8Var = (d8) list.get(i14);
                    i15 = i12;
                    while (true) {
                        m7VarArr = d8Var.f7181a;
                        if (i15 < m7VarArr.length) {
                            m7VarArr[i15].a(h6VarA);
                            i15++;
                        }
                    }
                }
                this.f14323r0 = new t6(h6VarA);
            }
            ohVarP1 = p1();
            if (ohVarP1.g()) {
                t6Var2 = this.f14323r0;
            } else {
                x4 x4Var4 = ohVarP1.b(t1(), (zg) this.f14613a, 0L).f15657b;
                h6VarA2 = this.f14323r0.a();
                t6Var = x4Var4.f14426d;
                if (t6Var != null) {
                    charSequence = t6Var.f13118a;
                    if (charSequence != null) {
                        h6VarA2.f8549a = charSequence;
                    }
                    charSequence2 = t6Var.f13119b;
                    if (charSequence2 != null) {
                        h6VarA2.f8550b = charSequence2;
                    }
                    charSequence3 = t6Var.f13120c;
                    if (charSequence3 != null) {
                        h6VarA2.f8551c = charSequence3;
                    }
                    charSequence4 = t6Var.f13121d;
                    if (charSequence4 != null) {
                        h6VarA2.f8552d = charSequence4;
                    }
                    charSequence5 = t6Var.f13122e;
                    if (charSequence5 != null) {
                        h6VarA2.f8553e = charSequence5;
                    }
                    bArr = t6Var.f13123f;
                    if (bArr != null) {
                        Integer num14 = t6Var.f13124g;
                        h6VarA2.f8554f = (byte[]) bArr.clone();
                        h6VarA2.f8555g = num14;
                    }
                    num = t6Var.f13125h;
                    if (num != null) {
                        h6VarA2.f8556h = num;
                    }
                    num2 = t6Var.f13126i;
                    if (num2 != null) {
                        h6VarA2.f8557i = num2;
                    }
                    num3 = t6Var.j;
                    if (num3 != null) {
                        h6VarA2.j = num3;
                    }
                    bool = t6Var.f13127k;
                    if (bool != null) {
                        h6VarA2.f8558k = bool;
                    }
                    num4 = t6Var.f13128l;
                    if (num4 != null) {
                        h6VarA2.f8559l = num4;
                    }
                    num5 = t6Var.f13129m;
                    if (num5 != null) {
                        h6VarA2.f8559l = num5;
                    }
                    num6 = t6Var.f13130n;
                    if (num6 != null) {
                        h6VarA2.f8560m = num6;
                    }
                    num7 = t6Var.f13131o;
                    if (num7 != null) {
                        h6VarA2.f8561n = num7;
                    }
                    num8 = t6Var.f13132p;
                    if (num8 != null) {
                        h6VarA2.f8562o = num8;
                    }
                    num9 = t6Var.f13133q;
                    if (num9 != null) {
                        h6VarA2.f8563p = num9;
                    }
                    num10 = t6Var.f13134r;
                    if (num10 != null) {
                        h6VarA2.f8564q = num10;
                    }
                    charSequence6 = t6Var.f13135s;
                    if (charSequence6 != null) {
                        h6VarA2.f8565r = charSequence6;
                    }
                    charSequence7 = t6Var.f13136t;
                    if (charSequence7 != null) {
                        h6VarA2.f8566s = charSequence7;
                    }
                    charSequence8 = t6Var.f13137u;
                    if (charSequence8 != null) {
                        h6VarA2.f8567t = charSequence8;
                    }
                    charSequence9 = t6Var.f13138v;
                    if (charSequence9 != null) {
                        h6VarA2.f8568u = charSequence9;
                    }
                    num11 = t6Var.f13139w;
                    if (num11 != null) {
                        h6VarA2.f8569v = num11;
                    }
                    num12 = t6Var.f13140x;
                    if (num12 != null) {
                        h6VarA2.f8570w = num12;
                    }
                    charSequence10 = t6Var.f13141y;
                    if (charSequence10 != null) {
                        h6VarA2.f8571x = charSequence10;
                    }
                    charSequence11 = t6Var.f13142z;
                    if (charSequence11 != null) {
                        h6VarA2.f8572y = charSequence11;
                    }
                    num13 = t6Var.A;
                    if (num13 != null) {
                        h6VarA2.f8573z = num13;
                    }
                    v61Var = t6Var.B;
                    if (!v61Var.isEmpty()) {
                        h6VarA2.A = v61.n(v61Var);
                    }
                }
                t6Var2 = new t6(h6VarA2);
            }
            zEquals = t6Var2.equals(this.f14313f0);
            this.f14313f0 = t6Var2;
            if (tv1Var2.f13349l != tv1Var.f13349l) {
                i16 = 1;
            } else {
                i16 = i12;
            }
            if (tv1Var2.f13343e != tv1Var.f13343e) {
                i17 = 1;
            } else {
                i17 = i12;
            }
            if (i17 == 0 || i16 != 0) {
                p6Var = this.T;
                ru0Var = this.S;
                iD1 = d1();
                if (iD1 != 2 || iD1 == 3) {
                    Q1();
                    this.f14324s0.getClass();
                    ru0Var.b(k1());
                    zK1 = k1();
                    if (p6Var.f11534b != zK1) {
                        p6Var.f11534b = zK1;
                    }
                } else {
                    boolean z22 = i12;
                    ru0Var.b(z22);
                    if (p6Var.f11534b) {
                        p6Var.f11534b = z22;
                    }
                }
            }
            if (tv1Var2.f13345g != tv1Var.f13345g) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (!zEquals2) {
                this.I.c(0, new su1(tv1Var, i4));
            }
            if (z2) {
                ogVar = new og();
                if (ohVar4.g()) {
                    i27 = i11;
                    i28 = i27;
                    obj = null;
                    x4Var2 = null;
                    obj2 = null;
                } else {
                    Object obj9 = tv1Var2.f13340b.f14018a;
                    ohVar4.o(obj9, ogVar);
                    int i32 = ogVar.f11311c;
                    int iE = ohVar4.e(obj9);
                    zg zgVar2 = (zg) this.f14613a;
                    obj = ohVar4.b(i32, zgVar2, 0L).f15656a;
                    x4Var2 = zgVar2.f15657b;
                    obj2 = obj9;
                    i27 = i32;
                    i28 = iE;
                }
                if (i30 == 0) {
                    vz1Var = tv1Var2.f13340b;
                    if (vz1Var.b()) {
                        jJ1 = ogVar.b(vz1Var.f14019b, vz1Var.f14020c);
                        jJ2 = J1(tv1Var2);
                    } else {
                        if (vz1Var.f14022e != -1) {
                            jJ1 = J1(this.f14324s0);
                        } else {
                            jJ1 = ogVar.f11312d;
                        }
                        jJ2 = jJ1;
                    }
                } else if (tv1Var2.f13340b.b()) {
                    jJ1 = tv1Var2.f13356s;
                    jJ2 = J1(tv1Var2);
                } else {
                    jJ1 = tv1Var2.f13356s;
                    jJ2 = jJ1;
                }
                String str = zr0.f15760a;
                vz1 vz1Var6 = tv1Var2.f13340b;
                we weVar = new we(obj, i27, x4Var2, obj2, i28, zr0.t(jJ1), zr0.t(jJ2), vz1Var6.f14019b, vz1Var6.f14020c);
                iT2 = t1();
                iU1 = U1();
                if (this.f14324s0.f13339a.g()) {
                    i29 = iU1;
                    obj3 = null;
                    x4Var3 = null;
                    obj4 = null;
                } else {
                    tv1 tv1Var3 = this.f14324s0;
                    Object obj10 = tv1Var3.f13340b.f14018a;
                    tv1Var3.f13339a.o(obj10, this.J);
                    int iE2 = this.f14324s0.f13339a.e(obj10);
                    oh ohVar5 = this.f14324s0.f13339a;
                    zg zgVar3 = (zg) this.f14613a;
                    i29 = iE2;
                    obj3 = ohVar5.b(iT2, zgVar3, 0L).f15656a;
                    x4Var3 = zgVar3.f15657b;
                    obj4 = obj10;
                }
                jT = zr0.t(j);
                if (this.f14324s0.f13340b.b()) {
                    jT2 = zr0.t(J1(this.f14324s0));
                } else {
                    jT2 = jT;
                }
                vz1 vz1Var7 = this.f14324s0.f13340b;
                we weVar2 = new we(obj3, iT2, x4Var3, obj4, i29, jT, jT2, vz1Var7.f14019b, vz1Var7.f14020c);
                zg0 zg0Var2 = this.I;
                ob obVar = new ob();
                obVar.f11262a = i30;
                obVar.f11263b = weVar;
                obVar.f11264c = weVar2;
                zg0Var2.c(11, obVar);
            } else {
                i16 = i16;
                zEquals = zEquals;
            }
            if (zBooleanValue) {
                this.I.c(1, new en1(x4Var, iIntValue));
            }
            ku1Var = tv1Var2.f13344f;
            ku1Var2 = tv1Var.f13344f;
            if (ku1Var != ku1Var2) {
                zg0Var = this.I;
                final int i33 = 2;
                zg0Var.c(10, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj11) {
                        int i34 = i33;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj11;
                        switch (i34) {
                            case 0:
                                int i35 = wu1.f14302x0;
                                boolean z23 = tv1Var4.f13349l;
                                feVar.zzh();
                                break;
                            case 1:
                                int i36 = wu1.f14302x0;
                                tv1Var4.getClass();
                                feVar.zzl();
                                break;
                            default:
                                int i37 = wu1.f14302x0;
                                feVar.I(tv1Var4.f13344f);
                                break;
                        }
                    }
                });
                if (ku1Var2 != null) {
                    final int i34 = 0;
                    zg0Var.c(10, new ve0() { // from class: com.google.android.gms.internal.ads.qu1
                        @Override // com.google.android.gms.internal.ads.ve0
                        /* JADX INFO: renamed from: zza */
                        public final /* synthetic */ void mo33zza(Object obj11) {
                            int i35 = i34;
                            tv1 tv1Var4 = tv1Var;
                            fe feVar = (fe) obj11;
                            switch (i35) {
                                case 0:
                                    int i36 = wu1.f14302x0;
                                    feVar.K(tv1Var4.f13344f);
                                    break;
                                case 1:
                                    int i37 = wu1.f14302x0;
                                    feVar.G(tv1Var4.f13343e);
                                    break;
                                default:
                                    int i38 = wu1.f14302x0;
                                    tb tbVar = tv1Var4.f13352o;
                                    feVar.zzp();
                                    break;
                            }
                        }
                    });
                }
            }
            uVar = tv1Var2.f13347i;
            uVar2 = tv1Var.f13347i;
            if (uVar != uVar2) {
                q qVar = this.E;
                Object obj11 = uVar2.f13386e;
                qVar.getClass();
                final int i35 = 0;
                this.I.c(2, new ve0() { // from class: com.google.android.gms.internal.ads.ru1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj12) {
                        int i36 = i35;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj12;
                        switch (i36) {
                            case 0:
                                int i37 = wu1.f14302x0;
                                Object obj13 = tv1Var4.f13347i.f13385d;
                                feVar.zzd();
                                break;
                            default:
                                int i38 = wu1.f14302x0;
                                boolean z23 = tv1Var4.f13349l;
                                feVar.zzj();
                                break;
                        }
                    }
                });
            }
            i18 = 8;
            if (!zEquals) {
                this.I.c(14, new en1(this.f14313f0, i18));
            }
            if (z8) {
                i19 = 0;
                this.I.c(3, new su1(tv1Var, 0, (byte) 0));
            } else {
                i19 = 0;
            }
            if (i17 == 0 || i16 != 0) {
                this.I.c(-1, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj12) {
                        int i36 = i19;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj12;
                        switch (i36) {
                            case 0:
                                int i37 = wu1.f14302x0;
                                boolean z23 = tv1Var4.f13349l;
                                feVar.zzh();
                                break;
                            case 1:
                                int i38 = wu1.f14302x0;
                                tv1Var4.getClass();
                                feVar.zzl();
                                break;
                            default:
                                int i39 = wu1.f14302x0;
                                feVar.I(tv1Var4.f13344f);
                                break;
                        }
                    }
                });
            }
            if (i17 != 0) {
                final int i36 = 1;
                this.I.c(4, new ve0() { // from class: com.google.android.gms.internal.ads.qu1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj12) {
                        int i37 = i36;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj12;
                        switch (i37) {
                            case 0:
                                int i38 = wu1.f14302x0;
                                feVar.K(tv1Var4.f13344f);
                                break;
                            case 1:
                                int i39 = wu1.f14302x0;
                                feVar.G(tv1Var4.f13343e);
                                break;
                            default:
                                int i310 = wu1.f14302x0;
                                tb tbVar = tv1Var4.f13352o;
                                feVar.zzp();
                                break;
                        }
                    }
                });
            }
            if (i16 == 0 || tv1Var2.f13350m != tv1Var.f13350m) {
                i20 = 1;
                this.I.c(5, new ve0() { // from class: com.google.android.gms.internal.ads.ru1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj12) {
                        int i37 = i20;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj12;
                        switch (i37) {
                            case 0:
                                int i38 = wu1.f14302x0;
                                Object obj13 = tv1Var4.f13347i.f13385d;
                                feVar.zzd();
                                break;
                            default:
                                int i39 = wu1.f14302x0;
                                boolean z23 = tv1Var4.f13349l;
                                feVar.zzj();
                                break;
                        }
                    }
                });
            } else {
                i20 = 1;
            }
            if (tv1Var2.f13351n != tv1Var.f13351n) {
                this.I.c(6, new su1(tv1Var, i20, (byte) 0));
            }
            if (tv1Var2.k() != tv1Var.k()) {
                this.I.c(7, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj12) {
                        int i37 = i20;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj12;
                        switch (i37) {
                            case 0:
                                int i38 = wu1.f14302x0;
                                boolean z23 = tv1Var4.f13349l;
                                feVar.zzh();
                                break;
                            case 1:
                                int i39 = wu1.f14302x0;
                                tv1Var4.getClass();
                                feVar.zzl();
                                break;
                            default:
                                int i310 = wu1.f14302x0;
                                feVar.I(tv1Var4.f13344f);
                                break;
                        }
                    }
                });
            }
            if (!tv1Var2.f13352o.equals(tv1Var.f13352o)) {
                final int i37 = 2;
                this.I.c(12, new ve0() { // from class: com.google.android.gms.internal.ads.qu1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj12) {
                        int i38 = i37;
                        tv1 tv1Var4 = tv1Var;
                        fe feVar = (fe) obj12;
                        switch (i38) {
                            case 0:
                                int i39 = wu1.f14302x0;
                                feVar.K(tv1Var4.f13344f);
                                break;
                            case 1:
                                int i310 = wu1.f14302x0;
                                feVar.G(tv1Var4.f13343e);
                                break;
                            default:
                                int i311 = wu1.f14302x0;
                                tb tbVar = tv1Var4.f13352o;
                                feVar.zzp();
                                break;
                        }
                    }
                });
            }
            ddVar = this.f14311e0;
            dw1Var = this.f14312f;
            dd ddVar3 = this.f14306c;
            String str2 = zr0.f15760a;
            zE1 = dw1Var.E1();
            ohVarP2 = dw1Var.p1();
            if (!ohVarP2.g()) {
                z10 = zE1;
                i21 = ohVarP2.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).f15661f ? i20 : 0;
                ohVarP3 = dw1Var.p1();
                if (ohVarP3.g()) {
                    i24 = 0;
                    i23 = -1;
                } else {
                    int iT3 = dw1Var.t1();
                    dw1Var.zzl();
                    dw1Var.m1();
                    i22 = ohVarP3.i(iT3);
                    i23 = -1;
                    if (i22 != -1) {
                        i24 = i20;
                    } else {
                        i24 = 0;
                    }
                }
                ohVarP4 = dw1Var.p1();
                if (ohVarP4.g()) {
                    z11 = false;
                } else {
                    iT1 = dw1Var.t1();
                    dw1Var.zzl();
                    dw1Var.m1();
                    if (ohVarP4.h(iT1, 0, false) != i23) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                ohVarP5 = dw1Var.p1();
                if (ohVarP5.g() && ohVarP5.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).b()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                ohVarP6 = dw1Var.p1();
                if (!ohVarP6.g()) {
                    dw1Var2 = dw1Var;
                    boolean z23 = ohVarP6.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).f15662g;
                    zG = dw1Var2.p1().g();
                    icVar = new ic();
                    sparseBooleanArray = ddVar3.f7251a.f8123a;
                    for (i25 = 0; i25 < sparseBooleanArray.size(); i25++) {
                        ab.g gVar = icVar.f9006a;
                        iz.U(i25, sparseBooleanArray.size());
                        gVar.j(sparseBooleanArray.keyAt(i25));
                    }
                    boolean z24 = !z10;
                    icVar.a(4, z24);
                    if (i21 != 0 || z10) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    icVar.a(5, z13);
                    if (i24 != 0 || z10) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    icVar.a(6, z14);
                    if (!zG || ((i24 == 0 && z12 && i21 == 0) || z10)) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    icVar.a(7, z15);
                    if (z11 || z10) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    icVar.a(8, z16);
                    if (!zG || (!(z11 || (z12 && z23)) || z10)) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    i26 = 9;
                    icVar.a(9, z17);
                    icVar.a(10, z24);
                    if (i21 != 0 || z10) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    icVar.a(11, z18);
                    if (i21 != 0 || z10) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    icVar.a(12, z19);
                    ddVar2 = new dd(icVar.f9006a.o());
                    this.f14311e0 = ddVar2;
                    if (!ddVar2.equals(ddVar)) {
                        this.I.c(13, new en1(this, i26));
                    }
                    this.I.d();
                }
                dw1Var2 = dw1Var;
                zG = dw1Var2.p1().g();
                icVar = new ic();
                sparseBooleanArray = ddVar3.f7251a.f8123a;
                while (i25 < sparseBooleanArray.size()) {
                    ab.g gVar2 = icVar.f9006a;
                    iz.U(i25, sparseBooleanArray.size());
                    gVar2.j(sparseBooleanArray.keyAt(i25));
                }
                boolean z25 = !z10;
                icVar.a(4, z25);
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                icVar.a(5, z13);
                if (i24 != 0) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                icVar.a(6, z14);
                if (zG) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                icVar.a(7, z15);
                if (z11) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                icVar.a(8, z16);
                if (zG) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                i26 = 9;
                icVar.a(9, z17);
                icVar.a(10, z25);
                if (i21 != 0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                icVar.a(11, z18);
                if (i21 != 0) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                icVar.a(12, z19);
                ddVar2 = new dd(icVar.f9006a.o());
                this.f14311e0 = ddVar2;
                if (!ddVar2.equals(ddVar)) {
                    this.I.c(13, new en1(this, i26));
                }
                this.I.d();
            }
            z10 = zE1;
            ohVarP3 = dw1Var.p1();
            if (ohVarP3.g()) {
                i24 = 0;
                i23 = -1;
            } else {
                int iT4 = dw1Var.t1();
                dw1Var.zzl();
                dw1Var.m1();
                i22 = ohVarP3.i(iT4);
                i23 = -1;
                if (i22 != -1) {
                    i24 = i20;
                } else {
                    i24 = 0;
                }
            }
            ohVarP4 = dw1Var.p1();
            if (ohVarP4.g()) {
                z11 = false;
            } else {
                iT1 = dw1Var.t1();
                dw1Var.zzl();
                dw1Var.m1();
                if (ohVarP4.h(iT1, 0, false) != i23) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            ohVarP5 = dw1Var.p1();
            if (ohVarP5.g()) {
                z12 = false;
            } else {
                z12 = false;
            }
            ohVarP6 = dw1Var.p1();
            if (!ohVarP6.g()) {
                dw1Var2 = dw1Var;
                if (ohVarP6.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).f15662g) {
                }
                zG = dw1Var2.p1().g();
                icVar = new ic();
                sparseBooleanArray = ddVar3.f7251a.f8123a;
                while (i25 < sparseBooleanArray.size()) {
                    ab.g gVar3 = icVar.f9006a;
                    iz.U(i25, sparseBooleanArray.size());
                    gVar3.j(sparseBooleanArray.keyAt(i25));
                }
                boolean z26 = !z10;
                icVar.a(4, z26);
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                icVar.a(5, z13);
                if (i24 != 0) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                icVar.a(6, z14);
                if (zG) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                icVar.a(7, z15);
                if (z11) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                icVar.a(8, z16);
                if (zG) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                i26 = 9;
                icVar.a(9, z17);
                icVar.a(10, z26);
                if (i21 != 0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                icVar.a(11, z18);
                if (i21 != 0) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                icVar.a(12, z19);
                ddVar2 = new dd(icVar.f9006a.o());
                this.f14311e0 = ddVar2;
                if (!ddVar2.equals(ddVar)) {
                    this.I.c(13, new en1(this, i26));
                }
                this.I.d();
            }
            dw1Var2 = dw1Var;
            zG = dw1Var2.p1().g();
            icVar = new ic();
            sparseBooleanArray = ddVar3.f7251a.f8123a;
            while (i25 < sparseBooleanArray.size()) {
                ab.g gVar4 = icVar.f9006a;
                iz.U(i25, sparseBooleanArray.size());
                gVar4.j(sparseBooleanArray.keyAt(i25));
            }
            boolean z27 = !z10;
            icVar.a(4, z27);
            if (i21 != 0) {
                z13 = false;
            } else {
                z13 = false;
            }
            icVar.a(5, z13);
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = false;
            }
            icVar.a(6, z14);
            if (zG) {
                z15 = false;
            } else {
                z15 = false;
            }
            icVar.a(7, z15);
            if (z11) {
                z16 = false;
            } else {
                z16 = false;
            }
            icVar.a(8, z16);
            if (zG) {
                z17 = false;
            } else {
                z17 = false;
            }
            i26 = 9;
            icVar.a(9, z17);
            icVar.a(10, z27);
            if (i21 != 0) {
                z18 = false;
            } else {
                z18 = false;
            }
            icVar.a(11, z18);
            if (i21 != 0) {
                z19 = false;
            } else {
                z19 = false;
            }
            icVar.a(12, z19);
            ddVar2 = new dd(icVar.f9006a.o());
            this.f14311e0 = ddVar2;
            if (!ddVar2.equals(ddVar)) {
                this.I.c(13, new en1(this, i26));
            }
            this.I.d();
        }
        pair = new Pair(Boolean.FALSE, -1);
        i12 = 0;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (ohVar3.g()) {
                x4Var = ohVar3.b(ohVar3.o(tv1Var.f13340b.f14018a, this.J).f11311c, (zg) this.f14613a, 0L).f15657b;
            } else {
                x4Var = null;
            }
            this.f14323r0 = t6.C;
        } else {
            x4Var = null;
        }
        if (zBooleanValue) {
            h6VarA = this.f14323r0.a();
            list = tv1Var.j;
            while (i14 < list.size()) {
                d8Var = (d8) list.get(i14);
                i15 = i12;
                while (true) {
                    m7VarArr = d8Var.f7181a;
                    if (i15 < m7VarArr.length) {
                        m7VarArr[i15].a(h6VarA);
                        i15++;
                    }
                }
            }
            this.f14323r0 = new t6(h6VarA);
        } else {
            h6VarA = this.f14323r0.a();
            list = tv1Var.j;
            while (i14 < list.size()) {
                d8Var = (d8) list.get(i14);
                i15 = i12;
                while (true) {
                    m7VarArr = d8Var.f7181a;
                    if (i15 < m7VarArr.length) {
                        m7VarArr[i15].a(h6VarA);
                        i15++;
                    }
                }
            }
            this.f14323r0 = new t6(h6VarA);
        }
        ohVarP1 = p1();
        if (ohVarP1.g()) {
            t6Var2 = this.f14323r0;
        } else {
            x4 x4Var5 = ohVarP1.b(t1(), (zg) this.f14613a, 0L).f15657b;
            h6VarA2 = this.f14323r0.a();
            t6Var = x4Var5.f14426d;
            if (t6Var != null) {
                charSequence = t6Var.f13118a;
                if (charSequence != null) {
                    h6VarA2.f8549a = charSequence;
                }
                charSequence2 = t6Var.f13119b;
                if (charSequence2 != null) {
                    h6VarA2.f8550b = charSequence2;
                }
                charSequence3 = t6Var.f13120c;
                if (charSequence3 != null) {
                    h6VarA2.f8551c = charSequence3;
                }
                charSequence4 = t6Var.f13121d;
                if (charSequence4 != null) {
                    h6VarA2.f8552d = charSequence4;
                }
                charSequence5 = t6Var.f13122e;
                if (charSequence5 != null) {
                    h6VarA2.f8553e = charSequence5;
                }
                bArr = t6Var.f13123f;
                if (bArr != null) {
                    Integer num15 = t6Var.f13124g;
                    h6VarA2.f8554f = (byte[]) bArr.clone();
                    h6VarA2.f8555g = num15;
                }
                num = t6Var.f13125h;
                if (num != null) {
                    h6VarA2.f8556h = num;
                }
                num2 = t6Var.f13126i;
                if (num2 != null) {
                    h6VarA2.f8557i = num2;
                }
                num3 = t6Var.j;
                if (num3 != null) {
                    h6VarA2.j = num3;
                }
                bool = t6Var.f13127k;
                if (bool != null) {
                    h6VarA2.f8558k = bool;
                }
                num4 = t6Var.f13128l;
                if (num4 != null) {
                    h6VarA2.f8559l = num4;
                }
                num5 = t6Var.f13129m;
                if (num5 != null) {
                    h6VarA2.f8559l = num5;
                }
                num6 = t6Var.f13130n;
                if (num6 != null) {
                    h6VarA2.f8560m = num6;
                }
                num7 = t6Var.f13131o;
                if (num7 != null) {
                    h6VarA2.f8561n = num7;
                }
                num8 = t6Var.f13132p;
                if (num8 != null) {
                    h6VarA2.f8562o = num8;
                }
                num9 = t6Var.f13133q;
                if (num9 != null) {
                    h6VarA2.f8563p = num9;
                }
                num10 = t6Var.f13134r;
                if (num10 != null) {
                    h6VarA2.f8564q = num10;
                }
                charSequence6 = t6Var.f13135s;
                if (charSequence6 != null) {
                    h6VarA2.f8565r = charSequence6;
                }
                charSequence7 = t6Var.f13136t;
                if (charSequence7 != null) {
                    h6VarA2.f8566s = charSequence7;
                }
                charSequence8 = t6Var.f13137u;
                if (charSequence8 != null) {
                    h6VarA2.f8567t = charSequence8;
                }
                charSequence9 = t6Var.f13138v;
                if (charSequence9 != null) {
                    h6VarA2.f8568u = charSequence9;
                }
                num11 = t6Var.f13139w;
                if (num11 != null) {
                    h6VarA2.f8569v = num11;
                }
                num12 = t6Var.f13140x;
                if (num12 != null) {
                    h6VarA2.f8570w = num12;
                }
                charSequence10 = t6Var.f13141y;
                if (charSequence10 != null) {
                    h6VarA2.f8571x = charSequence10;
                }
                charSequence11 = t6Var.f13142z;
                if (charSequence11 != null) {
                    h6VarA2.f8572y = charSequence11;
                }
                num13 = t6Var.A;
                if (num13 != null) {
                    h6VarA2.f8573z = num13;
                }
                v61Var = t6Var.B;
                if (!v61Var.isEmpty()) {
                    h6VarA2.A = v61.n(v61Var);
                }
            }
            t6Var2 = new t6(h6VarA2);
        }
        zEquals = t6Var2.equals(this.f14313f0);
        this.f14313f0 = t6Var2;
        if (tv1Var2.f13349l != tv1Var.f13349l) {
            i16 = 1;
        } else {
            i16 = i12;
        }
        if (tv1Var2.f13343e != tv1Var.f13343e) {
            i17 = 1;
        } else {
            i17 = i12;
        }
        if (i17 == 0) {
            p6Var = this.T;
            ru0Var = this.S;
            iD1 = d1();
            if (iD1 != 2) {
                Q1();
                this.f14324s0.getClass();
                ru0Var.b(k1());
                zK1 = k1();
                if (p6Var.f11534b != zK1) {
                    p6Var.f11534b = zK1;
                }
            } else {
                Q1();
                this.f14324s0.getClass();
                ru0Var.b(k1());
                zK1 = k1();
                if (p6Var.f11534b != zK1) {
                    p6Var.f11534b = zK1;
                }
            }
        } else {
            p6Var = this.T;
            ru0Var = this.S;
            iD1 = d1();
            if (iD1 != 2) {
                Q1();
                this.f14324s0.getClass();
                ru0Var.b(k1());
                zK1 = k1();
                if (p6Var.f11534b != zK1) {
                    p6Var.f11534b = zK1;
                }
            } else {
                Q1();
                this.f14324s0.getClass();
                ru0Var.b(k1());
                zK1 = k1();
                if (p6Var.f11534b != zK1) {
                    p6Var.f11534b = zK1;
                }
            }
        }
        if (tv1Var2.f13345g != tv1Var.f13345g) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!zEquals2) {
            this.I.c(0, new su1(tv1Var, i4));
        }
        if (z2) {
            ogVar = new og();
            if (ohVar4.g()) {
                Object obj12 = tv1Var2.f13340b.f14018a;
                ohVar4.o(obj12, ogVar);
                int i38 = ogVar.f11311c;
                int iE3 = ohVar4.e(obj12);
                zg zgVar4 = (zg) this.f14613a;
                obj = ohVar4.b(i38, zgVar4, 0L).f15656a;
                x4Var2 = zgVar4.f15657b;
                obj2 = obj12;
                i27 = i38;
                i28 = iE3;
            } else {
                i27 = i11;
                i28 = i27;
                obj = null;
                x4Var2 = null;
                obj2 = null;
            }
            if (i30 == 0) {
                vz1Var = tv1Var2.f13340b;
                if (vz1Var.b()) {
                    jJ1 = ogVar.b(vz1Var.f14019b, vz1Var.f14020c);
                    jJ2 = J1(tv1Var2);
                } else {
                    if (vz1Var.f14022e != -1) {
                        jJ1 = J1(this.f14324s0);
                    } else {
                        jJ1 = ogVar.f11312d;
                    }
                    jJ2 = jJ1;
                }
            } else if (tv1Var2.f13340b.b()) {
                jJ1 = tv1Var2.f13356s;
                jJ2 = J1(tv1Var2);
            } else {
                jJ1 = tv1Var2.f13356s;
                jJ2 = jJ1;
            }
            String str3 = zr0.f15760a;
            vz1 vz1Var8 = tv1Var2.f13340b;
            we weVar3 = new we(obj, i27, x4Var2, obj2, i28, zr0.t(jJ1), zr0.t(jJ2), vz1Var8.f14019b, vz1Var8.f14020c);
            iT2 = t1();
            iU1 = U1();
            if (this.f14324s0.f13339a.g()) {
                tv1 tv1Var4 = this.f14324s0;
                Object obj13 = tv1Var4.f13340b.f14018a;
                tv1Var4.f13339a.o(obj13, this.J);
                int iE4 = this.f14324s0.f13339a.e(obj13);
                oh ohVar6 = this.f14324s0.f13339a;
                zg zgVar5 = (zg) this.f14613a;
                i29 = iE4;
                obj3 = ohVar6.b(iT2, zgVar5, 0L).f15656a;
                x4Var3 = zgVar5.f15657b;
                obj4 = obj13;
            } else {
                i29 = iU1;
                obj3 = null;
                x4Var3 = null;
                obj4 = null;
            }
            jT = zr0.t(j);
            if (this.f14324s0.f13340b.b()) {
                jT2 = zr0.t(J1(this.f14324s0));
            } else {
                jT2 = jT;
            }
            vz1 vz1Var9 = this.f14324s0.f13340b;
            we weVar4 = new we(obj3, iT2, x4Var3, obj4, i29, jT, jT2, vz1Var9.f14019b, vz1Var9.f14020c);
            zg0 zg0Var3 = this.I;
            ob obVar2 = new ob();
            obVar2.f11262a = i30;
            obVar2.f11263b = weVar3;
            obVar2.f11264c = weVar4;
            zg0Var3.c(11, obVar2);
        } else {
            i16 = i16;
            zEquals = zEquals;
        }
        if (zBooleanValue) {
            this.I.c(1, new en1(x4Var, iIntValue));
        }
        ku1Var = tv1Var2.f13344f;
        ku1Var2 = tv1Var.f13344f;
        if (ku1Var != ku1Var2) {
            zg0Var = this.I;
            final int i39 = 2;
            zg0Var.c(10, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj14) {
                    int i310 = i39;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj14;
                    switch (i310) {
                        case 0:
                            int i311 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzh();
                            break;
                        case 1:
                            int i312 = wu1.f14302x0;
                            tv1Var5.getClass();
                            feVar.zzl();
                            break;
                        default:
                            int i313 = wu1.f14302x0;
                            feVar.I(tv1Var5.f13344f);
                            break;
                    }
                }
            });
            if (ku1Var2 != null) {
                final int i310 = 0;
                zg0Var.c(10, new ve0() { // from class: com.google.android.gms.internal.ads.qu1
                    @Override // com.google.android.gms.internal.ads.ve0
                    /* JADX INFO: renamed from: zza */
                    public final /* synthetic */ void mo33zza(Object obj14) {
                        int i311 = i310;
                        tv1 tv1Var5 = tv1Var;
                        fe feVar = (fe) obj14;
                        switch (i311) {
                            case 0:
                                int i312 = wu1.f14302x0;
                                feVar.K(tv1Var5.f13344f);
                                break;
                            case 1:
                                int i313 = wu1.f14302x0;
                                feVar.G(tv1Var5.f13343e);
                                break;
                            default:
                                int i314 = wu1.f14302x0;
                                tb tbVar = tv1Var5.f13352o;
                                feVar.zzp();
                                break;
                        }
                    }
                });
            }
        }
        uVar = tv1Var2.f13347i;
        uVar2 = tv1Var.f13347i;
        if (uVar != uVar2) {
            q qVar2 = this.E;
            Object obj14 = uVar2.f13386e;
            qVar2.getClass();
            final int i311 = 0;
            this.I.c(2, new ve0() { // from class: com.google.android.gms.internal.ads.ru1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i312 = i311;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i312) {
                        case 0:
                            int i313 = wu1.f14302x0;
                            Object obj16 = tv1Var5.f13347i.f13385d;
                            feVar.zzd();
                            break;
                        default:
                            int i314 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzj();
                            break;
                    }
                }
            });
        }
        i18 = 8;
        if (!zEquals) {
            this.I.c(14, new en1(this.f14313f0, i18));
        }
        if (z8) {
            i19 = 0;
            this.I.c(3, new su1(tv1Var, 0, (byte) 0));
        } else {
            i19 = 0;
        }
        if (i17 == 0) {
            this.I.c(-1, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i312 = i19;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i312) {
                        case 0:
                            int i313 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzh();
                            break;
                        case 1:
                            int i314 = wu1.f14302x0;
                            tv1Var5.getClass();
                            feVar.zzl();
                            break;
                        default:
                            int i315 = wu1.f14302x0;
                            feVar.I(tv1Var5.f13344f);
                            break;
                    }
                }
            });
        } else {
            this.I.c(-1, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i312 = i19;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i312) {
                        case 0:
                            int i313 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzh();
                            break;
                        case 1:
                            int i314 = wu1.f14302x0;
                            tv1Var5.getClass();
                            feVar.zzl();
                            break;
                        default:
                            int i315 = wu1.f14302x0;
                            feVar.I(tv1Var5.f13344f);
                            break;
                    }
                }
            });
        }
        if (i17 != 0) {
            final int i312 = 1;
            this.I.c(4, new ve0() { // from class: com.google.android.gms.internal.ads.qu1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i313 = i312;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i313) {
                        case 0:
                            int i314 = wu1.f14302x0;
                            feVar.K(tv1Var5.f13344f);
                            break;
                        case 1:
                            int i315 = wu1.f14302x0;
                            feVar.G(tv1Var5.f13343e);
                            break;
                        default:
                            int i316 = wu1.f14302x0;
                            tb tbVar = tv1Var5.f13352o;
                            feVar.zzp();
                            break;
                    }
                }
            });
        }
        if (i16 == 0) {
            i20 = 1;
            this.I.c(5, new ve0() { // from class: com.google.android.gms.internal.ads.ru1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i313 = i20;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i313) {
                        case 0:
                            int i314 = wu1.f14302x0;
                            Object obj16 = tv1Var5.f13347i.f13385d;
                            feVar.zzd();
                            break;
                        default:
                            int i315 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzj();
                            break;
                    }
                }
            });
        } else {
            i20 = 1;
            this.I.c(5, new ve0() { // from class: com.google.android.gms.internal.ads.ru1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i313 = i20;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i313) {
                        case 0:
                            int i314 = wu1.f14302x0;
                            Object obj16 = tv1Var5.f13347i.f13385d;
                            feVar.zzd();
                            break;
                        default:
                            int i315 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzj();
                            break;
                    }
                }
            });
        }
        if (tv1Var2.f13351n != tv1Var.f13351n) {
            this.I.c(6, new su1(tv1Var, i20, (byte) 0));
        }
        if (tv1Var2.k() != tv1Var.k()) {
            this.I.c(7, new ve0() { // from class: com.google.android.gms.internal.ads.tu1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i313 = i20;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i313) {
                        case 0:
                            int i314 = wu1.f14302x0;
                            boolean z28 = tv1Var5.f13349l;
                            feVar.zzh();
                            break;
                        case 1:
                            int i315 = wu1.f14302x0;
                            tv1Var5.getClass();
                            feVar.zzl();
                            break;
                        default:
                            int i316 = wu1.f14302x0;
                            feVar.I(tv1Var5.f13344f);
                            break;
                    }
                }
            });
        }
        if (!tv1Var2.f13352o.equals(tv1Var.f13352o)) {
            final int i313 = 2;
            this.I.c(12, new ve0() { // from class: com.google.android.gms.internal.ads.qu1
                @Override // com.google.android.gms.internal.ads.ve0
                /* JADX INFO: renamed from: zza */
                public final /* synthetic */ void mo33zza(Object obj15) {
                    int i314 = i313;
                    tv1 tv1Var5 = tv1Var;
                    fe feVar = (fe) obj15;
                    switch (i314) {
                        case 0:
                            int i315 = wu1.f14302x0;
                            feVar.K(tv1Var5.f13344f);
                            break;
                        case 1:
                            int i316 = wu1.f14302x0;
                            feVar.G(tv1Var5.f13343e);
                            break;
                        default:
                            int i317 = wu1.f14302x0;
                            tb tbVar = tv1Var5.f13352o;
                            feVar.zzp();
                            break;
                    }
                }
            });
        }
        ddVar = this.f14311e0;
        dw1Var = this.f14312f;
        dd ddVar4 = this.f14306c;
        String str4 = zr0.f15760a;
        zE1 = dw1Var.E1();
        ohVarP2 = dw1Var.p1();
        if (!ohVarP2.g()) {
            z10 = zE1;
            if (ohVarP2.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).f15661f) {
            }
            ohVarP3 = dw1Var.p1();
            if (ohVarP3.g()) {
                i24 = 0;
                i23 = -1;
            } else {
                int iT5 = dw1Var.t1();
                dw1Var.zzl();
                dw1Var.m1();
                i22 = ohVarP3.i(iT5);
                i23 = -1;
                if (i22 != -1) {
                    i24 = i20;
                } else {
                    i24 = 0;
                }
            }
            ohVarP4 = dw1Var.p1();
            if (ohVarP4.g()) {
                z11 = false;
            } else {
                iT1 = dw1Var.t1();
                dw1Var.zzl();
                dw1Var.m1();
                if (ohVarP4.h(iT1, 0, false) != i23) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            ohVarP5 = dw1Var.p1();
            if (ohVarP5.g()) {
                z12 = false;
            } else {
                z12 = false;
            }
            ohVarP6 = dw1Var.p1();
            if (!ohVarP6.g()) {
                dw1Var2 = dw1Var;
                if (ohVarP6.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).f15662g) {
                }
                zG = dw1Var2.p1().g();
                icVar = new ic();
                sparseBooleanArray = ddVar4.f7251a.f8123a;
                while (i25 < sparseBooleanArray.size()) {
                    ab.g gVar5 = icVar.f9006a;
                    iz.U(i25, sparseBooleanArray.size());
                    gVar5.j(sparseBooleanArray.keyAt(i25));
                }
                boolean z28 = !z10;
                icVar.a(4, z28);
                if (i21 != 0) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                icVar.a(5, z13);
                if (i24 != 0) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                icVar.a(6, z14);
                if (zG) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                icVar.a(7, z15);
                if (z11) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                icVar.a(8, z16);
                if (zG) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                i26 = 9;
                icVar.a(9, z17);
                icVar.a(10, z28);
                if (i21 != 0) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                icVar.a(11, z18);
                if (i21 != 0) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                icVar.a(12, z19);
                ddVar2 = new dd(icVar.f9006a.o());
                this.f14311e0 = ddVar2;
                if (!ddVar2.equals(ddVar)) {
                    this.I.c(13, new en1(this, i26));
                }
                this.I.d();
            }
            dw1Var2 = dw1Var;
            zG = dw1Var2.p1().g();
            icVar = new ic();
            sparseBooleanArray = ddVar4.f7251a.f8123a;
            while (i25 < sparseBooleanArray.size()) {
                ab.g gVar6 = icVar.f9006a;
                iz.U(i25, sparseBooleanArray.size());
                gVar6.j(sparseBooleanArray.keyAt(i25));
            }
            boolean z29 = !z10;
            icVar.a(4, z29);
            if (i21 != 0) {
                z13 = false;
            } else {
                z13 = false;
            }
            icVar.a(5, z13);
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = false;
            }
            icVar.a(6, z14);
            if (zG) {
                z15 = false;
            } else {
                z15 = false;
            }
            icVar.a(7, z15);
            if (z11) {
                z16 = false;
            } else {
                z16 = false;
            }
            icVar.a(8, z16);
            if (zG) {
                z17 = false;
            } else {
                z17 = false;
            }
            i26 = 9;
            icVar.a(9, z17);
            icVar.a(10, z29);
            if (i21 != 0) {
                z18 = false;
            } else {
                z18 = false;
            }
            icVar.a(11, z18);
            if (i21 != 0) {
                z19 = false;
            } else {
                z19 = false;
            }
            icVar.a(12, z19);
            ddVar2 = new dd(icVar.f9006a.o());
            this.f14311e0 = ddVar2;
            if (!ddVar2.equals(ddVar)) {
                this.I.c(13, new en1(this, i26));
            }
            this.I.d();
        }
        z10 = zE1;
        ohVarP3 = dw1Var.p1();
        if (ohVarP3.g()) {
            i24 = 0;
            i23 = -1;
        } else {
            int iT6 = dw1Var.t1();
            dw1Var.zzl();
            dw1Var.m1();
            i22 = ohVarP3.i(iT6);
            i23 = -1;
            if (i22 != -1) {
                i24 = i20;
            } else {
                i24 = 0;
            }
        }
        ohVarP4 = dw1Var.p1();
        if (ohVarP4.g()) {
            z11 = false;
        } else {
            iT1 = dw1Var.t1();
            dw1Var.zzl();
            dw1Var.m1();
            if (ohVarP4.h(iT1, 0, false) != i23) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        ohVarP5 = dw1Var.p1();
        if (ohVarP5.g()) {
            z12 = false;
        } else {
            z12 = false;
        }
        ohVarP6 = dw1Var.p1();
        if (!ohVarP6.g()) {
            dw1Var2 = dw1Var;
            if (ohVarP6.b(dw1Var.t1(), (zg) dw1Var.f14613a, 0L).f15662g) {
            }
            zG = dw1Var2.p1().g();
            icVar = new ic();
            sparseBooleanArray = ddVar4.f7251a.f8123a;
            while (i25 < sparseBooleanArray.size()) {
                ab.g gVar7 = icVar.f9006a;
                iz.U(i25, sparseBooleanArray.size());
                gVar7.j(sparseBooleanArray.keyAt(i25));
            }
            boolean z210 = !z10;
            icVar.a(4, z210);
            if (i21 != 0) {
                z13 = false;
            } else {
                z13 = false;
            }
            icVar.a(5, z13);
            if (i24 != 0) {
                z14 = false;
            } else {
                z14 = false;
            }
            icVar.a(6, z14);
            if (zG) {
                z15 = false;
            } else {
                z15 = false;
            }
            icVar.a(7, z15);
            if (z11) {
                z16 = false;
            } else {
                z16 = false;
            }
            icVar.a(8, z16);
            if (zG) {
                z17 = false;
            } else {
                z17 = false;
            }
            i26 = 9;
            icVar.a(9, z17);
            icVar.a(10, z210);
            if (i21 != 0) {
                z18 = false;
            } else {
                z18 = false;
            }
            icVar.a(11, z18);
            if (i21 != 0) {
                z19 = false;
            } else {
                z19 = false;
            }
            icVar.a(12, z19);
            ddVar2 = new dd(icVar.f9006a.o());
            this.f14311e0 = ddVar2;
            if (!ddVar2.equals(ddVar)) {
                this.I.c(13, new en1(this, i26));
            }
            this.I.d();
        }
        dw1Var2 = dw1Var;
        zG = dw1Var2.p1().g();
        icVar = new ic();
        sparseBooleanArray = ddVar4.f7251a.f8123a;
        while (i25 < sparseBooleanArray.size()) {
            ab.g gVar8 = icVar.f9006a;
            iz.U(i25, sparseBooleanArray.size());
            gVar8.j(sparseBooleanArray.keyAt(i25));
        }
        boolean z211 = !z10;
        icVar.a(4, z211);
        if (i21 != 0) {
            z13 = false;
        } else {
            z13 = false;
        }
        icVar.a(5, z13);
        if (i24 != 0) {
            z14 = false;
        } else {
            z14 = false;
        }
        icVar.a(6, z14);
        if (zG) {
            z15 = false;
        } else {
            z15 = false;
        }
        icVar.a(7, z15);
        if (z11) {
            z16 = false;
        } else {
            z16 = false;
        }
        icVar.a(8, z16);
        if (zG) {
            z17 = false;
        } else {
            z17 = false;
        }
        i26 = 9;
        icVar.a(9, z17);
        icVar.a(10, z211);
        if (i21 != 0) {
            z18 = false;
        } else {
            z18 = false;
        }
        icVar.a(11, z18);
        if (i21 != 0) {
            z19 = false;
        } else {
            z19 = false;
        }
        icVar.a(12, z19);
        ddVar2 = new dd(icVar.f9006a.o());
        this.f14311e0 = ddVar2;
        if (!ddVar2.equals(ddVar)) {
            this.I.c(13, new en1(this, i26));
        }
        this.I.d();
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void J(int i4, long j) {
        Q1();
        if (i4 == -1) {
            return;
        }
        iz.l(i4 >= 0);
        oh ohVar = this.f14324s0.f13339a;
        if (ohVar.g() || i4 < ohVar.a()) {
            jw1 jw1Var = this.M;
            if (!jw1Var.f9525i) {
                fw1 fw1VarI = jw1Var.i();
                jw1Var.f9525i = true;
                jw1Var.h(fw1VarI, -1, new en1(24, (byte) 0));
            }
            this.f14303a0++;
            if (Z1()) {
                yv0.A("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                v9 v9Var = new v9(this.f14324s0);
                v9Var.b(1);
                wu1 wu1Var = (wu1) this.G.f13270b;
                wu1Var.F.g(new yo0(11, wu1Var, v9Var));
                return;
            }
            tv1 tv1VarD = this.f14324s0;
            int i10 = tv1VarD.f13343e;
            if (i10 == 3 || (i10 == 4 && !ohVar.g())) {
                tv1VarD = this.f14324s0.d(2);
            }
            int iT1 = t1();
            tv1 tv1VarK1 = K1(tv1VarD, ohVar, N1(ohVar, i4, j));
            long jU = zr0.u(j);
            dv1 dv1Var = this.H;
            dv1Var.getClass();
            dv1Var.C.c(3, new cv1(ohVar, i4, jU)).a();
            I1(tv1VarK1, 0, true, 1, H1(tv1VarK1), iT1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    public final tv1 K1(tv1 tv1Var, oh ohVar, Pair pair) {
        boolean z2;
        List list;
        iz.l(ohVar.g() || pair != null);
        oh ohVar2 = tv1Var.f13339a;
        long jG1 = G1(tv1Var);
        tv1 tv1VarC = tv1Var.c(ohVar);
        if (ohVar.g()) {
            vz1 vz1Var = tv1.f13338v;
            long jU = zr0.u(this.f14326u0);
            tv1 tv1VarG = tv1VarC.b(vz1Var, jU, jU, jU, 0L, SystemClock.elapsedRealtime(), z02.f15507d, this.f14304b, r71.f12346e).g(vz1Var);
            tv1VarG.f13354q = tv1VarG.f13356s;
            return tv1VarG;
        }
        vz1 vz1Var2 = tv1VarC.f13340b;
        Object obj = vz1Var2.f14018a;
        String str = zr0.f15760a;
        boolean zEquals = obj.equals(pair.first);
        vz1 vz1Var3 = !zEquals ? new vz1(pair.first, -1L) : vz1Var2;
        long jLongValue = ((Long) pair.second).longValue();
        long jU2 = zr0.u(jG1);
        if (ohVar2.g()) {
            z2 = true;
        } else {
            og ogVar = this.J;
            ohVar2.o(obj, ogVar);
            if (zEquals && jU2 - jLongValue == 1) {
                og ogVarO = ohVar2.o(obj, ogVar);
                z2 = true;
                if (jU2 == ogVarO.f11312d) {
                    jU2--;
                }
            } else {
                z2 = true;
            }
        }
        if (!zEquals || jLongValue < jU2) {
            iz.N(vz1Var3.b() ^ z2);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            z02 z02Var = !zEquals ? z02.f15507d : tv1VarC.f13346h;
            u uVar = !zEquals ? this.f14304b : tv1VarC.f13347i;
            if (zEquals) {
                list = tv1VarC.j;
            } else {
                s61 s61Var = v61.f13811b;
                list = r71.f12346e;
            }
            vz1 vz1Var4 = vz1Var3;
            tv1 tv1VarG2 = tv1VarC.b(vz1Var4, jLongValue, jLongValue, jLongValue, 0L, jElapsedRealtime, z02Var, uVar, list).g(vz1Var4);
            tv1VarG2.f13354q = jLongValue;
            return tv1VarG2;
        }
        if (jLongValue != jU2) {
            iz.N(vz1Var3.b() ^ z2);
            long jMax = Math.max(0L, tv1VarC.f13355r - (jLongValue - jU2));
            long j = tv1VarC.f13354q;
            if (tv1VarC.f13348k.equals(vz1Var2)) {
                j = jLongValue + jMax;
            }
            tv1 tv1VarB = tv1VarC.b(vz1Var3, jLongValue, jLongValue, jLongValue, jMax, SystemClock.elapsedRealtime(), tv1VarC.f13346h, tv1VarC.f13347i, tv1VarC.j);
            tv1VarB.f13354q = j;
            return tv1VarB;
        }
        int iE = ohVar.e(tv1VarC.f13348k.f14018a);
        if (iE != -1) {
            og ogVar2 = this.J;
            if (ohVar.d(iE, ogVar2, false).f11311c == ohVar.o(vz1Var3.f14018a, ogVar2).f11311c) {
                return tv1VarC;
            }
        }
        Object obj2 = vz1Var3.f14018a;
        og ogVar3 = this.J;
        ohVar.o(obj2, ogVar3);
        long jB = vz1Var3.b() ? ogVar3.b(vz1Var3.f14019b, vz1Var3.f14020c) : ogVar3.f11312d;
        vz1 vz1Var5 = vz1Var3;
        tv1 tv1VarG3 = tv1VarC.b(vz1Var5, tv1VarC.f13356s, tv1VarC.f13356s, tv1VarC.f13342d, jB - tv1VarC.f13356s, SystemClock.elapsedRealtime(), tv1VarC.f13346h, tv1VarC.f13347i, tv1VarC.j).g(vz1Var5);
        tv1VarG3.f13354q = jB;
        return tv1VarG3;
    }

    public final Pair N1(oh ohVar, int i4, long j) {
        if (ohVar.g()) {
            this.f14325t0 = i4;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f14326u0 = j;
            return null;
        }
        if (i4 == -1 || i4 >= ohVar.a()) {
            i4 = ohVar.k(false);
            ohVar.b(i4, (zg) this.f14613a, 0L).getClass();
            j = zr0.t(0L);
        }
        return ohVar.m((zg) this.f14613a, this.J, i4, zr0.u(j));
    }

    public final void O1(Surface surface) {
        Object obj = this.g0;
        boolean z2 = false;
        boolean zC = true;
        if (obj != null && obj != surface) {
            z2 = true;
        }
        long j = z2 ? this.U : -9223372036854775807L;
        dv1 dv1Var = this.H;
        if (!dv1Var.f7421e0 && dv1Var.E.getThread().isAlive()) {
            dc0 dc0Var = new dc0();
            dv1Var.C.c(30, new Pair(surface, dc0Var)).a();
            if (j != -9223372036854775807L) {
                zC = dc0Var.c(j);
            }
        }
        if (z2) {
            Object obj2 = this.g0;
            Surface surface2 = this.h0;
            if (obj2 == surface2) {
                surface2.release();
                this.h0 = null;
            }
        }
        this.g0 = surface;
        if (zC) {
            return;
        }
        E1(ku1.a(new bb.m("Detaching surface timed out.", 7), 1003));
    }

    public final void P1(int i4, int i10) {
        jn0 jn0Var = this.f14315j0;
        if (i4 == jn0Var.f9446a && i10 == jn0Var.f9447b) {
            return;
        }
        this.f14315j0 = new jn0(i4, i10);
        en1 en1Var = new en1(i4, i10);
        zg0 zg0Var = this.I;
        zg0Var.c(24, en1Var);
        zg0Var.d();
        R1(2, new jn0(i4, i10), 14);
    }

    public final void Q1() {
        this.f14308d.b();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.N;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = zr0.f15760a;
            Locale locale = Locale.US;
            String strJ = l.c.j("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.f14319n0) {
                throw new IllegalStateException(strJ);
            }
            yv0.E("ExoPlayerImpl", strJ, this.f14320o0 ? null : new IllegalStateException());
            this.f14320o0 = true;
        }
    }

    public final void R1(int i4, Object obj, int i10) {
        dv1 dv1Var;
        yy1[] yy1VarArr = this.C;
        int length = yy1VarArr.length;
        int i11 = 0;
        while (true) {
            dv1Var = this.H;
            if (i11 >= 2) {
                break;
            }
            yy1 yy1Var = yy1VarArr[i11];
            if (i4 == -1 || yy1Var.f15441b == i4) {
                F1(this.f14324s0);
                oh ohVar = this.f14324s0.f13339a;
                wv1 wv1Var = new wv1(dv1Var, yy1Var, dv1Var.E);
                iz.N(!wv1Var.f14337f);
                wv1Var.f14334c = i10;
                iz.N(!wv1Var.f14337f);
                wv1Var.f14335d = obj;
                wv1Var.a();
            }
            i11++;
        }
        yy1[] yy1VarArr2 = this.D;
        int length2 = yy1VarArr2.length;
        for (int i12 = 0; i12 < 2; i12++) {
            yy1 yy1Var2 = yy1VarArr2[i12];
            if (yy1Var2 != null && (i4 == -1 || yy1Var2.f15441b == i4)) {
                F1(this.f14324s0);
                oh ohVar2 = this.f14324s0.f13339a;
                wv1 wv1Var2 = new wv1(dv1Var, yy1Var2, dv1Var.E);
                iz.N(!wv1Var2.f14337f);
                wv1Var2.f14334c = i10;
                iz.N(!wv1Var2.f14337f);
                wv1Var2.f14335d = obj;
                wv1Var2.a();
            }
        }
    }

    public final void S1(boolean z2) {
        Q1();
        tv1 tv1VarI = this.f14324s0;
        int i4 = tv1VarI.f13351n;
        int i10 = 0;
        if (i4 == 1) {
            if (z2) {
                i4 = 1;
            } else {
                i4 = 1;
                i10 = 1;
            }
        }
        if (tv1VarI.f13349l == z2 && i4 == i10 && tv1VarI.f13350m == 1) {
            return;
        }
        this.f14303a0++;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (tv1VarI.f13353p) {
            tv1VarI = tv1VarI.i(jElapsedRealtime);
        }
        tv1 tv1VarH = tv1VarI.h(1, i10, z2);
        int i11 = (i10 << 4) | 1;
        Handler handler = this.H.C.f6314a;
        xp0 xp0VarI = aq0.i();
        xp0VarI.f14615a = handler.obtainMessage(1, z2 ? 1 : 0, i11);
        xp0VarI.a();
        I1(tv1VarH, 0, false, 5, -9223372036854775807L, -1);
    }

    public final void T1() {
        Q1();
        E1(null);
        r71 r71Var = r71.f12346e;
        long j = this.f14324s0.f13356s;
        new b60(r71Var);
    }

    public final int U1() {
        Q1();
        if (!this.f14324s0.f13339a.g()) {
            tv1 tv1Var = this.f14324s0;
            return tv1Var.f13339a.e(tv1Var.f13340b.f14018a);
        }
        int i4 = this.f14325t0;
        if (i4 == -1) {
            return 0;
        }
        return i4;
    }

    public final long V1() {
        Q1();
        if (!Z1()) {
            oh ohVarP1 = p1();
            if (ohVarP1.g()) {
                return -9223372036854775807L;
            }
            return zr0.t(ohVarP1.b(t1(), (zg) this.f14613a, 0L).j);
        }
        tv1 tv1Var = this.f14324s0;
        vz1 vz1Var = tv1Var.f13340b;
        oh ohVar = tv1Var.f13339a;
        Object obj = vz1Var.f14018a;
        og ogVar = this.J;
        ohVar.o(obj, ogVar);
        return zr0.t(ogVar.b(vz1Var.f14019b, vz1Var.f14020c));
    }

    public final long W1() {
        Q1();
        return zr0.t(H1(this.f14324s0));
    }

    public final long X1() {
        Q1();
        if (Z1()) {
            tv1 tv1Var = this.f14324s0;
            return tv1Var.f13348k.equals(tv1Var.f13340b) ? zr0.t(this.f14324s0.f13354q) : V1();
        }
        Q1();
        if (this.f14324s0.f13339a.g()) {
            return this.f14326u0;
        }
        tv1 tv1Var2 = this.f14324s0;
        long j = 0;
        if (tv1Var2.f13348k.f14021d != tv1Var2.f13340b.f14021d) {
            return zr0.t(tv1Var2.f13339a.b(t1(), (zg) this.f14613a, 0L).j);
        }
        long j10 = tv1Var2.f13354q;
        if (this.f14324s0.f13348k.b()) {
            tv1 tv1Var3 = this.f14324s0;
            tv1Var3.f13339a.o(tv1Var3.f13348k.f14018a, this.J).f11314f.a(this.f14324s0.f13348k.f14019b).getClass();
        } else {
            j = j10;
        }
        tv1 tv1Var4 = this.f14324s0;
        tv1Var4.f13339a.o(tv1Var4.f13348k.f14018a, this.J);
        return zr0.t(j);
    }

    public final long Y1() {
        Q1();
        return zr0.t(this.f14324s0.f13355r);
    }

    public final boolean Z1() {
        Q1();
        return this.f14324s0.f13340b.b();
    }

    public final int a2() {
        Q1();
        if (Z1()) {
            return this.f14324s0.f13340b.f14020c;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final int b0() {
        Q1();
        if (Z1()) {
            return this.f14324s0.f13340b.f14019b;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final int d1() {
        Q1();
        return this.f14324s0.f13343e;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final int f1() {
        Q1();
        return this.f14324s0.f13351n;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final boolean k1() {
        Q1();
        return this.f14324s0.f13349l;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void m1() {
        Q1();
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final oh p1() {
        Q1();
        return this.f14324s0.f13339a;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final int t1() {
        Q1();
        int iF1 = F1(this.f14324s0);
        if (iF1 == -1) {
            return 0;
        }
        return iF1;
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void zzl() {
        Q1();
    }
}
