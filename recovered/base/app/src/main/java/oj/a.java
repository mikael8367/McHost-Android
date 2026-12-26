package oj;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.fatfrog.mchost.R;
import com.google.android.gms.common.api.internal.k;
import com.google.android.gms.internal.ads.jb;
import com.google.android.gms.internal.ads.kb;
import com.google.android.gms.internal.ads.my;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.mcdroid.MCDroidApp;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.internal.managers.ComponentSupplier;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import q5.q;
import s5.h;
import t.o;
import t.x;
import ue.f;
import v.i;
import v.j;
import w8.p;
import wb.d;
import wb.e;
import x9.a1;
import x9.e0;
import x9.j1;
import x9.k2;
import x9.k3;
import x9.t0;
import x9.u1;
import y.r;
import y.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class a implements p5.a, q, o, ComponentSupplier, j, k, jb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f28842b;

    public /* synthetic */ a(char c10, int i4) {
        this.f28841a = i4;
    }

    @Override // q5.q
    public String[] a() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f28842b).getSupportedFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        y8.b bVar = (y8.b) ((y8.a) obj).m();
        p pVar = (p) this.f28842b;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(bVar.f13256c);
        int i4 = n9.a.f28418a;
        parcelObtain.writeInt(1);
        pVar.writeToParcel(parcelObtain, 0);
        try {
            bVar.f13255b.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.jb
    public void b(kb kbVar) {
        ((my) this.f28842b).c(kbVar);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    public float c(int i4, int i10) {
        v vVar = (v) this.f28842b;
        y.q qVarJ = vVar.j();
        ?? r7 = qVarJ.f36322g;
        int size = r7.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            i11 += ((r) r7.get(i12)).f36339n;
        }
        int size2 = (i11 / r7.size()) + qVarJ.f36325k;
        int iH = i4 - vVar.h();
        int iMin = Math.min(Math.abs(i10), size2);
        if (i10 < 0) {
            iMin *= -1;
        }
        return ((size2 * iH) + iMin) - vVar.i();
    }

    @Override // q5.q
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) we.c.g(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f28842b).createWebView(webView));
    }

    public float d(float f10, float f11, float f12) {
        float f13 = f11 + f10;
        if (f10 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f13 <= f12) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        if (f10 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f13 > f12) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f14 = f13 - f12;
        return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
    }

    public String e(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            d dVar = (d) this.f28842b;
            e eVar = new e(stringWriter, dVar.f34874a, dVar.f34875b, dVar.f34876c, dVar.f34877d);
            eVar.h(obj);
            eVar.j();
            eVar.f34879b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    public int f(int i4) {
        Object obj;
        ?? r7 = ((v) this.f28842b).j().f36322g;
        int size = r7.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = r7.get(i10);
            if (((r) obj).f36327a == i4) {
                break;
            }
            i10++;
        }
        r rVar = (r) obj;
        if (rVar != null) {
            return rVar.f36338m;
        }
        return 0;
    }

    public void g() {
        synchronized (((uj0) this.f28842b).D) {
            try {
                uj0 uj0Var = (uj0) this.f28842b;
                if (uj0Var.f13596a) {
                    ((Handler) uj0Var.f13599d).obtainMessage(R.id.zxing_preview_failed).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // dagger.hilt.android.internal.managers.ComponentSupplier
    public Object get() {
        return new f(new ApplicationContextModule((MCDroidApp) this.f28842b));
    }

    @Override // q5.q
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) we.c.g(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f28842b).getProfileStore());
    }

    @Override // q5.q
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) we.c.g(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f28842b).getStatics());
    }

    @Override // q5.q
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) we.c.g(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f28842b).getWebkitToCompatConverter());
    }

    public Object h() {
        ArrayList arrayList = (ArrayList) this.f28842b;
        return arrayList.remove(arrayList.size() - 1);
    }

    public void i(Object obj) {
        ((ArrayList) this.f28842b).add(obj);
    }

    public List j(String workSpecId) {
        m.f(workSpecId, "workSpecId");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f28842b;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (m.a(((a6.j) entry.getKey()).f195a, workSpecId)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap2.keySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.remove((a6.j) it.next());
        }
        return wf.m.N0(linkedHashMap2.values());
    }

    public h k(a6.j id2) {
        m.f(id2, "id");
        return (h) ((LinkedHashMap) this.f28842b).remove(id2);
    }

    public void l(Activity activity) {
        u8.m mVar = (u8.m) this.f28842b;
        ArrayList arrayList = (ArrayList) mVar.f33376d;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference.get() == activity) {
                arrayList.remove(weakReference);
                break;
            }
        }
        activity.getWindow().removeOnFrameMetricsAvailableListener((t2.f) mVar.f33377e);
    }

    public h m(a6.j jVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f28842b;
        Object hVar = linkedHashMap.get(jVar);
        if (hVar == null) {
            hVar = new h(jVar);
            linkedHashMap.put(jVar, hVar);
        }
        return (h) hVar;
    }

    public void n() {
        long jElapsedRealtime;
        k3 k3Var = (k3) this.f28842b;
        k3Var.x();
        j1 j1Var = (j1) k3Var.f20791a;
        a1 a1Var = j1Var.f35598e;
        j1.j(a1Var);
        b9.a aVar = j1Var.G;
        aVar.getClass();
        if (a1Var.H(System.currentTimeMillis())) {
            a1 a1Var2 = j1Var.f35598e;
            j1.j(a1Var2);
            a1Var2.H.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                t0 t0Var = j1Var.f35599f;
                j1.l(t0Var);
                t0Var.J.e("Detected application was in foreground");
                aVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j1Var.f35597d.K(null, e0.f35463e1)) {
                    aVar.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    jElapsedRealtime = 0;
                }
                s(jCurrentTimeMillis, jElapsedRealtime);
            }
        }
    }

    public boolean o() {
        t0 t0Var = ((j1) this.f28842b).f35599f;
        j1.l(t0Var);
        return Log.isLoggable(t0Var.J(), 3);
    }

    public void p() throws IOException {
        ArrayDeque arrayDeque = (ArrayDeque) this.f28842b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + v());
    }

    public void q(long j, long j10) {
        k3 k3Var = (k3) this.f28842b;
        k3Var.x();
        k3Var.B();
        j1 j1Var = (j1) k3Var.f20791a;
        a1 a1Var = j1Var.f35598e;
        j1.j(a1Var);
        if (a1Var.H(j)) {
            j1.j(a1Var);
            a1Var.H.b(true);
            j1Var.q().D();
        }
        j1.j(a1Var);
        a1Var.L.b(j);
        if (a1Var.H.a()) {
            s(j, j10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public void r(u1 u1Var, int i4) {
        x9.h hVar;
        if (i4 == -30) {
            hVar = x9.h.TCF;
        } else if (i4 == -20) {
            hVar = x9.h.API;
        } else if (i4 == -10) {
            hVar = x9.h.MANIFEST;
        } else if (i4 != 0) {
            hVar = i4 != 30 ? x9.h.UNSET : x9.h.INITIALIZATION;
        } else {
            hVar = x9.h.API;
        }
        ((EnumMap) this.f28842b).put(u1Var, hVar);
    }

    public void s(long j, long j10) {
        k3 k3Var = (k3) this.f28842b;
        k3Var.x();
        j1 j1Var = (j1) k3Var.f20791a;
        if (j1Var.a()) {
            a1 a1Var = j1Var.f35598e;
            j1.j(a1Var);
            a1Var.L.b(j);
            j1Var.G.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.J.f(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j11 = j / 1000;
            Long lValueOf = Long.valueOf(j11);
            k2 k2Var = j1Var.I;
            j1.k(k2Var);
            k2Var.K(j, lValueOf, "auto", "_sid");
            j1.j(a1Var);
            a1Var.M.b(j11);
            a1Var.H.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j11);
            j1.k(k2Var);
            k2Var.G(j, j10, bundle, "auto", "_s");
            String strN = a1Var.R.n();
            if (TextUtils.isEmpty(strN)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strN);
            j1.k(k2Var);
            k2Var.G(j, j10, bundle2, "auto", "_ssr");
        }
    }

    public void t(u1 u1Var, x9.h hVar) {
        ((EnumMap) this.f28842b).put(u1Var, hVar);
    }

    public String toString() {
        switch (this.f28841a) {
            case 16:
                StringBuilder sb2 = new StringBuilder(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                for (u1 u1Var : u1.values()) {
                    x9.h hVar = (x9.h) ((EnumMap) this.f28842b).get(u1Var);
                    if (hVar == null) {
                        hVar = x9.h.UNSET;
                    }
                    sb2.append(hVar.f35557a);
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public void u(long j) throws IOException {
        long jV = v();
        if (jV != j) {
            if (jV != -1) {
                if (jV != -2) {
                    return;
                } else {
                    jV = -2;
                }
            }
            throw new IOException("expected non-string scope or scope " + j + " but found " + jV);
        }
    }

    public long v() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f28842b;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f28841a = i4;
        this.f28842b = obj2;
    }

    public /* synthetic */ a(Object obj, int i4) {
        this.f28841a = i4;
        this.f28842b = obj;
    }

    @Override // t.o
    public x get(int i4) {
        return (x) this.f28842b;
    }

    public a(int i4, byte b10) {
        this.f28841a = i4;
        switch (i4) {
            case 7:
                this.f28842b = new LinkedHashMap();
                break;
            case 9:
                this.f28842b = new HashMap();
                break;
            case 11:
                this.f28842b = new u8.m(9);
                break;
            case 13:
                i iVar = i.f33739a;
                this.f28842b = i.f33740b;
                break;
            case 16:
                this.f28842b = new EnumMap(u1.class);
                break;
            default:
                this.f28842b = new ArrayDeque(16);
                break;
        }
    }

    public a(EnumMap enumMap) {
        this.f28841a = 16;
        EnumMap enumMap2 = new EnumMap(u1.class);
        this.f28842b = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public a(int i4) {
        this.f28841a = 0;
        this.f28842b = new ArrayList(i4);
    }
}
