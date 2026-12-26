package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pb0 extends jo implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ec0 {
    public static final r71 L;
    public View C;
    public db0 E;
    public fi F;
    public eo H;
    public boolean I;
    public GestureDetector K;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11586b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout f11588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f11589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jy f11590f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f11587c = new HashMap();
    public e9.a G = null;
    public boolean J = false;
    public final int D = ModuleDescriptor.MODULE_VERSION;

    static {
        s61 s61Var = v61.f13811b;
        Object[] objArr = {"2011", "1009", "3010"};
        r41.o(objArr, 3);
        L = v61.p(objArr, 3);
    }

    public pb0(FrameLayout frameLayout, FrameLayout frameLayout2) {
        String str;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2 = null;
        this.f11588d = frameLayout;
        this.f11589e = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.f11586b = str;
        mr mrVar = u7.k.C.B;
        py pyVar = new py(frameLayout, this);
        View view = (View) ((WeakReference) pyVar.f14613a).get();
        ViewTreeObserver viewTreeObserver3 = (view == null || (viewTreeObserver3 = view.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            pyVar.A1(viewTreeObserver3);
        }
        qy qyVar = new qy(frameLayout, this);
        View view2 = (View) ((WeakReference) qyVar.f14613a).get();
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            qyVar.A1(viewTreeObserver2);
        }
        this.f11590f = ky.f9968f;
        this.F = new fi(this.f11588d.getContext(), this.f11588d);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized void B0(String str, View view) {
        if (!this.J) {
            if (view == null) {
                this.f11587c.remove(str);
                return;
            }
            this.f11587c.put(str, new WeakReference(view));
            if (!"1098".equals(str) && !"3011".equals(str)) {
                if (androidx.datastore.preferences.protobuf.l1.v(this.D)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final /* synthetic */ View E0() {
        return this.f11588d;
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void O0(e9.a aVar) {
        db0 db0Var = this.E;
        View view = (View) e9.b.G1(aVar);
        synchronized (db0Var) {
            db0Var.f7236n.c(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void Q2(eo eoVar) {
        if (!this.J) {
            this.I = true;
            this.H = eoVar;
            db0 db0Var = this.E;
            if (db0Var != null) {
                gb0 gb0Var = db0Var.F;
                synchronized (gb0Var) {
                    gb0Var.f8243a = eoVar;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void S3(e9.a aVar) {
        if (this.J) {
            return;
        }
        Object objG1 = e9.b.G1(aVar);
        if (!(objG1 instanceof db0)) {
            int i4 = z7.z.f37050b;
            a8.m.f("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        db0 db0Var = this.E;
        if (db0Var != null) {
            db0Var.q(this);
        }
        synchronized (this) {
            this.f11590f.execute(new g40(this, 9));
            db0 db0Var2 = (db0) objG1;
            this.E = db0Var2;
            db0Var2.p(this);
            this.E.f(this.f11588d);
            db0 db0Var3 = this.E;
            FrameLayout frameLayout = this.f11589e;
            ti0 ti0VarK = db0Var3.f7235m.k();
            if (db0Var3.f7238p.c() && ti0VarK != null && frameLayout != null) {
                o90 o90Var = u7.k.C.f33329x;
                uu0 uu0Var = ti0VarK.f13264a;
                o90Var.getClass();
                o90.p(new ka1(26, uu0Var, frameLayout));
            }
            if (this.I) {
                gb0 gb0Var = this.E.F;
                eo eoVar = this.H;
                synchronized (gb0Var) {
                    gb0Var.f8243a = eoVar;
                }
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14930c5)).booleanValue() && !TextUtils.isEmpty(this.E.f7238p.e())) {
                j4(this.E.f7238p.e());
            }
            i4();
        }
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final void X1(e9.a aVar) {
        onTouch(this.f11588d, (MotionEvent) e9.b.G1(aVar));
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void a3(e9.a aVar, String str) {
        B0(str, (View) e9.b.G1(aVar));
    }

    public final synchronized void i4() {
        int iG;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15205sd)).booleanValue()) {
            db0 db0Var = this.E;
            synchronized (db0Var) {
                iG = db0Var.f7236n.g();
            }
            if (iG != 0) {
                this.K = new GestureDetector(this.f11588d.getContext(), new ub0(this.E, this));
            }
        }
    }

    public final synchronized void j4(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.f11589e.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.f11589e.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] bArrDecode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException e10) {
                        a8.m.g("Encountered invalid base64 watermark.", e10);
                    }
                }
            }
            this.f11589e.addView(frameLayout);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized View m(String str) {
        WeakReference weakReference;
        if (!this.J && (weakReference = (WeakReference) this.f11587c.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final FrameLayout n2() {
        return this.f11589e;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        boolean zP;
        db0 db0Var = this.E;
        if (db0Var != null) {
            synchronized (db0Var) {
                zP = db0Var.f7236n.p();
            }
            if (zP) {
                db0 db0Var2 = this.E;
                synchronized (db0Var2) {
                    db0Var2.f7236n.a();
                }
                this.E.r(view, this.f11588d, zzh(), zzi(), false);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        db0 db0Var = this.E;
        if (db0Var != null) {
            FrameLayout frameLayout = this.f11588d;
            db0Var.s(frameLayout, zzh(), zzi(), db0.d(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        db0 db0Var = this.E;
        if (db0Var != null) {
            FrameLayout frameLayout = this.f11588d;
            db0Var.s(frameLayout, zzh(), zzi(), db0.d(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        int iG;
        db0 db0Var = this.E;
        if (db0Var != null) {
            FrameLayout frameLayout = this.f11588d;
            synchronized (db0Var) {
                db0Var.f7236n.v(frameLayout, motionEvent);
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15205sd)).booleanValue() && this.K != null) {
                db0 db0Var2 = this.E;
                synchronized (db0Var2) {
                    iG = db0Var2.f7236n.g();
                }
                if (iG != 0) {
                    this.K.onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void q0(e9.b bVar, int i4) {
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void s1(e9.a aVar) {
        if (this.J) {
            return;
        }
        this.G = aVar;
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized e9.a zzb(String str) {
        return new e9.b(m(str));
    }

    @Override // com.google.android.gms.internal.ads.ko
    public final synchronized void zzd() {
        try {
            if (this.J) {
                return;
            }
            db0 db0Var = this.E;
            if (db0Var != null) {
                db0Var.q(this);
                this.E = null;
            }
            this.f11587c.clear();
            this.f11588d.removeAllViews();
            this.f11589e.removeAllViews();
            this.f11587c = null;
            this.f11588d = null;
            this.f11589e = null;
            this.C = null;
            this.F = null;
            this.J = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final fi zzf() {
        return this.F;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized Map zzh() {
        return this.f11587c;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized Map zzi() {
        return this.f11587c;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized Map zzj() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized String zzl() {
        return this.f11586b;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final e9.a zzm() {
        return this.G;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized JSONObject zzn() {
        JSONObject jSONObjectD;
        db0 db0Var = this.E;
        if (db0Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.f11588d;
        Map mapZzh = zzh();
        Map mapZzi = zzi();
        synchronized (db0Var) {
            jSONObjectD = db0Var.f7236n.d(frameLayout, mapZzh, mapZzi, db0Var.k());
        }
        return jSONObjectD;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized JSONObject zzo() {
        JSONObject jSONObjectL;
        db0 db0Var = this.E;
        if (db0Var == null) {
            return null;
        }
        FrameLayout frameLayout = this.f11588d;
        Map mapZzh = zzh();
        Map mapZzi = zzi();
        synchronized (db0Var) {
            jSONObjectL = db0Var.f7236n.l(frameLayout, mapZzh, mapZzi, db0Var.k());
        }
        return jSONObjectL;
    }
}
