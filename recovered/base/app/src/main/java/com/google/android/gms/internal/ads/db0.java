package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class db0 extends q50 {
    public static final r71 J;
    public boolean A;
    public final ix B;
    public final qf C;
    public final a8.a D;
    public final Context E;
    public final gb0 F;
    public final sl0 G;
    public final HashMap H;
    public final ArrayList I;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Executor f7234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ib0 f7235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final lb0 f7236n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final rb0 f7237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final kb0 f7238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final mb0 f7239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final jt1 f7240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final jt1 f7241s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final jt1 f7242t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final jt1 f7243u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final jt1 f7244v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public uh f7245w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7246x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f7247y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f7248z;

    static {
        s61 s61Var = v61.f13811b;
        Object[] objArr = {"3010", "3008", "1005", "1009", "2011", "2007"};
        r41.o(objArr, 6);
        J = v61.p(objArr, 6);
    }

    public db0(ib ibVar, Executor executor, ib0 ib0Var, lb0 lb0Var, rb0 rb0Var, kb0 kb0Var, mb0 mb0Var, jt1 jt1Var, jt1 jt1Var2, jt1 jt1Var3, jt1 jt1Var4, jt1 jt1Var5, ix ixVar, qf qfVar, a8.a aVar, Context context, gb0 gb0Var, sl0 sl0Var) {
        super(ibVar);
        this.f7234l = executor;
        this.f7235m = ib0Var;
        this.f7236n = lb0Var;
        this.f7237o = rb0Var;
        this.f7238p = kb0Var;
        this.f7239q = mb0Var;
        this.f7240r = jt1Var;
        this.f7241s = jt1Var2;
        this.f7242t = jt1Var3;
        this.f7243u = jt1Var4;
        this.f7244v = jt1Var5;
        this.B = ixVar;
        this.C = qfVar;
        this.D = aVar;
        this.E = context;
        this.F = gb0Var;
        this.G = sl0Var;
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    public static boolean d(View view) {
        ul ulVar = yl.f15171qc;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        z7.d0 d0Var = u7.k.C.f33309c;
        long jQ = z7.d0.Q(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            return jQ >= ((long) ((Integer) rVar.f34169c.a(yl.f15188rc)).intValue());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.q50
    public final void a() {
        cb0 cb0Var = new cb0(this, 1);
        Executor executor = this.f7234l;
        executor.execute(cb0Var);
        if (this.f7235m.q() != 7) {
            lb0 lb0Var = this.f7236n;
            Objects.requireNonNull(lb0Var);
            executor.execute(new g40(lb0Var, 8));
        }
        super.a();
    }

    public final synchronized void c(View view, int i4) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15205sd)).booleanValue()) {
            uh uhVar = this.f7245w;
            if (uhVar != null) {
                this.f7234l.execute(new b6.k(this, view, uhVar instanceof ob0, i4));
            } else {
                int i10 = z7.z.f37050b;
                a8.m.a("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            }
        }
    }

    public final ti0 e(String str, boolean z2) {
        boolean z8;
        boolean z10;
        String str2;
        int i4;
        int i10;
        String str3;
        kb0 kb0Var = this.f7238p;
        if (kb0Var.c() && !TextUtils.isEmpty(str)) {
            ib0 ib0Var = this.f7235m;
            u00 u00VarJ = ib0Var.j();
            u00 u00VarH = ib0Var.h();
            if (u00VarJ == null && u00VarH == null) {
                int i11 = z7.z.f37050b;
                a8.m.f("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            kb0Var.f();
            int iF = kb0Var.f().f();
            int i12 = iF - 1;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (iF != 1) {
                        str3 = iF != 2 ? "UNKNOWN" : "DISPLAY";
                    } else {
                        str3 = "VIDEO";
                    }
                    String strJ = a4.a.j(new StringBuilder(str3.length() + 49), "Unknown omid media type: ", str3, ". Not initializing Omid.");
                    int i13 = z7.z.f37050b;
                    a8.m.f(strJ);
                    return null;
                }
                if (u00VarJ == null) {
                    int i14 = z7.z.f37050b;
                    a8.m.f("Omid media type was display but there was no display webview.");
                    return null;
                }
                z10 = false;
                z8 = true;
            } else if (u00VarH != null) {
                z8 = false;
                z10 = true;
            } else {
                int i15 = z7.z.f37050b;
                a8.m.f("Omid media type was video but there was no video webview.");
            }
            if (z8) {
                str2 = null;
            } else if (z10) {
                str2 = "javascript";
                u00VarJ = u00VarH;
            } else {
                u00VarJ = null;
                str2 = null;
            }
            if (u00VarJ == null) {
                int i16 = z7.z.f37050b;
                a8.m.f("Webview is null in InternalNativeAd");
                return null;
            }
            Context context = this.E;
            u7.k kVar = u7.k.C;
            kVar.f33329x.getClass();
            if (!o90.e(context)) {
                int i17 = z7.z.f37050b;
                a8.m.f("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            a8.a aVar = this.D;
            int i18 = aVar.f275b;
            int i19 = aVar.f276c;
            StringBuilder sb2 = new StringBuilder(s.f0.e(i18, 1) + String.valueOf(i19).length());
            sb2.append(i18);
            sb2.append(".");
            sb2.append(i19);
            String string = sb2.toString();
            if (z10) {
                i10 = 3;
                i4 = 2;
            } else {
                i4 = ib0Var.q() == 3 ? 4 : 3;
                i10 = 2;
            }
            o90 o90Var = kVar.f33329x;
            WebView webViewZzD = u00VarJ.zzD();
            String str4 = this.f11927b.f8749l0;
            o90Var.getClass();
            ti0 ti0Var = (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue() && bp1.F.f11534b) ? (ti0) o90.o(new bb.a(str, string, str2, i10, webViewZzD, str4, i4)) : null;
            if (ti0Var == null) {
                int i20 = z7.z.f37050b;
                a8.m.f("Failed to create omid session in InternalNativeAd");
                return null;
            }
            synchronized (ib0Var) {
                ib0Var.f8992l = ti0Var;
            }
            u00VarJ.d0(ti0Var);
            if (z10) {
                uu0 uu0Var = ti0Var.f13264a;
                if (u00VarH != null) {
                    View viewB = u00VarH.B();
                    kVar.f33329x.getClass();
                    o90.i(uu0Var, viewB);
                }
                this.A = true;
            }
            if (z2) {
                o90 o90Var2 = kVar.f33329x;
                uu0 uu0Var2 = ti0Var.f13264a;
                o90Var2.getClass();
                o90.h(uu0Var2);
                u00VarJ.c("onSdkLoaded", new q.e(0));
            }
            return ti0Var;
        }
        return null;
    }

    public final void f(View view) {
        my myVar;
        ib0 ib0Var = this.f7235m;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue() || ib0Var.q() == 3) {
            m(view, ib0Var.k());
            return;
        }
        synchronized (ib0Var) {
            myVar = ib0Var.f8994n;
        }
        if (myVar == null) {
            return;
        }
        u50 u50Var = new u50(1, this, view);
        myVar.a(new ka1(0, myVar, u50Var), this.f7234l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    public final synchronized void g(ec0 ec0Var) {
        Iterator<String> itKeys;
        View view;
        of ofVar;
        try {
            if (!this.f7246x) {
                this.f7245w = (uh) ec0Var;
                rb0 rb0Var = this.f7237o;
                rb0Var.f12367g.execute(new pa.k0(rb0Var, ec0Var));
                this.f7236n.b(ec0Var.E0(), ec0Var.zzi(), ec0Var.zzj(), ec0Var, ec0Var);
                ul ulVar = yl.H3;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && (ofVar = this.C.f12042b) != null) {
                    ofVar.g(ec0Var.E0());
                }
                if (((Boolean) rVar.f34169c.a(yl.D2)).booleanValue()) {
                    hq0 hq0Var = this.f11927b;
                    if (hq0Var.f8747k0 && (itKeys = hq0Var.f8745j0.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            ?? r7 = this.f7245w;
                            WeakReference weakReference = r7 == 0 ? null : (WeakReference) r7.zzh().get(next);
                            this.H.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                fi fiVar = new fi(this.E, view);
                                this.I.add(fiVar);
                                fiVar.H.add(new bb0(this, next));
                                fiVar.d(3);
                            }
                        }
                    }
                }
                if (ec0Var.zzf() != null) {
                    fi fiVarZzf = ec0Var.zzf();
                    fiVarZzf.H.add(this.B);
                    fiVarZzf.d(3);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void h(ec0 ec0Var) {
        View viewE0 = ec0Var.E0();
        ec0Var.zzh();
        this.f7236n.j(viewE0);
        if (ec0Var.n2() != null) {
            ec0Var.n2().setClickable(false);
            ec0Var.n2().removeAllViews();
        }
        if (ec0Var.zzf() != null) {
            fi fiVarZzf = ec0Var.zzf();
            fiVarZzf.H.remove(this.B);
        }
        this.f7245w = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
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
    public final synchronized void i(View view, Map map, Map map2) {
        this.f7237o.a(this.f7245w);
        this.f7236n.t(view, map, map2, k());
        this.f7247y = true;
    }

    public final synchronized void j(View view, Map map, Map map2) {
        View view2;
        if (!this.f7248z) {
            synchronized (this) {
                if (map == null) {
                    view2 = null;
                } else {
                    try {
                        r71 r71Var = J;
                        int i4 = r71Var.f12348d;
                        int i10 = 0;
                        while (true) {
                            if (i10 < i4) {
                                WeakReference weakReference = (WeakReference) map.get((String) r71Var.get(i10));
                                i10++;
                                if (weakReference != null) {
                                    view2 = (View) weakReference.get();
                                }
                            } else {
                                view2 = null;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (view2 != null) {
                    ul ulVar = yl.Gf;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        Rect rect = new Rect();
                        if (view2.getGlobalVisibleRect(rect, new Point()) && view2.getHeight() == rect.height() && view2.getWidth() == rect.width()) {
                            this.f7236n.q(view, map, map2, k());
                            this.f7248z = true;
                        }
                    } else {
                        if (!((Boolean) rVar.f34169c.a(yl.Hf)).booleanValue()) {
                            ul ulVar2 = yl.If;
                            if (((Float) rVar.f34169c.a(ulVar2)).floatValue() > 0.0d) {
                                double dFloatValue = ((Float) rVar.f34169c.a(ulVar2)).floatValue();
                                Rect rect2 = new Rect();
                                if (view2.getGlobalVisibleRect(rect2, new Point())) {
                                    if (rect2.height() * rect2.width() >= ((double) (view2.getHeight() * view2.getWidth())) * (dFloatValue / 100.0d)) {
                                        this.f7236n.q(view, map, map2, k());
                                        this.f7248z = true;
                                    }
                                }
                            }
                        } else if (d(view2)) {
                            this.f7236n.q(view, map, map2, k());
                            this.f7248z = true;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    public final synchronized ImageView.ScaleType k() {
        ?? r7 = this.f7245w;
        if (r7 == 0) {
            int i4 = z7.z.f37050b;
            a8.m.a("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        e9.a aVarZzm = r7.zzm();
        if (aVarZzm != null) {
            return (ImageView.ScaleType) e9.b.G1(aVarZzm);
        }
        return rb0.f12360k;
    }

    public final void l() {
        ListenableFuture listenableFuture;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue()) {
            e("Google", true);
            return;
        }
        ib0 ib0Var = this.f7235m;
        synchronized (ib0Var) {
            listenableFuture = ib0Var.f8993m;
        }
        if (listenableFuture == null) {
            return;
        }
        ry0 ry0Var = new ry0(this, 19);
        listenableFuture.a(new ka1(0, listenableFuture, ry0Var), this.f7234l);
    }

    public final void m(View view, ti0 ti0Var) {
        u00 u00VarJ = this.f7235m.j();
        if (!this.f7238p.c() || ti0Var == null || u00VarJ == null || view == null) {
            return;
        }
        o90 o90Var = u7.k.C.f33329x;
        uu0 uu0Var = ti0Var.f13264a;
        o90Var.getClass();
        o90.i(uu0Var, view);
    }

    public final synchronized void n() {
        this.f7246x = true;
        this.f7234l.execute(new cb0(this, 0));
        w70 w70Var = this.f11928c;
        w70Var.getClass();
        w70Var.v1(new cv(null));
    }

    public final synchronized boolean o(Bundle bundle) {
        if (this.f7247y) {
            return true;
        }
        boolean zU = this.f7236n.u(bundle);
        this.f7247y = zU;
        return zU;
    }

    public final synchronized void p(ec0 ec0Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.B2)).booleanValue()) {
            z7.d0.f36977l.post(new pa.k0(this, ec0Var));
        } else {
            g(ec0Var);
        }
    }

    public final synchronized void q(ec0 ec0Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.B2)).booleanValue()) {
            z7.d0.f36977l.post(new ka1(this, ec0Var));
        } else {
            h(ec0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x005a, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:10:0x0012, B:12:0x001a, B:15:0x0027, B:16:0x002c, B:18:0x003e, B:21:0x0047, B:23:0x004d), top: B:34:0x0001, inners: #0 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    public final synchronized void r(View view, View view2, Map map, Map map2, boolean z2) {
        ib0 ib0Var;
        u00 u00VarH;
        yb0 yb0Var;
        rb0 rb0Var = this.f7237o;
        ?? r7 = this.f7245w;
        if (r7 == 0 || (yb0Var = rb0Var.f12365e) == null || r7.n2() == null || !rb0Var.f12363c.a()) {
            this.f7236n.h(view, view2, map, map2, z2, k());
            if (this.A) {
                ib0Var = this.f7235m;
                if (ib0Var.h() != null && (u00VarH = ib0Var.h()) != null) {
                    u00VarH.c("onSdkAdUserInteractionClick", new q.e(0));
                    return;
                }
            }
            return;
        }
        try {
            r7.n2().addView(yb0Var.a());
        } catch (d10 e10) {
            z7.z.l("web view can not be obtained", e10);
        }
        this.f7236n.h(view, view2, map, map2, z2, k());
        if (this.A) {
            ib0Var = this.f7235m;
            if (ib0Var.h() != null) {
                u00VarH.c("onSdkAdUserInteractionClick", new q.e(0));
                return;
            }
        }
        return;
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x000a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    public final synchronized void s(View view, Map map, Map map2, boolean z2) {
        Iterator it;
        View view2;
        if (this.f7247y) {
            j(view, map, map2);
            return;
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.D2)).booleanValue() && this.f11927b.f8747k0) {
            HashMap map3 = this.H;
            Iterator it2 = map3.keySet().iterator();
            while (it2.hasNext()) {
                if (!((Boolean) map3.get((String) it2.next())).booleanValue()) {
                }
            }
            if (!z2) {
                i(view, map, map2);
                j(view, map, map2);
                return;
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14912b5)).booleanValue()) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null) {
                    }
                }
            }
        } else {
            if (!z2) {
                i(view, map, map2);
                j(view, map, map2);
                return;
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14912b5)).booleanValue() && map != null) {
                it = map.entrySet().iterator();
                while (it.hasNext()) {
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null && d(view2)) {
                        i(view, map, map2);
                        return;
                    }
                }
            }
        }
    }
}
