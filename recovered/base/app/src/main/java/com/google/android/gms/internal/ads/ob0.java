package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ob0 extends uh implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ec0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f11265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f11268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public db0 f11269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final fi f11270f;

    public ob0(View view, HashMap map, HashMap map2) {
        ViewTreeObserver viewTreeObserver;
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
        this.f11266b = new HashMap();
        this.f11267c = new HashMap();
        this.f11268d = new HashMap();
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        mr mrVar = u7.k.C.B;
        py pyVar = new py(view, this);
        View view2 = (View) ((WeakReference) pyVar.f14613a).get();
        ViewTreeObserver viewTreeObserver2 = null;
        ViewTreeObserver viewTreeObserver3 = (view2 == null || (viewTreeObserver3 = view2.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            pyVar.A1(viewTreeObserver3);
        }
        qy qyVar = new qy(view, this);
        View view3 = (View) ((WeakReference) qyVar.f14613a).get();
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            qyVar.A1(viewTreeObserver2);
        }
        this.f11265a = new WeakReference(view);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            View view4 = (View) entry.getValue();
            if (view4 != null) {
                this.f11266b.put(str, new WeakReference(view4));
                if (!"1098".equals(str) && !"3011".equals(str)) {
                    view4.setOnTouchListener(this);
                    view4.setClickable(true);
                    view4.setOnClickListener(this);
                }
            }
        }
        this.f11268d.putAll(this.f11266b);
        for (Map.Entry entry2 : map2.entrySet()) {
            View view5 = (View) entry2.getValue();
            if (view5 != null) {
                this.f11267c.put((String) entry2.getKey(), new WeakReference(view5));
                view5.setOnTouchListener(this);
                view5.setClickable(false);
            }
        }
        this.f11268d.putAll(this.f11267c);
        this.f11270f = new fi(view.getContext(), view);
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized void B0(String str, View view) {
        this.f11268d.put(str, new WeakReference(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.f11266b.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final View E0() {
        return (View) this.f11265a.get();
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            synchronized (this) {
                Object objG1 = e9.b.G1(aVarZ1);
                if (objG1 instanceof db0) {
                    db0 db0Var = this.f11269e;
                    if (db0Var != null) {
                        db0Var.q(this);
                    }
                    db0 db0Var2 = (db0) objG1;
                    if (db0Var2.f7238p.b()) {
                        this.f11269e = db0Var2;
                        db0Var2.p(this);
                        this.f11269e.f(E0());
                    } else {
                        int i10 = z7.z.f37050b;
                        a8.m.c("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
                    }
                } else {
                    int i11 = z7.z.f37050b;
                    a8.m.f("Not an instance of InternalNativeAd. This is most likely a transient error");
                }
            }
        } else if (i4 == 2) {
            synchronized (this) {
                db0 db0Var3 = this.f11269e;
                if (db0Var3 != null) {
                    db0Var3.q(this);
                    this.f11269e = null;
                }
            }
        } else {
            if (i4 != 3) {
                return false;
            }
            e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            synchronized (this) {
                try {
                    if (this.f11269e != null) {
                        Object objG2 = e9.b.G1(aVarZ2);
                        if (!(objG2 instanceof View)) {
                            int i12 = z7.z.f37050b;
                            a8.m.f("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                        }
                        db0 db0Var4 = this.f11269e;
                        View view = (View) objG2;
                        synchronized (db0Var4) {
                            db0Var4.f7236n.c(view);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized View m(String str) {
        WeakReference weakReference = (WeakReference) this.f11268d.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final FrameLayout n2() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        db0 db0Var = this.f11269e;
        if (db0Var != null) {
            db0Var.r(view, E0(), zzh(), zzi(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        db0 db0Var = this.f11269e;
        if (db0Var != null) {
            db0Var.s(E0(), zzh(), zzi(), db0.d(E0()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        db0 db0Var = this.f11269e;
        if (db0Var != null) {
            db0Var.s(E0(), zzh(), zzi(), db0.d(E0()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        db0 db0Var = this.f11269e;
        if (db0Var != null) {
            View viewE0 = E0();
            synchronized (db0Var) {
                db0Var.f7236n.v(viewE0, motionEvent);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final fi zzf() {
        return this.f11270f;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized Map zzh() {
        return this.f11268d;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized Map zzi() {
        return this.f11266b;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized Map zzj() {
        return this.f11267c;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized String zzl() {
        return "1007";
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized e9.a zzm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized JSONObject zzn() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.ec0
    public final synchronized JSONObject zzo() {
        JSONObject jSONObjectL;
        db0 db0Var = this.f11269e;
        if (db0Var == null) {
            return null;
        }
        View viewE0 = E0();
        Map mapZzh = zzh();
        Map mapZzi = zzi();
        synchronized (db0Var) {
            jSONObjectL = db0Var.f7236n.l(viewE0, mapZzh, mapZzi, db0Var.k());
        }
        return jSONObjectL;
    }
}
