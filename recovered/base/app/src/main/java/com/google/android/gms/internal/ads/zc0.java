package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zc0 extends uh implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, vq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f15620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v7.a2 f15621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public db0 f15622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15624e;

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        gb0 gb0Var;
        v7.a2 a2Var = null;
        eoVar = null;
        eoVar = null;
        eo eoVar = null;
        xq wqVar = null;
        if (i4 == 3) {
            w8.z.d("#008 Must be called on the main UI thread.");
            if (this.f15623d) {
                int i10 = z7.z.f37050b;
                a8.m.c("getVideoController: Instream ad should not be used after destroyed");
            } else {
                a2Var = this.f15621b;
            }
            parcel2.writeNoException();
            vh.e(parcel2, a2Var);
        } else if (i4 == 4) {
            w8.z.d("#008 Must be called on the main UI thread.");
            j4();
            db0 db0Var = this.f15622c;
            if (db0Var != null) {
                db0Var.n();
            }
            this.f15622c = null;
            this.f15620a = null;
            this.f15621b = null;
            this.f15623d = true;
            parcel2.writeNoException();
        } else if (i4 == 5) {
            e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                wqVar = iInterfaceQueryLocalInterface instanceof xq ? (xq) iInterfaceQueryLocalInterface : new wq(strongBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback", 0);
            }
            vh.f(parcel);
            i4(aVarZ1, wqVar);
            parcel2.writeNoException();
        } else if (i4 == 6) {
            e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            w8.z.d("#008 Must be called on the main UI thread.");
            i4(aVarZ2, new yc0("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback"));
            parcel2.writeNoException();
        } else {
            if (i4 != 7) {
                return false;
            }
            w8.z.d("#008 Must be called on the main UI thread.");
            if (this.f15623d) {
                int i11 = z7.z.f37050b;
                a8.m.c("getVideoController: Instream ad should not be used after destroyed");
            } else {
                db0 db0Var2 = this.f15622c;
                if (db0Var2 != null && (gb0Var = db0Var2.F) != null) {
                    synchronized (gb0Var) {
                        eoVar = gb0Var.f8243a;
                    }
                }
            }
            parcel2.writeNoException();
            vh.e(parcel2, eoVar);
        }
        return true;
    }

    public final void i4(e9.a aVar, xq xqVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        w8.z.d("#008 Must be called on the main UI thread.");
        if (this.f15623d) {
            int i4 = z7.z.f37050b;
            a8.m.c("Instream ad can not be shown after destroy().");
            try {
                xqVar.e(2);
                return;
            } catch (RemoteException e10) {
                int i10 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e10);
                return;
            }
        }
        View view = this.f15620a;
        if (view == null || this.f15621b == null) {
            String str = view == null ? "can not get video view." : "can not get video controller.";
            int i11 = z7.z.f37050b;
            a8.m.c("Instream internal error: ".concat(str));
            try {
                xqVar.e(0);
                return;
            } catch (RemoteException e11) {
                int i12 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e11);
                return;
            }
        }
        if (this.f15624e) {
            int i13 = z7.z.f37050b;
            a8.m.c("Instream ad should not be used again.");
            try {
                xqVar.e(1);
                return;
            } catch (RemoteException e12) {
                int i14 = z7.z.f37050b;
                a8.m.i("#007 Could not call remote method.", e12);
                return;
            }
        }
        this.f15624e = true;
        j4();
        ((ViewGroup) e9.b.G1(aVar)).addView(this.f15620a, new ViewGroup.LayoutParams(-1, -1));
        mr mrVar = u7.k.C.B;
        py pyVar = new py(this.f15620a, this);
        View view2 = (View) ((WeakReference) pyVar.f14613a).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            pyVar.A1(viewTreeObserver);
        }
        qy qyVar = new qy(this.f15620a, this);
        View view3 = (View) ((WeakReference) qyVar.f14613a).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            qyVar.A1(viewTreeObserver3);
        }
        k4();
        try {
            xqVar.zze();
        } catch (RemoteException e13) {
            int i15 = z7.z.f37050b;
            a8.m.i("#007 Could not call remote method.", e13);
        }
    }

    public final void j4() {
        View view = this.f15620a;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f15620a);
        }
    }

    public final void k4() {
        View view;
        db0 db0Var = this.f15622c;
        if (db0Var == null || (view = this.f15620a) == null) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        db0Var.s(view, map, map, db0.d(view));
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        k4();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        k4();
    }
}
