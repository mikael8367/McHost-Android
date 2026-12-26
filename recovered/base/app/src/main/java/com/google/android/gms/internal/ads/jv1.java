package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oz1 f9499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f9500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s02[] f9501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public kv1 f9505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f9506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f9507i;
    public final yy1[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f9508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final uk0 f9509l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public jv1 f9510m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public z02 f9511n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u f9512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f9513p;

    public jv1(yy1[] yy1VarArr, long j, q qVar, w wVar, uk0 uk0Var, kv1 kv1Var, u uVar) {
        this.j = yy1VarArr;
        this.f9513p = j;
        this.f9508k = qVar;
        this.f9509l = uk0Var;
        vz1 vz1Var = kv1Var.f9928a;
        this.f9500b = vz1Var.f14018a;
        this.f9505g = kv1Var;
        this.f9511n = z02.f15507d;
        this.f9512o = uVar;
        this.f9501c = new s02[2];
        this.f9506h = new boolean[2];
        this.f9507i = new boolean[2];
        long j10 = kv1Var.f9929b;
        uk0Var.getClass();
        int i4 = yv1.f15411k;
        Pair pair = (Pair) vz1Var.f14018a;
        Object obj = pair.first;
        vz1 vz1VarA = vz1Var.a(pair.second);
        rv1 rv1Var = (rv1) ((HashMap) uk0Var.f13607f).get(obj);
        rv1Var.getClass();
        ((HashSet) uk0Var.E).add(rv1Var);
        qv1 qv1Var = (qv1) ((HashMap) uk0Var.D).get(rv1Var);
        if (qv1Var != null) {
            qv1Var.f12180a.o(qv1Var.f12181b);
        }
        rv1Var.f12544c.add(vz1VarA);
        oz1 oz1VarC = rv1Var.f12542a.c(vz1VarA, wVar, j10);
        ((IdentityHashMap) uk0Var.f13606e).put(oz1VarC, rv1Var);
        uk0Var.h();
        this.f9499a = oz1VarC;
    }

    public final long a() {
        return this.f9505g.f9929b + this.f9513p;
    }

    public final boolean b() {
        if (this.f9503e) {
            return !this.f9504f || this.f9499a.zzb() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean c() {
        if (this.f9503e) {
            return b() || d() - this.f9505g.f9929b >= -9223372036854775807L;
        }
        return false;
    }

    public final long d() {
        if (!this.f9503e) {
            return this.f9505g.f9929b;
        }
        long jZzb = this.f9504f ? this.f9499a.zzb() : Long.MIN_VALUE;
        return jZzb == Long.MIN_VALUE ? this.f9505g.f9932e : jZzb;
    }

    public final void e(oh ohVar) {
        this.f9503e = true;
        this.f9511n = this.f9499a.zzn();
        u uVarF = f(ohVar);
        kv1 kv1Var = this.f9505g;
        long jMax = kv1Var.f9929b;
        long j = kv1Var.f9932e;
        if (j != -9223372036854775807L && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jG = g(uVarF, jMax, false, new boolean[2]);
        long j10 = this.f9513p;
        kv1 kv1Var2 = this.f9505g;
        this.f9513p = (kv1Var2.f9929b - jG) + j10;
        this.f9505g = kv1Var2.a(jG, kv1Var2.f9930c);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x027e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0440  */
    /* JADX WARN: Code duplicated, block: B:205:0x0446  */
    /* JADX WARN: Code duplicated, block: B:217:0x0465  */
    /* JADX WARN: Code duplicated, block: B:219:0x046a  */
    /* JADX WARN: Code duplicated, block: B:222:0x048b  */
    /* JADX WARN: Code duplicated, block: B:224:0x048f  */
    /* JADX WARN: Code duplicated, block: B:227:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:232:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:234:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:235:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:238:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:240:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:246:0x0506  */
    /* JADX WARN: Code duplicated, block: B:248:0x050b  */
    /* JADX WARN: Code duplicated, block: B:249:0x050e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0530  */
    /* JADX WARN: Code duplicated, block: B:256:0x0536  */
    /* JADX WARN: Code duplicated, block: B:258:0x053f  */
    /* JADX WARN: Code duplicated, block: B:261:0x054b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0555  */
    /* JADX WARN: Code duplicated, block: B:268:0x0572  */
    /* JADX WARN: Code duplicated, block: B:270:0x057e  */
    /* JADX WARN: Code duplicated, block: B:271:0x0581  */
    /* JADX WARN: Code duplicated, block: B:274:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:276:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:279:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:281:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:290:0x05ff A[LOOP:21: B:288:0x05f9->B:290:0x05ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:294:0x0621  */
    /* JADX WARN: Code duplicated, block: B:296:0x0627  */
    /* JADX WARN: Code duplicated, block: B:301:0x0642  */
    /* JADX WARN: Code duplicated, block: B:303:0x064a  */
    /* JADX WARN: Code duplicated, block: B:304:0x064d  */
    /* JADX WARN: Code duplicated, block: B:308:0x065e  */
    /* JADX WARN: Code duplicated, block: B:312:0x0672  */
    /* JADX WARN: Code duplicated, block: B:314:0x0676  */
    /* JADX WARN: Code duplicated, block: B:325:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:327:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:329:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:339:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:341:0x0702  */
    /* JADX WARN: Code duplicated, block: B:342:0x0707  */
    /* JADX WARN: Code duplicated, block: B:347:0x0718  */
    /* JADX WARN: Code duplicated, block: B:350:0x071f  */
    /* JADX WARN: Code duplicated, block: B:352:0x0731  */
    /* JADX WARN: Code duplicated, block: B:354:0x073c  */
    /* JADX WARN: Code duplicated, block: B:359:0x0756  */
    /* JADX WARN: Code duplicated, block: B:361:0x076a  */
    /* JADX WARN: Code duplicated, block: B:362:0x076e  */
    /* JADX WARN: Code duplicated, block: B:366:0x078d  */
    /* JADX WARN: Code duplicated, block: B:368:0x0797  */
    /* JADX WARN: Code duplicated, block: B:369:0x079a  */
    /* JADX WARN: Code duplicated, block: B:372:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:374:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:377:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:379:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:382:0x07dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:392:0x0827 A[LOOP:34: B:390:0x0823->B:392:0x0827, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:396:0x0860  */
    /* JADX WARN: Code duplicated, block: B:398:0x0866  */
    /* JADX WARN: Code duplicated, block: B:400:0x086a  */
    /* JADX WARN: Code duplicated, block: B:401:0x0871  */
    /* JADX WARN: Code duplicated, block: B:403:0x0877  */
    /* JADX WARN: Code duplicated, block: B:405:0x087b  */
    /* JADX WARN: Code duplicated, block: B:406:0x087e  */
    /* JADX WARN: Code duplicated, block: B:411:0x0889 A[LOOP:36: B:410:0x0887->B:411:0x0889, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:452:0x04b1 A[EDGE_INSN: B:452:0x04b1->B:229:0x04b1 BREAK  A[LOOP:14: B:220:0x0486->B:228:0x04ae], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:455:0x04fd A[EDGE_INSN: B:455:0x04fd->B:244:0x04fd BREAK  A[LOOP:15: B:230:0x04b5->B:243:0x04f4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x04e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x05bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x0562 A[EDGE_INSN: B:466:0x0562->B:266:0x0562 BREAK  A[LOOP:19: B:259:0x0544->B:265:0x055a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x055a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x05d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x062c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x0662 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:482:0x06ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:494:0x0741 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x0467 -> B:200:0x043b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:219:0x046a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final com.google.android.gms.internal.ads.u f(com.google.android.gms.internal.ads.oh r33) {
        /*
            Method dump skipped, instruction units count: 2191
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.jv1.f(com.google.android.gms.internal.ads.oh):com.google.android.gms.internal.ads.u");
    }

    public final long g(u uVar, long j, boolean z2, boolean[] zArr) {
        yy1[] yy1VarArr;
        int i4 = 0;
        while (true) {
            boolean z8 = true;
            if (i4 >= uVar.f13382a) {
                break;
            }
            if (z2 || !uVar.e(this.f9512o, i4)) {
                z8 = false;
            }
            this.f9507i[i4] = z8;
            i4++;
        }
        int i10 = 0;
        while (true) {
            yy1VarArr = this.j;
            if (i10 >= 2) {
                break;
            }
            yy1VarArr[i10].getClass();
            i10++;
        }
        k();
        this.f9512o = uVar;
        if (this.f9510m == null) {
            int i11 = 0;
            while (true) {
                u uVar2 = this.f9512o;
                if (i11 >= uVar2.f13382a) {
                    break;
                }
                uVar2.c(i11);
                s sVar = ((s[]) this.f9512o.f13384c)[i11];
                i11++;
            }
        }
        s[] sVarArr = (s[]) uVar.f13384c;
        oz1 oz1Var = this.f9499a;
        boolean[] zArr2 = this.f9507i;
        s02[] s02VarArr = this.f9501c;
        long jD = oz1Var.d(sVarArr, zArr2, s02VarArr, zArr, j);
        for (int i12 = 0; i12 < 2; i12++) {
            yy1VarArr[i12].getClass();
        }
        this.f9504f = false;
        for (int i13 = 0; i13 < 2; i13++) {
            if (s02VarArr[i13] != null) {
                iz.N(uVar.c(i13));
                yy1VarArr[i13].getClass();
                this.f9504f = true;
            } else {
                iz.N(sVarArr[i13] == null);
            }
        }
        return jD;
    }

    public final void h() {
        k();
        uk0 uk0Var = this.f9509l;
        oz1 oz1Var = this.f9499a;
        try {
            IdentityHashMap identityHashMap = (IdentityHashMap) uk0Var.f13606e;
            rv1 rv1Var = (rv1) identityHashMap.remove(oz1Var);
            rv1Var.getClass();
            rv1Var.f12542a.b(oz1Var);
            rv1Var.f12544c.remove(oz1Var.f11445a);
            if (!identityHashMap.isEmpty()) {
                uk0Var.h();
            }
            uk0Var.l(rv1Var);
        } catch (RuntimeException e10) {
            yv0.I("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public final z02 i() {
        return this.f9511n;
    }

    public final u j() {
        return this.f9512o;
    }

    public final void k() {
        if (this.f9510m != null) {
            return;
        }
        int i4 = 0;
        while (true) {
            u uVar = this.f9512o;
            if (i4 >= uVar.f13382a) {
                return;
            }
            uVar.c(i4);
            s sVar = ((s[]) this.f9512o.f13384c)[i4];
            i4++;
        }
    }
}
