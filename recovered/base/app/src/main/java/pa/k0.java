package pa;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.internal.ads.av0;
import com.google.android.gms.internal.ads.ba0;
import com.google.android.gms.internal.ads.bp1;
import com.google.android.gms.internal.ads.cn;
import com.google.android.gms.internal.ads.db0;
import com.google.android.gms.internal.ads.dc0;
import com.google.android.gms.internal.ads.dl0;
import com.google.android.gms.internal.ads.dv;
import com.google.android.gms.internal.ads.ec0;
import com.google.android.gms.internal.ads.eo;
import com.google.android.gms.internal.ads.er;
import com.google.android.gms.internal.ads.eu1;
import com.google.android.gms.internal.ads.f10;
import com.google.android.gms.internal.ads.f30;
import com.google.android.gms.internal.ads.fj;
import com.google.android.gms.internal.ads.fr;
import com.google.android.gms.internal.ads.fw1;
import com.google.android.gms.internal.ads.g40;
import com.google.android.gms.internal.ads.gb0;
import com.google.android.gms.internal.ads.hb;
import com.google.android.gms.internal.ads.hm;
import com.google.android.gms.internal.ads.hp0;
import com.google.android.gms.internal.ads.hr;
import com.google.android.gms.internal.ads.ib0;
import com.google.android.gms.internal.ads.ir;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.jw1;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.kb0;
import com.google.android.gms.internal.ads.kr;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.kz;
import com.google.android.gms.internal.ads.lg;
import com.google.android.gms.internal.ads.lj;
import com.google.android.gms.internal.ads.m10;
import com.google.android.gms.internal.ads.mr;
import com.google.android.gms.internal.ads.my;
import com.google.android.gms.internal.ads.n8;
import com.google.android.gms.internal.ads.nr;
import com.google.android.gms.internal.ads.o90;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.pb0;
import com.google.android.gms.internal.ads.pj;
import com.google.android.gms.internal.ads.pr;
import com.google.android.gms.internal.ads.pu1;
import com.google.android.gms.internal.ads.qr;
import com.google.android.gms.internal.ads.r71;
import com.google.android.gms.internal.ads.rb0;
import com.google.android.gms.internal.ads.ry0;
import com.google.android.gms.internal.ads.se0;
import com.google.android.gms.internal.ads.sf0;
import com.google.android.gms.internal.ads.si0;
import com.google.android.gms.internal.ads.tk0;
import com.google.android.gms.internal.ads.tn;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.un;
import com.google.android.gms.internal.ads.uu0;
import com.google.android.gms.internal.ads.vg0;
import com.google.android.gms.internal.ads.vl0;
import com.google.android.gms.internal.ads.vn;
import com.google.android.gms.internal.ads.vz1;
import com.google.android.gms.internal.ads.w30;
import com.google.android.gms.internal.ads.wk0;
import com.google.android.gms.internal.ads.wp0;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.xn;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.yu0;
import com.google.android.gms.internal.ads.yy;
import com.google.android.gms.internal.ads.za;
import com.google.android.gms.internal.ads.zq0;
import com.google.android.gms.internal.ads.zr0;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.services.core.device.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import v7.z1;
import x9.a1;
import x9.j1;
import x9.k2;
import x9.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29862c;

    public /* synthetic */ k0(int i4, Object obj, Object obj2) {
        this.f29860a = i4;
        this.f29861b = obj;
        this.f29862c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x028c  */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    private final void a() {
        ViewGroup viewGroup;
        View view;
        int i4;
        View view2;
        ViewGroup viewGroup2;
        eo eoVar;
        Drawable drawable;
        rb0 rb0Var = (rb0) this.f29861b;
        ?? r7 = (uh) this.f29862c;
        kb0 kb0Var = rb0Var.f12363c;
        if (!kb0Var.d() && !kb0Var.b()) {
            viewGroup = null;
            break;
        }
        String[] strArr = {"1098", "3011"};
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                viewGroup = null;
                break;
            }
            View viewM = r7.m(strArr[i10]);
            if (viewM instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewM;
                break;
            }
            i10++;
        }
        Context context = r7.E0().getContext();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        ib0 ib0Var = rb0Var.f12364d;
        synchronized (ib0Var) {
            view = ib0Var.f8985d;
        }
        if (view != null) {
            synchronized (ib0Var) {
                view2 = ib0Var.f8985d;
            }
            xn xnVar = rb0Var.f12369i;
            if (xnVar != null && viewGroup == null) {
                rb0.b(layoutParams, xnVar.f14602e);
                view2.setLayoutParams(layoutParams);
                viewGroup = null;
            }
        } else if (ib0Var.s() instanceof tn) {
            tn tnVar = (tn) ib0Var.s();
            if (viewGroup == null) {
                rb0.b(layoutParams, tnVar.D);
                viewGroup = null;
            }
            un unVar = new un(context);
            w8.z.h(tnVar);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(un.f13640b, null, null));
            shapeDrawable.getPaint().setColor(tnVar.f13285d);
            unVar.setLayoutParams(layoutParams);
            unVar.setBackground(shapeDrawable);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            String str = tnVar.f13282a;
            if (TextUtils.isEmpty(str)) {
                i4 = 1;
            } else {
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
                TextView textView = new TextView(context);
                textView.setLayoutParams(layoutParams3);
                textView.setId(1195835393);
                textView.setTypeface(Typeface.DEFAULT);
                textView.setText(str);
                textView.setTextColor(tnVar.f13286e);
                textView.setTextSize(tnVar.f13287f);
                a8.f fVar = v7.p.f34156g.f34157a;
                textView.setPadding(a8.f.b(context, 4), 0, a8.f.s(context.getResources().getDisplayMetrics(), 4), 0);
                unVar.addView(textView);
                i4 = 1;
                layoutParams2.addRule(1, textView.getId());
            }
            ImageView imageView = new ImageView(context);
            imageView.setLayoutParams(layoutParams2);
            imageView.setId(1195835394);
            ArrayList arrayList = tnVar.f13283b;
            if (arrayList != null && arrayList.size() > i4) {
                unVar.f13641a = new AnimationDrawable();
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    int i12 = i11 + 1;
                    try {
                        unVar.f13641a.addFrame((Drawable) e9.b.G1(((vn) arrayList.get(i11)).zza()), tnVar.C);
                    } catch (Exception e10) {
                        int i13 = z7.z.f37050b;
                        a8.m.d("Error while getting drawable.", e10);
                    }
                    i11 = i12;
                }
                imageView.setBackground(unVar.f13641a);
            } else if (arrayList.size() == 1) {
                try {
                    imageView.setImageDrawable((Drawable) e9.b.G1(((vn) arrayList.get(0)).zza()));
                } catch (Exception e11) {
                    int i14 = z7.z.f37050b;
                    a8.m.d("Error while getting drawable.", e11);
                }
            }
            unVar.addView(imageView);
            unVar.setContentDescription((CharSequence) v7.r.f34166e.f34169c.a(yl.W4));
            view2 = unVar;
        } else {
            view2 = null;
        }
        if (view2 != null) {
            if (view2.getParent() instanceof ViewGroup) {
                ((ViewGroup) view2.getParent()).removeView(view2);
            }
            if (viewGroup != null) {
                viewGroup.removeAllViews();
                viewGroup.addView(view2);
            } else {
                s7.e eVar = new s7.e(r7.E0().getContext());
                eVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                eVar.addView(view2);
                FrameLayout frameLayoutN2 = r7.n2();
                if (frameLayoutN2 != null) {
                    frameLayoutN2.addView(eVar);
                }
            }
            r7.B0(r7.zzl(), view2);
        }
        r71 r71Var = pb0.L;
        int i15 = r71Var.f12348d;
        int i16 = 0;
        while (true) {
            if (i16 >= i15) {
                viewGroup2 = null;
                break;
            }
            View viewM2 = r7.m((String) r71Var.get(i16));
            i16++;
            if (viewM2 instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) viewM2;
                break;
            }
        }
        rb0Var.f12368h.execute(new ka1(22, rb0Var, viewGroup2));
        if (viewGroup2 == null) {
            return;
        }
        if (rb0Var.c(viewGroup2, true)) {
            if (ib0Var.h() != null) {
                ib0Var.h().Y(new oa0((ec0) r7, viewGroup2));
                return;
            }
            return;
        }
        ul ulVar = yl.Mb;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue() && rb0Var.c(viewGroup2, false)) {
            if (ib0Var.i() != null) {
                ib0Var.i().Y(new oa0((ec0) r7, viewGroup2));
                return;
            }
            return;
        }
        viewGroup2.removeAllViews();
        View viewE0 = r7.E0();
        Context context2 = viewE0 != null ? viewE0.getContext() : null;
        if (context2 != null) {
            gb0 gb0Var = rb0Var.j;
            synchronized (gb0Var) {
                eoVar = gb0Var.f8243a;
            }
            if (eoVar != null) {
                try {
                    e9.a aVarZzg = eoVar.zzg();
                    if (aVarZzg == null || (drawable = (Drawable) e9.b.G1(aVarZzg)) == null) {
                        return;
                    }
                    ImageView imageView2 = new ImageView(context2);
                    imageView2.setImageDrawable(drawable);
                    e9.a aVarZzm = r7.zzm();
                    if (aVarZzm == null) {
                        imageView2.setScaleType(rb0.f12360k);
                    } else if (((Boolean) rVar.f34169c.a(yl.f15217t7)).booleanValue()) {
                        imageView2.setScaleType((ImageView.ScaleType) e9.b.G1(aVarZzm));
                    } else {
                        imageView2.setScaleType(rb0.f12360k);
                    }
                    imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    viewGroup2.addView(imageView2);
                } catch (RemoteException unused) {
                    int i17 = z7.z.f37050b;
                    a8.m.f("Could not get main image drawable");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v81, types: [com.google.android.gms.internal.ads.ec0, com.google.android.gms.internal.ads.uh] */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thB;
        w8.i iVar;
        w8.i m0Var;
        u00 u00Var;
        String strA;
        int i4 = 16;
        final int i10 = 0;
        final int i11 = 1;
        switch (this.f29860a) {
            case 0:
                u0.m mVar = (u0.m) this.f29862c;
                ListenableFuture listenableFuture = (ListenableFuture) this.f29861b;
                if ((listenableFuture instanceof qa.a) && (thB = ((qa.a) listenableFuture).b()) != null) {
                    mVar.c(thB);
                    return;
                }
                try {
                    m0.b(listenableFuture);
                    k2 k2Var = (k2) mVar.f33226b;
                    k2Var.x();
                    j1 j1Var = (j1) k2Var.f20791a;
                    a1 a1Var = j1Var.f35598e;
                    j1.j(a1Var);
                    SparseArray sparseArrayE = a1Var.E();
                    o3 o3Var = (o3) mVar.f33225a;
                    sparseArrayE.put(o3Var.f35669c, Long.valueOf(o3Var.f35668b));
                    a1 a1Var2 = j1Var.f35598e;
                    j1.j(a1Var2);
                    int[] iArr = new int[sparseArrayE.size()];
                    long[] jArr = new long[sparseArrayE.size()];
                    for (int i12 = 0; i12 < sparseArrayE.size(); i12++) {
                        iArr[i12] = sparseArrayE.keyAt(i12);
                        jArr[i12] = ((Long) sparseArrayE.valueAt(i12)).longValue();
                    }
                    Bundle bundle = new Bundle();
                    bundle.putIntArray("uriSources", iArr);
                    bundle.putLongArray("uriTimestamps", jArr);
                    a1Var2.J.s(bundle);
                    k2Var.E = false;
                    k2Var.F = 1;
                    x9.t0 t0Var = j1Var.f35599f;
                    j1.l(t0Var);
                    t0Var.I.f(o3Var.f35667a, "Successfully registered trigger URI");
                    k2Var.Y();
                    return;
                } catch (Error e10) {
                    e = e10;
                    mVar.c(e);
                    return;
                } catch (RuntimeException e11) {
                    e = e11;
                    mVar.c(e);
                    return;
                } catch (ExecutionException e12) {
                    mVar.c(e12.getCause());
                    return;
                }
            case 1:
                n6.a aVar = (n6.a) this.f29861b;
                Typeface typeface = (Typeface) this.f29862c;
                bi.b bVar = (bi.b) aVar.f28395b;
                if (bVar != null) {
                    bVar.i(typeface);
                    return;
                }
                return;
            case 2:
                try {
                    ((Runnable) this.f29862c).run();
                    synchronized (((androidx.room.a1) this.f29861b).f1564e) {
                        ((androidx.room.a1) this.f29861b).a();
                        break;
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (((androidx.room.a1) this.f29861b).f1564e) {
                        ((androidx.room.a1) this.f29861b).a();
                        throw th2;
                    }
                }
            case 3:
                v8.b bVar2 = (v8.b) this.f29861b;
                com.google.android.gms.common.api.internal.r rVar = (com.google.android.gms.common.api.internal.r) this.f29862c;
                com.google.android.gms.common.api.internal.e eVar = (com.google.android.gms.common.api.internal.e) rVar.f6037f;
                com.google.android.gms.common.api.c cVar = (com.google.android.gms.common.api.c) rVar.f6033b;
                com.google.android.gms.common.api.internal.p pVar = (com.google.android.gms.common.api.internal.p) eVar.F.get((com.google.android.gms.common.api.internal.a) rVar.f6034c);
                if (pVar == null) {
                    return;
                }
                if (bVar2.f34195b != 0) {
                    pVar.l(bVar2, null);
                    return;
                }
                rVar.f6032a = true;
                if (cVar.b()) {
                    if (!rVar.f6032a || (iVar = (w8.i) rVar.f6035d) == null) {
                        return;
                    }
                    ((w8.e) cVar).k(iVar, (Set) rVar.f6036e);
                    return;
                }
                try {
                    w8.h hVar = (w8.h) cVar;
                    ((w8.e) cVar).k(null, hVar.b() ? hVar.f34784z : Collections.EMPTY_SET);
                    return;
                } catch (SecurityException e13) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e13);
                    ((w8.e) cVar).f("Failed to get service from broker.");
                    pVar.l(new v8.b(10, null, null), null);
                    return;
                }
            case 4:
                com.google.android.gms.common.api.internal.a0 a0Var = (com.google.android.gms.common.api.internal.a0) this.f29862c;
                aa.f fVar = (aa.f) this.f29861b;
                a0Var.getClass();
                v8.b bVar3 = fVar.f329b;
                if (bVar3.f34195b == 0) {
                    w8.t tVar = fVar.f330c;
                    w8.z.h(tVar);
                    v8.b bVar4 = tVar.f34845c;
                    if (bVar4.f34195b != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(bVar4)), new Exception());
                        a0Var.D.b(bVar4);
                        a0Var.C.e();
                        return;
                    }
                    com.google.android.gms.common.api.internal.r rVar2 = a0Var.D;
                    IBinder iBinder = tVar.f34844b;
                    if (iBinder == null) {
                        m0Var = null;
                    } else {
                        int i13 = w8.a.f34737b;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        m0Var = iInterfaceQueryLocalInterface instanceof w8.i ? (w8.i) iInterfaceQueryLocalInterface : new w8.m0(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 6);
                    }
                    Set set = a0Var.f5976e;
                    rVar2.getClass();
                    if (m0Var == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        rVar2.b(new v8.b(4, null, null));
                    } else {
                        rVar2.f6035d = m0Var;
                        rVar2.f6036e = set;
                        if (rVar2.f6032a) {
                            ((w8.e) ((com.google.android.gms.common.api.c) rVar2.f6033b)).k(m0Var, set);
                        }
                    }
                } else {
                    a0Var.D.b(bVar3);
                }
                a0Var.C.e();
                return;
            case 5:
                zu zuVar = (zu) this.f29861b;
                eu1 eu1Var = (eu1) this.f29862c;
                synchronized (eu1Var) {
                }
                String str = zr0.f15760a;
                jw1 jw1Var = ((pu1) zuVar.f15779b).f11749a.M;
                fw1 fw1VarK = jw1Var.k((vz1) jw1Var.f9520d.f8025e);
                jw1Var.h(fw1VarK, 1020, new tk0(fw1VarK, eu1Var, i4));
                return;
            case 6:
                try {
                    ((za) this.f29862c).f15609b.put((hb) this.f29861b);
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            case 7:
                if (((lj) this.f29861b).isCancelled()) {
                    ((Future) this.f29862c).cancel(true);
                    return;
                }
                return;
            case 8:
                pr prVar = (pr) this.f29862c;
                qr qrVar = (qr) this.f29861b;
                u7.k.C.f33316k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList = new ArrayList();
                try {
                    z7.z.k("loadJavascriptEngine > Before createJavascriptEngine");
                    Context context = qrVar.f12155b;
                    a8.a aVar2 = qrVar.f12157d;
                    final fr frVar = new fr();
                    u00 u00VarE = mr.e(context, new com.google.android.gms.internal.ads.y0(0, 0, 0), "", false, false, null, null, aVar2, null, null, new pj(), null, null, null, null, null);
                    frVar.f8076a = u00VarE;
                    u00VarE.B().setWillNotDraw(true);
                    z7.z.k("loadJavascriptEngine > After createJavascriptEngine");
                    z7.z.k("loadJavascriptEngine > Before setting new engine loaded listener");
                    nr nrVar = new nr(qrVar, arrayList, jCurrentTimeMillis, prVar, frVar);
                    u00 u00Var2 = frVar.f8076a;
                    if (u00Var2 != null) {
                        u00Var2.P().D = new ry0(nrVar, 7);
                    }
                    z7.z.k("loadJavascriptEngine > Before registering GmsgHandler for /jsLoaded");
                    frVar.g("/jsLoaded", new hr(qrVar, jCurrentTimeMillis, prVar, frVar));
                    n6.d dVar = new n6.d();
                    ir irVar = new ir(qrVar, frVar, dVar);
                    dVar.f28400a = irVar;
                    z7.z.k("loadJavascriptEngine > Before registering GmsgHandler for /requestReload");
                    if (!((Boolean) cn.f6929d.o()).booleanValue() || TextUtils.equals(qrVar.f12155b.getPackageName(), "com.google.android.gms")) {
                        frVar.g("/requestReload", irVar);
                    }
                    final String str2 = qrVar.f12156c;
                    z7.z.k("loadJavascriptEngine > javascriptPath: ".concat(String.valueOf(str2)));
                    if (str2.endsWith(".js")) {
                        z7.z.k("loadJavascriptEngine > Before newEngine.loadJavascript");
                        z7.z.k("loadJavascript on adWebView from path: ".concat(str2));
                        final String str3 = "<!DOCTYPE html><html><head><script src=\"" + str2 + "\"></script></head><body></body></html>";
                        fr.h(new Runnable() { // from class: com.google.android.gms.internal.ads.dr
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                switch (i10) {
                                    case 0:
                                        u00 u00Var3 = frVar.f8076a;
                                        if (u00Var3 != null) {
                                            u00Var3.loadData(str3, "text/html", "UTF-8");
                                        }
                                        break;
                                    default:
                                        u00 u00Var4 = frVar.f8076a;
                                        if (u00Var4 != null) {
                                            u00Var4.loadUrl(str3);
                                        }
                                        break;
                                }
                            }
                        });
                        z7.z.k("loadJavascriptEngine > After newEngine.loadJavascript");
                    } else if (str2.startsWith("<html>")) {
                        z7.z.k("loadJavascriptEngine > Before newEngine.loadHtml");
                        z7.z.k("loadHtml on adWebView from html");
                        fr.h(new er(frVar, str2, i10));
                        z7.z.k("loadJavascriptEngine > After newEngine.loadHtml");
                    } else {
                        z7.z.k("loadJavascriptEngine > Before newEngine.loadHtmlWrapper");
                        z7.z.k("loadHtmlWrapper on adWebView from path: ".concat(str2));
                        fr.h(new Runnable() { // from class: com.google.android.gms.internal.ads.dr
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                switch (i11) {
                                    case 0:
                                        u00 u00Var3 = frVar.f8076a;
                                        if (u00Var3 != null) {
                                            u00Var3.loadData(str2, "text/html", "UTF-8");
                                        }
                                        break;
                                    default:
                                        u00 u00Var4 = frVar.f8076a;
                                        if (u00Var4 != null) {
                                            u00Var4.loadUrl(str2);
                                        }
                                        break;
                                }
                            }
                        });
                        z7.z.k("loadJavascriptEngine > After newEngine.loadHtmlWrapper");
                    }
                    z7.z.k("loadJavascriptEngine > Before calling ADMOB_UI_HANDLER.postDelayed");
                    z7.d0.f36977l.postDelayed(new kr(qrVar, prVar, frVar, arrayList, jCurrentTimeMillis, 0), ((Integer) v7.r.f34166e.f34169c.a(yl.f14960e)).intValue());
                    return;
                } catch (Throwable th3) {
                    int i14 = z7.z.f37050b;
                    a8.m.d("Error creating webview.", th3);
                    ul ulVar = yl.S8;
                    v7.r rVar3 = v7.r.f34166e;
                    if (((Boolean) rVar3.f34169c.a(ulVar)).booleanValue()) {
                        prVar.r("SdkJavascriptFactory.loadJavascriptEngine.createJavascriptEngine", th3);
                        return;
                    } else if (((Boolean) rVar3.f34169c.a(yl.U8)).booleanValue()) {
                        u7.k.C.f33314h.e("SdkJavascriptFactory.loadJavascriptEngine", th3);
                        prVar.q();
                        return;
                    } else {
                        u7.k.C.f33314h.d("SdkJavascriptFactory.loadJavascriptEngine", th3);
                        prVar.q();
                        return;
                    }
                }
            case 9:
                ((a8.p) this.f29861b).a((String) this.f29862c, null);
                return;
            case 10:
                my myVar = (my) this.f29862c;
                try {
                    myVar.b(t7.b.a((Context) this.f29861b));
                    return;
                } catch (IOException | IllegalStateException | v8.g | v8.h e14) {
                    myVar.c(e14);
                    a8.m.d("Exception while getting advertising Id info", e14);
                    return;
                }
            case 11:
                Context context2 = (Context) this.f29861b;
                dc0 dc0Var = (dc0) this.f29862c;
                iz.f9205a = (AudioManager) context2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                dc0Var.a();
                return;
            case 12:
                kz kzVar = (kz) this.f29861b;
                String str4 = (String) this.f29862c;
                yy yyVar = kzVar.C;
                if (yyVar != null) {
                    yyVar.c("error", "what", "ExoPlayerAdapter error", "extra", str4);
                    return;
                }
                return;
            case 13:
                dl0 dl0Var = new dl0((f10) this.f29861b, 15);
                si0 si0Var = (si0) this.f29862c;
                synchronized (si0Var) {
                    av0 av0Var = si0Var.f12857f;
                    if (av0Var != null && (u00Var = si0Var.f12855d) != null) {
                        u7.k.C.f33329x.getClass();
                        o90.p(new ka1(27, av0Var, dl0Var));
                        si0Var.f12857f = null;
                        u00Var.T(null);
                    }
                    break;
                }
                return;
            case 14:
                ((m10) this.f29861b).f10429a.c("pubVideoCmd", (HashMap) this.f29862c);
                return;
            case 15:
                ky.f9968f.execute(new ka1(i4, (f30) this.f29861b, (Runnable) this.f29862c));
                return;
            case 16:
                w30 w30Var = (w30) this.f29861b;
                Throwable th4 = (Throwable) this.f29862c;
                Context context3 = w30Var.f14050a;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14919bc)).booleanValue()) {
                    dv.e(context3).b("AttributionReporting", th4);
                    return;
                } else {
                    dv.a(context3).b("AttributionReportingSampled", th4);
                    return;
                }
            case 17:
                ba0 ba0Var = (ba0) this.f29861b;
                Integer num = (Integer) this.f29862c;
                if (ba0Var.f6520a == 0) {
                    ba0Var.w(num);
                    return;
                }
                return;
            case 18:
                ba0 ba0Var2 = (ba0) this.f29861b;
                Object obj = this.f29862c;
                int i15 = ba0Var2.f6520a - 1;
                ba0Var2.f6520a = i15;
                if (i15 == 0) {
                    ba0Var2.w(obj);
                    return;
                }
                return;
            case 19:
                ((db0) this.f29861b).g((uh) this.f29862c);
                return;
            case 20:
                a();
                return;
            case 21:
                ((xe0) this.f29861b).f14551d.a((String) this.f29862c, null);
                return;
            case 22:
                ((sf0) this.f29861b).f12825i.execute(new g40((my) this.f29862c, 11));
                return;
            case 23:
                vg0 vg0Var = (vg0) this.f29861b;
                Context context4 = (Context) this.f29862c;
                se0 se0Var = vg0Var.f13892b;
                hm hmVar = u7.k.C.f33319n;
                if (hmVar.f8685b.getAndSet(true)) {
                    return;
                }
                hmVar.f8686c = context4;
                hmVar.f8687d = se0Var;
                if (hmVar.f8689f != null || (strA = p.g.a(context4)) == null || strA.equals(context4.getPackageName())) {
                    return;
                }
                hmVar.f29539a = context4.getApplicationContext();
                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(strA)) {
                    intent.setPackage(strA);
                }
                context4.bindService(intent, hmVar, 33);
                return;
            case 24:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.x6)).booleanValue() && bp1.F.f11534b) {
                    ((uu0) this.f29861b).b((View) this.f29862c);
                    return;
                }
                return;
            case 25:
                av0 av0Var2 = (av0) this.f29861b;
                View view = (View) this.f29862c;
                yu0 yu0Var = yu0.f15390a;
                for (uu0 uu0Var : av0Var2.f6339d.values()) {
                    if (!uu0Var.f13691f) {
                        uu0Var.f13687b.a(view, yu0Var);
                    }
                }
                av0Var2.f6340e.a(view, yu0Var);
                return;
            case 26:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) this.f29862c).registerReceiver(new lg((wk0) this.f29861b, 3), intentFilter);
                return;
            case 27:
                ((vl0) ((zq0) ((fj) ((n8) this.f29861b).f10805f).f8023c).f15754d).m((z1) this.f29862c);
                return;
            case 28:
                ((hp0) this.f29861b).f8718d.m((z1) this.f29862c);
                return;
            default:
                ((wp0) ((n8) this.f29861b).f10805f).f14282e.m((z1) this.f29862c);
                return;
        }
    }

    public String toString() {
        switch (this.f29860a) {
            case 0:
                k9.e eVar = new k9.e(k0.class.getSimpleName());
                u0.m mVar = (u0.m) this.f29862c;
                j7 j7Var = new j7(12, false);
                ((j7) eVar.f25508d).f16543c = j7Var;
                eVar.f25508d = j7Var;
                j7Var.f16542b = mVar;
                return eVar.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ k0(int i4, Object obj, Object obj2, boolean z2) {
        this.f29860a = i4;
        this.f29861b = obj2;
        this.f29862c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k0(db0 db0Var, ec0 ec0Var) {
        this.f29860a = 19;
        this.f29861b = db0Var;
        this.f29862c = (uh) ec0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k0(rb0 rb0Var, ec0 ec0Var) {
        this.f29860a = 20;
        this.f29861b = rb0Var;
        this.f29862c = (uh) ec0Var;
    }

    public k0(mr mrVar, Context context, my myVar) {
        this.f29860a = 10;
        this.f29861b = context;
        this.f29862c = myVar;
    }
}
