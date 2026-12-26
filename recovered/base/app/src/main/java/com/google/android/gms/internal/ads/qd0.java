package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qd0 extends q50 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f12018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WeakReference f12019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ja0 f12020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ds0 f12021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final q70 f12022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e80 f12023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final z50 f12024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ww f12025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final pw0 f12026t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final pq0 f12027u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final se0 f12028v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12029w;

    public qd0(ib ibVar, Context context, u00 u00Var, ja0 ja0Var, ds0 ds0Var, q70 q70Var, e80 e80Var, z50 z50Var, hq0 hq0Var, pw0 pw0Var, pq0 pq0Var, se0 se0Var) {
        super(ibVar);
        this.f12029w = false;
        this.f12018l = context;
        this.f12020n = ja0Var;
        this.f12019m = new WeakReference(u00Var);
        this.f12021o = ds0Var;
        this.f12022p = q70Var;
        this.f12023q = e80Var;
        this.f12024r = z50Var;
        this.f12026t = pw0Var;
        ew ewVar = hq0Var.f8748l;
        this.f12025s = new ww(ewVar != null ? ewVar.f7749a : "", ewVar != null ? ewVar.f7750b : 1);
        this.f12027u = pq0Var;
        this.f12028v = se0Var;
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
    public final void c(Activity activity, boolean z2) {
        z7.d0 d0Var = u7.k.C.f33309c;
        ja0 ja0Var = this.f12020n;
        boolean zM = z7.d0.m(ja0Var.zzb());
        Context context = this.f12018l;
        q70 q70Var = this.f12022p;
        if (!zM) {
            ul ulVar = yl.Ff;
            v7.r rVar = v7.r.f34166e;
            wl wlVar = rVar.f34169c;
            wl wlVar2 = rVar.f34169c;
            if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                z7.d0.l(context, this.f11927b, this.f12028v);
            }
            if (((Boolean) wlVar2.a(yl.f15243v1)).booleanValue() && z7.d0.g(context)) {
                int i4 = z7.z.f37050b;
                a8.m.f("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                q70Var.zze();
                if (((Boolean) wlVar2.a(yl.f15259w1)).booleanValue()) {
                    this.f12026t.a(((jq0) this.f11926a.f10971b.f8822c).f9467b);
                    return;
                }
                return;
            }
        }
        if (this.f12029w) {
            int i10 = z7.z.f37050b;
            a8.m.f("The rewarded ad have been showed.");
            q70Var.j(s80.M(10, null, null));
            return;
        }
        this.f12029w = true;
        x70 x70Var = x70.Z;
        ds0 ds0Var = this.f12021o;
        ds0Var.v1(x70Var);
        Context context2 = activity;
        if (activity == null) {
            context2 = context;
        }
        try {
            ja0Var.i(z2, context2, q70Var);
            ds0Var.A1();
        } catch (ia0 e10) {
            q70Var.i(e10);
        }
    }

    public final void finalize() throws Throwable {
        try {
            u00 u00Var = (u00) this.f12019m.get();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.T7)).booleanValue()) {
                if (!this.f12029w && u00Var != null) {
                    ky.f9968f.execute(new e10(u00Var, 6));
                }
            } else if (u00Var != null) {
                u00Var.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}
