package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dv1 implements Handler.Callback, tz1, uv1, i1 {
    public static final long A0 = zr0.t(10000);
    public final aq0 C;
    public final wc D;
    public final Looper E;
    public final zg F;
    public final og G;
    public final long H;
    public final zn0 I;
    public final ArrayList J;
    public final bc1 K;
    public final tk0 L;
    public final lv1 M;
    public final uk0 N;
    public final long O;
    public final qw1 P;
    public final boolean Q;
    public final jw1 R;
    public final aq0 S;
    public final boolean T;
    public final zv U;
    public boolean V;
    public cw1 W;
    public bw1 X;
    public boolean Y;
    public boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aw1[] f7412a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public cv1 f7413a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yy1[] f7414b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f7415b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f7416c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public tv1 f7417c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f7418d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public v9 f7419d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f7420e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f7421e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fv1 f7422f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f7423f0;
    public boolean g0;
    public boolean h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f7424i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f7425j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f7426k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f7427l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f7428m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f7429n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public cv1 f7430o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f7431p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public long f7432q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f7433r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f7434s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public ku1 f7435t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public long f7436u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public mu1 f7437v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public long f7438w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f7439x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public float f7440y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final gu1 f7441z0;

    public dv1(Context context, yy1[] yy1VarArr, yy1[] yy1VarArr2, q qVar, u uVar, fv1 fv1Var, a0 a0Var, jw1 jw1Var, cw1 cw1Var, gu1 gu1Var, long j, boolean z2, Looper looper, bc1 bc1Var, tk0 tk0Var, qw1 qw1Var, boolean z8) {
        Looper looper2;
        mu1 mu1Var = mu1.f10692a;
        this.f7438w0 = -9223372036854775807L;
        this.L = tk0Var;
        this.f7418d = qVar;
        this.f7420e = uVar;
        this.f7422f = fv1Var;
        boolean z10 = false;
        this.f7426k0 = 0;
        this.f7427l0 = false;
        this.W = cw1Var;
        this.f7441z0 = gu1Var;
        this.O = j;
        this.f7423f0 = false;
        this.Q = z2;
        this.K = bc1Var;
        this.P = qw1Var;
        this.f7437v0 = mu1Var;
        this.R = jw1Var;
        this.f7440y0 = 1.0f;
        this.X = bw1.f6686b;
        this.V = z8;
        this.f7436u0 = -9223372036854775807L;
        this.f7424i0 = -9223372036854775807L;
        this.H = fv1Var.zzf();
        zf zfVar = oh.f11325a;
        tv1 tv1VarA = tv1.a(uVar);
        this.f7417c0 = tv1VarA;
        this.f7419d0 = new v9(tv1VarA);
        int length = yy1VarArr.length;
        this.f7414b = new yy1[2];
        this.f7416c = new boolean[2];
        qVar.getClass();
        this.f7412a = new aw1[2];
        boolean z11 = false;
        for (int i4 = 0; i4 < 2; i4++) {
            yy1 yy1Var = yy1VarArr[i4];
            yy1Var.f15447e = i4;
            yy1Var.f15449f = qw1Var;
            yy1Var.C = bc1Var;
            yy1[] yy1VarArr3 = this.f7414b;
            yy1Var.getClass();
            yy1VarArr3[i4] = yy1Var;
            yy1 yy1Var2 = this.f7414b[i4];
            synchronized (yy1Var2.f15439a) {
                yy1Var2.O = qVar;
            }
            yy1 yy1Var3 = yy1VarArr2[i4];
            if (yy1Var3 != null) {
                yy1Var3.f15447e = i4;
                yy1Var3.f15449f = qw1Var;
                yy1Var3.C = bc1Var;
                z11 = true;
            }
            this.f7412a[i4] = new aw1(yy1VarArr[i4], yy1Var3, i4);
        }
        this.T = z11;
        this.I = new zn0(this);
        this.J = new ArrayList();
        this.F = new zg();
        this.G = new og();
        iz.N(qVar.f11805a == null);
        qVar.f11805a = this;
        qVar.f11806b = a0Var;
        qVar.f11809e = qVar.f11808d;
        this.f7434s0 = true;
        aq0 aq0VarR = bc1Var.r(looper, null);
        this.S = aq0VarR;
        this.M = new lv1(jw1Var, aq0VarR, new ps0(this, 11));
        this.N = new uk0(this, jw1Var, aq0VarR, qw1Var, a0Var);
        wc wcVar = new wc();
        wcVar.f14160b = new Object();
        wcVar.f14161c = null;
        wcVar.f14162d = null;
        wcVar.f14159a = 0;
        this.D = wcVar;
        synchronized (wcVar.f14160b) {
            try {
                if (((Looper) wcVar.f14161c) == null) {
                    if (wcVar.f14159a == 0 && ((HandlerThread) wcVar.f14162d) == null) {
                        z10 = true;
                    }
                    iz.N(z10);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    wcVar.f14162d = handlerThread;
                    handlerThread.start();
                    wcVar.f14161c = ((HandlerThread) wcVar.f14162d).getLooper();
                }
                wcVar.f14159a++;
                looper2 = (Looper) wcVar.f14161c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.E = looper2;
        aq0 aq0VarR2 = bc1Var.r(looper2, this);
        this.C = aq0VarR2;
        this.U = new zv(context, looper2, this);
        aq0VarR2.c(35, new i1() { // from class: com.google.android.gms.internal.ads.yu1
            @Override // com.google.android.gms.internal.ads.i1
            public final /* synthetic */ void a(long j10, long j11, jy1 jy1Var, MediaFormat mediaFormat) {
                this.f15392a.a(j10, j11, jy1Var, mediaFormat);
            }
        }).a();
        aq0VarR2.c(39, new zu1()).a();
    }

    public static Pair B(oh ohVar, cv1 cv1Var, int i4, boolean z2, zg zgVar, og ogVar) {
        oh ohVar2 = cv1Var.f7015a;
        if (ohVar.g()) {
            return null;
        }
        oh ohVar3 = true == ohVar2.g() ? ohVar : ohVar2;
        try {
            Pair pairM = ohVar3.m(zgVar, ogVar, cv1Var.f7016b, cv1Var.f7017c);
            if (!ohVar.equals(ohVar3)) {
                if (ohVar.e(pairM.first) == -1) {
                    int iZ = Z(zgVar, ogVar, i4, z2, pairM.first, ohVar3, ohVar);
                    if (iZ != -1) {
                        return ohVar.m(zgVar, ogVar, iZ, -9223372036854775807L);
                    }
                    return null;
                }
                if (ohVar3.o(pairM.first, ogVar).f11313e && ohVar3.b(ogVar.f11311c, zgVar, 0L).f15665k == ohVar3.e(pairM.first)) {
                    return ohVar.m(zgVar, ogVar, ohVar.o(pairM.first, ogVar).f11311c, cv1Var.f7017c);
                }
            }
            return pairM;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static final boolean C(jv1 jv1Var) {
        if (jv1Var != null) {
            try {
                oz1 oz1Var = jv1Var.f9499a;
                if (jv1Var.f9503e) {
                    s02[] s02VarArr = jv1Var.f9501c;
                    for (int i4 = 0; i4 < 2; i4++) {
                        s02 s02Var = s02VarArr[i4];
                        if (s02Var != null) {
                            s02Var.zzd();
                        }
                    }
                } else {
                    oz1Var.zzm();
                }
                if ((!jv1Var.f9503e ? 0L : oz1Var.zzc()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static final void D(jv1 jv1Var) {
        for (int i4 = 0; i4 < 2; i4++) {
            jv1Var.f9506h[i4] = true;
        }
    }

    public static int Z(zg zgVar, og ogVar, int i4, boolean z2, Object obj, oh ohVar, oh ohVar2) {
        oh ohVar3 = ohVar;
        Object obj2 = ohVar3.b(ohVar3.o(obj, ogVar).f11311c, zgVar, 0L).f15656a;
        for (int i10 = 0; i10 < ohVar2.a(); i10++) {
            if (ohVar2.b(i10, zgVar, 0L).f15656a.equals(obj2)) {
                return i10;
            }
        }
        int iE = ohVar3.e(obj);
        int iC = ohVar3.c();
        int iE2 = -1;
        int i11 = 0;
        while (i11 < iC && iE2 == -1) {
            oh ohVar4 = ohVar3;
            int iL = ohVar4.l(iE, ogVar, zgVar, i4, z2);
            if (iL == -1) {
                iE2 = -1;
                break;
            }
            iE2 = ohVar2.e(ohVar4.f(iL));
            i11++;
            ohVar3 = ohVar4;
            iE = iL;
        }
        if (iE2 == -1) {
            return -1;
        }
        return ohVar2.d(iE2, ogVar, false).f11311c;
    }

    public final void A(boolean z2, boolean z8) {
        this.h0 = z2;
        long jElapsedRealtime = -9223372036854775807L;
        if (z2 && !z8) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f7424i0 = jElapsedRealtime;
    }

    public final void E(oh ohVar, oh ohVar2) {
        if (ohVar.g() && ohVar2.g()) {
            return;
        }
        ArrayList arrayList = this.J;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            throw new ClassCastException();
        }
    }

    public final void F() {
        for (int i4 = 0; i4 < 2; i4++) {
            aw1[] aw1VarArr = this.f7412a;
            int iO = aw1VarArr[i4].o();
            aw1 aw1Var = aw1VarArr[i4];
            yy1 yy1Var = aw1Var.f6354a;
            yy1 yy1Var2 = aw1Var.f6356c;
            zn0 zn0Var = this.I;
            aw1Var.h(yy1Var, zn0Var);
            if (yy1Var2 != null) {
                int i10 = aw1Var.f6357d;
                boolean z2 = true;
                if (i10 != 5 && i10 != 1 && i10 != 3) {
                    z2 = false;
                }
                aw1Var.h(yy1Var2, zn0Var);
                aw1Var.i(false);
                if (z2) {
                    yy1 yy1Var3 = aw1Var.f6354a;
                    yy1Var2.getClass();
                    yy1Var2.b(17, yy1Var3);
                }
            }
            aw1Var.f6357d = 0;
            n(i4, false);
            this.f7429n0 -= iO;
        }
        this.f7438w0 = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0041 A[Catch: RuntimeException -> 0x003f, TryCatch #1 {RuntimeException -> 0x003f, blocks: (B:26:0x003c, B:31:0x0045, B:29:0x0041, B:33:0x004a), top: B:45:0x003c }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0049  */
    /* JADX WARN: Code duplicated, block: B:45:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void G() {
        boolean z2;
        yy1 yy1Var;
        if (!this.T || !z()) {
            return;
        }
        int i4 = 0;
        while (true) {
            int i10 = 2;
            if (i4 >= 2) {
                this.f7438w0 = -9223372036854775807L;
                return;
            }
            aw1 aw1Var = this.f7412a[i4];
            int iO = aw1Var.o();
            zn0 zn0Var = this.I;
            if (aw1Var.n()) {
                int i11 = aw1Var.f6357d;
                int i12 = 1;
                try {
                    if (i11 != 5) {
                        if (i11 != 2) {
                            i10 = i11;
                            z2 = false;
                        }
                        if (i10 != 5 && i10 != 3) {
                            i12 = 0;
                        }
                        if (z2) {
                            try {
                                yy1Var = aw1Var.f6354a;
                            } catch (RuntimeException e10) {
                                yv0.I("RendererHolder", "Disable prewarming failed.", e10);
                            }
                        } else {
                            yy1Var = aw1Var.f6356c;
                            if (yy1Var == null) {
                                throw null;
                            }
                        }
                        aw1Var.h(yy1Var, zn0Var);
                        aw1Var.i(z2);
                        aw1Var.f6357d = i12;
                    } else {
                        i10 = i11;
                    }
                    aw1Var.i(z2);
                } catch (RuntimeException e11) {
                    yv0.I("RendererHolder", "Reset prewarming failed.", e11);
                }
                z2 = true;
                if (i10 != 5) {
                    i12 = 0;
                }
                if (z2) {
                    yy1Var = aw1Var.f6354a;
                } else {
                    yy1Var = aw1Var.f6356c;
                    if (yy1Var == null) {
                        throw null;
                    }
                }
                aw1Var.h(yy1Var, zn0Var);
                aw1Var.f6357d = i12;
            }
            this.f7429n0 -= iO - aw1Var.o();
            i4++;
        }
    }

    public final void H() {
        int i4;
        int i10;
        zn0 zn0Var = this.I;
        float f10 = zn0Var.zzj().f13198a;
        lv1 lv1Var = this.M;
        jv1 jv1Var = lv1Var.f10352h;
        jv1 jv1VarV = lv1Var.v();
        u uVar = null;
        jv1 jv1Var2 = jv1Var;
        boolean z2 = true;
        while (jv1Var2 != null && jv1Var2.f9503e) {
            u uVarF = jv1Var2.f(this.f7417c0.f13339a);
            u uVar2 = jv1Var2 == lv1Var.f10352h ? uVarF : uVar;
            u uVar3 = jv1Var2.f9512o;
            boolean z8 = false;
            if (uVar3 != null) {
                s[] sVarArr = (s[]) uVarF.f13384c;
                if (((s[]) uVar3.f13384c).length == sVarArr.length) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= sVarArr.length) {
                            if (jv1Var2 != jv1VarV) {
                                z8 = true;
                            }
                            z2 &= z8;
                            jv1Var2 = jv1Var2.f9510m;
                            uVar = uVar2;
                        } else if (uVarF.e(uVar3, i11)) {
                            i11++;
                        }
                    }
                }
            }
            if (z2) {
                jv1 jv1Var3 = lv1Var.f10352h;
                int iY = lv1Var.y(jv1Var3) & 1;
                aw1[] aw1VarArr = this.f7412a;
                boolean[] zArr = new boolean[2];
                uVar2.getClass();
                long jG = jv1Var3.g(uVar2, this.f7417c0.f13356s, 1 == iY, zArr);
                tv1 tv1Var = this.f7417c0;
                boolean z10 = (tv1Var.f13343e == 4 || jG == tv1Var.f13356s) ? false : true;
                tv1 tv1Var2 = this.f7417c0;
                boolean z11 = z10;
                this.f7417c0 = S(tv1Var2.f13340b, jG, tv1Var2.f13341c, tv1Var2.f13342d, z11, 5);
                if (z11) {
                    t(true, jG);
                }
                G();
                boolean[] zArr2 = new boolean[2];
                int i12 = 0;
                for (int i13 = 2; i12 < i13; i13 = 2) {
                    int iO = aw1VarArr[i12].o();
                    zArr2[i12] = aw1VarArr[i12].f();
                    aw1 aw1Var = aw1VarArr[i12];
                    s02 s02Var = jv1Var3.f9501c[i12];
                    long j = this.f7431p0;
                    boolean z12 = zArr[i12];
                    yy1 yy1Var = aw1Var.f6354a;
                    if (aw1.k(yy1Var)) {
                        if (s02Var != yy1Var.E) {
                            aw1Var.h(yy1Var, zn0Var);
                        } else if (z12) {
                            yy1Var.K(j, false, true);
                        }
                    }
                    yy1 yy1Var2 = aw1Var.f6356c;
                    if (yy1Var2 != null && aw1.k(yy1Var2)) {
                        if (s02Var != yy1Var2.E) {
                            aw1Var.h(yy1Var2, zn0Var);
                        } else if (z12) {
                            yy1Var2.K(j, false, true);
                        }
                    }
                    if (iO - aw1VarArr[i12].o() > 0) {
                        n(i12, false);
                    }
                    this.f7429n0 -= iO - aw1VarArr[i12].o();
                    i12++;
                }
                T(zArr2, this.f7431p0);
                D(jv1Var3);
                i4 = 4;
                i10 = 2;
            } else {
                i4 = 4;
                i10 = 2;
                lv1Var.y(jv1Var2);
                if (jv1Var2.f9503e) {
                    long jMax = Math.max(jv1Var2.f9505g.f9929b, this.f7431p0 - jv1Var2.f9513p);
                    if (this.T) {
                        int i14 = 0;
                        while (true) {
                            aw1[] aw1VarArr2 = this.f7412a;
                            if (i14 >= 2) {
                                break;
                            }
                            if (Objects.equals(lv1Var.j[i14], jv1Var2) && aw1VarArr2[i14].r(jv1Var2)) {
                                G();
                                break;
                            }
                            i14++;
                        }
                    }
                    jv1Var2.g(uVarF, jMax, false, new boolean[2]);
                }
            }
            V(true);
            if (this.f7417c0.f13343e != i4) {
                Q();
                l();
                this.C.e(i10);
                return;
            }
            return;
        }
    }

    public final boolean I() {
        jv1 jv1Var = this.M.f10352h;
        long j = jv1Var.f9505g.f9932e;
        if (jv1Var.f9503e) {
            return j == -9223372036854775807L || this.f7417c0.f13356s < j || !Y();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x023d  */
    /* JADX WARN: Code duplicated, block: B:108:0x024f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0256  */
    /* JADX WARN: Code duplicated, block: B:118:0x026a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0275  */
    /* JADX WARN: Code duplicated, block: B:124:0x027e  */
    /* JADX WARN: Code duplicated, block: B:127:0x0285  */
    /* JADX WARN: Code duplicated, block: B:129:0x028b  */
    /* JADX WARN: Code duplicated, block: B:130:0x028f  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:142:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:143:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:150:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:160:0x0302  */
    /* JADX WARN: Code duplicated, block: B:162:0x0308  */
    /* JADX WARN: Code duplicated, block: B:166:0x0312  */
    /* JADX WARN: Code duplicated, block: B:167:0x0314  */
    /* JADX WARN: Code duplicated, block: B:170:0x031d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0339  */
    /* JADX WARN: Code duplicated, block: B:179:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:185:0x0350  */
    /* JADX WARN: Code duplicated, block: B:261:0x0454  */
    /* JADX WARN: Code duplicated, block: B:262:0x0457  */
    /* JADX WARN: Code duplicated, block: B:267:0x046b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:268:0x046d  */
    /* JADX WARN: Code duplicated, block: B:270:0x0473  */
    /* JADX WARN: Code duplicated, block: B:274:0x0498  */
    /* JADX WARN: Code duplicated, block: B:279:0x04af  */
    /* JADX WARN: Code duplicated, block: B:280:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:283:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:285:0x04c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:288:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:292:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:30:0x0089  */
    /* JADX WARN: Code duplicated, block: B:314:0x02af A[ADDED_TO_REGION, EDGE_INSN: B:314:0x02af->B:139:0x02af BREAK  A[LOOP:4: B:131:0x029f->B:138:0x02ac], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x0130  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a  */
    /* JADX WARN: Code duplicated, block: B:63:0x013f  */
    /* JADX WARN: Code duplicated, block: B:65:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x014f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162  */
    /* JADX WARN: Code duplicated, block: B:69:0x017c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0186  */
    /* JADX WARN: Code duplicated, block: B:72:0x019a  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x0212  */
    /* JADX WARN: Code duplicated, block: B:90:0x0216  */
    /* JADX WARN: Code duplicated, block: B:92:0x021d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0221  */
    /* JADX WARN: Code duplicated, block: B:96:0x0232  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v4, types: [com.google.android.gms.internal.ads.oh] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.oh] */
    /* JADX WARN: Type inference failed for: r2v19, types: [com.google.android.gms.internal.ads.tv1] */
    /* JADX WARN: Type inference failed for: r35v0, types: [com.google.android.gms.internal.ads.dv1] */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v59 */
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
    public final void J(oh ohVar, boolean z2) throws Throwable {
        long j;
        boolean z8;
        long jMax;
        zg zgVar;
        og ogVar;
        vz1 vz1Var;
        oh ohVar2;
        oh ohVar3;
        int iK;
        boolean z10;
        int i4;
        boolean z11;
        boolean z12;
        int iZ;
        int iK2;
        boolean z13;
        int i10;
        og ogVar2;
        Object obj;
        long jMin;
        vz1 vz1VarB;
        lv1 lv1Var;
        oh ohVar4;
        boolean z14;
        int i11;
        boolean z15;
        vz1 vz1Var2;
        boolean z16;
        og ogVarO;
        int i12;
        ku kuVar;
        long j10;
        long j11;
        boolean z17;
        boolean zEquals;
        boolean z18;
        og ogVarO2;
        a aVarA;
        long j12;
        int i13;
        int i14;
        long j13;
        boolean z19;
        int i15;
        Object obj2;
        int i16;
        boolean z20;
        int i17;
        long jS;
        boolean z21;
        boolean z22;
        boolean z23;
        vz1 vz1Var3;
        boolean z24;
        int i18;
        int i19;
        a aVarA2;
        int i20;
        int[] iArr;
        int i21;
        Pair pairB;
        Object obj3;
        long jLongValue;
        int iK3;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        ?? r15;
        int i22;
        vz1 vz1Var4;
        Throwable th2;
        long j14;
        vz1 vz1Var5;
        long j15;
        long j16;
        ?? r16;
        long j17;
        vz1 vz1Var6;
        long j18;
        long j19;
        boolean z29;
        lv1 lv1Var2 = this.M;
        tv1 tv1Var = this.f7417c0;
        cv1 cv1Var = this.f7430o0;
        og ogVar3 = this.G;
        int i23 = this.f7426k0;
        boolean z30 = this.f7427l0;
        boolean z31 = this.V;
        if (ohVar.g()) {
            vz1 vz1Var7 = tv1.f13338v;
            vz1 vz1Var8 = tv1Var.f13340b;
            boolean z32 = (vz1Var7.equals(vz1Var8) && tv1Var.f13356s == 0) ? false : true;
            if (z32 && z2) {
                oh ohVar5 = tv1Var.f13339a;
                if (ohVar5.g() || ohVar5.o(vz1Var8.f14018a, ogVar3).f11313e) {
                    z29 = false;
                } else {
                    z29 = true;
                }
            } else {
                z29 = false;
            }
            vz1Var3 = vz1Var7;
            z23 = z29;
            z22 = z32;
            jS = 0;
            z24 = false;
            j = -9223372036854775807L;
            z16 = true;
            jMax = -9223372036854775807L;
            ohVar4 = ohVar;
            lv1Var = lv1Var2;
            i17 = 4;
            z21 = false;
        } else {
            vz1 vz1Var9 = tv1Var.f13340b;
            Object obj4 = vz1Var9.f14018a;
            oh ohVar6 = tv1Var.f13339a;
            if (ohVar6.g()) {
                j = -9223372036854775807L;
            } else {
                j = -9223372036854775807L;
                if (!ohVar6.o(vz1Var9.f14018a, ogVar3).f11313e) {
                    z8 = false;
                }
                jMax = (!vz1Var9.b() || z8) ? tv1Var.f13341c : tv1Var.f13356s;
                zgVar = this.F;
                if (cv1Var != null) {
                    vz1Var = vz1Var9;
                    ohVar2 = ohVar;
                    pairB = B(ohVar2, cv1Var, i23, z30, zgVar, ogVar3);
                    if (pairB == null) {
                        iK3 = ohVar2.k(z30);
                        obj3 = obj4;
                        jMax = jMax;
                        z26 = false;
                        z28 = true;
                        z27 = false;
                    } else {
                        if (cv1Var.f7017c == j) {
                            iK3 = ohVar2.o(pairB.first, ogVar3).f11311c;
                            obj3 = obj4;
                            jLongValue = jMax;
                            z25 = false;
                        } else {
                            obj3 = pairB.first;
                            jLongValue = ((Long) pairB.second).longValue();
                            iK3 = -1;
                            z25 = true;
                        }
                        if (tv1Var.f13343e == 4) {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        jMax = jLongValue;
                        z27 = z25;
                        z28 = false;
                    }
                    z11 = z26;
                    z10 = z27;
                    z12 = z28;
                    iK = iK3;
                    obj4 = obj3;
                    ogVar = ogVar3;
                    i4 = -1;
                } else {
                    lv1Var2 = lv1Var2;
                    ogVar = ogVar3;
                    vz1Var = vz1Var9;
                    ohVar2 = ohVar;
                    ohVar3 = tv1Var.f13339a;
                    if (ohVar3.g()) {
                        iK = ohVar2.k(z30);
                        obj4 = obj4;
                        jMax = jMax;
                        i4 = -1;
                        z11 = false;
                        z12 = false;
                    } else if (ohVar2.e(obj4) == -1) {
                        iZ = Z(zgVar, ogVar, i23, z30, obj4, ohVar3, ohVar2);
                        zgVar = zgVar;
                        ohVar2 = ohVar2;
                        obj4 = obj4;
                        if (iZ == -1) {
                            iK2 = ohVar2.k(z30);
                            z13 = true;
                        } else {
                            iK2 = iZ;
                            z13 = false;
                        }
                        z12 = z13;
                        iK = iK2;
                        obj4 = obj4;
                        jMax = jMax;
                        i4 = -1;
                        z11 = false;
                    } else {
                        if (jMax == j) {
                            iK = ohVar2.o(obj4, ogVar).f11311c;
                        } else if (z8 != 0) {
                            ohVar3.o(obj4, ogVar);
                            if (ohVar3.b(ogVar.f11311c, zgVar, 0L).f15665k == ohVar3.e(obj4)) {
                                Pair pairM = ohVar2.m(zgVar, ogVar, ohVar2.o(obj4, ogVar).f11311c, jMax);
                                zgVar = zgVar;
                                ogVar = ogVar;
                                obj4 = pairM.first;
                                jMax = ((Long) pairM.second).longValue();
                            } else if (ohVar2.o(obj4, ogVar).f11312d != j) {
                                long j20 = ogVar.f11312d - 1;
                                String str = zr0.f15760a;
                                jMax = Math.max(0L, Math.min(jMax, j20));
                                obj4 = obj4;
                            } else {
                                obj4 = obj4;
                                jMax = jMax;
                            }
                            z10 = true;
                            iK = -1;
                            i4 = -1;
                            z11 = false;
                            z12 = false;
                        } else {
                            iK = -1;
                        }
                        i4 = -1;
                        z11 = false;
                        z12 = false;
                    }
                    z10 = false;
                }
                if (iK != i4) {
                    og ogVar4 = ogVar;
                    i10 = i4;
                    Pair pairM2 = ohVar2.m(zgVar, ogVar4, iK, -9223372036854775807L);
                    obj = pairM2.first;
                    ogVar2 = ogVar4;
                    jMin = ((Long) pairM2.second).longValue();
                    jMax = j;
                } else {
                    i10 = i4;
                    ogVar2 = ogVar;
                    obj = obj4;
                    jMin = jMax;
                }
                vz1VarB = lv1Var2.b(tv1Var, ohVar, obj, z31, z8);
                lv1Var = lv1Var2;
                ohVar4 = ohVar;
                z14 = z8;
                i11 = vz1VarB.f14022e;
                if (i11 != i10) {
                    z15 = z11;
                    vz1Var2 = vz1Var;
                    z16 = z12;
                    int i24 = vz1Var2.f14022e;
                    boolean z33 = i24 == i10 && i11 >= i24;
                    ogVarO = ohVar4.o(obj, ogVar2);
                    boolean z34 = z33;
                    i12 = vz1Var2.f14022e;
                    if (i12 == i10) {
                        j10 = jMax;
                    } else {
                        kuVar = ogVarO.f11314f;
                        kuVar.getClass();
                        if (i12 >= 0) {
                            j10 = jMax;
                        } else {
                            kuVar.a(i12).getClass();
                            j10 = jMax;
                            j11 = ogVarO.f11312d;
                            if (j11 < 0 || j11 == j) {
                            }
                            zEquals = obj4.equals(obj);
                            if (zEquals || vz1Var2.b() || vz1VarB.b() || !z17 || !z34) {
                                z18 = false;
                            } else {
                                z18 = true;
                            }
                            ogVarO2 = ohVar4.o(obj, ogVar2);
                            if (!z14 && j10 == jMax && obj4.equals(vz1VarB.f14018a)) {
                                if (vz1Var2.b()) {
                                    ogVarO2.c(vz1Var2.f14019b);
                                }
                                if (vz1VarB.b()) {
                                    ogVarO2.c(vz1VarB.f14019b);
                                }
                            }
                            if (true == z18) {
                                vz1VarB = vz1Var2;
                            }
                            if (vz1VarB.b()) {
                                if (vz1VarB.equals(vz1Var2)) {
                                    jMin = tv1Var.f13356s;
                                } else {
                                    ohVar4.o(vz1VarB.f14018a, ogVar2);
                                    i19 = vz1VarB.f14020c;
                                    aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                                    i20 = 0;
                                    while (true) {
                                        iArr = aVarA2.f6072d;
                                        if (i20 < iArr.length || (i21 = iArr[i20]) == 0 || i21 == 1) {
                                            break;
                                        } else {
                                            i20++;
                                        }
                                    }
                                    if (i19 == i20) {
                                        ogVar2.f11314f.getClass();
                                    }
                                    jMin = 0;
                                }
                            } else if (zEquals && vz1Var2.b()) {
                                aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                                aVarA.getClass();
                                j12 = tv1Var.f13341c;
                                if (j12 != j || j12 < 0) {
                                    i13 = aVarA.f6069a;
                                    i14 = vz1Var2.f14020c;
                                    if (i13 > i14 && aVarA.f6072d[i14] == 2) {
                                        j13 = ohVar4.o(obj, ogVar2).f11312d;
                                        if (j13 != j) {
                                            jMin = Math.min(j13 - 1, jMin);
                                        }
                                        jMax = jMin;
                                    }
                                }
                            }
                            if (vz1VarB.equals(vz1Var2) || jMin != tv1Var.f13356s) {
                                z19 = true;
                            } else {
                                z19 = false;
                            }
                            if (ohVar4.e(obj4) == -1) {
                                i15 = 4;
                            } else {
                                i15 = 3;
                            }
                            obj2 = vz1VarB.f14018a;
                            if (obj2.equals(obj4) || (i18 = vz1VarB.f14019b) == -1) {
                                i16 = i15;
                            } else {
                                a aVarA3 = ohVar4.o(obj2, ogVar2).f11314f.a(i18);
                                int i25 = vz1VarB.f14020c;
                                int[] iArr2 = aVarA3.f6072d;
                                if (i25 >= iArr2.length || iArr2[i25] != 2) {
                                    i16 = 0;
                                } else {
                                    i16 = i15;
                                }
                            }
                            if (z19 || !z2) {
                                z20 = false;
                            } else {
                                oh ohVar7 = tv1Var.f13339a;
                                if (ohVar7.g() || ohVar7.o(obj4, ogVar2).f11313e) {
                                    z20 = false;
                                } else {
                                    z20 = true;
                                }
                            }
                            i17 = i16;
                            jS = jMin;
                            z21 = z10;
                            z22 = z19;
                            z23 = z20;
                            vz1Var3 = vz1VarB;
                            z24 = z15;
                        }
                        z17 = false;
                        zEquals = obj4.equals(obj);
                        if (zEquals) {
                            z18 = false;
                        } else {
                            z18 = false;
                        }
                        ogVarO2 = ohVar4.o(obj, ogVar2);
                        if (!z14) {
                            if (vz1Var2.b()) {
                                ogVarO2.c(vz1Var2.f14019b);
                            }
                            if (vz1VarB.b()) {
                                ogVarO2.c(vz1VarB.f14019b);
                            }
                        }
                        if (true == z18) {
                            vz1VarB = vz1Var2;
                        }
                        if (vz1VarB.b()) {
                            if (vz1VarB.equals(vz1Var2)) {
                                jMin = tv1Var.f13356s;
                            } else {
                                ohVar4.o(vz1VarB.f14018a, ogVar2);
                                i19 = vz1VarB.f14020c;
                                aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                                i20 = 0;
                                while (true) {
                                    iArr = aVarA2.f6072d;
                                    if (i20 < iArr.length) {
                                        break;
                                    } else {
                                        break;
                                    }
                                    i20++;
                                }
                                if (i19 == i20) {
                                    ogVar2.f11314f.getClass();
                                }
                                jMin = 0;
                            }
                        } else if (zEquals) {
                            aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                            aVarA.getClass();
                            j12 = tv1Var.f13341c;
                            if (j12 != j) {
                                i13 = aVarA.f6069a;
                                i14 = vz1Var2.f14020c;
                                if (i13 > i14) {
                                    j13 = ohVar4.o(obj, ogVar2).f11312d;
                                    if (j13 != j) {
                                        jMin = Math.min(j13 - 1, jMin);
                                    }
                                    jMax = jMin;
                                }
                            } else {
                                i13 = aVarA.f6069a;
                                i14 = vz1Var2.f14020c;
                                if (i13 > i14) {
                                    j13 = ohVar4.o(obj, ogVar2).f11312d;
                                    if (j13 != j) {
                                        jMin = Math.min(j13 - 1, jMin);
                                    }
                                    jMax = jMin;
                                }
                            }
                        }
                        if (vz1VarB.equals(vz1Var2)) {
                            z19 = true;
                        } else {
                            z19 = true;
                        }
                        if (ohVar4.e(obj4) == -1) {
                            i15 = 4;
                        } else {
                            i15 = 3;
                        }
                        obj2 = vz1VarB.f14018a;
                        if (obj2.equals(obj4)) {
                            i16 = i15;
                        } else {
                            i16 = i15;
                        }
                        if (z19) {
                            z20 = false;
                        } else {
                            z20 = false;
                        }
                        i17 = i16;
                        jS = jMin;
                        z21 = z10;
                        z22 = z19;
                        z23 = z20;
                        vz1Var3 = vz1VarB;
                        z24 = z15;
                    }
                    z17 = true;
                    zEquals = obj4.equals(obj);
                    if (zEquals) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    ogVarO2 = ohVar4.o(obj, ogVar2);
                    if (!z14) {
                        if (vz1Var2.b()) {
                            ogVarO2.c(vz1Var2.f14019b);
                        }
                        if (vz1VarB.b()) {
                            ogVarO2.c(vz1VarB.f14019b);
                        }
                    }
                    if (true == z18) {
                        vz1VarB = vz1Var2;
                    }
                    if (vz1VarB.b()) {
                        if (vz1VarB.equals(vz1Var2)) {
                            jMin = tv1Var.f13356s;
                        } else {
                            ohVar4.o(vz1VarB.f14018a, ogVar2);
                            i19 = vz1VarB.f14020c;
                            aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                            i20 = 0;
                            while (true) {
                                iArr = aVarA2.f6072d;
                                if (i20 < iArr.length) {
                                    break;
                                    break;
                                } else {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                            if (i19 == i20) {
                                ogVar2.f11314f.getClass();
                            }
                            jMin = 0;
                        }
                    } else if (zEquals) {
                        aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                        aVarA.getClass();
                        j12 = tv1Var.f13341c;
                        if (j12 != j) {
                            i13 = aVarA.f6069a;
                            i14 = vz1Var2.f14020c;
                            if (i13 > i14) {
                                j13 = ohVar4.o(obj, ogVar2).f11312d;
                                if (j13 != j) {
                                    jMin = Math.min(j13 - 1, jMin);
                                }
                                jMax = jMin;
                            }
                        } else {
                            i13 = aVarA.f6069a;
                            i14 = vz1Var2.f14020c;
                            if (i13 > i14) {
                                j13 = ohVar4.o(obj, ogVar2).f11312d;
                                if (j13 != j) {
                                    jMin = Math.min(j13 - 1, jMin);
                                }
                                jMax = jMin;
                            }
                        }
                    }
                    if (vz1VarB.equals(vz1Var2)) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    if (ohVar4.e(obj4) == -1) {
                        i15 = 4;
                    } else {
                        i15 = 3;
                    }
                    obj2 = vz1VarB.f14018a;
                    if (obj2.equals(obj4)) {
                        i16 = i15;
                    } else {
                        i16 = i15;
                    }
                    if (z19) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    i17 = i16;
                    jS = jMin;
                    z21 = z10;
                    z22 = z19;
                    z23 = z20;
                    vz1Var3 = vz1VarB;
                    z24 = z15;
                } else {
                    z15 = z11;
                    vz1Var2 = vz1Var;
                    z16 = z12;
                }
                ogVarO = ohVar4.o(obj, ogVar2);
                boolean z35 = z33;
                i12 = vz1Var2.f14022e;
                if (i12 == i10) {
                    j10 = jMax;
                } else {
                    kuVar = ogVarO.f11314f;
                    kuVar.getClass();
                    if (i12 >= 0) {
                        j10 = jMax;
                    } else {
                        kuVar.a(i12).getClass();
                        j10 = jMax;
                        j11 = ogVarO.f11312d;
                        if (j11 < 0) {
                        }
                    }
                    z17 = false;
                    zEquals = obj4.equals(obj);
                    if (zEquals) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    ogVarO2 = ohVar4.o(obj, ogVar2);
                    if (!z14) {
                        if (vz1Var2.b()) {
                            ogVarO2.c(vz1Var2.f14019b);
                        }
                        if (vz1VarB.b()) {
                            ogVarO2.c(vz1VarB.f14019b);
                        }
                    }
                    if (true == z18) {
                        vz1VarB = vz1Var2;
                    }
                    if (vz1VarB.b()) {
                        if (vz1VarB.equals(vz1Var2)) {
                            jMin = tv1Var.f13356s;
                        } else {
                            ohVar4.o(vz1VarB.f14018a, ogVar2);
                            i19 = vz1VarB.f14020c;
                            aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                            i20 = 0;
                            while (true) {
                                iArr = aVarA2.f6072d;
                                if (i20 < iArr.length) {
                                    break;
                                    break;
                                } else {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                            if (i19 == i20) {
                                ogVar2.f11314f.getClass();
                            }
                            jMin = 0;
                        }
                    } else if (zEquals) {
                        aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                        aVarA.getClass();
                        j12 = tv1Var.f13341c;
                        if (j12 != j) {
                            i13 = aVarA.f6069a;
                            i14 = vz1Var2.f14020c;
                            if (i13 > i14) {
                                j13 = ohVar4.o(obj, ogVar2).f11312d;
                                if (j13 != j) {
                                    jMin = Math.min(j13 - 1, jMin);
                                }
                                jMax = jMin;
                            }
                        } else {
                            i13 = aVarA.f6069a;
                            i14 = vz1Var2.f14020c;
                            if (i13 > i14) {
                                j13 = ohVar4.o(obj, ogVar2).f11312d;
                                if (j13 != j) {
                                    jMin = Math.min(j13 - 1, jMin);
                                }
                                jMax = jMin;
                            }
                        }
                    }
                    if (vz1VarB.equals(vz1Var2)) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    if (ohVar4.e(obj4) == -1) {
                        i15 = 4;
                    } else {
                        i15 = 3;
                    }
                    obj2 = vz1VarB.f14018a;
                    if (obj2.equals(obj4)) {
                        i16 = i15;
                    } else {
                        i16 = i15;
                    }
                    if (z19) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    i17 = i16;
                    jS = jMin;
                    z21 = z10;
                    z22 = z19;
                    z23 = z20;
                    vz1Var3 = vz1VarB;
                    z24 = z15;
                }
                z17 = true;
                zEquals = obj4.equals(obj);
                if (zEquals) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                ogVarO2 = ohVar4.o(obj, ogVar2);
                if (!z14) {
                    if (vz1Var2.b()) {
                        ogVarO2.c(vz1Var2.f14019b);
                    }
                    if (vz1VarB.b()) {
                        ogVarO2.c(vz1VarB.f14019b);
                    }
                }
                if (true == z18) {
                    vz1VarB = vz1Var2;
                }
                if (vz1VarB.b()) {
                    if (vz1VarB.equals(vz1Var2)) {
                        jMin = tv1Var.f13356s;
                    } else {
                        ohVar4.o(vz1VarB.f14018a, ogVar2);
                        i19 = vz1VarB.f14020c;
                        aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                        i20 = 0;
                        while (true) {
                            iArr = aVarA2.f6072d;
                            if (i20 < iArr.length) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            i20++;
                        }
                        if (i19 == i20) {
                            ogVar2.f11314f.getClass();
                        }
                        jMin = 0;
                    }
                } else if (zEquals) {
                    aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                    aVarA.getClass();
                    j12 = tv1Var.f13341c;
                    if (j12 != j) {
                        i13 = aVarA.f6069a;
                        i14 = vz1Var2.f14020c;
                        if (i13 > i14) {
                            j13 = ohVar4.o(obj, ogVar2).f11312d;
                            if (j13 != j) {
                                jMin = Math.min(j13 - 1, jMin);
                            }
                            jMax = jMin;
                        }
                    } else {
                        i13 = aVarA.f6069a;
                        i14 = vz1Var2.f14020c;
                        if (i13 > i14) {
                            j13 = ohVar4.o(obj, ogVar2).f11312d;
                            if (j13 != j) {
                                jMin = Math.min(j13 - 1, jMin);
                            }
                            jMax = jMin;
                        }
                    }
                }
                if (vz1VarB.equals(vz1Var2)) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                if (ohVar4.e(obj4) == -1) {
                    i15 = 4;
                } else {
                    i15 = 3;
                }
                obj2 = vz1VarB.f14018a;
                if (obj2.equals(obj4)) {
                    i16 = i15;
                } else {
                    i16 = i15;
                }
                if (z19) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                i17 = i16;
                jS = jMin;
                z21 = z10;
                z22 = z19;
                z23 = z20;
                vz1Var3 = vz1VarB;
                z24 = z15;
            }
            z8 = true;
            if (vz1Var9.b()) {
            }
            zgVar = this.F;
            if (cv1Var != null) {
                vz1Var = vz1Var9;
                ohVar2 = ohVar;
                pairB = B(ohVar2, cv1Var, i23, z30, zgVar, ogVar3);
                if (pairB == null) {
                    iK3 = ohVar2.k(z30);
                    obj3 = obj4;
                    jMax = jMax;
                    z26 = false;
                    z28 = true;
                    z27 = false;
                } else {
                    if (cv1Var.f7017c == j) {
                        iK3 = ohVar2.o(pairB.first, ogVar3).f11311c;
                        obj3 = obj4;
                        jLongValue = jMax;
                        z25 = false;
                    } else {
                        obj3 = pairB.first;
                        jLongValue = ((Long) pairB.second).longValue();
                        iK3 = -1;
                        z25 = true;
                    }
                    if (tv1Var.f13343e == 4) {
                        z26 = true;
                    } else {
                        z26 = false;
                    }
                    jMax = jLongValue;
                    z27 = z25;
                    z28 = false;
                }
                z11 = z26;
                z10 = z27;
                z12 = z28;
                iK = iK3;
                obj4 = obj3;
                ogVar = ogVar3;
                i4 = -1;
            } else {
                lv1Var2 = lv1Var2;
                ogVar = ogVar3;
                vz1Var = vz1Var9;
                ohVar2 = ohVar;
                ohVar3 = tv1Var.f13339a;
                if (ohVar3.g()) {
                    iK = ohVar2.k(z30);
                    obj4 = obj4;
                    jMax = jMax;
                    i4 = -1;
                    z11 = false;
                    z12 = false;
                } else if (ohVar2.e(obj4) == -1) {
                    iZ = Z(zgVar, ogVar, i23, z30, obj4, ohVar3, ohVar2);
                    zgVar = zgVar;
                    ohVar2 = ohVar2;
                    obj4 = obj4;
                    if (iZ == -1) {
                        iK2 = ohVar2.k(z30);
                        z13 = true;
                    } else {
                        iK2 = iZ;
                        z13 = false;
                    }
                    z12 = z13;
                    iK = iK2;
                    obj4 = obj4;
                    jMax = jMax;
                    i4 = -1;
                    z11 = false;
                } else {
                    if (jMax == j) {
                        iK = ohVar2.o(obj4, ogVar).f11311c;
                    } else if (z8 != 0) {
                        ohVar3.o(obj4, ogVar);
                        if (ohVar3.b(ogVar.f11311c, zgVar, 0L).f15665k == ohVar3.e(obj4)) {
                            Pair pairM3 = ohVar2.m(zgVar, ogVar, ohVar2.o(obj4, ogVar).f11311c, jMax);
                            zgVar = zgVar;
                            ogVar = ogVar;
                            obj4 = pairM3.first;
                            jMax = ((Long) pairM3.second).longValue();
                        } else if (ohVar2.o(obj4, ogVar).f11312d != j) {
                            long j21 = ogVar.f11312d - 1;
                            String str2 = zr0.f15760a;
                            jMax = Math.max(0L, Math.min(jMax, j21));
                            obj4 = obj4;
                        } else {
                            obj4 = obj4;
                            jMax = jMax;
                        }
                        z10 = true;
                        iK = -1;
                        i4 = -1;
                        z11 = false;
                        z12 = false;
                    } else {
                        iK = -1;
                    }
                    i4 = -1;
                    z11 = false;
                    z12 = false;
                }
                z10 = false;
            }
            if (iK != i4) {
                og ogVar5 = ogVar;
                i10 = i4;
                Pair pairM4 = ohVar2.m(zgVar, ogVar5, iK, -9223372036854775807L);
                obj = pairM4.first;
                ogVar2 = ogVar5;
                jMin = ((Long) pairM4.second).longValue();
                jMax = j;
            } else {
                i10 = i4;
                ogVar2 = ogVar;
                obj = obj4;
                jMin = jMax;
            }
            vz1VarB = lv1Var2.b(tv1Var, ohVar, obj, z31, z8);
            lv1Var = lv1Var2;
            ohVar4 = ohVar;
            z14 = z8;
            i11 = vz1VarB.f14022e;
            if (i11 != i10) {
                z15 = z11;
                vz1Var2 = vz1Var;
                z16 = z12;
                int i26 = vz1Var2.f14022e;
                if (i26 == i10) {
                }
                ogVarO = ohVar4.o(obj, ogVar2);
                boolean z36 = z33;
                i12 = vz1Var2.f14022e;
                if (i12 == i10) {
                    j10 = jMax;
                } else {
                    kuVar = ogVarO.f11314f;
                    kuVar.getClass();
                    if (i12 >= 0) {
                        j10 = jMax;
                    } else {
                        kuVar.a(i12).getClass();
                        j10 = jMax;
                        j11 = ogVarO.f11312d;
                        if (j11 < 0) {
                        }
                    }
                    z17 = false;
                    zEquals = obj4.equals(obj);
                    if (zEquals) {
                        z18 = false;
                    } else {
                        z18 = false;
                    }
                    ogVarO2 = ohVar4.o(obj, ogVar2);
                    if (!z14) {
                        if (vz1Var2.b()) {
                            ogVarO2.c(vz1Var2.f14019b);
                        }
                        if (vz1VarB.b()) {
                            ogVarO2.c(vz1VarB.f14019b);
                        }
                    }
                    if (true == z18) {
                        vz1VarB = vz1Var2;
                    }
                    if (vz1VarB.b()) {
                        if (vz1VarB.equals(vz1Var2)) {
                            jMin = tv1Var.f13356s;
                        } else {
                            ohVar4.o(vz1VarB.f14018a, ogVar2);
                            i19 = vz1VarB.f14020c;
                            aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                            i20 = 0;
                            while (true) {
                                iArr = aVarA2.f6072d;
                                if (i20 < iArr.length) {
                                    break;
                                    break;
                                } else {
                                    break;
                                    break;
                                }
                                i20++;
                            }
                            if (i19 == i20) {
                                ogVar2.f11314f.getClass();
                            }
                            jMin = 0;
                        }
                    } else if (zEquals) {
                        aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                        aVarA.getClass();
                        j12 = tv1Var.f13341c;
                        if (j12 != j) {
                            i13 = aVarA.f6069a;
                            i14 = vz1Var2.f14020c;
                            if (i13 > i14) {
                                j13 = ohVar4.o(obj, ogVar2).f11312d;
                                if (j13 != j) {
                                    jMin = Math.min(j13 - 1, jMin);
                                }
                                jMax = jMin;
                            }
                        } else {
                            i13 = aVarA.f6069a;
                            i14 = vz1Var2.f14020c;
                            if (i13 > i14) {
                                j13 = ohVar4.o(obj, ogVar2).f11312d;
                                if (j13 != j) {
                                    jMin = Math.min(j13 - 1, jMin);
                                }
                                jMax = jMin;
                            }
                        }
                    }
                    if (vz1VarB.equals(vz1Var2)) {
                        z19 = true;
                    } else {
                        z19 = true;
                    }
                    if (ohVar4.e(obj4) == -1) {
                        i15 = 4;
                    } else {
                        i15 = 3;
                    }
                    obj2 = vz1VarB.f14018a;
                    if (obj2.equals(obj4)) {
                        i16 = i15;
                    } else {
                        i16 = i15;
                    }
                    if (z19) {
                        z20 = false;
                    } else {
                        z20 = false;
                    }
                    i17 = i16;
                    jS = jMin;
                    z21 = z10;
                    z22 = z19;
                    z23 = z20;
                    vz1Var3 = vz1VarB;
                    z24 = z15;
                }
                z17 = true;
                zEquals = obj4.equals(obj);
                if (zEquals) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                ogVarO2 = ohVar4.o(obj, ogVar2);
                if (!z14) {
                    if (vz1Var2.b()) {
                        ogVarO2.c(vz1Var2.f14019b);
                    }
                    if (vz1VarB.b()) {
                        ogVarO2.c(vz1VarB.f14019b);
                    }
                }
                if (true == z18) {
                    vz1VarB = vz1Var2;
                }
                if (vz1VarB.b()) {
                    if (vz1VarB.equals(vz1Var2)) {
                        jMin = tv1Var.f13356s;
                    } else {
                        ohVar4.o(vz1VarB.f14018a, ogVar2);
                        i19 = vz1VarB.f14020c;
                        aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                        i20 = 0;
                        while (true) {
                            iArr = aVarA2.f6072d;
                            if (i20 < iArr.length) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            i20++;
                        }
                        if (i19 == i20) {
                            ogVar2.f11314f.getClass();
                        }
                        jMin = 0;
                    }
                } else if (zEquals) {
                    aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                    aVarA.getClass();
                    j12 = tv1Var.f13341c;
                    if (j12 != j) {
                        i13 = aVarA.f6069a;
                        i14 = vz1Var2.f14020c;
                        if (i13 > i14) {
                            j13 = ohVar4.o(obj, ogVar2).f11312d;
                            if (j13 != j) {
                                jMin = Math.min(j13 - 1, jMin);
                            }
                            jMax = jMin;
                        }
                    } else {
                        i13 = aVarA.f6069a;
                        i14 = vz1Var2.f14020c;
                        if (i13 > i14) {
                            j13 = ohVar4.o(obj, ogVar2).f11312d;
                            if (j13 != j) {
                                jMin = Math.min(j13 - 1, jMin);
                            }
                            jMax = jMin;
                        }
                    }
                }
                if (vz1VarB.equals(vz1Var2)) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                if (ohVar4.e(obj4) == -1) {
                    i15 = 4;
                } else {
                    i15 = 3;
                }
                obj2 = vz1VarB.f14018a;
                if (obj2.equals(obj4)) {
                    i16 = i15;
                } else {
                    i16 = i15;
                }
                if (z19) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                i17 = i16;
                jS = jMin;
                z21 = z10;
                z22 = z19;
                z23 = z20;
                vz1Var3 = vz1VarB;
                z24 = z15;
            } else {
                z15 = z11;
                vz1Var2 = vz1Var;
                z16 = z12;
            }
            ogVarO = ohVar4.o(obj, ogVar2);
            boolean z37 = z33;
            i12 = vz1Var2.f14022e;
            if (i12 == i10) {
                j10 = jMax;
            } else {
                kuVar = ogVarO.f11314f;
                kuVar.getClass();
                if (i12 >= 0) {
                    j10 = jMax;
                } else {
                    kuVar.a(i12).getClass();
                    j10 = jMax;
                    j11 = ogVarO.f11312d;
                    if (j11 < 0) {
                    }
                }
                z17 = false;
                zEquals = obj4.equals(obj);
                if (zEquals) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                ogVarO2 = ohVar4.o(obj, ogVar2);
                if (!z14) {
                    if (vz1Var2.b()) {
                        ogVarO2.c(vz1Var2.f14019b);
                    }
                    if (vz1VarB.b()) {
                        ogVarO2.c(vz1VarB.f14019b);
                    }
                }
                if (true == z18) {
                    vz1VarB = vz1Var2;
                }
                if (vz1VarB.b()) {
                    if (vz1VarB.equals(vz1Var2)) {
                        jMin = tv1Var.f13356s;
                    } else {
                        ohVar4.o(vz1VarB.f14018a, ogVar2);
                        i19 = vz1VarB.f14020c;
                        aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                        i20 = 0;
                        while (true) {
                            iArr = aVarA2.f6072d;
                            if (i20 < iArr.length) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            i20++;
                        }
                        if (i19 == i20) {
                            ogVar2.f11314f.getClass();
                        }
                        jMin = 0;
                    }
                } else if (zEquals) {
                    aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                    aVarA.getClass();
                    j12 = tv1Var.f13341c;
                    if (j12 != j) {
                        i13 = aVarA.f6069a;
                        i14 = vz1Var2.f14020c;
                        if (i13 > i14) {
                            j13 = ohVar4.o(obj, ogVar2).f11312d;
                            if (j13 != j) {
                                jMin = Math.min(j13 - 1, jMin);
                            }
                            jMax = jMin;
                        }
                    } else {
                        i13 = aVarA.f6069a;
                        i14 = vz1Var2.f14020c;
                        if (i13 > i14) {
                            j13 = ohVar4.o(obj, ogVar2).f11312d;
                            if (j13 != j) {
                                jMin = Math.min(j13 - 1, jMin);
                            }
                            jMax = jMin;
                        }
                    }
                }
                if (vz1VarB.equals(vz1Var2)) {
                    z19 = true;
                } else {
                    z19 = true;
                }
                if (ohVar4.e(obj4) == -1) {
                    i15 = 4;
                } else {
                    i15 = 3;
                }
                obj2 = vz1VarB.f14018a;
                if (obj2.equals(obj4)) {
                    i16 = i15;
                } else {
                    i16 = i15;
                }
                if (z19) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                i17 = i16;
                jS = jMin;
                z21 = z10;
                z22 = z19;
                z23 = z20;
                vz1Var3 = vz1VarB;
                z24 = z15;
            }
            z17 = true;
            zEquals = obj4.equals(obj);
            if (zEquals) {
                z18 = false;
            } else {
                z18 = false;
            }
            ogVarO2 = ohVar4.o(obj, ogVar2);
            if (!z14) {
                if (vz1Var2.b()) {
                    ogVarO2.c(vz1Var2.f14019b);
                }
                if (vz1VarB.b()) {
                    ogVarO2.c(vz1VarB.f14019b);
                }
            }
            if (true == z18) {
                vz1VarB = vz1Var2;
            }
            if (vz1VarB.b()) {
                if (vz1VarB.equals(vz1Var2)) {
                    jMin = tv1Var.f13356s;
                } else {
                    ohVar4.o(vz1VarB.f14018a, ogVar2);
                    i19 = vz1VarB.f14020c;
                    aVarA2 = ogVar2.f11314f.a(vz1VarB.f14019b);
                    i20 = 0;
                    while (true) {
                        iArr = aVarA2.f6072d;
                        if (i20 < iArr.length) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        i20++;
                    }
                    if (i19 == i20) {
                        ogVar2.f11314f.getClass();
                    }
                    jMin = 0;
                }
            } else if (zEquals) {
                aVarA = ohVar4.o(obj, ogVar2).f11314f.a(vz1Var2.f14019b);
                aVarA.getClass();
                j12 = tv1Var.f13341c;
                if (j12 != j) {
                    i13 = aVarA.f6069a;
                    i14 = vz1Var2.f14020c;
                    if (i13 > i14) {
                        j13 = ohVar4.o(obj, ogVar2).f11312d;
                        if (j13 != j) {
                            jMin = Math.min(j13 - 1, jMin);
                        }
                        jMax = jMin;
                    }
                } else {
                    i13 = aVarA.f6069a;
                    i14 = vz1Var2.f14020c;
                    if (i13 > i14) {
                        j13 = ohVar4.o(obj, ogVar2).f11312d;
                        if (j13 != j) {
                            jMin = Math.min(j13 - 1, jMin);
                        }
                        jMax = jMin;
                    }
                }
            }
            if (vz1VarB.equals(vz1Var2)) {
                z19 = true;
            } else {
                z19 = true;
            }
            if (ohVar4.e(obj4) == -1) {
                i15 = 4;
            } else {
                i15 = 3;
            }
            obj2 = vz1VarB.f14018a;
            if (obj2.equals(obj4)) {
                i16 = i15;
            } else {
                i16 = i15;
            }
            if (z19) {
                z20 = false;
            } else {
                z20 = false;
            }
            i17 = i16;
            jS = jMin;
            z21 = z10;
            z22 = z19;
            z23 = z20;
            vz1Var3 = vz1VarB;
            z24 = z15;
        }
        if (z16) {
            try {
                if (this.f7417c0.f13343e != 1) {
                    d(4);
                }
                w(false, false, false, true);
            } catch (Throwable th3) {
                th2 = th3;
                i22 = i17;
                r16 = ohVar4;
                vz1Var4 = vz1Var3;
                r15 = r16;
                tv1 tv1Var2 = this.f7417c0;
                oh ohVar8 = tv1Var2.f13339a;
                vz1 vz1Var10 = tv1Var2.f13340b;
                if (true != z21) {
                    j14 = j;
                } else {
                    j14 = jS;
                }
                vz1Var5 = vz1Var4;
                K(r15, vz1Var5, ohVar8, vz1Var10, j14, false);
                if (z22) {
                    if (z23) {
                        j16 = jS;
                        j15 = j16;
                    } else {
                        j15 = this.f7417c0.f13342d;
                        j16 = jS;
                    }
                    this.f7417c0 = S(vz1Var5, j16, jMax, j15, z23, i22);
                } else {
                    if (z23) {
                        j16 = jS;
                        j15 = j16;
                    } else {
                        j15 = this.f7417c0.f13342d;
                        j16 = jS;
                    }
                    this.f7417c0 = S(vz1Var5, j16, jMax, j15, z23, i22);
                }
                O();
                E(r15, this.f7417c0.f13339a);
                this.f7417c0 = this.f7417c0.c(r15);
                if (!r15.g()) {
                    this.f7430o0 = null;
                }
                V(false);
                this.C.e(2);
                throw th2;
            }
        }
        aw1[] aw1VarArr = this.f7412a;
        ?? r7 = 0;
        while (r7 < 2) {
            aw1 aw1Var = aw1VarArr[r7];
            yy1 yy1Var = aw1Var.f6354a;
            if (!Objects.equals(yy1Var.L, ohVar4)) {
                yy1Var.L = ohVar4;
                yy1Var.M();
                yy1Var.l0().f14670e = yy1Var.N;
            }
            yy1 yy1Var2 = aw1Var.f6356c;
            if (yy1Var2 != null && !Objects.equals(yy1Var2.L, ohVar4)) {
                yy1Var2.L = ohVar4;
                yy1Var2.M();
                yy1Var2.l0().f14670e = yy1Var2.N;
            }
            z24 = z24;
            r7++;
        }
        boolean z38 = z24;
        try {
            if (z22) {
                oh ohVar9 = ohVar4;
                lv1 lv1Var3 = lv1Var;
                if (!ohVar9.g()) {
                    try {
                        for (jv1 jv1Var = lv1Var3.f10352h; jv1Var != null; jv1Var = jv1Var.f9510m) {
                            if (jv1Var.f9505g.f9928a.equals(vz1Var3)) {
                                jv1Var.f9505g = lv1Var3.a(ohVar9, jv1Var.f9505g);
                            }
                        }
                        vz1Var4 = vz1Var3;
                        long j22 = jS;
                        try {
                            jS = s(vz1Var4, j22, N(), z38);
                        } catch (Throwable th4) {
                            th2 = th4;
                            jS = j22;
                            int i27 = i17;
                            z22 = z22;
                            i22 = i27;
                            r15 = ohVar9;
                            tv1 tv1Var3 = this.f7417c0;
                            oh ohVar10 = tv1Var3.f13339a;
                            vz1 vz1Var11 = tv1Var3.f13340b;
                            if (true != z21) {
                                j14 = j;
                            } else {
                                j14 = jS;
                            }
                            vz1Var5 = vz1Var4;
                            K(r15, vz1Var5, ohVar10, vz1Var11, j14, false);
                            if (z22 || jMax != this.f7417c0.f13341c) {
                                if (z23) {
                                    j16 = jS;
                                    j15 = j16;
                                } else {
                                    j15 = this.f7417c0.f13342d;
                                    j16 = jS;
                                }
                                this.f7417c0 = S(vz1Var5, j16, jMax, j15, z23, i22);
                            }
                            O();
                            E(r15, this.f7417c0.f13339a);
                            this.f7417c0 = this.f7417c0.c(r15);
                            if (!r15.g()) {
                                this.f7430o0 = null;
                            }
                            V(false);
                            this.C.e(2);
                            throw th2;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        vz1Var4 = vz1Var3;
                    }
                }
                tv1 tv1Var4 = this.f7417c0;
                oh ohVar11 = tv1Var4.f13339a;
                vz1 vz1Var12 = tv1Var4.f13340b;
                if (true != z21) {
                    j17 = j;
                } else {
                    j17 = jS;
                }
                vz1Var6 = vz1Var4;
                K(ohVar, vz1Var6, ohVar11, vz1Var12, j17, false);
                if (z22 || jMax != this.f7417c0.f13341c) {
                    if (z23) {
                        j19 = jS;
                        j18 = j19;
                    } else {
                        j18 = this.f7417c0.f13342d;
                        j19 = jS;
                    }
                    this.f7417c0 = S(vz1Var6, j19, jMax, j18, z23, i17);
                }
                O();
                E(ohVar, this.f7417c0.f13339a);
                this.f7417c0 = this.f7417c0.c(ohVar);
                if (!ohVar.g()) {
                    this.f7430o0 = null;
                }
                V(false);
                this.C.e(2);
            }
            int i28 = 2;
            try {
                long[] jArr = new long[2];
                int i29 = 0;
                while (i29 < i28) {
                    jArr[i29] = L(lv1Var.f10353i[i29], i29);
                    i29++;
                    i28 = 2;
                }
                long[] jArr2 = new long[i28];
                int i30 = 0;
                while (i30 < i28) {
                    jArr2[i30] = L(lv1Var.j[i30], i30);
                    i30++;
                    i28 = 2;
                }
                lv1 lv1Var4 = lv1Var;
                oh ohVar12 = ohVar4;
                try {
                    int iC = lv1Var4.C(ohVar12, this.f7431p0, jArr, jArr2);
                    if ((iC & 1) != 0) {
                        i(false);
                    } else if ((iC & 2) != 0) {
                        G();
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    r7 = ohVar12;
                    i22 = i17;
                    r16 = r7;
                    vz1Var4 = vz1Var3;
                    r15 = r16;
                    tv1 tv1Var5 = this.f7417c0;
                    oh ohVar13 = tv1Var5.f13339a;
                    vz1 vz1Var13 = tv1Var5.f13340b;
                    if (true != z21) {
                        j14 = j;
                    } else {
                        j14 = jS;
                    }
                    vz1Var5 = vz1Var4;
                    K(r15, vz1Var5, ohVar13, vz1Var13, j14, false);
                    if (z22) {
                        if (z23) {
                            j16 = jS;
                            j15 = j16;
                        } else {
                            j15 = this.f7417c0.f13342d;
                            j16 = jS;
                        }
                        this.f7417c0 = S(vz1Var5, j16, jMax, j15, z23, i22);
                    } else {
                        if (z23) {
                            j16 = jS;
                            j15 = j16;
                        } else {
                            j15 = this.f7417c0.f13342d;
                            j16 = jS;
                        }
                        this.f7417c0 = S(vz1Var5, j16, jMax, j15, z23, i22);
                    }
                    O();
                    E(r15, this.f7417c0.f13339a);
                    this.f7417c0 = this.f7417c0.c(r15);
                    if (!r15.g()) {
                        this.f7430o0 = null;
                    }
                    V(false);
                    this.C.e(2);
                    throw th2;
                }
            } catch (Throwable th7) {
                th2 = th7;
                r7 = ohVar4;
            }
            vz1Var4 = vz1Var3;
            tv1 tv1Var6 = this.f7417c0;
            oh ohVar14 = tv1Var6.f13339a;
            vz1 vz1Var14 = tv1Var6.f13340b;
            if (true != z21) {
                j17 = j;
            } else {
                j17 = jS;
            }
            vz1Var6 = vz1Var4;
            K(ohVar, vz1Var6, ohVar14, vz1Var14, j17, false);
            if (z22) {
                if (z23) {
                    j19 = jS;
                    j18 = j19;
                } else {
                    j18 = this.f7417c0.f13342d;
                    j19 = jS;
                }
                this.f7417c0 = S(vz1Var6, j19, jMax, j18, z23, i17);
            } else {
                if (z23) {
                    j19 = jS;
                    j18 = j19;
                } else {
                    j18 = this.f7417c0.f13342d;
                    j19 = jS;
                }
                this.f7417c0 = S(vz1Var6, j19, jMax, j18, z23, i17);
            }
            O();
            E(ohVar, this.f7417c0.f13339a);
            this.f7417c0 = this.f7417c0.c(ohVar);
            if (!ohVar.g()) {
                this.f7430o0 = null;
            }
            V(false);
            this.C.e(2);
        } catch (Throwable th8) {
            th2 = th8;
        }
    }

    public final void K(oh ohVar, vz1 vz1Var, oh ohVar2, vz1 vz1Var2, long j, boolean z2) {
        if (!p(ohVar, vz1Var)) {
            tb tbVar = vz1Var.b() ? tb.f13197d : this.f7417c0.f13352o;
            zn0 zn0Var = this.I;
            if (zn0Var.zzj().equals(tbVar)) {
                return;
            }
            this.C.f(16);
            zn0Var.a(tbVar);
            P(this.f7417c0.f13352o, tbVar.f13198a, false, false);
            return;
        }
        Object obj = vz1Var.f14018a;
        og ogVar = this.G;
        int i4 = ohVar.o(obj, ogVar).f11311c;
        zg zgVar = this.F;
        ohVar.b(i4, zgVar, 0L);
        v1 v1Var = zgVar.f15663h;
        String str = zr0.f15760a;
        gu1 gu1Var = this.f7441z0;
        gu1Var.getClass();
        v1Var.getClass();
        long jU = zr0.u(-9223372036854775807L);
        gu1Var.f8391c = jU;
        gu1Var.f8394f = jU;
        gu1Var.f8395g = jU;
        gu1Var.a();
        if (j != -9223372036854775807L) {
            gu1Var.f8392d = o(ohVar, obj, j);
            gu1Var.a();
            return;
        }
        if (!Objects.equals(!ohVar2.g() ? ohVar2.b(ohVar2.o(vz1Var2.f14018a, ogVar).f11311c, zgVar, 0L).f15656a : null, zgVar.f15656a) || z2) {
            gu1Var.f8392d = -9223372036854775807L;
            gu1Var.a();
        }
    }

    public final long L(jv1 jv1Var, int i4) {
        if (jv1Var == null) {
            return 0L;
        }
        if (jv1Var.f9503e) {
            aw1[] aw1VarArr = this.f7412a;
            if (aw1VarArr[i4].q(jv1Var)) {
                yy1 yy1VarL = aw1VarArr[i4].l(jv1Var);
                Objects.requireNonNull(yy1VarL);
                return yy1VarL.I;
            }
        }
        return jv1Var.f9513p;
    }

    public final void M() {
        boolean z2;
        lv1 lv1Var = this.M;
        lv1Var.z();
        jv1 jv1Var = lv1Var.f10355l;
        if (jv1Var != null) {
            oz1 oz1Var = jv1Var.f9499a;
            if ((!jv1Var.f9502d || jv1Var.f9503e) && !oz1Var.zze()) {
                oh ohVar = this.f7417c0.f13339a;
                if (jv1Var.f9503e) {
                    oz1Var.zzb();
                }
                if (this.f7422f.zzj()) {
                    if (!jv1Var.f9502d) {
                        long j = jv1Var.f9505g.f9929b;
                        jv1Var.f9502d = true;
                        oz1Var.c(this, j);
                        return;
                    }
                    gv1 gv1Var = new gv1();
                    gv1Var.f8432a = this.f7431p0 - jv1Var.f9513p;
                    float f10 = this.I.zzj().f13198a;
                    iz.l(f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f10 == -3.4028235E38f);
                    gv1Var.f8433b = f10;
                    long j10 = this.f7424i0;
                    if (j10 >= 0) {
                        z2 = true;
                    } else if (j10 == -9223372036854775807L) {
                        j10 = -9223372036854775807L;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iz.l(z2);
                    gv1Var.f8434c = j10;
                    hv1 hv1Var = new hv1(gv1Var);
                    iz.N(jv1Var.f9510m == null);
                    oz1Var.h(hv1Var);
                }
            }
        }
    }

    public final boolean N() {
        for (int i4 = 0; i4 < 2; i4++) {
            lv1 lv1Var = this.M;
            if (!Objects.equals(lv1Var.f10352h, lv1Var.f10353i[i4])) {
                return true;
            }
        }
        return false;
    }

    public final void O() {
        jv1 jv1Var = this.M.f10352h;
        boolean z2 = false;
        if (jv1Var != null && jv1Var.f9505g.f9934g && this.f7423f0) {
            z2 = true;
        }
        this.g0 = z2;
    }

    public final void P(tb tbVar, float f10, boolean z2, boolean z8) {
        int i4;
        if (z2) {
            if (z8) {
                this.f7419d0.b(1);
            }
            tv1 tv1Var = this.f7417c0;
            if (tv1Var.f13353p) {
                this.f7417c0 = tv1Var.i(SystemClock.elapsedRealtime());
            }
            tv1 tv1Var2 = this.f7417c0;
            this.f7417c0 = new tv1(tv1Var2.f13339a, tv1Var2.f13340b, tv1Var2.f13341c, tv1Var2.f13342d, tv1Var2.f13343e, tv1Var2.f13344f, tv1Var2.f13345g, tv1Var2.f13346h, tv1Var2.f13347i, tv1Var2.j, tv1Var2.f13348k, tv1Var2.f13349l, tv1Var2.f13350m, tv1Var2.f13351n, tbVar, tv1Var2.f13354q, tv1Var2.f13355r, tv1Var2.f13356s, tv1Var2.f13357t, tv1Var2.f13353p);
        }
        float f11 = tbVar.f13198a;
        jv1 jv1Var = this.M.f10352h;
        while (true) {
            i4 = 0;
            if (jv1Var == null) {
                break;
            }
            s[] sVarArr = (s[]) jv1Var.f9512o.f13384c;
            int length = sVarArr.length;
            while (i4 < length) {
                s sVar = sVarArr[i4];
                i4++;
            }
            jv1Var = jv1Var.f9510m;
        }
        aw1[] aw1VarArr = this.f7412a;
        while (i4 < 2) {
            aw1 aw1Var = aw1VarArr[i4];
            aw1Var.f6354a.o(f10, f11);
            yy1 yy1Var = aw1Var.f6356c;
            if (yy1Var != null) {
                yy1Var.o(f10, f11);
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    public final void Q() {
        boolean zF;
        boolean z2;
        lv1 lv1Var = this.M;
        long j = -9223372036854775807L;
        if (C(lv1Var.f10354k)) {
            jv1 jv1Var = lv1Var.f10354k;
            long jW = W(!jv1Var.f9503e ? 0L : jv1Var.f9499a.zzc());
            long j10 = p(this.f7417c0.f13339a, jv1Var.f9505g.f9928a) ? this.f7441z0.f8396h : -9223372036854775807L;
            qw1 qw1Var = this.P;
            oh ohVar = this.f7417c0.f13339a;
            vz1 vz1Var = jv1Var.f9505g.f9928a;
            float f10 = this.I.zzj().f13198a;
            boolean z8 = this.f7417c0.f13349l;
            ev1 ev1Var = new ev1(qw1Var, ohVar, vz1Var, jW, f10, this.h0, j10);
            fv1 fv1Var = this.f7422f;
            zF = fv1Var.f(ev1Var);
            jv1 jv1Var2 = lv1Var.f10352h;
            if (!zF && jv1Var2.f9503e && jW < 500000 && this.H > 0) {
                jv1Var2.f9499a.i(this.f7417c0.f13356s);
                zF = fv1Var.f(ev1Var);
            }
        } else {
            zF = false;
        }
        this.f7425j0 = zF;
        if (zF) {
            jv1 jv1Var3 = lv1Var.f10354k;
            jv1Var3.getClass();
            gv1 gv1Var = new gv1();
            gv1Var.f8432a = this.f7431p0 - jv1Var3.f9513p;
            float f11 = this.I.zzj().f13198a;
            iz.l(f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f11 == -3.4028235E38f);
            gv1Var.f8433b = f11;
            long j11 = this.f7424i0;
            if (j11 < 0) {
                if (j11 != -9223372036854775807L) {
                    z2 = false;
                    j = j11;
                }
                iz.l(z2);
                gv1Var.f8434c = j;
                hv1 hv1Var = new hv1(gv1Var);
                iz.N(jv1Var3.f9510m == null);
                jv1Var3.f9499a.h(hv1Var);
            } else {
                j = j11;
            }
            z2 = true;
            iz.l(z2);
            gv1Var.f8434c = j;
            hv1 hv1Var2 = new hv1(gv1Var);
            iz.N(jv1Var3.f9510m == null);
            jv1Var3.f9499a.h(hv1Var2);
        }
        R();
    }

    public final void R() {
        jv1 jv1Var = this.M.f10354k;
        boolean z2 = true;
        if (!this.f7425j0 && (jv1Var == null || !jv1Var.f9499a.zze())) {
            z2 = false;
        }
        tv1 tv1Var = this.f7417c0;
        if (z2 != tv1Var.f13345g) {
            this.f7417c0 = tv1Var.f(z2);
        }
    }

    public final tv1 S(vz1 vz1Var, long j, long j10, long j11, boolean z2, int i4) {
        z02 z02Var;
        u uVar;
        List list;
        r71 r71VarF;
        jv1 jv1Var;
        this.f7434s0 = (!this.f7434s0 && j == this.f7417c0.f13356s && vz1Var.equals(this.f7417c0.f13340b)) ? false : true;
        O();
        tv1 tv1Var = this.f7417c0;
        z02 z02Var2 = tv1Var.f13346h;
        u uVar2 = tv1Var.f13347i;
        List list2 = tv1Var.j;
        if (this.N.f13602a) {
            lv1 lv1Var = this.M;
            jv1 jv1Var2 = lv1Var.f10352h;
            z02 z02Var3 = jv1Var2 == null ? z02.f15507d : jv1Var2.f9511n;
            u uVar3 = jv1Var2 == null ? this.f7420e : jv1Var2.f9512o;
            s[] sVarArr = (s[]) uVar3.f13384c;
            r61 r61Var = new r61(4);
            boolean z8 = false;
            for (s sVar : sVarArr) {
                if (sVar != null) {
                    d8 d8Var = sVar.f(0).f9557l;
                    if (d8Var == null) {
                        r61Var.a(new d8(new m7[0]));
                    } else {
                        r61Var.a(d8Var);
                        z8 = true;
                    }
                }
            }
            if (z8) {
                r71VarF = r61Var.f();
            } else {
                s61 s61Var = v61.f13811b;
                r71VarF = r71.f12346e;
            }
            if (jv1Var2 != null) {
                kv1 kv1Var = jv1Var2.f9505g;
                long j12 = kv1Var.f9931d;
                if (j12 != j10) {
                    if (j10 != j12) {
                        kv1Var = new kv1(kv1Var.f9928a, kv1Var.f9929b, kv1Var.f9930c, j10, kv1Var.f9932e, kv1Var.f9933f, kv1Var.f9934g, kv1Var.f9935h);
                    }
                    jv1Var2.f9505g = kv1Var;
                }
            }
            if (!N() && (jv1Var = lv1Var.f10352h) != null) {
                u uVar4 = jv1Var.f9512o;
                int i10 = 0;
                while (true) {
                    aw1[] aw1VarArr = this.f7412a;
                    if (i10 >= 2) {
                        break;
                    }
                    if (uVar4.c(i10)) {
                        if (aw1VarArr[i10].f6354a.f15441b != 1) {
                            break;
                        }
                        ((zv1[]) uVar4.f13383b)[i10].getClass();
                    }
                    i10++;
                }
            }
            z02Var = z02Var3;
            uVar = uVar3;
            list = r71VarF;
        } else {
            if (!vz1Var.equals(tv1Var.f13340b)) {
                uVar2 = this.f7420e;
                z02Var2 = z02.f15507d;
                list2 = r71.f12346e;
            }
            z02Var = z02Var2;
            uVar = uVar2;
            list = list2;
        }
        if (z2) {
            v9 v9Var = this.f7419d0;
            if (!v9Var.f13830c || v9Var.f13831d == 5) {
                v9Var.f13828a = true;
                v9Var.f13830c = true;
                v9Var.f13831d = i4;
            } else {
                iz.l(i4 == 5);
            }
        }
        tv1 tv1Var2 = this.f7417c0;
        return tv1Var2.b(vz1Var, j, j10, j11, W(tv1Var2.f13354q), SystemClock.elapsedRealtime(), z02Var, uVar, list);
    }

    public final void T(boolean[] zArr, long j) {
        aw1[] aw1VarArr;
        long j10;
        iz.N(!N());
        jv1 jv1VarU = this.M.u();
        u uVar = jv1VarU.f9512o;
        int i4 = 0;
        while (true) {
            aw1VarArr = this.f7412a;
            if (i4 >= 2) {
                break;
            }
            if (!uVar.c(i4)) {
                aw1VarArr[i4].a();
            }
            i4++;
        }
        int i10 = 0;
        while (i10 < 2) {
            if (!uVar.c(i10) || aw1VarArr[i10].q(jv1VarU)) {
                j10 = j;
            } else {
                j10 = j;
                U(jv1VarU, i10, zArr[i10], j10);
            }
            i10++;
            j = j10;
        }
    }

    public final void U(jv1 jv1Var, int i4, boolean z2, long j) {
        int iZze;
        int i10;
        aw1 aw1Var = this.f7412a[i4];
        if (aw1Var.f()) {
            return;
        }
        boolean z8 = jv1Var == this.M.f10352h;
        u uVar = jv1Var.f9512o;
        zv1 zv1Var = ((zv1[]) uVar.f13383b)[i4];
        s sVar = ((s[]) uVar.f13384c)[i4];
        boolean z10 = Y() && this.f7417c0.f13343e == 3;
        boolean z11 = !z2 && z10;
        this.f7429n0++;
        s02 s02Var = jv1Var.f9501c[i4];
        long j10 = jv1Var.f9513p;
        vz1 vz1Var = jv1Var.f9505g.f9928a;
        if (sVar != null) {
            iZze = sVar.zze();
            i10 = 0;
        } else {
            iZze = 0;
            i10 = 0;
        }
        jy1[] jy1VarArr = new jy1[iZze];
        while (i10 < iZze) {
            sVar.getClass();
            jy1VarArr[i10] = sVar.f(i10);
            i10++;
        }
        int i11 = aw1Var.f6357d;
        zn0 zn0Var = this.I;
        if (i11 == 0 || i11 == 2 || i11 == 5) {
            aw1Var.f6358e = true;
            yy1 yy1Var = aw1Var.f6354a;
            iz.N(yy1Var.D == 0);
            yy1Var.f15445d = zv1Var;
            yy1Var.M = vz1Var;
            yy1Var.D = 1;
            yy1Var.s0(z11, z8);
            yy1Var.n0(jy1VarArr, s02Var, j, j10, vz1Var);
            yy1Var.K(j, z11, true);
            zn0Var.c(yy1Var);
        } else {
            aw1Var.f6359f = true;
            yy1 yy1Var2 = aw1Var.f6356c;
            yy1Var2.getClass();
            iz.N(yy1Var2.D == 0);
            yy1Var2.f15445d = zv1Var;
            yy1Var2.M = vz1Var;
            yy1Var2.D = 1;
            yy1Var2.s0(z11, z8);
            yy1Var2.n0(jy1VarArr, s02Var, j, j10, vz1Var);
            yy1Var2.K(j, z11, true);
            zn0Var.c(yy1Var2);
        }
        xu1 xu1Var = new xu1(this);
        yy1 yy1VarL = aw1Var.l(jv1Var);
        yy1VarL.getClass();
        yy1VarL.b(11, xu1Var);
        if (z10 && z8) {
            aw1Var.s();
        }
    }

    public final void V(boolean z2) {
        jv1 jv1Var = this.M.f10354k;
        vz1 vz1Var = jv1Var == null ? this.f7417c0.f13340b : jv1Var.f9505g.f9928a;
        boolean zEquals = this.f7417c0.f13348k.equals(vz1Var);
        if (!zEquals) {
            this.f7417c0 = this.f7417c0.g(vz1Var);
        }
        tv1 tv1Var = this.f7417c0;
        tv1Var.f13354q = jv1Var == null ? tv1Var.f13356s : jv1Var.d();
        tv1 tv1Var2 = this.f7417c0;
        tv1Var2.f13355r = W(tv1Var2.f13354q);
        if ((!zEquals || z2) && jv1Var != null && jv1Var.f9503e) {
            X(jv1Var.f9505g.f9928a, jv1Var.f9511n, jv1Var.f9512o);
        }
    }

    public final long W(long j) {
        jv1 jv1Var = this.M.f10354k;
        if (jv1Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.f7431p0 - jv1Var.f9513p));
    }

    public final void X(vz1 vz1Var, z02 z02Var, u uVar) {
        jv1 jv1Var = this.M.f10354k;
        jv1Var.getClass();
        long jW = W(jv1Var.d());
        long j = p(this.f7417c0.f13339a, jv1Var.f9505g.f9928a) ? this.f7441z0.f8396h : -9223372036854775807L;
        oh ohVar = this.f7417c0.f13339a;
        float f10 = this.I.zzj().f13198a;
        boolean z2 = this.f7417c0.f13349l;
        this.f7422f.c(new ev1(this.P, ohVar, vz1Var, jW, f10, this.h0, j), (s[]) uVar.f13384c);
    }

    public final boolean Y() {
        tv1 tv1Var = this.f7417c0;
        return tv1Var.f13349l && tv1Var.f13351n == 0;
    }

    @Override // com.google.android.gms.internal.ads.i1
    public final void a(long j, long j10, jy1 jy1Var, MediaFormat mediaFormat) {
        if (this.Z) {
            this.C.b(37).a();
        }
    }

    @Override // com.google.android.gms.internal.ads.tz1
    public final void b(uz1 uz1Var) {
        this.C.c(8, uz1Var).a();
    }

    public final void c(IOException iOException, int i4) {
        ku1 ku1Var = new ku1(0, iOException, i4, null, -1, null, 4, null, false);
        jv1 jv1Var = this.M.f10352h;
        if (jv1Var != null) {
            ku1Var = ku1Var.b(jv1Var.f9505g.f9928a);
        }
        yv0.I("ExoPlayerImplInternal", "Playback error", ku1Var);
        v(false);
        this.f7417c0 = this.f7417c0.e(ku1Var);
    }

    public final void d(int i4) {
        tv1 tv1Var = this.f7417c0;
        if (tv1Var.f13343e != i4) {
            if (i4 != 2) {
                this.f7436u0 = -9223372036854775807L;
            }
            this.f7417c0 = tv1Var.d(i4);
        }
    }

    public final void e(int i4) {
        v9 v9Var = this.f7419d0;
        tv1 tv1Var = this.f7417c0;
        boolean z2 = v9Var.f13828a | (((tv1) v9Var.f13832e) != tv1Var);
        v9Var.f13828a = z2;
        v9Var.f13832e = tv1Var;
        if (z2) {
            if (!tv1Var.f13339a.g()) {
                tv1 tv1Var2 = this.f7417c0;
                boolean z8 = tv1Var2.f13339a.e(tv1Var2.f13340b.f14018a) != -1;
                Locale locale = Locale.US;
                tv1 tv1Var3 = this.f7417c0;
                iz.P(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", tv1Var3.f13340b.f14018a, tv1Var3.f13339a.getClass().getName(), Integer.valueOf(this.f7417c0.f13339a.a()), Integer.valueOf(i4)), z8);
            }
            v9 v9Var2 = this.f7419d0;
            wu1 wu1Var = (wu1) this.L.f13270b;
            wu1Var.F.g(new yo0(11, wu1Var, v9Var2));
            this.f7419d0 = new v9(this.f7417c0);
        }
    }

    @Override // com.google.android.gms.internal.ads.tz1
    public final /* bridge */ /* synthetic */ void f(t02 t02Var) {
        this.C.c(9, (uz1) t02Var).a();
    }

    public final void g(float f10) {
        this.f7440y0 = f10;
        float f11 = f10 * this.U.f15792g;
        for (int i4 = 0; i4 < 2; i4++) {
            aw1 aw1Var = this.f7412a[i4];
            yy1 yy1Var = aw1Var.f6354a;
            if (yy1Var.f15441b == 1) {
                Float fValueOf = Float.valueOf(f11);
                yy1Var.b(2, fValueOf);
                yy1 yy1Var2 = aw1Var.f6356c;
                if (yy1Var2 != null) {
                    yy1Var2.b(2, fValueOf);
                }
            }
        }
    }

    public final void h(int i4, int i10, int i11, boolean z2) {
        boolean z8;
        if (!z2) {
            z8 = false;
        } else if (i4 != -1) {
            z8 = true;
        } else {
            i4 = -1;
            z8 = false;
        }
        if (i4 == -1) {
            i11 = 2;
        } else if (i11 == 2) {
            i11 = 1;
        }
        boolean z10 = this.Y;
        if (i4 == 0) {
            i10 = 1;
        } else if (i10 == 1) {
            i10 = z10 ? 4 : 0;
        }
        tv1 tv1Var = this.f7417c0;
        if (tv1Var.f13349l == z8 && tv1Var.f13351n == i10 && tv1Var.f13350m == i11) {
            return;
        }
        this.f7417c0 = tv1Var.h(i11, i10, z8);
        A(false, false);
        lv1 lv1Var = this.M;
        for (jv1 jv1Var = lv1Var.f10352h; jv1Var != null; jv1Var = jv1Var.f9510m) {
            for (s sVar : (s[]) jv1Var.f9512o.f13384c) {
            }
        }
        if (!Y()) {
            k();
            l();
            this.f7417c0.getClass();
            lv1Var.q(this.f7431p0);
            return;
        }
        int i12 = this.f7417c0.f13343e;
        aq0 aq0Var = this.C;
        if (i12 != 3) {
            if (i12 == 2) {
                aq0Var.e(2);
                return;
            }
            return;
        }
        zn0 zn0Var = this.I;
        zn0Var.f15720b = true;
        ew1 ew1Var = (ew1) zn0Var.f15721c;
        if (!ew1Var.f7752b) {
            ew1Var.f7754d = SystemClock.elapsedRealtime();
            ew1Var.f7752b = true;
        }
        j();
        aq0Var.e(2);
    }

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
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 20881. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:99)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r26) {
        /*
            Method dump skipped, instruction units count: 2088
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.dv1.handleMessage(android.os.Message):boolean");
    }

    public final void i(boolean z2) {
        vz1 vz1Var = this.M.f10352h.f9505g.f9928a;
        long jS = s(vz1Var, this.f7417c0.f13356s, true, false);
        if (jS != this.f7417c0.f13356s) {
            tv1 tv1Var = this.f7417c0;
            this.f7417c0 = S(vz1Var, jS, tv1Var.f13341c, tv1Var.f13342d, z2, 5);
        }
    }

    public final void j() {
        jv1 jv1Var = this.M.f10352h;
        if (jv1Var == null) {
            return;
        }
        u uVar = jv1Var.f9512o;
        for (int i4 = 0; i4 < 2; i4++) {
            if (uVar.c(i4)) {
                this.f7412a[i4].s();
            }
        }
    }

    public final void k() {
        zn0 zn0Var = this.I;
        zn0Var.f15720b = false;
        ew1 ew1Var = (ew1) zn0Var.f15721c;
        if (ew1Var.f7752b) {
            ew1Var.b(ew1Var.zzg());
            ew1Var.f7752b = false;
        }
        for (int i4 = 0; i4 < 2; i4++) {
            aw1 aw1Var = this.f7412a[i4];
            yy1 yy1Var = aw1Var.f6354a;
            if (aw1.k(yy1Var)) {
                aw1.m(yy1Var);
            }
            yy1 yy1Var2 = aw1Var.f6356c;
            if (yy1Var2 != null && yy1Var2.D != 0) {
                aw1.m(yy1Var2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    public final void l() {
        long j;
        tb tbVarZzj;
        ?? r11;
        long j10;
        long j11;
        long jMax;
        lv1 lv1Var = this.M;
        jv1 jv1Var = lv1Var.f10352h;
        if (jv1Var == null) {
            return;
        }
        long jZzs = jv1Var.f9503e ? jv1Var.f9499a.zzs() : -9223372036854775807L;
        if (jZzs != -9223372036854775807L) {
            if (!jv1Var.b()) {
                lv1Var.y(jv1Var);
                G();
                V(false);
                Q();
            }
            t(true, jZzs);
            if (jZzs != this.f7417c0.f13356s) {
                tv1 tv1Var = this.f7417c0;
                j = -9223372036854775807L;
                r11 = 0;
                this.f7417c0 = S(tv1Var.f13340b, jZzs, tv1Var.f13341c, jZzs, true, 5);
            } else {
                j = -9223372036854775807L;
                r11 = 0;
            }
        } else {
            j = -9223372036854775807L;
            boolean z2 = false;
            zn0 zn0Var = this.I;
            boolean zN = N();
            ew1 ew1Var = (ew1) zn0Var.f15721c;
            yy1 yy1Var = (yy1) zn0Var.f15723e;
            if (yy1Var == null || yy1Var.G() || ((zN && ((yy1) zn0Var.f15723e).D != 2) || (!((yy1) zn0Var.f15723e).F() && (zN || ((yy1) zn0Var.f15723e).p0())))) {
                zn0Var.f15719a = true;
                if (zn0Var.f15720b && !ew1Var.f7752b) {
                    ew1Var.f7754d = SystemClock.elapsedRealtime();
                    ew1Var.f7752b = true;
                }
            } else {
                iv1 iv1Var = (iv1) zn0Var.f15724f;
                iv1Var.getClass();
                long jZzg = iv1Var.zzg();
                if (!zn0Var.f15719a) {
                    ew1Var.b(jZzg);
                    tbVarZzj = iv1Var.zzj();
                    if (!tbVarZzj.equals((tb) ew1Var.f7755e)) {
                        ew1Var.a(tbVarZzj);
                        ((dv1) zn0Var.f15722d).C.c(16, tbVarZzj).a();
                    }
                } else if (jZzg >= ew1Var.zzg()) {
                    zn0Var.f15719a = false;
                    if (zn0Var.f15720b && !ew1Var.f7752b) {
                        ew1Var.f7754d = SystemClock.elapsedRealtime();
                        ew1Var.f7752b = true;
                    }
                    ew1Var.b(jZzg);
                    tbVarZzj = iv1Var.zzj();
                    if (!tbVarZzj.equals((tb) ew1Var.f7755e)) {
                        ew1Var.a(tbVarZzj);
                        ((dv1) zn0Var.f15722d).C.c(16, tbVarZzj).a();
                    }
                } else if (ew1Var.f7752b) {
                    ew1Var.b(ew1Var.zzg());
                    ew1Var.f7752b = false;
                }
            }
            long jZzg2 = zn0Var.zzg();
            this.f7431p0 = jZzg2;
            long j12 = jZzg2 - jv1Var.f9513p;
            long j13 = this.f7417c0.f13356s;
            ArrayList arrayList = this.J;
            if (!arrayList.isEmpty() && !this.f7417c0.f13340b.b()) {
                if (this.f7434s0) {
                    this.f7434s0 = false;
                }
                tv1 tv1Var2 = this.f7417c0;
                tv1Var2.f13339a.e(tv1Var2.f13340b.f14018a);
                int iMin = Math.min(this.f7433r0, arrayList.size());
                if (iMin > 0 && arrayList.get(iMin - 1) != null) {
                    throw new ClassCastException();
                }
                if (iMin < arrayList.size() && arrayList.get(iMin) != null) {
                    throw new ClassCastException();
                }
                this.f7433r0 = iMin;
            }
            if (zn0Var.zzh()) {
                boolean z8 = !this.f7419d0.f13830c;
                tv1 tv1Var3 = this.f7417c0;
                this.f7417c0 = S(tv1Var3.f13340b, j12, tv1Var3.f13341c, j12, z8, 6);
                r11 = z2;
            } else {
                tv1 tv1Var4 = this.f7417c0;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                tv1Var4.f13358u++;
                tv1Var4.f13356s = j12;
                tv1Var4.f13357t = jElapsedRealtime;
                tv1Var4.f13358u++;
                r11 = z2;
            }
        }
        this.f7417c0.f13354q = lv1Var.f10354k.d();
        tv1 tv1Var5 = this.f7417c0;
        tv1Var5.f13355r = W(tv1Var5.f13354q);
        tv1 tv1Var6 = this.f7417c0;
        if (tv1Var6.f13349l && tv1Var6.f13343e == 3 && p(tv1Var6.f13339a, tv1Var6.f13340b)) {
            tv1 tv1Var7 = this.f7417c0;
            float fMax = 1.0f;
            if (tv1Var7.f13352o.f13198a == 1.0f) {
                gu1 gu1Var = this.f7441z0;
                long jO = o(tv1Var7.f13339a, tv1Var7.f13340b.f14018a, tv1Var7.f13356s);
                long j14 = this.f7417c0.f13355r;
                if (gu1Var.f8391c != j) {
                    long j15 = jO - j14;
                    long j16 = gu1Var.f8398k;
                    if (j16 == j) {
                        gu1Var.f8398k = j15;
                        gu1Var.f8399l = 0L;
                    } else {
                        long jMax2 = Math.max(j15, (long) ((j15 * 9.999871E-4f) + (j16 * 0.999f)));
                        gu1Var.f8398k = jMax2;
                        gu1Var.f8399l = (long) ((Math.abs(j15 - jMax2) * 9.999871E-4f) + (gu1Var.f8399l * 0.999f));
                    }
                    if (gu1Var.j != j) {
                        j10 = 1000;
                        if (SystemClock.elapsedRealtime() - gu1Var.j < 1000) {
                            fMax = gu1Var.f8397i;
                        }
                    } else {
                        j10 = 1000;
                    }
                    gu1Var.j = SystemClock.elapsedRealtime();
                    long j17 = (gu1Var.f8399l * 3) + gu1Var.f8398k;
                    if (gu1Var.f8396h > j17) {
                        long jU = zr0.u(j10);
                        float f10 = gu1Var.f8397i - 1.0f;
                        long j18 = gu1Var.f8393e;
                        j11 = jO;
                        float f11 = jU;
                        long j19 = gu1Var.f8396h - (((long) (f10 * f11)) + ((long) (0.029999971f * f11)));
                        long[] jArr = new long[3];
                        jArr[r11] = j17;
                        jArr[1] = j18;
                        jArr[2] = j19;
                        jMax = jArr[r11];
                        for (int i4 = 1; i4 < 3; i4++) {
                            long j20 = jArr[i4];
                            if (j20 > jMax) {
                                jMax = j20;
                            }
                        }
                        gu1Var.f8396h = jMax;
                    } else {
                        j11 = jO;
                        long jMax3 = j11 - ((long) (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, gu1Var.f8397i - 1.0f) / 1.0E-7f));
                        long j21 = gu1Var.f8396h;
                        String str = zr0.f15760a;
                        jMax = Math.max(j21, Math.min(jMax3, j17));
                        gu1Var.f8396h = jMax;
                        long j22 = gu1Var.f8395g;
                        if (j22 != j && jMax > j22) {
                            gu1Var.f8396h = j22;
                            jMax = j22;
                        }
                    }
                    long j23 = j11 - jMax;
                    if (Math.abs(j23) < gu1Var.f8389a) {
                        gu1Var.f8397i = 1.0f;
                        fMax = 1.0f;
                    } else {
                        fMax = Math.max(0.97f, Math.min((j23 * 1.0E-7f) + 1.0f, 1.03f));
                        gu1Var.f8397i = fMax;
                    }
                }
                zn0 zn0Var2 = this.I;
                if (zn0Var2.zzj().f13198a != fMax) {
                    tb tbVar = new tb(fMax, this.f7417c0.f13352o.f13199b);
                    this.C.f(16);
                    this.I.a(tbVar);
                    P(this.f7417c0.f13352o, zn0Var2.zzj().f13198a, r11, r11);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x029b A[EDGE_INSN: B:133:0x029b->B:257:0x04b7 BREAK  A[LOOP:14: B:142:0x02b8->B:148:0x02cd]] */
    /* JADX WARN: Code duplicated, block: B:185:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:197:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:213:0x0409  */
    /* JADX WARN: Code duplicated, block: B:217:0x0415  */
    /* JADX WARN: Code duplicated, block: B:223:0x0432  */
    /* JADX WARN: Code duplicated, block: B:225:0x0447  */
    /* JADX WARN: Code duplicated, block: B:231:0x0455  */
    /* JADX WARN: Code duplicated, block: B:233:0x0458  */
    /* JADX WARN: Code duplicated, block: B:318:0x059d  */
    /* JADX WARN: Code duplicated, block: B:403:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:465:0x07ae A[PHI: r6
      0x07ae: PHI (r6v2 long) = (r6v3 long), (r6v4 long) binds: [B:497:0x0851, B:464:0x07a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:473:0x07c9  */
    /* JADX WARN: Code duplicated, block: B:498:0x0853  */
    /* JADX WARN: Code duplicated, block: B:500:0x0864  */
    /* JADX WARN: Code duplicated, block: B:504:0x0877  */
    /* JADX WARN: Code duplicated, block: B:512:0x0894  */
    /* JADX WARN: Code duplicated, block: B:514:0x0898  */
    /* JADX WARN: Code duplicated, block: B:516:0x08a2 A[LOOP:11: B:515:0x08a0->B:516:0x08a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:521:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:523:0x08be  */
    /* JADX WARN: Code duplicated, block: B:530:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:533:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:535:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:554:0x0926  */
    /* JADX WARN: Code duplicated, block: B:560:0x0938  */
    /* JADX WARN: Code duplicated, block: B:603:0x08e4 A[EDGE_INSN: B:603:0x08e4->B:537:0x08e4 BREAK  A[LOOP:9: B:531:0x08d1->B:536:0x08e0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x08e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:626:0x03d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x03d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x047b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a0  */
    /* JADX WARN: Instruction removed from duplicated block: B:514:0x0898, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r35v0, types: [com.google.android.gms.internal.ads.dv1, com.google.android.gms.internal.ads.tz1] */
    /* JADX WARN: Type inference failed for: r4v99, types: [com.google.android.gms.internal.ads.vv1, com.google.android.gms.internal.ads.yy1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v76, types: [com.google.android.gms.internal.ads.vv1, com.google.android.gms.internal.ads.yy1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v33 */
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
    public final void m() {
        aq0 aq0Var;
        boolean z2;
        boolean z8;
        boolean z10;
        long j;
        boolean z11;
        int i4;
        boolean z12;
        boolean z13;
        int i10;
        int i11;
        aw1[] aw1VarArr;
        tv1 tv1Var;
        jv1 jv1Var;
        gu1 gu1Var;
        long j10;
        long j11;
        int i12;
        boolean zB;
        ew1 ew1Var;
        aw1[] aw1VarArr2;
        boolean z14;
        lv1 lv1Var;
        kv1 kv1VarG;
        jv1 jv1Var2;
        lv1 lv1Var2;
        int i13;
        char c10;
        jv1[] jv1VarArr;
        int i14;
        int i15;
        yy1 yy1Var;
        boolean zC;
        yy1 yy1Var2;
        int i16;
        long j12;
        int i17;
        yy1 yy1Var3;
        yy1 yy1Var4;
        int i18;
        int i19;
        int i20;
        s[] sVarArr;
        jv1 jv1Var3;
        jv1 jv1Var4;
        boolean z15;
        aw1[] aw1VarArr3;
        jv1 jv1VarW;
        jv1 jv1Var5;
        boolean z16;
        int i21;
        aq0 aq0Var2 = this.C;
        long jUptimeMillis = SystemClock.uptimeMillis();
        aq0Var2.f(2);
        tv1 tv1Var2 = this.f7417c0;
        int i22 = tv1Var2.f13343e;
        boolean z17 = true;
        if (i22 == 1 || i22 == 4) {
            return;
        }
        if (tv1Var2.f13339a.g() || !this.N.f13602a) {
            aq0Var = aq0Var2;
            z2 = false;
        } else {
            lv1 lv1Var3 = this.M;
            lv1Var3.q(this.f7431p0);
            jv1 jv1Var6 = lv1Var3.f10354k;
            if (jv1Var6 == null || (!jv1Var6.f9505g.f9935h && jv1Var6.b() && lv1Var3.f10354k.f9505g.f9932e != -9223372036854775807L && lv1Var3.f10356m < 100)) {
                long j13 = this.f7431p0;
                tv1 tv1Var3 = this.f7417c0;
                jv1 jv1Var7 = lv1Var3.f10354k;
                if (jv1Var7 == null) {
                    oh ohVar = tv1Var3.f13339a;
                    vz1 vz1Var = tv1Var3.f13340b;
                    long j14 = tv1Var3.f13341c;
                    long j15 = tv1Var3.f13356s;
                    Object obj = vz1Var.f14018a;
                    ohVar.o(obj, lv1Var3.f10345a);
                    if (vz1Var.b()) {
                        lv1Var2 = lv1Var3;
                        kv1VarG = lv1Var2.h(ohVar, obj, vz1Var.f14019b, vz1Var.f14020c, j14, vz1Var.f14021d);
                    } else {
                        lv1Var2 = lv1Var3;
                        kv1VarG = lv1Var2.i(ohVar, obj, j15, -9223372036854775807L, j14, vz1Var.f14021d);
                    }
                    lv1Var = lv1Var2;
                } else {
                    z17 = true;
                    lv1Var = lv1Var3;
                    kv1VarG = lv1Var.g(tv1Var3.f13339a, jv1Var7, j13);
                }
                if (kv1VarG != null) {
                    jv1 jv1Var8 = lv1Var.f10354k;
                    long j16 = jv1Var8 == null ? 1000000000000L : (jv1Var8.f9513p + jv1Var8.f9505g.f9932e) - kv1VarG.f9929b;
                    int i23 = 0;
                    while (true) {
                        if (i23 >= lv1Var.f10359p.size()) {
                            jv1Var2 = null;
                            break;
                        }
                        kv1 kv1Var = ((jv1) lv1Var.f10359p.get(i23)).f9505g;
                        long j17 = kv1Var.f9932e;
                        long j18 = kv1VarG.f9932e;
                        if ((j17 == -9223372036854775807L || j17 == j18) && kv1Var.f9929b == kv1VarG.f9929b && kv1Var.f9928a.equals(kv1VarG.f9928a)) {
                            jv1Var2 = (jv1) lv1Var.f10359p.remove(i23);
                            break;
                        }
                        i23++;
                    }
                    if (jv1Var2 == null) {
                        dv1 dv1Var = (dv1) lv1Var.f10360q.f11737b;
                        w wVarA = dv1Var.f7422f.a(dv1Var.P);
                        dv1Var.f7437v0.getClass();
                        jv1Var2 = new jv1(dv1Var.f7414b, j16, dv1Var.f7418d, wVarA, dv1Var.N, kv1VarG, dv1Var.f7420e);
                    } else {
                        jv1Var2.f9505g = kv1VarG;
                        jv1Var2.f9513p = j16;
                    }
                    jv1 jv1Var9 = lv1Var.f10354k;
                    if (jv1Var9 == null) {
                        lv1Var.f10352h = jv1Var2;
                        Arrays.fill(lv1Var.f10353i, jv1Var2);
                        Arrays.fill(lv1Var.j, jv1Var2);
                    } else if (jv1Var2 != jv1Var9.f9510m) {
                        jv1Var9.k();
                        jv1Var9.f9510m = jv1Var2;
                    }
                    lv1Var.f10357n = null;
                    lv1Var.f10354k = jv1Var2;
                    lv1Var.f10356m++;
                    lv1Var.d();
                    if (jv1Var2.f9502d) {
                        if (jv1Var2.f9503e) {
                            aq0Var = aq0Var2;
                            aq0Var.c(8, jv1Var2.f9499a).a();
                        }
                        if (lv1Var.f10352h == jv1Var2) {
                            t(true, kv1VarG.f9929b);
                        }
                        V(false);
                    } else {
                        long j19 = kv1VarG.f9929b;
                        jv1Var2.f9502d = z17;
                        jv1Var2.f9499a.c(this, j19);
                    }
                    aq0Var = aq0Var2;
                    if (lv1Var.f10352h == jv1Var2) {
                        t(true, kv1VarG.f9929b);
                    }
                    V(false);
                } else {
                    aq0Var = aq0Var2;
                }
            } else {
                aq0Var = aq0Var2;
                lv1Var = lv1Var3;
            }
            if (this.f7425j0) {
                this.f7425j0 = C(lv1Var.f10354k);
                R();
            } else {
                Q();
            }
            if (!this.g0 && this.T && !this.f7439x0 && !z() && (jv1VarW = lv1Var.w()) != null && jv1VarW.equals(lv1Var.u()) && (jv1Var5 = jv1VarW.f9510m) != null && (z16 = jv1Var5.f9503e)) {
                iz.N(z16);
                if (((long) ((jv1Var5.a() - this.f7431p0) / this.I.zzj().f13198a)) <= 10000000) {
                    int i24 = 0;
                    while (true) {
                        jv1[] jv1VarArr2 = lv1Var.j;
                        if (i24 >= 2) {
                            break;
                        }
                        jv1 jv1Var10 = jv1VarArr2[i24];
                        jv1Var10.getClass();
                        jv1VarArr2[i24] = jv1Var10.f9510m;
                        lv1Var.d();
                        i24++;
                    }
                    jv1 jv1VarW2 = lv1Var.w();
                    if (jv1VarW2 != null) {
                        u uVar = jv1VarW2.f9512o;
                        int i25 = 0;
                        while (true) {
                            aw1[] aw1VarArr4 = this.f7412a;
                            if (i25 >= 2) {
                                break;
                            }
                            if (uVar.c(i25)) {
                                aw1 aw1Var = aw1VarArr4[i25];
                                if (aw1Var.f6356c != null && !aw1Var.n()) {
                                    aw1 aw1Var2 = aw1VarArr4[i25];
                                    iz.N(!aw1Var2.n());
                                    if (aw1.k(aw1Var2.f6354a)) {
                                        i21 = 4;
                                    } else {
                                        yy1 yy1Var5 = aw1Var2.f6356c;
                                        i21 = (yy1Var5 == null || yy1Var5.D == 0) ? aw1Var2.f6357d == 0 ? 2 : 3 : 5;
                                    }
                                    aw1Var2.f6357d = i21;
                                    U(jv1VarW2, i25, false, jv1VarW2.a());
                                }
                            }
                            i25++;
                        }
                        if (z()) {
                            this.f7438w0 = jv1VarW2.f9499a.zzs();
                            if (!jv1VarW2.b()) {
                                lv1Var.y(jv1VarW2);
                                V(false);
                                Q();
                            }
                        }
                    }
                }
            }
            jv1 jv1VarU = lv1Var.u();
            if (jv1VarU == null) {
                i13 = 3;
                c10 = 5;
                break;
            }
            if (jv1VarU.f9510m != null && !this.g0) {
                jv1 jv1VarU2 = lv1Var.u();
                if (!jv1VarU2.f9503e) {
                    i13 = 3;
                    c10 = 5;
                    break;
                }
                aw1[] aw1VarArr5 = this.f7412a;
                int i26 = 0;
                while (true) {
                    if (i26 < 2) {
                        aw1 aw1Var3 = aw1VarArr5[i26];
                        if (aw1Var3.g(jv1VarU2, aw1Var3.f6354a) && aw1Var3.g(jv1VarU2, aw1Var3.f6356c)) {
                            i26++;
                        }
                    } else if (!z() || !Objects.equals(lv1Var.w(), lv1Var.u())) {
                        jv1 jv1Var11 = jv1VarU.f9510m;
                        if (jv1Var11.f9503e || this.f7431p0 >= jv1Var11.a()) {
                            jv1 jv1Var12 = jv1VarU.f9510m;
                            boolean z18 = jv1Var12.f9503e;
                            if (z18) {
                                iz.N(z18);
                                if (((long) ((jv1Var12.a() - this.f7431p0) / this.I.zzj().f13198a)) <= 10000000) {
                                }
                            }
                            u uVar2 = jv1VarU.f9512o;
                            int i27 = 0;
                            while (true) {
                                jv1VarArr = lv1Var.f10353i;
                                if (i27 >= 2) {
                                    break;
                                }
                                jv1[] jv1VarArr3 = lv1Var.j;
                                if (Objects.equals(jv1VarArr3[i27], jv1VarArr[i27])) {
                                    jv1 jv1Var13 = jv1VarArr[i27];
                                    jv1Var13.getClass();
                                    jv1VarArr3[i27] = jv1Var13.f9510m;
                                }
                                jv1 jv1Var14 = jv1VarArr[i27];
                                jv1Var14.getClass();
                                jv1VarArr[i27] = jv1Var14.f9510m;
                                lv1Var.d();
                                jv1VarArr[i27].getClass();
                                i27++;
                            }
                            jv1 jv1Var15 = jv1VarArr[0];
                            jv1Var15.getClass();
                            u uVar3 = jv1Var15.f9512o;
                            oh ohVar2 = this.f7417c0.f13339a;
                            K(ohVar2, jv1Var15.f9505g.f9928a, ohVar2, jv1VarU.f9505g.f9928a, -9223372036854775807L, false);
                            if (jv1Var15.f9503e) {
                                boolean z19 = this.T;
                                if (z19) {
                                    j12 = -9223372036854775807L;
                                    if (this.f7438w0 == -9223372036854775807L) {
                                    }
                                    this.f7438w0 = j12;
                                    if (z19 && !this.f7439x0) {
                                        i20 = 0;
                                        while (true) {
                                            if (i20 < 2) {
                                                i15 = 2;
                                                i14 = 0;
                                                i13 = 3;
                                                c10 = 5;
                                                while (i14 < i15) {
                                                    aw1 aw1Var4 = aw1VarArr5[i14];
                                                    jv1Var15.a();
                                                    yy1Var = aw1Var4.f6354a;
                                                    int i28 = aw1Var4.f6355b;
                                                    zC = uVar2.c(i28);
                                                    boolean zC2 = uVar3.c(i28);
                                                    yy1Var2 = aw1Var4.f6356c;
                                                    if (yy1Var2 != null || (i16 = aw1Var4.f6357d) == 4 || i16 == i13 || (i16 == 0 && aw1.k(yy1Var))) {
                                                        yy1Var2 = yy1Var;
                                                    }
                                                    if (!zC && !yy1Var2.J) {
                                                        int i29 = yy1Var.f15441b;
                                                        zv1 zv1Var = ((zv1[]) uVar2.f13383b)[i28];
                                                        zv1 zv1Var2 = ((zv1[]) uVar3.f13383b)[i28];
                                                        if (!zC2 || !Objects.equals(zv1Var2, zv1Var) || aw1Var4.n()) {
                                                            yy1Var2.J = true;
                                                        }
                                                    }
                                                    i14++;
                                                    i15 = 2;
                                                }
                                                break;
                                            }
                                            if (uVar3.c(i20)) {
                                                int i30 = aw1VarArr5[i20].f6354a.f15441b;
                                                sVarArr = (s[]) uVar3.f13384c;
                                                if (ea.d(sVarArr[i20].zzc().f9560o, sVarArr[i20].zzc().f9556k) || aw1VarArr5[i20].n()) {
                                                }
                                            }
                                            i20++;
                                        }
                                    }
                                    jv1Var15.a();
                                    for (i17 = 0; i17 < 2; i17++) {
                                        aw1 aw1Var5 = aw1VarArr5[i17];
                                        yy1Var3 = aw1Var5.f6354a;
                                        if (aw1.k(yy1Var3) && (i19 = aw1Var5.f6357d) != 5 && i19 != 2) {
                                            yy1Var3.J = true;
                                        }
                                        yy1Var4 = aw1Var5.f6356c;
                                        if (yy1Var4 == null && yy1Var4.D != 0 && (i18 = aw1Var5.f6357d) != 4) {
                                            if (i18 != 3) {
                                                yy1Var4.J = true;
                                            }
                                        }
                                    }
                                    i13 = 3;
                                    if (!jv1Var15.b()) {
                                        lv1Var.y(jv1Var15);
                                        V(false);
                                        Q();
                                    }
                                    c10 = 5;
                                    break;
                                }
                                j12 = -9223372036854775807L;
                                if (jv1Var15.f9499a.zzs() != j12) {
                                    this.f7438w0 = j12;
                                    if (z19) {
                                        i20 = 0;
                                        while (true) {
                                            if (i20 < 2) {
                                                i15 = 2;
                                                i14 = 0;
                                                i13 = 3;
                                                c10 = 5;
                                                while (i14 < i15) {
                                                    aw1 aw1Var6 = aw1VarArr5[i14];
                                                    jv1Var15.a();
                                                    yy1Var = aw1Var6.f6354a;
                                                    int i210 = aw1Var6.f6355b;
                                                    zC = uVar2.c(i210);
                                                    boolean zC3 = uVar3.c(i210);
                                                    yy1Var2 = aw1Var6.f6356c;
                                                    if (yy1Var2 != null) {
                                                        yy1Var2 = yy1Var;
                                                    } else {
                                                        yy1Var2 = yy1Var;
                                                    }
                                                    if (!zC) {
                                                    }
                                                    i14++;
                                                    i15 = 2;
                                                }
                                                break;
                                                break;
                                            }
                                            if (uVar3.c(i20)) {
                                                int i31 = aw1VarArr5[i20].f6354a.f15441b;
                                                sVarArr = (s[]) uVar3.f13384c;
                                                if (ea.d(sVarArr[i20].zzc().f9560o, sVarArr[i20].zzc().f9556k)) {
                                                    continue;
                                                }
                                            }
                                            i20++;
                                        }
                                    }
                                    jv1Var15.a();
                                    while (i17 < 2) {
                                        aw1 aw1Var7 = aw1VarArr5[i17];
                                        yy1Var3 = aw1Var7.f6354a;
                                        if (aw1.k(yy1Var3)) {
                                            yy1Var3.J = true;
                                        }
                                        yy1Var4 = aw1Var7.f6356c;
                                        if (yy1Var4 == null) {
                                        }
                                    }
                                    i13 = 3;
                                    if (!jv1Var15.b()) {
                                        lv1Var.y(jv1Var15);
                                        V(false);
                                        Q();
                                    }
                                    c10 = 5;
                                    break;
                                }
                                i13 = 3;
                            } else {
                                i13 = 3;
                            }
                            c10 = 5;
                            i14 = 0;
                            i15 = 2;
                            while (i14 < i15) {
                                aw1 aw1Var8 = aw1VarArr5[i14];
                                jv1Var15.a();
                                yy1Var = aw1Var8.f6354a;
                                int i211 = aw1Var8.f6355b;
                                zC = uVar2.c(i211);
                                boolean zC4 = uVar3.c(i211);
                                yy1Var2 = aw1Var8.f6356c;
                                if (yy1Var2 != null) {
                                    yy1Var2 = yy1Var;
                                } else {
                                    yy1Var2 = yy1Var;
                                }
                                if (!zC) {
                                }
                                i14++;
                                i15 = 2;
                            }
                            break;
                            break;
                        }
                    }
                    i13 = 3;
                    c10 = 5;
                    break;
                }
            }
            i13 = 3;
            c10 = 5;
            if (jv1VarU.f9505g.f9935h || this.g0) {
                aw1[] aw1VarArr6 = this.f7412a;
                for (int i32 = 0; i32 < 2; i32++) {
                    aw1 aw1Var9 = aw1VarArr6[i32];
                    if (aw1Var9.q(jv1VarU)) {
                        yy1 yy1VarL = aw1Var9.l(jv1VarU);
                        yy1VarL.getClass();
                        if (yy1VarL.p0()) {
                            yy1 yy1VarL2 = aw1Var9.l(jv1VarU);
                            yy1VarL2.getClass();
                            yy1VarL2.J = true;
                        }
                    }
                }
            }
            jv1 jv1VarU3 = lv1Var.u();
            if (jv1VarU3 == null || lv1Var.f10352h == jv1VarU3) {
                break;
            }
            int i33 = 0;
            while (true) {
                if (i33 >= 2) {
                    break;
                    break;
                }
                if (!jv1VarU3.f9506h[i33]) {
                    jv1 jv1VarU4 = lv1Var.u();
                    u uVar4 = jv1VarU4.f9512o;
                    aw1[] aw1VarArr7 = this.f7412a;
                    int i34 = 0;
                    int i35 = 1;
                    for (int i36 = 2; i34 < i36; i36 = 2) {
                        aw1 aw1Var10 = aw1VarArr7[i34];
                        int iO = aw1Var10.o();
                        zn0 zn0Var = this.I;
                        int iJ = aw1Var10.j(aw1Var10.f6354a, jv1VarU4, uVar4, zn0Var);
                        int iJ2 = aw1Var10.j(aw1Var10.f6356c, jv1VarU4, uVar4, zn0Var);
                        if (iJ == 1) {
                            iJ = iJ2;
                        }
                        this.f7429n0 -= iO - aw1Var10.o();
                        i35 &= iJ & 1;
                        i34++;
                    }
                    if (i35 == 0) {
                        break;
                    }
                    for (int i37 = 0; i37 < 2; i37++) {
                        if (uVar4.c(i37) && !aw1VarArr7[i37].q(jv1VarU4)) {
                            U(jv1VarU4, i37, false, jv1VarU4.a());
                        }
                    }
                    D(lv1Var.u());
                    break;
                }
                i33++;
            }
            boolean z20 = false;
            loop5: while (Y() && !this.g0 && (jv1Var3 = lv1Var.f10352h) != null && (jv1Var4 = jv1Var3.f9510m) != null && this.f7431p0 >= jv1Var4.a()) {
                for (int i38 = 0; i38 < 2; i38++) {
                    if (!jv1Var4.f9506h[i38]) {
                        break loop5;
                    }
                }
                if (z20) {
                    e(-1);
                }
                this.f7439x0 = false;
                jv1 jv1VarX = lv1Var.x();
                jv1VarX.getClass();
                if (this.f7417c0.f13340b.f14018a.equals(jv1VarX.f9505g.f9928a.f14018a)) {
                    vz1 vz1Var2 = this.f7417c0.f13340b;
                    if (vz1Var2.f14019b == -1) {
                        vz1 vz1Var3 = jv1VarX.f9505g.f9928a;
                        if (vz1Var3.f14019b != -1 || vz1Var2.f14022e == vz1Var3.f14022e) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                    } else {
                        z15 = false;
                    }
                } else {
                    z15 = false;
                }
                kv1 kv1Var2 = jv1VarX.f9505g;
                vz1 vz1Var4 = kv1Var2.f9928a;
                long j20 = kv1Var2.f9929b;
                this.f7417c0 = S(vz1Var4, j20, kv1Var2.f9931d, j20, !z15, 0);
                O();
                l();
                int i39 = 0;
                while (true) {
                    aw1VarArr3 = this.f7412a;
                    if (i39 >= 2) {
                        break;
                    }
                    if (this.T && aw1VarArr3[i39].n() && jv1VarX.equals(lv1Var.j[i39])) {
                        aw1 aw1Var11 = aw1VarArr3[i39];
                        int i40 = aw1Var11.f6357d;
                        if (i40 == 4 || i40 == 5) {
                            boolean z21 = i40 == 5;
                            ?? r7 = aw1Var11.f6354a;
                            ?? r10 = aw1Var11.f6356c;
                            if (z21) {
                                r10.getClass();
                                r10.b(17, r7);
                            } else {
                                r10.getClass();
                                r7.b(17, r10);
                            }
                            aw1Var11.f6357d = aw1Var11.f6357d == 5 ? 0 : 1;
                        } else if (i40 == 2) {
                            aw1Var11.f6357d = 0;
                        } else if (i40 == 3) {
                            aw1Var11.f6357d = 1;
                        }
                    }
                    i39++;
                }
                if (this.f7417c0.f13343e == 3) {
                    j();
                }
                u uVar5 = lv1Var.f10352h.f9512o;
                for (int i41 = 0; i41 < 2; i41++) {
                    if (uVar5.c(i41)) {
                        aw1 aw1Var12 = aw1VarArr3[i41];
                        yy1 yy1Var6 = aw1Var12.f6354a;
                        if (aw1.k(yy1Var6)) {
                            yy1Var6.p();
                        } else {
                            yy1 yy1Var7 = aw1Var12.f6356c;
                            if (yy1Var7 != null && yy1Var7.D != 0) {
                                yy1Var7.p();
                            }
                        }
                    }
                }
                c10 = 5;
                z20 = true;
            }
            z2 = false;
            this.f7437v0.getClass();
        }
        lv1 lv1Var4 = this.M;
        jv1 jv1Var16 = lv1Var4.f10352h;
        if (jv1Var16 == null) {
            q(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        l();
        if (jv1Var16.f9503e) {
            this.f7432q0 = zr0.u(SystemClock.elapsedRealtime());
            jv1Var16.f9499a.i(this.f7417c0.f13356s - this.H);
            ?? r11 = z2;
            boolean z22 = true;
            z8 = true;
            while (true) {
                aw1VarArr2 = this.f7412a;
                if (r11 >= 2) {
                    break;
                }
                aw1 aw1Var13 = aw1VarArr2[r11];
                if (aw1Var13.o() == 0) {
                    n(r11, z2);
                } else {
                    long j21 = this.f7431p0;
                    boolean z23 = z22;
                    long j22 = this.f7432q0;
                    yy1 yy1Var8 = aw1Var13.f6354a;
                    if (aw1.k(yy1Var8)) {
                        yy1Var8.E(j21, j22);
                    }
                    yy1 yy1Var9 = aw1Var13.f6356c;
                    if (yy1Var9 != null && yy1Var9.D != 0) {
                        yy1Var9.E(j21, j22);
                    }
                    if (z8) {
                        yy1 yy1Var10 = aw1Var13.f6354a;
                        boolean zG = aw1.k(yy1Var10) ? yy1Var10.G() : true;
                        yy1 yy1Var11 = aw1Var13.f6356c;
                        if (yy1Var11 != null && yy1Var11.D != 0) {
                            zG &= yy1Var11.G();
                        }
                        if (zG) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                    } else {
                        z14 = false;
                    }
                    yy1 yy1VarL3 = aw1Var13.l(jv1Var16);
                    boolean z24 = yy1VarL3 == null || yy1VarL3.p0() || yy1VarL3.F() || yy1VarL3.G();
                    n(r11, z24);
                    boolean z25 = z23 && z24;
                    if (!z24) {
                        y(r11);
                    }
                    z22 = z25;
                    z8 = z14;
                }
                z2 = false;
                r11++;
            }
            z10 = z22;
            if (this.Z && !aq0Var.f6314a.hasMessages(37)) {
                int i42 = 0;
                while (true) {
                    if (i42 >= 2) {
                        aq0Var.b(37).a();
                        break;
                    }
                    aw1 aw1Var14 = aw1VarArr2[i42];
                    if (aw1Var14.f()) {
                        yy1 yy1Var12 = aw1Var14.f6354a;
                        if (yy1Var12.f15441b == 2) {
                            boolean zG2 = aw1.k(yy1Var12) ? yy1Var12.G() : true;
                            yy1 yy1Var13 = aw1Var14.f6356c;
                            if (yy1Var13 != null && yy1Var13.D != 0) {
                                zG2 &= yy1Var13.G();
                            }
                            if (!zG2) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i42++;
                }
            }
        } else {
            jv1Var16.f9499a.zzm();
            z8 = true;
            z10 = true;
        }
        long j23 = jv1Var16.f9505g.f9932e;
        if (z8 && jv1Var16.f9503e) {
            j = -9223372036854775807L;
            if (j23 == -9223372036854775807L || j23 <= this.f7417c0.f13356s) {
                if (this.g0) {
                    this.g0 = false;
                    int i43 = this.f7417c0.f13351n;
                    this.f7419d0.b(0);
                    h(this.U.b(this.f7417c0.f13343e, false), i43, 5, false);
                }
                if (jv1Var16.f9505g.f9935h) {
                    d(4);
                    k();
                }
                z11 = true;
            }
            i4 = 2;
            if (this.f7417c0.f13343e == 2) {
                i11 = 0;
                while (true) {
                    aw1VarArr = this.f7412a;
                    if (i11 < i4) {
                        break;
                    }
                    if (aw1VarArr[i11].q(jv1Var16)) {
                        y(i11);
                    }
                    i11++;
                    i4 = 2;
                }
                tv1Var = this.f7417c0;
                if (tv1Var.f13345g && tv1Var.f13355r < 500000 && C(lv1Var4.f10354k) && Y()) {
                    if (this.f7436u0 == j) {
                        this.f7436u0 = SystemClock.elapsedRealtime();
                    } else if (SystemClock.elapsedRealtime() - this.f7436u0 >= 4000) {
                        throw new gp0(0, 4000);
                    }
                    z12 = false;
                } else {
                    z12 = false;
                    this.f7436u0 = j;
                }
            } else {
                z12 = false;
                this.f7436u0 = j;
            }
            if (Y() || this.f7417c0.f13343e != 3) {
                z13 = z12;
            } else {
                z13 = z11;
            }
            this.f7417c0.getClass();
            i10 = this.f7417c0.f13343e;
            if (i10 != 4 && (z13 || i10 == 2 || (i10 == 3 && this.f7429n0 != 0))) {
                q(jUptimeMillis);
            }
            Trace.endSection();
        }
        j = -9223372036854775807L;
        tv1 tv1Var4 = this.f7417c0;
        if (tv1Var4.f13343e != 2) {
            z11 = true;
            if (this.f7417c0.f13343e == 3 && (this.f7429n0 != 0 ? !z10 : !I())) {
                A(Y(), false);
                d(2);
                if (this.h0) {
                    for (jv1Var = lv1Var4.f10352h; jv1Var != null; jv1Var = jv1Var.f9510m) {
                        for (s sVar : (s[]) jv1Var.f9512o.f13384c) {
                        }
                    }
                    gu1Var = this.f7441z0;
                    j10 = gu1Var.f8396h;
                    if (j10 != j) {
                        long j24 = j10 + gu1Var.f8390b;
                        gu1Var.f8396h = j24;
                        j11 = gu1Var.f8395g;
                        if (j11 != j && j24 > j11) {
                            gu1Var.f8396h = j11;
                        }
                        gu1Var.j = j;
                    }
                }
                k();
            }
        } else {
            if (this.f7429n0 == 0) {
                zB = I();
            } else if (z10) {
                if (tv1Var4.f13345g) {
                    jv1 jv1Var17 = lv1Var4.f10352h;
                    long j25 = p(tv1Var4.f13339a, jv1Var17.f9505g.f9928a) ? this.f7441z0.f8396h : j;
                    jv1 jv1Var18 = lv1Var4.f10354k;
                    boolean z26 = jv1Var18.b() && jv1Var18.f9505g.f9935h;
                    boolean z27 = jv1Var18.f9505g.f9928a.b() && !jv1Var18.f9503e;
                    if (!z26 && !z27) {
                        long jW = W(jv1Var18.d());
                        fv1 fv1Var = this.f7422f;
                        qw1 qw1Var = this.P;
                        oh ohVar3 = this.f7417c0.f13339a;
                        vz1 vz1Var5 = jv1Var17.f9505g.f9928a;
                        float f10 = this.I.zzj().f13198a;
                        boolean z28 = this.f7417c0.f13349l;
                        zB = fv1Var.b(new ev1(qw1Var, ohVar3, vz1Var5, jW, f10, this.h0, j25));
                    }
                }
                d(3);
                this.f7435t0 = null;
                if (Y()) {
                    A(false, false);
                    zn0 zn0Var2 = this.I;
                    z11 = true;
                    zn0Var2.f15720b = true;
                    ew1Var = (ew1) zn0Var2.f15721c;
                    if (!ew1Var.f7752b) {
                        ew1Var.f7754d = SystemClock.elapsedRealtime();
                        ew1Var.f7752b = true;
                    }
                    j();
                } else {
                    z11 = true;
                }
            } else {
                z11 = true;
                if (this.f7417c0.f13343e == 3) {
                    A(Y(), false);
                    d(2);
                    if (this.h0) {
                        while (jv1Var != null) {
                            while (i12 < r8) {
                            }
                        }
                        gu1Var = this.f7441z0;
                        j10 = gu1Var.f8396h;
                        if (j10 != j) {
                            long j26 = j10 + gu1Var.f8390b;
                            gu1Var.f8396h = j26;
                            j11 = gu1Var.f8395g;
                            if (j11 != j) {
                                gu1Var.f8396h = j11;
                            }
                            gu1Var.j = j;
                        }
                    }
                    k();
                }
            }
            if (zB) {
                d(3);
                this.f7435t0 = null;
                if (Y()) {
                    A(false, false);
                    zn0 zn0Var3 = this.I;
                    z11 = true;
                    zn0Var3.f15720b = true;
                    ew1Var = (ew1) zn0Var3.f15721c;
                    if (!ew1Var.f7752b) {
                        ew1Var.f7754d = SystemClock.elapsedRealtime();
                        ew1Var.f7752b = true;
                    }
                    j();
                } else {
                    z11 = true;
                }
            } else {
                z11 = true;
                if (this.f7417c0.f13343e == 3) {
                    A(Y(), false);
                    d(2);
                    if (this.h0) {
                        while (jv1Var != null) {
                            while (i12 < r8) {
                            }
                        }
                        gu1Var = this.f7441z0;
                        j10 = gu1Var.f8396h;
                        if (j10 != j) {
                            long j27 = j10 + gu1Var.f8390b;
                            gu1Var.f8396h = j27;
                            j11 = gu1Var.f8395g;
                            if (j11 != j) {
                                gu1Var.f8396h = j11;
                            }
                            gu1Var.j = j;
                        }
                    }
                    k();
                }
            }
        }
        i4 = 2;
        if (this.f7417c0.f13343e == 2) {
            i11 = 0;
            while (true) {
                aw1VarArr = this.f7412a;
                if (i11 < i4) {
                    break;
                    break;
                }
                if (aw1VarArr[i11].q(jv1Var16)) {
                    y(i11);
                }
                i11++;
                i4 = 2;
            }
            tv1Var = this.f7417c0;
            if (tv1Var.f13345g) {
                z12 = false;
                this.f7436u0 = j;
            } else {
                z12 = false;
                this.f7436u0 = j;
            }
        } else {
            z12 = false;
            this.f7436u0 = j;
        }
        if (Y()) {
            z13 = z12;
        } else {
            z13 = z12;
        }
        this.f7417c0.getClass();
        i10 = this.f7417c0.f13343e;
        if (i10 != 4) {
            q(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void n(int i4, boolean z2) {
        boolean[] zArr = this.f7416c;
        if (zArr[i4] != z2) {
            zArr[i4] = z2;
            this.S.g(new b3.a(this, i4, z2));
        }
    }

    public final long o(oh ohVar, Object obj, long j) {
        int i4 = ohVar.o(obj, this.G).f11311c;
        zg zgVar = this.F;
        ohVar.b(i4, zgVar, 0L);
        if (zgVar.f15659d == -9223372036854775807L || !zgVar.b() || !zgVar.f15662g) {
            return -9223372036854775807L;
        }
        long j10 = zgVar.f15660e;
        String str = zr0.f15760a;
        return zr0.u((j10 == -9223372036854775807L ? System.currentTimeMillis() : j10 + SystemClock.elapsedRealtime()) - zgVar.f15659d) - j;
    }

    public final boolean p(oh ohVar, vz1 vz1Var) {
        if (vz1Var.b() || ohVar.g()) {
            return false;
        }
        int i4 = ohVar.o(vz1Var.f14018a, this.G).f11311c;
        zg zgVar = this.F;
        ohVar.b(i4, zgVar, 0L);
        return zgVar.b() && zgVar.f15662g && zgVar.f15659d != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x0092  */
    public final void q(long j) {
        aw1[] aw1VarArr;
        int i4;
        jv1 jv1Var;
        jv1 jv1Var2;
        long j10;
        yy1 yy1Var;
        long jMin;
        yy1 yy1Var2;
        long jMin2 = 1000;
        boolean z2 = false;
        if (this.Q) {
            jMin2 = this.f7417c0.f13343e != 3 ? A0 : 1000L;
            aw1VarArr = this.f7412a;
            for (i4 = 0; i4 < 2; i4++) {
                aw1 aw1Var = aw1VarArr[i4];
                j10 = this.f7431p0;
                yy1Var = aw1Var.f6354a;
                if (aw1.k(yy1Var)) {
                    jMin = yy1Var.Q(j10);
                } else {
                    jMin = Long.MAX_VALUE;
                }
                yy1Var2 = aw1Var.f6356c;
                if (yy1Var2 == null && yy1Var2.D != 0) {
                    jMin = Math.min(jMin, yy1Var2.Q(j10));
                }
                jMin2 = Math.min(jMin2, zr0.t(jMin));
            }
            if (this.f7417c0.k()) {
                jv1Var = this.M.f10352h;
                if (jv1Var != null) {
                    jv1Var2 = jv1Var.f9510m;
                } else {
                    jv1Var2 = null;
                }
                if (jv1Var2 != null) {
                    if (this.f7431p0 + (zr0.u(jMin2) * this.f7417c0.f13352o.f13198a) >= jv1Var2.a()) {
                        jMin2 = Math.min(jMin2, A0);
                    }
                }
            }
        } else if (this.Y) {
            this.X.getClass();
            if (this.f7417c0.f13343e != 3) {
            }
            aw1VarArr = this.f7412a;
            while (i4 < 2) {
                aw1 aw1Var2 = aw1VarArr[i4];
                j10 = this.f7431p0;
                yy1Var = aw1Var2.f6354a;
                if (aw1.k(yy1Var)) {
                    jMin = yy1Var.Q(j10);
                } else {
                    jMin = Long.MAX_VALUE;
                }
                yy1Var2 = aw1Var2.f6356c;
                if (yy1Var2 == null) {
                }
                jMin2 = Math.min(jMin2, zr0.t(jMin));
            }
            if (this.f7417c0.k()) {
                jv1Var = this.M.f10352h;
                if (jv1Var != null) {
                    jv1Var2 = jv1Var.f9510m;
                } else {
                    jv1Var2 = null;
                }
                if (jv1Var2 != null) {
                    if (this.f7431p0 + (zr0.u(jMin2) * this.f7417c0.f13352o.f13198a) >= jv1Var2.a()) {
                        jMin2 = Math.min(jMin2, A0);
                    }
                }
            }
        } else if (this.f7417c0.f13343e != 3 || Y()) {
            jMin2 = A0;
        }
        if (Y() && jMin2 > A0) {
            z2 = true;
        }
        tv1 tv1Var = this.f7417c0;
        if (tv1Var.f13353p != z2) {
            this.f7417c0 = new tv1(tv1Var.f13339a, tv1Var.f13340b, tv1Var.f13341c, tv1Var.f13342d, tv1Var.f13343e, tv1Var.f13344f, tv1Var.f13345g, tv1Var.f13346h, tv1Var.f13347i, tv1Var.j, tv1Var.f13348k, tv1Var.f13349l, tv1Var.f13350m, tv1Var.f13351n, tv1Var.f13352o, tv1Var.f13354q, tv1Var.f13355r, tv1Var.f13356s, tv1Var.f13357t, z2);
        }
        this.C.f6314a.sendEmptyMessageAtTime(2, j + jMin2);
    }

    public final void r(cv1 cv1Var) throws Throwable {
        long jLongValue;
        long j;
        long j10;
        vz1 vz1VarB;
        boolean z2;
        long jMax;
        int i4;
        long j11;
        boolean z8;
        long j12;
        long jG;
        long jS;
        boolean z10;
        tv1 tv1Var;
        vz1 vz1Var;
        oh ohVar;
        long j13;
        long j14;
        long j15;
        boolean z11;
        tv1 tv1Var2;
        int i10;
        if (this.Z) {
            if (this.f7413a0 != null) {
                this.f7415b0++;
                this.f7419d0.b(1);
            }
            this.f7413a0 = cv1Var;
            return;
        }
        this.f7419d0.b(1);
        oh ohVar2 = this.f7417c0.f13339a;
        int i11 = this.f7426k0;
        boolean z12 = this.f7427l0;
        zg zgVar = this.F;
        og ogVar = this.G;
        Pair pairB = B(ohVar2, cv1Var, i11, z12, zgVar, ogVar);
        if (pairB == null) {
            Pair pairX = x(this.f7417c0.f13339a);
            vz1 vz1Var2 = (vz1) pairX.first;
            jLongValue = ((Long) pairX.second).longValue();
            z2 = !this.f7417c0.f13339a.g();
            vz1VarB = vz1Var2;
            jMax = -9223372036854775807L;
            j = -9223372036854775807L;
        } else {
            Object obj = pairB.first;
            jLongValue = ((Long) pairB.second).longValue();
            long j16 = cv1Var.f7017c;
            if (j16 == -9223372036854775807L) {
                j10 = -9223372036854775807L;
                j = -9223372036854775807L;
            } else {
                j = -9223372036854775807L;
                j10 = jLongValue;
            }
            lv1 lv1Var = this.M;
            long j17 = j10;
            tv1 tv1Var3 = this.f7417c0;
            vz1VarB = lv1Var.b(tv1Var3, tv1Var3.f13339a, obj, true, false);
            if (vz1VarB.b()) {
                this.f7417c0.f13339a.o(vz1VarB.f14018a, ogVar);
                int i12 = vz1VarB.f14019b;
                a aVarA = ogVar.f11314f.a(i12);
                int i13 = 0;
                while (true) {
                    int[] iArr = aVarA.f6072d;
                    if (i13 >= iArr.length || (i4 = iArr[i13]) == 0 || i4 == 1) {
                        break;
                    } else {
                        i13++;
                    }
                }
                if (i13 == vz1VarB.f14020c) {
                    ogVar.f11314f.getClass();
                }
                ogVar.f11314f.a(i12).getClass();
                jMax = Math.max(j17, 0L);
                jLongValue = 0;
                z2 = true;
            } else {
                z2 = j16 == -9223372036854775807L;
                jMax = j17;
            }
        }
        try {
            if (this.f7417c0.f13339a.g()) {
                this.f7430o0 = cv1Var;
            } else if (pairB == null) {
                if (this.f7417c0.f13343e != 1) {
                    d(4);
                }
                w(false, true, false, true);
            } else {
                try {
                    try {
                        try {
                            if (vz1VarB.equals(this.f7417c0.f13340b)) {
                                jv1 jv1Var = this.M.f10352h;
                                if (jv1Var == null || !jv1Var.f9503e || jLongValue == 0) {
                                    jG = jLongValue;
                                } else {
                                    oz1 oz1Var = jv1Var.f9499a;
                                    long j18 = zgVar.j;
                                    if (this.Y && j18 != j) {
                                        this.X.getClass();
                                    }
                                    jG = oz1Var.g(jLongValue, this.W);
                                }
                                if (zr0.t(jG) == zr0.t(this.f7417c0.f13356s) && ((i10 = (tv1Var2 = this.f7417c0).f13343e) == 2 || i10 == 3)) {
                                    jLongValue = tv1Var2.f13356s;
                                }
                                this.f7417c0 = S(vz1VarB, j15, j14, j15, z11, 2);
                            }
                            jG = jLongValue;
                            K(ohVar, vz1Var, ohVar, tv1Var.f13340b, j13, true);
                            vz1VarB = vz1Var;
                            j14 = j13;
                            j15 = jS;
                            z11 = z10;
                            this.f7417c0 = S(vz1VarB, j15, j14, j15, z11, 2);
                        } catch (Throwable th2) {
                            th = th2;
                            vz1VarB = vz1Var;
                            j11 = j13;
                            j12 = jS;
                            z8 = z10;
                            this.f7417c0 = S(vz1VarB, j12, j11, j12, z8, 2);
                            throw th;
                        }
                        ohVar = tv1Var.f13339a;
                        j13 = jMax;
                    } catch (Throwable th3) {
                        th = th3;
                        vz1VarB = vz1Var;
                        j11 = jMax;
                        j12 = jS;
                        z8 = z10;
                        this.f7417c0 = S(vz1VarB, j12, j11, j12, z8, 2);
                        throw th;
                    }
                    tv1Var = this.f7417c0;
                    vz1Var = vz1VarB;
                } catch (Throwable th4) {
                    th = th4;
                }
                jS = s(vz1VarB, jG, N(), this.f7417c0.f13343e == 4);
                z10 = z2 | (jLongValue != jS);
            }
            z11 = z2;
            j15 = jLongValue;
            j14 = jMax;
            this.f7417c0 = S(vz1VarB, j15, j14, j15, z11, 2);
        } catch (Throwable th5) {
            th = th5;
            j11 = jMax;
            z8 = z2;
            j12 = jLongValue;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    public final long s(vz1 vz1Var, long j, boolean z2, boolean z8) {
        k();
        boolean z10 = true;
        A(false, true);
        if (z8 || this.f7417c0.f13343e == 3) {
            d(2);
        }
        lv1 lv1Var = this.M;
        jv1 jv1Var = lv1Var.f10352h;
        jv1 jv1Var2 = jv1Var;
        while (jv1Var2 != null && !vz1Var.equals(jv1Var2.f9505g.f9928a)) {
            jv1Var2 = jv1Var2.f9510m;
        }
        if (z2 || jv1Var != jv1Var2 || (jv1Var2 != null && jv1Var2.f9513p + j < 0)) {
            F();
            if (jv1Var2 != null) {
                while (lv1Var.f10352h != jv1Var2) {
                    lv1Var.x();
                }
                lv1Var.y(jv1Var2);
                jv1Var2.f9513p = 1000000000000L;
                iz.N(!N());
                T(new boolean[2], this.M.u().a());
                D(jv1Var2);
            }
        }
        G();
        if (this.Y) {
            aw1[] aw1VarArr = this.f7412a;
            for (int i4 = 0; i4 < 2; i4++) {
                aw1 aw1Var = aw1VarArr[i4];
                if (aw1Var.f() && aw1Var.f6354a.f15441b == 2) {
                    this.Z = true;
                    break;
                }
            }
        }
        if (jv1Var2 != null) {
            lv1Var.y(jv1Var2);
            if (!jv1Var2.f9503e) {
                jv1Var2.f9505g = jv1Var2.f9505g.a(j, -9223372036854775807L);
            } else if (jv1Var2.f9504f) {
                if (this.Y) {
                    this.X.getClass();
                    if (this.f7417c0.f13339a.g() || !jv1Var2.f9505g.f9928a.equals(this.f7417c0.f13340b)) {
                        oz1 oz1Var = jv1Var2.f9499a;
                        j = oz1Var.e(j);
                        oz1Var.i(j - this.H);
                    } else {
                        long j10 = jv1Var2.f9513p + j;
                        aw1[] aw1VarArr2 = this.f7412a;
                        boolean z11 = true;
                        for (int i10 = 0; i10 < 2; i10++) {
                            aw1 aw1Var2 = aw1VarArr2[i10];
                            if (aw1Var2.f()) {
                                yy1 yy1VarL = aw1Var2.l(jv1Var2);
                                z11 &= yy1VarL != null && yy1VarL.n(j10);
                            }
                        }
                        if (z11) {
                            oz1 oz1Var2 = jv1Var2.f9499a;
                            long j11 = this.f7417c0.f13356s;
                            cw1 cw1Var = cw1.f7028b;
                            if (oz1Var2.g(j11, cw1Var) == oz1Var2.g(j, cw1Var)) {
                                z10 = false;
                            } else {
                                oz1 oz1Var3 = jv1Var2.f9499a;
                                j = oz1Var3.e(j);
                                oz1Var3.i(j - this.H);
                            }
                        } else {
                            oz1 oz1Var4 = jv1Var2.f9499a;
                            j = oz1Var4.e(j);
                            oz1Var4.i(j - this.H);
                        }
                    }
                } else {
                    oz1 oz1Var5 = jv1Var2.f9499a;
                    j = oz1Var5.e(j);
                    oz1Var5.i(j - this.H);
                }
            }
            t(z10, j);
            Q();
        } else {
            lv1Var.B();
            t(true, j);
        }
        V(false);
        this.C.e(2);
        return j;
    }

    public final void t(boolean z2, long j) {
        jv1 jv1Var = this.M.f10352h;
        long j10 = j + (jv1Var == null ? 1000000000000L : jv1Var.f9513p);
        this.f7431p0 = j10;
        ((ew1) this.I.f15721c).b(j10);
        for (int i4 = 0; i4 < 2; i4++) {
            aw1 aw1Var = this.f7412a[i4];
            long j11 = this.f7431p0;
            yy1 yy1VarL = aw1Var.l(jv1Var);
            if (yy1VarL != null) {
                yy1VarL.K(j11, false, z2);
            }
        }
        for (jv1 jv1Var2 = r0.f10352h; jv1Var2 != null; jv1Var2 = jv1Var2.f9510m) {
            for (s sVar : (s[]) jv1Var2.f9512o.f13384c) {
            }
        }
    }

    public final void u() {
        for (int i4 = 0; i4 < 2; i4++) {
            aw1 aw1Var = this.f7412a[i4];
            bw1 bw1Var = this.Y ? this.X : null;
            aw1Var.f6354a.b(18, bw1Var);
            yy1 yy1Var = aw1Var.f6356c;
            if (yy1Var != null) {
                yy1Var.b(18, bw1Var);
            }
        }
    }

    public final void v(boolean z2) {
        w(!this.f7428m0, false, true, false);
        this.f7419d0.b(z2 ? 1 : 0);
        this.f7422f.g(this.P);
        this.U.b(1, this.f7417c0.f13349l);
        d(1);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00cb A[PHI: r2 r7 r9
      0x00cb: PHI (r2v2 com.google.android.gms.internal.ads.vz1) = (r2v1 com.google.android.gms.internal.ads.vz1), (r2v8 com.google.android.gms.internal.ads.vz1) binds: [B:36:0x00a1, B:38:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r7v4 long) = (r7v3 long), (r7v18 long) binds: [B:36:0x00a1, B:38:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r9v2 long) = (r9v1 long), (r9v10 long) binds: [B:36:0x00a1, B:38:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    public final void w(boolean z2, boolean z8, boolean z10, boolean z11) {
        long j;
        boolean z12;
        vz1 vz1Var;
        oh ohVar;
        List list;
        this.C.f(2);
        tv1 tv1Var = this.f7417c0;
        if (tv1Var.f13353p) {
            this.f7417c0 = tv1Var.i(SystemClock.elapsedRealtime());
        }
        this.Z = false;
        if (this.f7413a0 != null) {
            this.f7419d0.b(1);
            this.f7413a0 = null;
        }
        this.f7435t0 = null;
        A(false, true);
        zn0 zn0Var = this.I;
        zn0Var.f15720b = false;
        ew1 ew1Var = (ew1) zn0Var.f15721c;
        if (ew1Var.f7752b) {
            ew1Var.b(ew1Var.zzg());
            ew1Var.f7752b = false;
        }
        this.f7431p0 = 1000000000000L;
        try {
            F();
        } catch (ku1 | RuntimeException e10) {
            yv0.I("ExoPlayerImplInternal", "Disable failed.", e10);
        }
        if (z2) {
            aw1[] aw1VarArr = this.f7412a;
            for (int i4 = 0; i4 < 2; i4++) {
                try {
                    aw1VarArr[i4].a();
                } catch (RuntimeException e11) {
                    yv0.I("ExoPlayerImplInternal", "Reset failed.", e11);
                }
            }
        }
        this.f7429n0 = 0;
        tv1 tv1Var2 = this.f7417c0;
        vz1 vz1Var2 = tv1Var2.f13340b;
        long jLongValue = tv1Var2.f13356s;
        if (this.f7417c0.f13340b.b()) {
            j = this.f7417c0.f13341c;
        } else {
            tv1 tv1Var3 = this.f7417c0;
            og ogVar = this.G;
            vz1 vz1Var3 = tv1Var3.f13340b;
            oh ohVar2 = tv1Var3.f13339a;
            if (ohVar2.g() || ohVar2.o(vz1Var3.f14018a, ogVar).f11313e) {
                j = this.f7417c0.f13341c;
            } else {
                j = this.f7417c0.f13356s;
            }
        }
        if (z8) {
            this.f7430o0 = null;
            Pair pairX = x(this.f7417c0.f13339a);
            vz1Var2 = (vz1) pairX.first;
            jLongValue = ((Long) pairX.second).longValue();
            j = -9223372036854775807L;
            z12 = vz1Var2.equals(this.f7417c0.f13340b) ? false : true;
        }
        long j10 = jLongValue;
        long j11 = j;
        lv1 lv1Var = this.M;
        lv1Var.B();
        this.f7425j0 = false;
        oh ohVar3 = this.f7417c0.f13339a;
        if (z10 && (ohVar3 instanceof yv1)) {
            yv1 yv1Var = (yv1) ohVar3;
            u02 u02Var = (u02) this.N.H;
            oh[] ohVarArr = yv1Var.f15418h;
            oh[] ohVarArr2 = new oh[ohVarArr.length];
            for (int i10 = 0; i10 < ohVarArr.length; i10++) {
                ohVarArr2[i10] = new xv1(yv1Var, ohVarArr[i10]);
            }
            yv1 yv1Var2 = new yv1(ohVarArr2, yv1Var.f15419i, u02Var);
            if (vz1Var2.f14019b != -1) {
                Object obj = vz1Var2.f14018a;
                og ogVar2 = this.G;
                yv1Var2.o(obj, ogVar2);
                zg zgVar = this.F;
                yv1Var2.b(ogVar2.f11311c, zgVar, 0L);
                if (zgVar.b()) {
                    ohVar = yv1Var2;
                    vz1Var = new vz1(obj, vz1Var2.f14021d);
                } else {
                    vz1Var = vz1Var2;
                    ohVar = yv1Var2;
                }
            } else {
                vz1Var = vz1Var2;
                ohVar = yv1Var2;
            }
        } else {
            vz1Var = vz1Var2;
            ohVar = ohVar3;
        }
        tv1 tv1Var4 = this.f7417c0;
        int i11 = tv1Var4.f13343e;
        ku1 ku1Var = z11 ? null : tv1Var4.f13344f;
        z02 z02Var = z12 ? z02.f15507d : tv1Var4.f13346h;
        u uVar = z12 ? this.f7420e : tv1Var4.f13347i;
        if (z12) {
            s61 s61Var = v61.f13811b;
            list = r71.f12346e;
        } else {
            list = tv1Var4.j;
        }
        this.f7417c0 = new tv1(ohVar, vz1Var, j11, j10, i11, ku1Var, false, z02Var, uVar, list, vz1Var, tv1Var4.f13349l, tv1Var4.f13350m, tv1Var4.f13351n, tv1Var4.f13352o, j10, 0L, j10, 0L, false);
        if (z10) {
            lv1Var.r();
            uk0 uk0Var = this.N;
            HashMap map = (HashMap) uk0Var.D;
            for (qv1 qv1Var : map.values()) {
                try {
                    qv1Var.f12180a.q(qv1Var.f12181b);
                } catch (RuntimeException e12) {
                    yv0.I("MediaSourceList", "Failed to release child source.", e12);
                }
                ez1 ez1Var = qv1Var.f12180a;
                pv1 pv1Var = qv1Var.f12182c;
                ez1Var.l(pv1Var);
                ez1Var.m(pv1Var);
            }
            map.clear();
            ((HashSet) uk0Var.E).clear();
            uk0Var.f13602a = false;
        }
    }

    public final Pair x(oh ohVar) {
        int i4;
        long j = 0;
        if (ohVar.g()) {
            return Pair.create(tv1.f13338v, 0L);
        }
        int iK = ohVar.k(this.f7427l0);
        zg zgVar = this.F;
        og ogVar = this.G;
        Pair pairM = ohVar.m(zgVar, ogVar, iK, -9223372036854775807L);
        vz1 vz1VarB = this.M.b(this.f7417c0, ohVar, pairM.first, true, false);
        long jLongValue = ((Long) pairM.second).longValue();
        if (vz1VarB.b()) {
            ohVar.o(vz1VarB.f14018a, ogVar);
            int i10 = vz1VarB.f14020c;
            a aVarA = ogVar.f11314f.a(vz1VarB.f14019b);
            int i11 = 0;
            while (true) {
                int[] iArr = aVarA.f6072d;
                if (i11 >= iArr.length || (i4 = iArr[i11]) == 0 || i4 == 1) {
                    break;
                }
                i11++;
            }
            if (i10 == i11) {
                ogVar.f11314f.getClass();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(vz1VarB, Long.valueOf(j));
    }

    public final void y(int i4) {
        aw1 aw1Var = this.f7412a[i4];
        try {
            jv1 jv1Var = this.M.f10352h;
            if (jv1Var == null) {
                throw null;
            }
            yy1 yy1VarL = aw1Var.l(jv1Var);
            yy1VarL.getClass();
            s02 s02Var = yy1VarL.E;
            s02Var.getClass();
            s02Var.zzd();
        } catch (IOException | RuntimeException e10) {
            int i10 = aw1Var.f6354a.f15441b;
            throw e10;
        }
    }

    public final boolean z() {
        if (!this.T) {
            return false;
        }
        for (int i4 = 0; i4 < 2; i4++) {
            if (this.f7412a[i4].n()) {
                return true;
            }
        }
        return false;
    }
}
