package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uk0 implements ja0 {
    public final Object C;
    public final Object D;
    public final Object E;
    public final Object F;
    public final Object G;
    public Object H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f13606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f13607f;

    public uk0(Context context, yd0 yd0Var, rq0 rq0Var, a8.a aVar, hq0 hq0Var, my myVar, u00 u00Var, vp vpVar, boolean z2, oi0 oi0Var, qe0 qe0Var, se0 se0Var) {
        this.f13603b = context;
        this.f13604c = yd0Var;
        this.f13605d = rq0Var;
        this.f13606e = aVar;
        this.f13607f = hq0Var;
        this.C = myVar;
        this.D = u00Var;
        this.E = vpVar;
        this.f13602a = z2;
        this.F = oi0Var;
        this.G = qe0Var;
        this.H = se0Var;
    }

    public oh a(List list, int i4, int i10) {
        ArrayList arrayList = (ArrayList) this.f13605d;
        iz.l(i4 >= 0 && i4 <= i10 && i10 <= arrayList.size());
        iz.l(list.size() == i10 - i4);
        for (int i11 = i4; i11 < i10; i11++) {
            ((rv1) arrayList.get(i11)).f12542a.a((x4) list.get(i11 - i4));
        }
        return c();
    }

    public void b() {
        iz.N(!this.f13602a);
        int i4 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.f13605d;
            if (i4 >= arrayList.size()) {
                this.f13602a = true;
                return;
            }
            rv1 rv1Var = (rv1) arrayList.get(i4);
            k(rv1Var);
            ((HashSet) this.E).add(rv1Var);
            i4++;
        }
    }

    public oh c() {
        ArrayList arrayList = (ArrayList) this.f13605d;
        if (arrayList.isEmpty()) {
            return oh.f11325a;
        }
        int iA = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            rv1 rv1Var = (rv1) arrayList.get(i4);
            rv1Var.f12545d = iA;
            iA += rv1Var.f12542a.f12579o.f10727b.a();
        }
        return new yv1(arrayList, (u02) this.H);
    }

    public oh d(List list, u02 u02Var) {
        ArrayList arrayList = (ArrayList) this.f13605d;
        j(0, arrayList.size());
        return e(arrayList.size(), list, u02Var);
    }

    public oh e(int i4, List list, u02 u02Var) {
        ArrayList arrayList = (ArrayList) this.f13605d;
        if (!list.isEmpty()) {
            this.H = u02Var;
            for (int i10 = i4; i10 < list.size() + i4; i10++) {
                rv1 rv1Var = (rv1) list.get(i10 - i4);
                if (i10 > 0) {
                    rv1 rv1Var2 = (rv1) arrayList.get(i10 - 1);
                    rv1Var.f12545d = rv1Var2.f12542a.f12579o.f10727b.a() + rv1Var2.f12545d;
                    rv1Var.f12546e = false;
                    rv1Var.f12544c.clear();
                } else {
                    rv1Var.f12545d = 0;
                    rv1Var.f12546e = false;
                    rv1Var.f12544c.clear();
                }
                int iA = rv1Var.f12542a.f12579o.f10727b.a();
                for (int i11 = i10; i11 < arrayList.size(); i11++) {
                    ((rv1) arrayList.get(i11)).f12545d += iA;
                }
                arrayList.add(i10, rv1Var);
                ((HashMap) this.f13607f).put(rv1Var.f12543b, rv1Var);
                if (this.f13602a) {
                    k(rv1Var);
                    if (((IdentityHashMap) this.f13606e).isEmpty()) {
                        ((HashSet) this.E).add(rv1Var);
                    } else {
                        qv1 qv1Var = (qv1) ((HashMap) this.D).get(rv1Var);
                        if (qv1Var != null) {
                            qv1Var.f12180a.p(qv1Var.f12181b);
                        }
                    }
                }
            }
        }
        return c();
    }

    public oh f(int i4, int i10, u02 u02Var) {
        boolean z2 = false;
        if (i4 >= 0 && i4 <= i10 && i10 <= ((ArrayList) this.f13605d).size()) {
            z2 = true;
        }
        iz.l(z2);
        this.H = u02Var;
        j(i4, i10);
        return c();
    }

    public oh g(u02 u02Var) {
        int size = ((ArrayList) this.f13605d).size();
        if (u02Var.f13402b.length != size) {
            u02Var = new u02(new Random(u02Var.f13401a.nextLong())).a(size);
        }
        this.H = u02Var;
        return c();
    }

    public void h() {
        Iterator it = ((HashSet) this.E).iterator();
        while (it.hasNext()) {
            rv1 rv1Var = (rv1) it.next();
            if (rv1Var.f12544c.isEmpty()) {
                qv1 qv1Var = (qv1) ((HashMap) this.D).get(rv1Var);
                if (qv1Var != null) {
                    qv1Var.f12180a.p(qv1Var.f12181b);
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.ja0
    public void i(boolean z2, Context context, q70 q70Var) {
        boolean z8;
        float f10;
        boolean z10;
        boolean z11 = this.f13602a;
        rq0 rq0Var = (rq0) this.f13605d;
        hq0 hq0Var = (hq0) this.f13607f;
        vp vpVar = (vp) this.E;
        a30 a30Var = (a30) r41.d0((my) this.C);
        try {
            u00 u00VarA = (u00) this.D;
            int i4 = 0;
            if (u00VarA.L0()) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.G1)).booleanValue()) {
                    u00VarA = ((yd0) this.f13604c).a(rq0Var.f12492f, null, null);
                    u00VarA.C0("/reward", new jp((y90) a30Var.L0.zzb(), 5));
                    ((xd0) a30Var.M0.zzb()).a(u00VarA, true, z11 ? vpVar : null, (qe0) this.G);
                    u00VarA.P().C = new tk0(u00VarA, i4);
                    u00VarA.P().D = new kj0(u00VarA);
                    lq0 lq0Var = hq0Var.f8762s;
                    u00VarA.p0(lq0Var.f10302b, lq0Var.f10301a);
                }
            }
            u00 u00Var = u00VarA;
            u00Var.T0(true);
            boolean zA = z11 ? vpVar.a(false) : false;
            z7.d0 d0Var = u7.k.C.f33309c;
            boolean zI = z7.d0.i((Context) this.f13603b);
            if (z11) {
                synchronized (vpVar) {
                    z10 = vpVar.f13961b;
                }
                if (z10) {
                    i4 = 1;
                    z8 = i4;
                } else {
                    z8 = 0;
                    i4 = 1;
                }
            } else {
                z8 = i4;
            }
            if (i4 != 0) {
                synchronized (vpVar) {
                    f10 = vpVar.f13962c;
                }
            } else {
                f10 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
            u7.f fVar = new u7.f(zA, zI, z8, f10, z2, hq0Var.O, hq0Var.P);
            if (q70Var != null) {
                q70Var.A1();
            }
            ga0 ga0Var = (ga0) a30Var.K0.zzb();
            int i10 = hq0Var.Q;
            a8.a aVar = (a8.a) this.f13606e;
            String str = hq0Var.B;
            lq0 lq0Var2 = hq0Var.f8762s;
            x9.a0.j(context, new AdOverlayInfoParcel(ga0Var, u00Var, i10, aVar, str, fVar, lq0Var2.f10302b, lq0Var2.f10301a, rq0Var.f12493g, q70Var, hq0Var.b() ? (oi0) this.F : null, u00Var.zzn()), true, (se0) this.H);
        } catch (d10 e10) {
            int i11 = z7.z.f37050b;
            a8.m.d("", e10);
        }
    }

    public void j(int i4, int i10) {
        ArrayList arrayList = (ArrayList) this.f13605d;
        while (true) {
            i10--;
            if (i10 < i4) {
                return;
            }
            rv1 rv1Var = (rv1) arrayList.remove(i10);
            ((HashMap) this.f13607f).remove(rv1Var.f12543b);
            int i11 = -rv1Var.f12542a.f12579o.f10727b.a();
            for (int i12 = i10; i12 < arrayList.size(); i12++) {
                ((rv1) arrayList.get(i12)).f12545d += i11;
            }
            rv1Var.f12546e = true;
            if (this.f13602a) {
                l(rv1Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.sv1, com.google.android.gms.internal.ads.wz1] */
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
    public void k(rv1 rv1Var) {
        rz1 rz1Var = rv1Var.f12542a;
        ?? r7 = new wz1() { // from class: com.google.android.gms.internal.ads.sv1
            @Override // com.google.android.gms.internal.ads.wz1
            public final void a(ez1 ez1Var, oh ohVar) {
                aq0 aq0Var = ((dv1) this.f12949a.C).C;
                aq0Var.f(2);
                aq0Var.e(22);
            }
        };
        pv1 pv1Var = new pv1(this, rv1Var);
        ((HashMap) this.D).put(rv1Var, new qv1(rz1Var, r7, pv1Var));
        String str = zr0.f15760a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        u50 u50Var = rz1Var.f7809c;
        u50Var.getClass();
        ((CopyOnWriteArrayList) u50Var.f13492c).add(new xz1(handler, pv1Var));
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        bc0 bc0Var = rz1Var.f7810d;
        bc0Var.getClass();
        ((CopyOnWriteArrayList) bc0Var.f6536c).add(new gy1(pv1Var));
        rz1Var.n(r7, (qw1) this.f13603b, (a0) this.f13604c);
    }

    public void l(rv1 rv1Var) {
        if (rv1Var.f12546e && rv1Var.f12544c.isEmpty()) {
            qv1 qv1Var = (qv1) ((HashMap) this.D).remove(rv1Var);
            qv1Var.getClass();
            ez1 ez1Var = qv1Var.f12180a;
            ez1Var.q(qv1Var.f12181b);
            pv1 pv1Var = qv1Var.f12182c;
            ez1Var.l(pv1Var);
            ez1Var.m(pv1Var);
            ((HashSet) this.E).remove(rv1Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.ja0
    public hq0 zzb() {
        return (hq0) this.f13607f;
    }

    public uk0(dv1 dv1Var, jw1 jw1Var, aq0 aq0Var, qw1 qw1Var, a0 a0Var) {
        this.f13603b = qw1Var;
        this.f13604c = a0Var;
        this.C = dv1Var;
        this.H = new u02();
        this.f13606e = new IdentityHashMap();
        this.f13607f = new HashMap();
        this.f13605d = new ArrayList();
        this.F = jw1Var;
        this.G = aq0Var;
        this.D = new HashMap();
        this.E = new HashSet();
    }
}
