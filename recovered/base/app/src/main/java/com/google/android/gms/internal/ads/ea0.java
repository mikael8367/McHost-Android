package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ea0 extends q50 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f7595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final WeakReference f7596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ds0 f7597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ja0 f7598o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final z50 f7599p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final pw0 f7600q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q70 f7601r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final gy f7602s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final se0 f7603t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7604u;

    public ea0(ib ibVar, Context context, u00 u00Var, ds0 ds0Var, ja0 ja0Var, z50 z50Var, pw0 pw0Var, q70 q70Var, gy gyVar, se0 se0Var) {
        super(ibVar);
        this.f7604u = false;
        this.f7595l = context;
        this.f7596m = new WeakReference(u00Var);
        this.f7597n = ds0Var;
        this.f7598o = ja0Var;
        this.f7599p = z50Var;
        this.f7600q = pw0Var;
        this.f7601r = q70Var;
        this.f7602s = gyVar;
        this.f7603t = se0Var;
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
        hq0 hq0VarQ;
        int i4;
        Context context = this.f7595l;
        q70 q70Var = this.f7601r;
        ds0 ds0Var = this.f7597n;
        ds0Var.v1(x70.Z);
        z7.d0 d0Var = u7.k.C.f33309c;
        ja0 ja0Var = this.f7598o;
        if (!z7.d0.m(ja0Var.zzb())) {
            ul ulVar = yl.Ff;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                z7.d0.l(context, this.f11927b, this.f7603t);
            }
            if (((Boolean) rVar.f34169c.a(yl.f15243v1)).booleanValue() && z7.d0.g(context)) {
                int i10 = z7.z.f37050b;
                a8.m.f("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                q70Var.zze();
                if (((Boolean) rVar.f34169c.a(yl.f15259w1)).booleanValue()) {
                    this.f7600q.a(((jq0) this.f11926a.f10971b.f8822c).f9467b);
                    return;
                }
                return;
            }
        }
        u00 u00Var = (u00) this.f7596m.get();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ld)).booleanValue() && u00Var != null && (hq0VarQ = u00Var.q()) != null && hq0VarQ.f8761r0) {
            int i11 = hq0VarQ.f8763s0;
            gy gyVar = this.f7602s;
            synchronized (gyVar.f8445a) {
                fy fyVar = gyVar.f8448d;
                synchronized (fyVar.f8129f) {
                    i4 = fyVar.f8134l;
                }
            }
            if (i11 != i4) {
                int i12 = z7.z.f37050b;
                a8.m.f("The interstitial consent form has been shown.");
                q70Var.j(s80.M(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.f7604u) {
            int i13 = z7.z.f37050b;
            a8.m.f("The interstitial ad has been shown.");
            q70Var.j(s80.M(10, null, null));
        }
        Context context2 = activity;
        if (this.f7604u) {
            return;
        }
        if (activity == null) {
            context2 = context;
        }
        try {
            ja0Var.i(z2, context2, q70Var);
            ds0Var.A1();
            this.f7604u = true;
        } catch (ia0 e10) {
            q70Var.i(e10);
        }
    }

    public final void finalize() throws Throwable {
        try {
            u00 u00Var = (u00) this.f7596m.get();
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.T7)).booleanValue()) {
                if (!this.f7604u && u00Var != null) {
                    ky.f9968f.execute(new e10(u00Var, 4));
                }
            } else if (u00Var != null) {
                u00Var.destroy();
            }
        } finally {
            super.finalize();
        }
    }
}
