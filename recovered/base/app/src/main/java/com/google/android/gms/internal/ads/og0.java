package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.fatfrog.mchost.R;
import com.google.android.gms.ads.nativead.NativeAd;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class og0 extends uh implements v7.t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f11317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ig0 f11318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ra1 f11319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public gg0 f11320f;

    public og0(Context context, WeakReference weakReference, ig0 ig0Var, ra1 ra1Var) {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        this.f11315a = new HashMap();
        this.f11316b = context;
        this.f11317c = weakReference;
        this.f11318d = ig0Var;
        this.f11319e = ra1Var;
    }

    public static String m4(Object obj) {
        p7.q qVarC;
        v7.w1 w1Var;
        if (obj instanceof p7.k) {
            qVarC = ((p7.k) obj).F;
        } else {
            v7.w1 w1VarZzl = null;
            if (obj instanceof wi) {
                try {
                    w1VarZzl = ((wi) obj).f14216a.zzg();
                } catch (RemoteException e10) {
                    a8.m.i("#007 Could not call remote method.", e10);
                }
                qVarC = new p7.q(w1VarZzl);
            } else if (obj instanceof b8.a) {
                try {
                    v7.k0 k0Var = ((zq) ((b8.a) obj)).f15747c;
                    if (k0Var != null) {
                        w1VarZzl = k0Var.zzs();
                    }
                } catch (RemoteException e11) {
                    a8.m.i("#007 Could not call remote method.", e11);
                }
                qVarC = new p7.q(w1VarZzl);
            } else if (obj instanceof sw) {
                try {
                    jw jwVar = ((sw) obj).f12950a;
                    if (jwVar != null) {
                        w1VarZzl = jwVar.zzl();
                    }
                } catch (RemoteException e12) {
                    a8.m.i("#007 Could not call remote method.", e12);
                }
                qVarC = new p7.q(w1VarZzl);
            } else if (obj instanceof yw) {
                try {
                    jw jwVar2 = ((yw) obj).f15420a;
                    if (jwVar2 != null) {
                        w1VarZzl = jwVar2.zzl();
                    }
                } catch (RemoteException e13) {
                    a8.m.i("#007 Could not call remote method.", e13);
                }
                qVarC = new p7.q(w1VarZzl);
            } else if (obj instanceof p7.h) {
                qVarC = ((p7.h) obj).getResponseInfo();
            } else {
                if (!(obj instanceof NativeAd)) {
                    return "";
                }
                qVarC = ((NativeAd) obj).c();
            }
        }
        if (qVarC == null || (w1Var = qVarC.f29758a) == null) {
            return "";
        }
        try {
            return w1Var.zzj();
        } catch (RemoteException unused) {
            return "";
        }
    }

    @Override // v7.t1
    public final void W1(String str, e9.a aVar, e9.a aVar2) {
        Context context = (Context) e9.b.G1(aVar);
        ViewGroup viewGroup = (ViewGroup) e9.b.G1(aVar2);
        if (context == null || viewGroup == null) {
            return;
        }
        HashMap map = this.f11315a;
        Object obj = map.get(str);
        if (obj != null) {
            map.remove(str);
        }
        if (obj instanceof p7.h) {
            p7.h hVar = (p7.h) obj;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setTag("layout");
            iz.B(linearLayout, -1, -1);
            linearLayout.setGravity(17);
            linearLayout.addView(hVar);
            hVar.setTag("ad_view");
            viewGroup.addView(linearLayout);
            return;
        }
        if (obj instanceof NativeAd) {
            NativeAd nativeAd = (NativeAd) obj;
            f8.d dVar = new f8.d(context);
            dVar.setTag("ad_view_tag");
            iz.B(dVar, -1, -1);
            viewGroup.addView(dVar);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setTag("layout_tag");
            linearLayout2.setOrientation(1);
            iz.B(linearLayout2, -1, -1);
            linearLayout2.setBackgroundColor(-1);
            dVar.addView(linearLayout2);
            Resources resourcesC = u7.k.C.f33314h.c();
            linearLayout2.addView(iz.z(context, resourcesC == null ? "Headline" : resourcesC.getString(R.string.native_headline), android.R.style.TextAppearance.Small, -9210245, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, "headline_header_tag"));
            String strB = nativeAd.b();
            if (strB == null) {
                strB = "";
            }
            View viewZ = iz.z(context, strB, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "headline_tag");
            dVar.setHeadlineView(viewZ);
            linearLayout2.addView(viewZ);
            linearLayout2.addView(iz.z(context, resourcesC == null ? "Body" : resourcesC.getString(R.string.native_body), android.R.style.TextAppearance.Small, -9210245, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, "body_header_tag"));
            String strA = nativeAd.a();
            if (strA == null) {
                strA = "";
            }
            View viewZ2 = iz.z(context, strA, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "body_tag");
            dVar.setBodyView(viewZ2);
            linearLayout2.addView(viewZ2);
            linearLayout2.addView(iz.z(context, resourcesC == null ? "Media View" : resourcesC.getString(R.string.native_media_view), android.R.style.TextAppearance.Small, -9210245, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, "media_view_header_tag"));
            f8.b bVar = new f8.b(context);
            bVar.setTag("media_view_tag");
            dVar.setMediaView(bVar);
            linearLayout2.addView(bVar);
            dVar.setNativeAd(nativeAd);
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        String string = parcel.readString();
        e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
        e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
        vh.f(parcel);
        W1(string, aVarZ1, aVarZ2);
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void i4(Object obj, String str) {
        this.f11315a.put(str, obj);
        j4(m4(obj));
    }

    public final synchronized void j4(String str) {
        try {
            my myVarD = this.f11320f.d(str);
            dl0 dl0Var = new dl0(this, 24);
            myVarD.a(new ka1(0, myVarD, dl0Var), this.f11319e);
        } catch (NullPointerException e10) {
            u7.k.C.f33314h.d("OutOfContextTester.setAdAsOutOfContext", e10);
            this.f11318d.b();
        }
    }

    public final synchronized void k4(String str) {
        try {
            my myVarD = this.f11320f.d(str);
            ry0 ry0Var = new ry0(this, 21);
            myVarD.a(new ka1(0, myVarD, ry0Var), this.f11319e);
        } catch (NullPointerException e10) {
            u7.k.C.f33314h.d("OutOfContextTester.setAdAsShown", e10);
            this.f11318d.b();
        }
    }

    public final Context l4() {
        Context context = (Context) this.f11317c.get();
        return context == null ? this.f11316b : context;
    }
}
