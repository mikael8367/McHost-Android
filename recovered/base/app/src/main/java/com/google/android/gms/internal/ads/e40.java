package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.RemoteException;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e40 implements k70, b80, t70, v7.a, r70, r90, m80 {
    public final vt0 C;
    public final vq0 D;
    public final qf E;
    public final nm F;
    public final WeakReference G;
    public final WeakReference H;
    public final zq0 I;
    public final j80 J;
    public final u60 K;
    public final Set L;
    public boolean M;
    public final AtomicBoolean N = new AtomicBoolean();
    public y0 O = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f7552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f7553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f7554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nq0 f7555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hq0 f7556f;

    public e40(Context context, jy jyVar, Executor executor, ScheduledExecutorService scheduledExecutorService, nq0 nq0Var, hq0 hq0Var, vt0 vt0Var, vq0 vq0Var, View view, u00 u00Var, qf qfVar, nm nmVar, zq0 zq0Var, j80 j80Var, u60 u60Var, Set set) {
        this.f7551a = context;
        this.f7552b = jyVar;
        this.f7553c = executor;
        this.f7554d = scheduledExecutorService;
        this.f7555e = nq0Var;
        this.f7556f = hq0Var;
        this.C = vt0Var;
        this.D = vq0Var;
        this.E = qfVar;
        this.G = new WeakReference(view);
        this.H = new WeakReference(u00Var);
        this.F = nmVar;
        this.I = zq0Var;
        this.J = j80Var;
        this.K = u60Var;
        this.L = set;
    }

    public final List b() {
        boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.f15039id)).booleanValue();
        hq0 hq0Var = this.f7556f;
        if (zBooleanValue) {
            z7.d0 d0Var = u7.k.C.f33309c;
            Context context = this.f7551a;
            if (z7.d0.d(context)) {
                Object systemService = context.getSystemService("display");
                Integer numValueOf = systemService instanceof DisplayManager ? Integer.valueOf(((DisplayManager) systemService).getDisplays().length) : null;
                if (numValueOf != null) {
                    int iMin = Math.min(numValueOf.intValue(), 20);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hq0Var.f8735d.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Uri.parse((String) it.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(iMin)).toString());
                    }
                    return arrayList;
                }
            }
        }
        return hq0Var.f8735d;
    }

    public final void c(int i4, int i10) {
        View view;
        if (i4 <= 0 || !((view = (View) this.G.get()) == null || view.getHeight() == 0 || view.getWidth() == 0)) {
            f();
        } else {
            this.f7554d.schedule(new c40(this, i4, i10, 0), i10, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.google.android.gms.internal.ads.r70
    public final void e(v7.z1 z1Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.o2)).booleanValue()) {
            int i4 = z1Var.f34185a;
            ArrayList arrayList = new ArrayList();
            hq0 hq0Var = this.f7556f;
            for (String str : hq0Var.f8754o) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 2);
                sb2.append("2.");
                sb2.append(i4);
                arrayList.add(vt0.b(str, "@gw_mpe@", sb2.toString()));
            }
            this.D.a(this.C.a(this.f7555e, hq0Var, false, "", "", arrayList, null, null), null);
        }
    }

    public final void f() {
        int i4;
        y0 y0Var;
        hq0 hq0Var = this.f7556f;
        List list = hq0Var.f8735d;
        if (list == null || list.isEmpty()) {
            return;
        }
        ul ulVar = yl.Nf;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && this.O == null) {
            gy gyVar = u7.k.C.f33314h.f7766c;
            Set set = this.L;
            String str = ((rq0) this.f7555e.f10970a.f8039b).f12493g;
            fy fyVar = gyVar.f8448d;
            synchronized (fyVar.f8130g) {
                try {
                    int i10 = fyVar.f8135m;
                    fyVar.f8135m = i10 + 1;
                    if (set.isEmpty()) {
                        y0Var = new y0(i10, -1, -1, false);
                    } else {
                        String strJoin = String.join(",", new TreeSet(set));
                        HashMap map = fyVar.f8136n;
                        Integer num = (Integer) map.get(strJoin);
                        int iIntValue = 0;
                        int iIntValue2 = num == null ? 0 : num.intValue();
                        map.put(strJoin, Integer.valueOf(iIntValue2 + 1));
                        if (str == null) {
                            y0Var = new y0(i10, iIntValue2, -1, false);
                        } else {
                            StringBuilder sb2 = new StringBuilder(str.length() + 1 + String.valueOf(strJoin).length());
                            sb2.append(str);
                            sb2.append("|");
                            sb2.append(strJoin);
                            String string = sb2.toString();
                            HashMap map2 = fyVar.f8137o;
                            Integer num2 = (Integer) map2.get(string);
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            }
                            map2.put(string, Integer.valueOf(iIntValue + 1));
                            y0Var = new y0(i10, iIntValue2, iIntValue, false);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.O = y0Var;
        }
        String strI = null;
        if (((Boolean) rVar.f34169c.a(yl.H4)).booleanValue()) {
            strI = this.E.f12042b.i(this.f7551a, (View) this.G.get(), null);
        }
        if ((((Boolean) rVar.f34169c.a(yl.f15059k1)).booleanValue() && ((jq0) this.f7555e.f10971b.f8822c).f9473h) || !((Boolean) bn.f6611h.o()).booleanValue()) {
            this.D.a(this.C.a(this.f7555e, hq0Var, false, strI, null, b(), this.K, this.O), this.J);
            return;
        }
        if (((Boolean) bn.f6610g.o()).booleanValue() && ((i4 = hq0Var.f8731b) == 1 || i4 == 2 || i4 == 5)) {
        }
        ga1 ga1Var = (ga1) r41.R(ga1.s(na1.f10830b), ((Long) rVar.f34169c.a(yl.P1)).longValue(), TimeUnit.MILLISECONDS, this.f7554d);
        ga1Var.a(new ka1(0, ga1Var, new zu((Object) this, (Object) strI, false)), this.f7552b);
    }

    @Override // v7.a
    public final void u() {
        if ((((Boolean) v7.r.f34166e.f34169c.a(yl.f15059k1)).booleanValue() && ((jq0) this.f7555e.f10971b.f8822c).f9473h) || !((Boolean) bn.f6607d.o()).booleanValue()) {
            hq0 hq0Var = this.f7556f;
            this.D.b(true == u7.k.C.f33314h.i(this.f7551a) ? 2 : 1, this.C.a(this.f7555e, hq0Var, false, "", "", hq0Var.f8733c, null, null));
        } else {
            nm nmVar = this.F;
            nmVar.getClass();
            x81 x81VarN = r41.N(ga1.s((ga1) r41.R(ga1.s(na1.f10830b), ((Long) bn.f6606c.o()).longValue(), TimeUnit.MILLISECONDS, nmVar.f10937c)), Throwable.class, k6.f9698d, ky.f9970h);
            x81VarN.a(new ka1(0, x81VarN, new dl0(this, 16)), this.f7552b);
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        if (this.N.compareAndSet(false, true)) {
            ul ulVar = yl.Q4;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            int iIntValue = ((Integer) wlVar.a(ulVar)).intValue();
            if (iIntValue > 0) {
                c(iIntValue, ((Integer) wlVar2.a(yl.R4)).intValue());
            } else if (!((Boolean) wlVar2.a(yl.P4)).booleanValue()) {
                f();
            } else {
                this.f7553c.execute(new b40(this, 0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void y(vv vvVar, String str, String str2) {
        oq0 oq0Var;
        hq0 hq0Var = this.f7556f;
        List list = hq0Var.f8742h;
        vt0 vt0Var = this.C;
        vt0Var.getClass();
        ArrayList arrayList = new ArrayList();
        vt0Var.f13986h.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            String str3 = vvVar.f13992a;
            String string = Integer.toString(vvVar.f13993b);
            boolean zBooleanValue = ((Boolean) v7.r.f34166e.f34169c.a(yl.I4)).booleanValue();
            a51 e51Var = s41.f12615a;
            if (zBooleanValue) {
                pq0 pq0Var = vt0Var.f13985g;
                if (pq0Var != null && (oq0Var = pq0Var.f11731a) != null) {
                    e51Var = new e51(oq0Var);
                }
            } else {
                oq0 oq0Var2 = vt0Var.f13984f;
                if (oq0Var2 != null) {
                    e51Var = new e51(oq0Var2);
                }
            }
            String str4 = (String) e51Var.b(k6.f9714u).a();
            String str5 = (String) e51Var.b(k6.f9713t).a();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(iz.i(vt0.b(vt0.b(vt0.b(vt0.b(vt0.b(vt0.b((String) it.next(), "@gw_rwd_userid@", Uri.encode(str4)), "@gw_rwd_custom_data@", Uri.encode(str5)), "@gw_tmstmp@", Long.toString(jCurrentTimeMillis)), "@gw_rwd_itm@", Uri.encode(str3)), "@gw_rwd_amt@", string), "@gw_sdkver@", vt0Var.f13980b), vt0Var.f13983e, hq0Var.W, hq0Var.f8771w0));
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("Unable to determine award type and amount.", e10);
        }
        this.D.a(arrayList, null);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zze() {
        hq0 hq0Var = this.f7556f;
        this.D.a(this.C.a(this.f7555e, hq0Var, false, "", "", hq0Var.f8741g, null, null), null);
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void zzf() {
        hq0 hq0Var = this.f7556f;
        this.D.a(this.C.a(this.f7555e, hq0Var, false, "", "", hq0Var.f8743i, null, null), null);
    }

    @Override // com.google.android.gms.internal.ads.b80
    public final synchronized void zzg() {
        zq0 zq0Var;
        long j;
        try {
            if (this.M) {
                ArrayList arrayList = new ArrayList(b());
                hq0 hq0Var = this.f7556f;
                arrayList.addAll(hq0Var.f8739f);
                this.D.a(this.C.a(this.f7555e, hq0Var, true, null, null, arrayList, null, null), null);
            } else {
                vq0 vq0Var = this.D;
                vt0 vt0Var = this.C;
                nq0 nq0Var = this.f7555e;
                hq0 hq0Var2 = this.f7556f;
                vq0Var.a(vt0Var.a(nq0Var, hq0Var2, false, "", "", hq0Var2.f8750m, null, null), null);
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.M4)).booleanValue() && (zq0Var = this.I) != null) {
                    List list = ((hq0) zq0Var.f15753c).f8750m;
                    String strD = ((jk0) zq0Var.f15754d).d();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(vt0.b((String) it.next(), "@gw_adnetstatus@", strD));
                    }
                    jk0 jk0Var = (jk0) zq0Var.f15754d;
                    synchronized (jk0Var) {
                        j = jk0Var.f9419h;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        arrayList3.add(vt0.b((String) obj, "@gw_ttr@", Long.toString(j, 10)));
                    }
                    vq0Var.a(vt0Var.a((nq0) zq0Var.f15752b, (hq0) zq0Var.f15753c, false, "", "", arrayList3, null, null), null);
                }
                vq0Var.a(vt0Var.a(nq0Var, hq0Var2, false, "", "", hq0Var2.f8739f, null, null), null);
            }
            this.M = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.List] */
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
    @Override // com.google.android.gms.internal.ads.r90
    public final void zzi() {
        hq0 hq0Var = this.f7556f;
        this.D.a(this.C.a(this.f7555e, hq0Var, false, "", "", hq0Var.f8767u0, null, null), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.AbstractCollection, java.util.List] */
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
    @Override // com.google.android.gms.internal.ads.m80
    public final void zzk() {
        hq0 hq0Var = this.f7556f;
        if (hq0Var.f8737e == 4) {
            this.D.a(this.C.a(this.f7555e, hq0Var, false, "", "", hq0Var.A0, null, null), null);
        }
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void i() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void j() {
    }

    @Override // com.google.android.gms.internal.ads.k70
    public final void t() {
    }
}
