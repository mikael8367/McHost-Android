package r8;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import androidx.room.n0;
import cf.n5;
import cf.nj;
import com.google.ads.mediation.unity.UnityMediationAdapter;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.internal.ads.an;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.ko;
import com.google.android.gms.internal.ads.ry0;
import com.google.android.gms.internal.ads.st;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.services.UnityAdsConstants;
import d1.s;
import g4.c0;
import hb.n;
import i3.o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kb.a2;
import kotlin.jvm.internal.m;
import l0.a1;
import l0.h2;
import l0.o0;
import l0.p;
import l9.l;
import org.json.JSONException;
import org.json.JSONObject;
import v7.r;
import v7.z1;
import z7.e0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Continuation, IUnityAdsTokenListener, fb.a, g.b, ja1, SuccessContinuation, i3.f, com.google.android.gms.common.api.internal.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static i f31511b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f31512a;

    public /* synthetic */ i(Object obj) {
        this.f31512a = obj;
    }

    public static void d(Context context, p7.f fVar, k8.a aVar) {
        yl.a(context);
        if (((Boolean) an.j.o()).booleanValue()) {
            if (((Boolean) r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                a8.c.f283b.execute(new n0(12, context, fVar, aVar));
                return;
            }
        }
        new zu(context, fVar.f29738a).u(aVar);
    }

    public static synchronized i n(Context context) {
        i iVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (i.class) {
            iVar = f31511b;
            if (iVar == null) {
                iVar = new i(applicationContext, 0);
                f31511b = iVar;
            }
        }
        return iVar;
        return iVar;
    }

    @Override // i3.f
    public void a(Object obj) {
        j3.e e10 = (j3.e) obj;
        m.f(e10, "e");
        ug.m mVar = (ug.m) this.f31512a;
        if (mVar.isActive()) {
            mVar.resumeWith(n5.i(e10));
        }
    }

    @Override // com.google.android.gms.common.api.internal.k
    public void accept(Object obj, Object obj2) {
        l9.c cVar = (l9.c) this.f31512a;
        l9.b bVar = new l9.b((TaskCompletionSource) obj2);
        l lVar = (l) ((l9.d) obj).m();
        String str = cVar.H;
        Parcel parcelM = lVar.M();
        int i4 = l9.g.f26552a;
        parcelM.writeStrongBinder(bVar);
        parcelM.writeString(str);
        lVar.Z(parcelM, 2);
    }

    public JSONObject b(View view) {
        int[] iArr = (int[]) this.f31512a;
        if (view == null) {
            return oe.b.a(0, 0, 0, 0);
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.getLocationOnScreen(iArr);
        return oe.b.a(iArr[0], iArr[1], width, height);
    }

    public void c(int i4) {
        ArrayList arrayList = (ArrayList) this.f31512a;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i4 || ((Number) l.c.d(1, arrayList)).intValue() == i4)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i4));
            while (size > 0) {
                int i10 = ((size + 1) >>> 1) - 1;
                int iIntValue = ((Number) arrayList.get(i10)).intValue();
                if (i4 <= iIntValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(iIntValue));
                size = i10;
            }
            arrayList.set(size, Integer.valueOf(i4));
        }
    }

    public h2 e() {
        b4.j jVarA = b4.j.a();
        if (jVarA.b() == 1) {
            return new i2.h(true);
        }
        a1 a1VarM = p.M(Boolean.FALSE, o0.f26392e);
        jVarA.g(new d4.c(a1VarM, this));
        return a1VarM;
    }

    public KeyListener f(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((j7) ((q5.j) this.f31512a).f30337b).getClass();
        if (keyListener instanceof d4.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new d4.e(keyListener);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        u7.k.C.f33314h.d("SignalGeneratorImpl.initializeWebViewForSignalCollection", th2);
        Pair pair = new Pair("sgf_reason", th2.getMessage());
        Pair pair2 = new Pair("se", "query_g");
        Pair pair3 = new Pair("ad_format", "BANNER");
        Pair pair4 = new Pair("rtype", Integer.toString(6));
        Pair pair5 = new Pair("scar", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        h8.i iVar = (h8.i) this.f31512a;
        e0.u(iVar.H, "sgf", pair, pair2, pair3, pair4, pair5, new Pair("sgi_rn", Integer.toString(iVar.Z.get())));
        int i4 = z.f37050b;
        a8.m.d("Failed to initialize webview for loading SDKCore. ", th2);
        ul ulVar = yl.f15268wb;
        r rVar = r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || iVar.Y.get()) {
            return;
        }
        if (iVar.Z.getAndIncrement() < ((Integer) rVar.f34169c.a(yl.f15284xb)).intValue()) {
            iVar.l4();
        }
    }

    @Override // fb.a
    public void h(Bundle bundle) {
        ((va.c) ((va.b) this.f31512a)).a("clx", "_ae", bundle);
    }

    public void i(float f10, float f11, float f12, float f13) {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = (com.google.android.gms.internal.p000firebaseauthapi.f) this.f31512a;
        s sVarH = fVar.h();
        long jA = a2.a(c1.f.d(fVar.i()) - (f12 + f10), c1.f.b(fVar.i()) - (f13 + f11));
        if (c1.f.d(jA) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || c1.f.b(jA) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            throw new IllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        fVar.m(jA);
        sVarH.o(f10, f11);
    }

    public void j(float f10, float f11, long j) {
        s sVarH = ((com.google.android.gms.internal.p000firebaseauthapi.f) this.f31512a).h();
        sVarH.o(c1.c.d(j), c1.c.e(j));
        sVarH.b(f10, f11);
        sVarH.o(-c1.c.d(j), -c1.c.e(j));
    }

    public void k(boolean z2) {
        d4.i iVar = (d4.i) ((j7) ((q5.j) this.f31512a).f30337b).f16543c;
        if (iVar.f19402c != z2) {
            if (iVar.f19401b != null) {
                b4.j jVarA = b4.j.a();
                d4.h hVar = iVar.f19401b;
                jVarA.getClass();
                s5.r.e(hVar, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = jVarA.f1960a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    jVarA.f1961b.remove(hVar);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th2) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th2;
                }
            }
            iVar.f19402c = z2;
            if (z2) {
                d4.i.a(iVar.f19400a, b4.j.a().b());
            }
        }
    }

    public int l() {
        int iIntValue;
        ArrayList arrayList = (ArrayList) this.f31512a;
        if (arrayList.size() <= 0) {
            p.z("Set is empty");
            throw null;
        }
        int iIntValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == iIntValue2) {
            arrayList.set(0, wf.m.t0(arrayList));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i4 = 0;
            while (i4 < size2) {
                int iIntValue3 = ((Number) arrayList.get(i4)).intValue();
                int i10 = (i4 + 1) * 2;
                int i11 = i10 - 1;
                int iIntValue4 = ((Number) arrayList.get(i11)).intValue();
                if (i10 < size && (iIntValue = ((Number) arrayList.get(i10)).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i4, Integer.valueOf(iIntValue));
                    arrayList.set(i10, Integer.valueOf(iIntValue3));
                    i4 = i10;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    arrayList.set(i4, Integer.valueOf(iIntValue4));
                    arrayList.set(i11, Integer.valueOf(iIntValue3));
                    i4 = i11;
                }
            }
        }
        return iIntValue2;
    }

    public void m(float f10, float f11) {
        ((com.google.android.gms.internal.p000firebaseauthapi.f) this.f31512a).h().o(f10, f11);
    }

    public synchronized void o() {
        b bVar = (b) this.f31512a;
        ReentrantLock reentrantLock = bVar.f31493a;
        reentrantLock.lock();
        try {
            bVar.f31494b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    @Override // g.b
    public void onActivityResult(Object obj) {
        Map map = (Map) obj;
        c0 c0Var = (c0) this.f31512a;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iArr[i4] = ((Boolean) arrayList.get(i4)).booleanValue() ? 0 : -1;
        }
        g4.z zVar = (g4.z) c0Var.C.pollFirst();
        if (zVar == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = zVar.f22056a;
            if (c0Var.f21927c.d(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    @Override // i3.f
    public void onResult(Object obj) {
        o result = (o) obj;
        m.f(result, "result");
        ug.m mVar = (ug.m) this.f31512a;
        if (mVar.isActive()) {
            mVar.resumeWith(result);
        }
    }

    @Override // com.unity3d.ads.IUnityAdsTokenListener
    public void onUnityAdsTokenReady(String str) {
        e8.b bVar = (e8.b) this.f31512a;
        if (TextUtils.isEmpty(str)) {
            ry0 ry0Var = (ry0) bVar;
            ry0Var.getClass();
            try {
                ((st) ry0Var.f12567b).b(new z1(112, "Unity Ads returned a null or empty bidding token.", UnityMediationAdapter.ADAPTER_ERROR_DOMAIN, null, null));
                return;
            } catch (RemoteException e10) {
                a8.m.d("", e10);
                return;
            }
        }
        ry0 ry0Var2 = (ry0) bVar;
        ry0Var2.getClass();
        try {
            ((st) ry0Var2.f12567b).n(str);
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
    }

    public void p(ImageView.ScaleType scaleType) {
        ko koVar = ((f8.d) this.f31512a).f21670b;
        if (koVar == null || scaleType == null) {
            return;
        }
        try {
            koVar.s1(new e9.b(scaleType));
        } catch (RemoteException e10) {
            a8.m.d("Unable to call setMediaViewImageScaleType on delegate", e10);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        nj njVar = (nj) this.f31512a;
        if (task.isSuccessful()) {
            return njVar.z((String) task.getResult());
        }
        Exception exception = task.getException();
        w8.z.h(exception);
        Log.e("RecaptchaCallWrapper", "Failed to get Recaptcha token, error - " + exception.getMessage() + "\n\n Failing open with a fake token.");
        return njVar.z("NO_RECAPTCHA");
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        int i4 = z.f37050b;
        a8.m.a("Initialized webview successfully for SDKCore.");
        if (((Boolean) r.f34166e.f34169c.a(yl.f15268wb)).booleanValue()) {
            h8.i iVar = (h8.i) this.f31512a;
            e0.u(iVar.H, "sgs", new Pair("se", "query_g"), new Pair("ad_format", "BANNER"), new Pair("rtype", Integer.toString(6)), new Pair("scar", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE), new Pair("sgi_rn", Integer.toString(iVar.Z.get())));
            iVar.Y.set(true);
        }
    }

    public i(Context context, int i4) {
        boolean zIsEmpty;
        String strE;
        switch (i4) {
            case 21:
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
                this.f31512a = sharedPreferences;
                File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
                if (file.exists()) {
                    return;
                }
                try {
                    if (file.createNewFile()) {
                        synchronized (this) {
                            zIsEmpty = sharedPreferences.getAll().isEmpty();
                        }
                        if (zIsEmpty) {
                            return;
                        }
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        synchronized (this) {
                            sharedPreferences.edit().clear().commit();
                        }
                        return;
                    }
                    return;
                } catch (IOException e10) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e10.getMessage());
                        return;
                    }
                    return;
                }
            default:
                b bVarA = b.a(context);
                this.f31512a = bVarA;
                bVarA.b();
                String strE2 = bVarA.e("defaultGoogleSignInAccount");
                if (TextUtils.isEmpty(strE2) || (strE = bVarA.e(b.f("googleSignInOptions", strE2))) == null) {
                    return;
                }
                try {
                    GoogleSignInOptions.e(strE);
                    return;
                } catch (JSONException unused) {
                    return;
                }
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) {
        pb.a aVar = (pb.a) obj;
        n nVar = ((hb.l) this.f31512a).f23288e;
        if (aVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        return Tasks.whenAll((Task<?>[]) new Task[]{n.a(nVar), nVar.f23304m.o(null, nVar.f23297e.f23721a)});
    }

    public i(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            e3.r rVar = new e3.r(view);
            rVar.f20589b = view;
            this.f31512a = rVar;
            return;
        }
        this.f31512a = new e3.o(view);
    }

    public i(int i4) {
        switch (i4) {
            case 24:
                this.f31512a = new ArrayList();
                break;
            case 26:
                this.f31512a = new ConcurrentHashMap(16);
                break;
            case 29:
                this.f31512a = new int[2];
                break;
            default:
                this.f31512a = new e2.b(8);
                break;
        }
    }
}
