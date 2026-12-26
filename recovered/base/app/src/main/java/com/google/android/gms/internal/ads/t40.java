package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t40 extends q50 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u00 f13098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f13099m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f13100n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final oa0 f13101o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ja0 f13102p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ds0 f13103q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q70 f13104r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f13105s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final gy f13106t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final se0 f13107u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f13108v;

    public t40(ib ibVar, Context context, u00 u00Var, int i4, oa0 oa0Var, ja0 ja0Var, ds0 ds0Var, q70 q70Var, gy gyVar, se0 se0Var) {
        super(ibVar);
        this.f13108v = false;
        this.f13098l = u00Var;
        this.f13100n = context;
        this.f13099m = i4;
        this.f13101o = oa0Var;
        this.f13102p = ja0Var;
        this.f13103q = ds0Var;
        this.f13104r = q70Var;
        this.f13105s = ((Boolean) v7.r.f34166e.f34169c.a(yl.I6)).booleanValue();
        this.f13106t = gyVar;
        this.f13107u = se0Var;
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
        u00 u00Var;
        hq0 hq0VarQ;
        int i4;
        ds0 ds0Var = this.f13103q;
        q70 q70Var = this.f13104r;
        Context context = activity;
        if (activity == null) {
            context = this.f13100n;
        }
        boolean z8 = this.f13105s;
        if (z8) {
            ds0Var.v1(x70.Z);
        }
        u7.k kVar = u7.k.C;
        z7.d0 d0Var = kVar.f33309c;
        ja0 ja0Var = this.f13102p;
        if (!z7.d0.m(ja0Var.zzb())) {
            ul ulVar = yl.Ff;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                z7.d0.l(context, this.f11927b, this.f13107u);
            }
            if (((Boolean) rVar.f34169c.a(yl.f15243v1)).booleanValue() && z7.d0.g(context)) {
                int i10 = z7.z.f37050b;
                a8.m.f("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                q70Var.zze();
                if (((Boolean) rVar.f34169c.a(yl.f15259w1)).booleanValue()) {
                    new pw0(context.getApplicationContext(), kVar.f33325t.n()).a(((jq0) this.f11926a.f10971b.f8822c).f9467b);
                    return;
                }
                return;
            }
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ld)).booleanValue() && (u00Var = this.f13098l) != null && (hq0VarQ = u00Var.q()) != null && hq0VarQ.f8761r0) {
            int i11 = hq0VarQ.f8763s0;
            gy gyVar = this.f13106t;
            synchronized (gyVar.f8445a) {
                fy fyVar = gyVar.f8448d;
                synchronized (fyVar.f8129f) {
                    i4 = fyVar.f8134l;
                }
            }
            if (i11 != i4) {
                int i12 = z7.z.f37050b;
                a8.m.f("The app open consent form has been shown.");
                q70Var.j(s80.M(12, "The consent form has already been shown.", null));
                return;
            }
        }
        if (this.f13108v) {
            int i13 = z7.z.f37050b;
            a8.m.f("App open interstitial ad is already visible.");
            q70Var.j(s80.M(10, null, null));
        }
        if (this.f13108v) {
            return;
        }
        try {
            ja0Var.i(z2, context, q70Var);
            if (z8) {
                ds0Var.A1();
            }
            this.f13108v = true;
        } catch (ia0 e10) {
            q70Var.i(e10);
        }
    }

    public final void d() {
        w70 w70Var = this.f11928c;
        w70Var.getClass();
        w70Var.v1(new cv(null));
        u00 u00Var = this.f13098l;
        if (u00Var != null) {
            u00Var.destroy();
        }
    }

    public final void e(int i4, long j) {
        String str;
        oa0 oa0Var = this.f13101o;
        bc0 bc0VarA = ((se0) oa0Var.f11258b).a();
        bc0VarA.v("gqi", ((jq0) ((nq0) oa0Var.f11259c).f10971b.f8822c).f9467b);
        bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "ad_closed");
        bc0VarA.v("show_time", String.valueOf(j));
        bc0VarA.v("ad_format", "app_open_ad");
        int i10 = i4 - 1;
        if (i10 == 0) {
            str = "h";
        } else if (i10 == 1) {
            str = "bb";
        } else if (i10 == 2) {
            str = "cc";
        } else if (i10 != 3) {
            str = i10 != 4 ? "u" : "ac";
        } else {
            str = "cb";
        }
        bc0VarA.v("acr", str);
        bc0VarA.w();
    }
}
