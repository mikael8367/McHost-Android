package androidx.lifecycle;

import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.datastore.preferences.protobuf.l1;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.qw;
import com.google.android.gms.internal.ads.rq;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import v7.o2;
import v7.q2;
import v7.r2;
import x9.a3;
import x9.b3;
import x9.c3;
import x9.f2;
import x9.j1;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1419b;

    public /* synthetic */ a0(Object obj, int i4) {
        this.f1418a = i4;
        this.f1419b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        m.j jVar;
        int i4 = 0;
        switch (this.f1418a) {
            case 0:
                synchronized (((e0) this.f1419b).f1443a) {
                    obj = ((e0) this.f1419b).f1448f;
                    ((e0) this.f1419b).f1448f = e0.f1442k;
                    break;
                }
                ((e0) this.f1419b).i(obj);
                return;
            case 1:
                ba.a aVar = (ba.a) this.f1419b;
                synchronized (aVar.f2214a) {
                    try {
                        if (aVar.b()) {
                            Log.e("WakeLock", String.valueOf(aVar.j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            aVar.d();
                            if (aVar.b()) {
                                aVar.f2216c = 1;
                                aVar.e();
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                ((com.google.android.gms.common.api.internal.p) this.f1419b).a();
                return;
            case 3:
                com.google.android.gms.common.api.internal.p pVar = (com.google.android.gms.common.api.internal.p) ((xc.c) this.f1419b).f35910b;
                ((w8.e) pVar.f6025b).f(pVar.f6025b.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 4:
                ((com.google.android.gms.common.api.internal.a0) this.f1419b).D.b(new v8.b(4, null, null));
                return;
            case 5:
                throw null;
            case 6:
                k9.e eVar = (k9.e) this.f1419b;
                Activity activity = (Activity) eVar.f25506b;
                View view = (View) eVar.f25508d;
                if (view == null) {
                    return;
                }
                if (activity.isInPictureInPictureMode()) {
                    eVar.t();
                    return;
                }
                try {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = Math.min(activity.getResources().getDimensionPixelSize(R.dimen.sdk_hsdp_loading_ui_height), (int) (l1.w(activity) * 0.6f));
                        if (activity.getResources().getConfiguration().screenWidthDp > 640) {
                            layoutParams.width = l1.u(activity, 640);
                        } else {
                            layoutParams.width = -1;
                        }
                        ((WindowManager) eVar.f25507c).updateViewLayout(view, layoutParams);
                        Log.i("HsdpLoadingPanel", "updateLoadingView: updated window size.");
                        return;
                    }
                    return;
                } catch (RuntimeException e10) {
                    Log.e("HsdpLoadingPanel", "updateLoadingView: error updating window size.", e10);
                    return;
                }
            case 7:
                ea.t tVar = (ea.t) ((androidx.room.o) this.f1419b).f1707b;
                if (tVar.f20820k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "unlinkToDeath");
                    }
                    IInterface iInterface = tVar.f20820k;
                    iInterface.getClass();
                    iInterface.asBinder().unlinkToDeath(tVar.f20819i, 0);
                    tVar.f20820k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in onServiceDisconnected()");
                    tVar.b();
                }
                tVar.f20816f = false;
                return;
            case 8:
                Iterator it = ((ea.f) this.f1419b).f20774c.values().iterator();
                while (it.hasNext()) {
                    ((ea.o) it.next()).a(4);
                    it.remove();
                }
                Log.d("HsdpClientImpl", "HSDP overlays: empty");
                return;
            case 9:
                g4.j jVar2 = (g4.j) this.f1419b;
                jVar2.f21986p0.onDismiss(jVar2.f21994x0);
                return;
            case 10:
                g4.m mVar = (g4.m) this.f1419b;
                if (mVar.f22022c0 != null) {
                    mVar.f().getClass();
                    return;
                }
                return;
            case 11:
                ((g4.c0) this.f1419b).y(true);
                return;
            case 12:
                h3.d dVar = (h3.d) this.f1419b;
                m.q0 q0Var = dVar.f23088c;
                h3.a aVar2 = dVar.f23086a;
                if (dVar.K) {
                    if (dVar.I) {
                        dVar.I = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar2.f23081e = jCurrentAnimationTimeMillis;
                        aVar2.f23083g = -1L;
                        aVar2.f23082f = jCurrentAnimationTimeMillis;
                        aVar2.f23084h = 0.5f;
                    }
                    if ((aVar2.f23083g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar2.f23083g + ((long) aVar2.f23085i)) || !dVar.e()) {
                        dVar.K = false;
                        return;
                    }
                    if (dVar.J) {
                        dVar.J = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                        q0Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar2.f23082f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar2.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - aVar2.f23082f;
                    aVar2.f23082f = jCurrentAnimationTimeMillis2;
                    dVar.M.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar2.f23080d));
                    Field field = e3.e0.f20544a;
                    q0Var.postOnAnimation(this);
                    return;
                }
                return;
            case 13:
                Context context = (Context) ((k9.e) this.f1419b).f25506b;
                long j10 = k9.e.w(context).getLong("app_set_id_last_used_time", -1L);
                long j11 = j10 != -1 ? j10 + 33696000000L : -1L;
                if (j11 == -1 || System.currentTimeMillis() <= j11) {
                    return;
                }
                if (!k9.e.w(context).edit().remove("app_set_id").commit()) {
                    String strValueOf = String.valueOf(context.getPackageName());
                    Log.e("AppSet", strValueOf.length() != 0 ? "Failed to clear app set ID generated for App ".concat(strValueOf) : new String("Failed to clear app set ID generated for App "));
                }
                if (context.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
                    return;
                }
                String strValueOf2 = String.valueOf(context.getPackageName());
                Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to clear app set ID last used time for App ".concat(strValueOf2) : new String("Failed to clear app set ID last used time for App "));
                return;
            case 14:
                m.q0 q0Var2 = (m.q0) this.f1419b;
                q0Var2.H = null;
                q0Var2.drawableStateChanged();
                return;
            case 15:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f1419b;
                if (searchView$SearchAutoComplete.f1056f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f1056f = false;
                    return;
                }
                return;
            case 16:
                ActionMenuView actionMenuView = ((Toolbar) this.f1419b).f1057a;
                if (actionMenuView == null || (jVar = actionMenuView.O) == null) {
                    return;
                }
                jVar.g();
                return;
            case 17:
                ((WebView) this.f1419b).destroy();
                return;
            case 18:
                AppStartTrace appStartTrace = (AppStartTrace) this.f1419b;
                if (appStartTrace.E == null) {
                    appStartTrace.F = new vc.h();
                    return;
                }
                return;
            case 19:
                j7 j7Var = ((pe.a) this.f1419b).f29936e;
                k9.e eVar2 = (k9.e) j7Var.f16543c;
                qe.b bVar = new qe.b(j7Var);
                bVar.f30483a = eVar2;
                ((ArrayDeque) eVar2.f25507c).add(bVar);
                if (((qe.a) eVar2.f25508d) == null) {
                    eVar2.b();
                    return;
                }
                return;
            case 20:
                t1.s sVar = (t1.s) this.f1419b;
                sVar.removeCallbacks(this);
                MotionEvent motionEvent = sVar.G0;
                if (motionEvent != null) {
                    i4 = motionEvent.getToolType(0) == 3 ? 1 : 0;
                    int actionMasked = motionEvent.getActionMasked();
                    if (i4 != 0) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i10 = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i10 = 2;
                    }
                    int i11 = i10;
                    t1.s sVar2 = (t1.s) this.f1419b;
                    sVar2.z(motionEvent, i11, sVar2.H0, false);
                    return;
                }
                return;
            case 21:
                if (((TaskCompletionSource) this.f1419b).trySetException(new IOException("TIMEOUT"))) {
                    Log.w("Rpc", "No response");
                    return;
                }
                return;
            case 22:
                v7.x xVar = ((o2) this.f1419b).f34155a.f34163a;
                if (xVar != null) {
                    try {
                        xVar.f(1);
                        return;
                    } catch (RemoteException e11) {
                        a8.m.g("Could not notify onAdFailedToLoad event.", e11);
                        return;
                    }
                }
                return;
            case 23:
                v7.x xVar2 = ((q2) this.f1419b).f34165a;
                if (xVar2 != null) {
                    try {
                        xVar2.f(1);
                        return;
                    } catch (RemoteException e12) {
                        a8.m.g("Could not notify onAdFailedToLoad event.", e12);
                        return;
                    }
                }
                return;
            case 24:
                rq rqVar = ((r2) this.f1419b).f34171a;
                if (rqVar != null) {
                    try {
                        rqVar.t1(Collections.EMPTY_LIST);
                        return;
                    } catch (RemoteException e13) {
                        a8.m.g("Could not notify onComplete event.", e13);
                        return;
                    }
                }
                return;
            case 25:
                qw qwVar = (qw) this.f1419b;
                if (qwVar != null) {
                    try {
                        qwVar.e(1);
                        return;
                    } catch (RemoteException e14) {
                        a8.m.i("#007 Could not call remote method.", e14);
                        return;
                    }
                }
                return;
            case 26:
                x9.m mVar2 = (x9.m) this.f1419b;
                try {
                    SQLiteDatabase sQLiteDatabaseQ0 = mVar2.q0();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("elapsed_time", (Long) 0L);
                    sQLiteDatabaseQ0.update("raw_events", contentValues, null, null);
                    return;
                } catch (SQLiteException e15) {
                    x9.t0 t0Var = ((j1) mVar2.f20791a).f35599f;
                    j1.l(t0Var);
                    t0Var.f35750f.f(e15, "Failed to remove elapsed times from raw events table");
                    return;
                }
            case 27:
                ((z3) ((u6.b) this.f1419b).f33267d).N();
                return;
            case 28:
                c3 c3Var = ((b3) this.f1419b).f35395c;
                c3Var.K(new ComponentName(((j1) c3Var.f20791a).f35593a, "com.google.android.gms.measurement.AppMeasurementService"));
                return;
            default:
                c3 c3Var2 = ((b3) ((f2) this.f1419b).f35525b).f35395c;
                x9.h1 h1Var = ((j1) c3Var2.f20791a).C;
                j1.l(h1Var);
                h1Var.H(new a3(c3Var2, i4));
                return;
        }
    }

    public a0(ne.c cVar) {
        this.f1418a = 17;
        this.f1419b = cVar.f28458f;
    }

    public a0(com.google.android.gms.common.api.internal.o oVar, a8.g gVar) {
        this.f1418a = 5;
        Objects.requireNonNull(oVar);
        this.f1419b = gVar;
    }

    public a0(com.google.android.gms.common.api.internal.a0 a0Var) {
        this.f1418a = 4;
        Objects.requireNonNull(a0Var);
        this.f1419b = a0Var;
    }

    public a0(u6.b bVar, boolean z2) {
        this.f1418a = 27;
        this.f1419b = bVar;
    }
}
