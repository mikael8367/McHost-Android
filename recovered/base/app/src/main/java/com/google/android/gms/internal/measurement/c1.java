package com.google.android.gms.internal.measurement;

import android.app.ActivityManager;
import android.util.Log;
import com.google.android.gms.internal.ads.uo1;
import com.google.android.gms.internal.ads.ur;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c1 implements a2, com.google.android.gms.common.api.internal.k, ka.j, Continuation, l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c1 f17073b = new c1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c1 f17074c = new c1(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c1 f17075d = new c1(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ c1 f17076e = new c1(10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c1 f17077f = new c1(12);
    public static final /* synthetic */ c1 C = new c1(16);

    public /* synthetic */ c1(int i4) {
        this.f17078a = i4;
    }

    public static final p1 a(long j, Object obj) {
        p1 p1Var = (p1) v2.i(j, obj);
        if (((m0) p1Var).f17442a) {
            return p1Var;
        }
        int size = p1Var.size();
        p1 p1VarZzg = p1Var.zzg(size == 0 ? 10 : size + size);
        v2.j(obj, j, p1VarZzg);
        return p1VarZzg;
    }

    public static dg b(String str) {
        boolean z2;
        kg kgVarB0;
        gg ggVar = fg.f17200e;
        jg jgVarC = wf.c();
        kg kgVar = jgVarC.f17371b;
        if (kgVar == cg.C) {
            kgVar = null;
            wf.b(jgVarC, null);
            z2 = true;
        } else {
            z2 = false;
        }
        if (kgVar == null) {
            UUID uuidB = xf.f17800c.b();
            String strK = rf.k(uuidB);
            ur urVar = ag.C;
            la.i iVar = (la.i) wf.f17763a.get();
            if (!iVar.isEmpty()) {
                iVar.forEach(new zf(1));
            }
            kgVarB0 = new bg(uuidB, strK, str, ggVar, urVar, jgVarC);
        } else {
            kgVarB0 = kgVar instanceof tf ? ((tf) kgVar).b0(str, ggVar, false, jgVarC) : kgVar.h0(str, ggVar, jgVarC);
        }
        wf.b(jgVarC, kgVarB0);
        return new dg(kgVarB0, z2);
    }

    public static final x1 c(Object obj, Object obj2) {
        x1 x1VarC = (x1) obj;
        x1 x1Var = (x1) obj2;
        if (!x1Var.isEmpty()) {
            if (!x1VarC.f17782a) {
                x1VarC = x1VarC.c();
            }
            x1VarC.e();
            if (!x1Var.isEmpty()) {
                x1VarC.putAll(x1Var);
            }
        }
        return x1VarC;
    }

    public static /* bridge */ q2 d(Object obj) {
        f1 f1Var = (f1) obj;
        q2 q2Var = f1Var.zzc;
        if (q2Var != q2.f17569f) {
            return q2Var;
        }
        q2 q2VarA = q2.a();
        f1Var.zzc = q2VarA;
        return q2VarA;
    }

    public static boolean e(int i4, androidx.datastore.preferences.protobuf.k kVar, Object obj) throws r1 {
        uo1 uo1Var = (uo1) kVar.f1326e;
        int i10 = kVar.f1323b;
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        if (i12 == 0) {
            kVar.j0(0);
            ((q2) obj).d(i11 << 3, Long.valueOf(uo1Var.K()));
            return true;
        }
        if (i12 == 1) {
            kVar.j0(1);
            ((q2) obj).d((i11 << 3) | 1, Long.valueOf(uo1Var.N()));
            return true;
        }
        if (i12 == 2) {
            ((q2) obj).d((i11 << 3) | 2, kVar.X0());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                if (i4 != 0) {
                    return false;
                }
                throw new r1("Protocol message end-group tag did not match expected tag.");
            }
            if (i12 != 5) {
                throw new q1();
            }
            kVar.j0(5);
            ((q2) obj).d(5 | (i11 << 3), Integer.valueOf(uo1Var.O()));
            return true;
        }
        q2 q2VarA = q2.a();
        int i13 = i11 << 3;
        int i14 = i4 + 1;
        if (i14 >= 100) {
            throw new r1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (kVar.z0() != Integer.MAX_VALUE && e(i14, kVar, q2VarA)) {
        }
        if ((i13 | 4) != kVar.f1323b) {
            throw new r1("Protocol message end-group tag did not match expected tag.");
        }
        if (q2VarA.f17574e) {
            q2VarA.f17574e = false;
        }
        ((q2) obj).d(i13 | 3, q2VarA);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.k
    public /* synthetic */ void accept(Object obj, Object obj2) {
        int i4 = va.H;
    }

    @Override // ka.j
    public Object get() {
        switch (this.f17078a) {
            case 12:
                Object obj = ib.j;
                ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(kb.f17387a);
                return scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof pa.s0 ? (pa.s0) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new pa.v0(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
            default:
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                boolean z2 = false;
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    int i4 = runningAppProcessInfo.importance;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 17);
                    sb2.append("Memory state is: ");
                    sb2.append(i4);
                    Log.i("PhenotypeProcessReaper", sb2.toString());
                    if (runningAppProcessInfo.importance >= 400) {
                        z2 = true;
                    }
                } catch (RuntimeException e10) {
                    Log.w("PhenotypeProcessReaper", "Failed to retrieve memory state, not killing process.", e10);
                }
                return new Boolean(z2);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        f1 f1VarF;
        la laVar = (la) task.getResult();
        tb tbVarZ = ub.z();
        String str = laVar.f17409a;
        tbVarZ.c();
        ((ub) tbVarZ.f17106b).A(str);
        String str2 = laVar.f17411c;
        tbVarZ.c();
        ((ub) tbVarZ.f17106b).C(str2);
        boolean z2 = laVar.f17414f;
        tbVarZ.c();
        ((ub) tbVarZ.f17106b).F(z2);
        long j = laVar.C;
        tbVarZ.c();
        ((ub) tbVarZ.f17106b).G(j);
        byte[] bArr = laVar.f17410b;
        if (bArr != null) {
            q0 q0VarI = r0.i(bArr, 0, bArr.length);
            tbVarZ.c();
            ((ub) tbVarZ.f17106b).B(q0VarI);
        }
        for (ka kaVar : laVar.f17412d) {
            for (oa oaVar : kaVar.f17384b) {
                int i4 = oaVar.C;
                String str3 = oaVar.f17512a;
                if (i4 == 1) {
                    vb vbVarZ = wb.z();
                    vbVarZ.i(str3);
                    if (i4 != 1) {
                        throw new IllegalArgumentException("Not a long type");
                    }
                    long j10 = oaVar.f17513b;
                    vbVarZ.c();
                    ((wb) vbVarZ.f17106b).C(j10);
                    f1VarF = vbVarZ.f();
                } else if (i4 == 2) {
                    vb vbVarZ2 = wb.z();
                    vbVarZ2.i(str3);
                    if (i4 != 2) {
                        throw new IllegalArgumentException("Not a boolean type");
                    }
                    boolean z8 = oaVar.f17514c;
                    vbVarZ2.c();
                    ((wb) vbVarZ2.f17106b).D(z8);
                    f1VarF = vbVarZ2.f();
                } else if (i4 == 3) {
                    vb vbVarZ3 = wb.z();
                    vbVarZ3.i(str3);
                    if (i4 != 3) {
                        throw new IllegalArgumentException("Not a double type");
                    }
                    double d10 = oaVar.f17515d;
                    vbVarZ3.c();
                    ((wb) vbVarZ3.f17106b).E(d10);
                    f1VarF = vbVarZ3.f();
                } else if (i4 == 4) {
                    vb vbVarZ4 = wb.z();
                    vbVarZ4.i(str3);
                    if (i4 != 4) {
                        throw new IllegalArgumentException("Not a String type");
                    }
                    String str4 = oaVar.f17516e;
                    w8.z.h(str4);
                    vbVarZ4.c();
                    ((wb) vbVarZ4.f17106b).F(str4);
                    f1VarF = vbVarZ4.f();
                } else {
                    if (i4 != 5) {
                        throw new IllegalArgumentException(s.f0.m(i4, "Unrecognized flag type: ", new StringBuilder(String.valueOf(i4).length() + 24)));
                    }
                    vb vbVarZ5 = wb.z();
                    vbVarZ5.i(str3);
                    if (i4 != 5) {
                        throw new IllegalArgumentException("Not a bytes type");
                    }
                    byte[] bArr2 = oaVar.f17517f;
                    w8.z.h(bArr2);
                    q0 q0VarI2 = r0.i(bArr2, 0, bArr2.length);
                    vbVarZ5.c();
                    ((wb) vbVarZ5.f17106b).G(q0VarI2);
                    f1VarF = vbVarZ5.f();
                }
                tbVarZ.c();
                ((ub) tbVarZ.f17106b).D((wb) f1VarF);
            }
            String[] strArr = kaVar.f17385c;
            if (strArr != null) {
                for (String str5 : strArr) {
                    tbVarZ.c();
                    ((ub) tbVarZ.f17106b).E(str5);
                }
            }
        }
        return (ub) tbVarZ.f();
    }

    @Override // com.google.android.gms.internal.measurement.a2
    public boolean zzb(Class cls) {
        switch (this.f17078a) {
            case 0:
                return f1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.measurement.a2
    public j2 zzc(Class cls) {
        switch (this.f17078a) {
            case 0:
                if (!f1.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (j2) f1.n(cls.asSubclass(f1.class)).s(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
