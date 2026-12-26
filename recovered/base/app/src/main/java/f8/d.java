package f8;

import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.internal.ads.ko;
import com.google.android.gms.internal.ads.yl;
import r8.i;
import v7.m;
import v7.n;
import v7.p;
import v7.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FrameLayout f21669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ko f21670b;

    public d(Context context) {
        ko koVar;
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.f21669a = frameLayout;
        if (isInEditMode()) {
            koVar = null;
        } else {
            n nVar = p.f34156g.f34158b;
            Context context2 = frameLayout.getContext();
            nVar.getClass();
            koVar = (ko) new m(nVar, this, frameLayout, context2).d(context2, false);
        }
        this.f21670b = koVar;
    }

    public final View a(String str) {
        ko koVar = this.f21670b;
        if (koVar != null) {
            try {
                e9.a aVarZzb = koVar.zzb(str);
                if (aVarZzb != null) {
                    return (View) e9.b.G1(aVarZzb);
                }
            } catch (RemoteException e10) {
                a8.m.d("Unable to call getAssetView on delegate", e10);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i4, layoutParams);
        super.bringChildToFront(this.f21669a);
    }

    public final void b(String str, View view) {
        ko koVar = this.f21670b;
        if (koVar == null) {
            return;
        }
        try {
            koVar.a3(new e9.b(view), str);
        } catch (RemoteException e10) {
            a8.m.d("Unable to call setAssetView on delegate", e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f21669a;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ko koVar = this.f21670b;
        if (koVar != null) {
            if (((Boolean) r.f34166e.f34169c.a(yl.f15205sd)).booleanValue()) {
                try {
                    koVar.X1(new e9.b(motionEvent));
                } catch (RemoteException e10) {
                    a8.m.d("Unable to call handleTouchEvent on delegate", e10);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public a getAdChoicesView() {
        a("3011");
        return null;
    }

    public final View getAdvertiserView() {
        return a("3005");
    }

    public final View getBodyView() {
        return a("3004");
    }

    public final View getCallToActionView() {
        return a("3002");
    }

    public final View getHeadlineView() {
        return a("3001");
    }

    public final View getIconView() {
        return a("3003");
    }

    public final View getImageView() {
        return a("3008");
    }

    public final b getMediaView() {
        View viewA = a("3010");
        if (viewA instanceof b) {
            return (b) viewA;
        }
        if (viewA == null) {
            return null;
        }
        a8.m.a("View is not an instance of MediaView");
        return null;
    }

    public final View getPriceView() {
        return a("3007");
    }

    public final View getStarRatingView() {
        return a("3009");
    }

    public final View getStoreView() {
        return a("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i4) {
        super.onVisibilityChanged(view, i4);
        ko koVar = this.f21670b;
        if (koVar == null) {
            return;
        }
        try {
            koVar.q0(new e9.b(view), i4);
        } catch (RemoteException e10) {
            a8.m.d("Unable to call onVisibilityChanged on delegate", e10);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.f21669a);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f21669a == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(a aVar) {
        b("3011", aVar);
    }

    public final void setAdvertiserView(View view) {
        b("3005", view);
    }

    public final void setBodyView(View view) {
        b("3004", view);
    }

    public final void setCallToActionView(View view) {
        b("3002", view);
    }

    public final void setClickConfirmingView(View view) {
        ko koVar = this.f21670b;
        if (koVar == null) {
            return;
        }
        try {
            koVar.O0(new e9.b(view));
        } catch (RemoteException e10) {
            a8.m.d("Unable to call setClickConfirmingView on delegate", e10);
        }
    }

    public final void setHeadlineView(View view) {
        b("3001", view);
    }

    public final void setIconView(View view) {
        b("3003", view);
    }

    public final void setImageView(View view) {
        b("3008", view);
    }

    public final void setMediaView(b bVar) {
        b("3010", bVar);
        if (bVar == null) {
            return;
        }
        xc.c cVar = new xc.c(this, 10);
        synchronized (bVar) {
            bVar.f21656b = cVar;
            if (bVar.f21655a) {
                cVar.n();
            }
        }
        i iVar = new i((Object) this);
        synchronized (bVar) {
            bVar.f21659e = iVar;
            if (bVar.f21658d) {
                iVar.p(bVar.f21657c);
            }
        }
    }

    public void setNativeAd(NativeAd nativeAd) {
        ko koVar = this.f21670b;
        if (koVar == null) {
            return;
        }
        try {
            koVar.S3(nativeAd.d());
        } catch (RemoteException e10) {
            a8.m.d("Unable to call setNativeAd on delegate", e10);
        }
    }

    public final void setPriceView(View view) {
        b("3007", view);
    }

    public final void setStarRatingView(View view) {
        b("3009", view);
    }

    public final void setStoreView(View view) {
        b("3006", view);
    }
}
