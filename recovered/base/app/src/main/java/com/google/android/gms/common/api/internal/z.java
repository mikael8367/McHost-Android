package com.google.android.gms.common.api.internal;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.c3;
import com.google.android.gms.internal.ads.ii;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.kb;
import com.google.android.gms.internal.ads.l0;
import com.google.android.gms.internal.ads.l3;
import com.google.android.gms.internal.ads.me1;
import com.google.android.gms.internal.ads.p61;
import com.google.android.gms.internal.ads.p7;
import com.google.android.gms.internal.ads.r2;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.r7;
import com.google.android.gms.internal.ads.r71;
import com.google.android.gms.internal.ads.s61;
import com.google.android.gms.internal.ads.s80;
import com.google.android.gms.internal.ads.v61;
import com.google.android.gms.internal.ads.ya;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import x9.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z implements com.google.android.gms.internal.ads.m, r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6059d;

    public z(j jVar, v8.j jVar2, v8.d[] dVarArr, boolean z2) {
        this.f6059d = jVar;
        this.f6057b = jVar2;
        this.f6058c = dVarArr;
        this.f6056a = z2;
    }

    @Override // com.google.android.gms.internal.ads.r2
    public void A(c3 c3Var) {
        ((r2) this.f6057b).A(c3Var);
    }

    public com.google.android.gms.internal.p000firebaseauthapi.f a() {
        Intent intent = (Intent) this.f6057b;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f6056a);
        ((kj.d) this.f6058c).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        int i4 = Build.VERSION.SDK_INT;
        String strA = p.i.a();
        if (!TextUtils.isEmpty(strA)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", strA);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i4 >= 34) {
            if (((ActivityOptions) this.f6059d) == null) {
                this.f6059d = p.h.a();
            }
            p.j.a((ActivityOptions) this.f6059d, false);
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f6059d;
        return new com.google.android.gms.internal.p000firebaseauthapi.f(23, intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    @Override // com.google.android.gms.internal.ads.r2
    public l3 b(int i4, int i10) {
        r2 r2Var = (r2) this.f6057b;
        if (i10 != 3 && i10 != 5) {
            this.f6056a = true;
        }
        if (i10 != 3) {
            return r2Var.b(i4, i10);
        }
        SparseArray sparseArray = (SparseArray) this.f6059d;
        r7 r7Var = (r7) sparseArray.get(i4);
        if (r7Var != null) {
            return r7Var;
        }
        r7 r7Var2 = new r7(r2Var.b(i4, 3), (p7) this.f6058c);
        sparseArray.put(i4, r7Var2);
        return r7Var2;
    }

    @Override // com.google.android.gms.internal.ads.m
    public r71 c(int i4, ii iiVar, int[] iArr) {
        com.google.android.gms.internal.ads.q qVar = (com.google.android.gms.internal.ads.q) this.f6057b;
        com.google.android.gms.internal.ads.k kVar = (com.google.android.gms.internal.ads.k) this.f6058c;
        com.google.android.gms.internal.ads.f fVar = new com.google.android.gms.internal.ads.f(qVar, kVar);
        int i10 = ((int[]) this.f6059d)[i4];
        s61 s61Var = v61.f13811b;
        r41.w(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i11 = 0;
        int i12 = 0;
        while (i11 < iiVar.f9061a) {
            int i13 = i4;
            ii iiVar2 = iiVar;
            com.google.android.gms.internal.ads.e eVar = new com.google.android.gms.internal.ads.e(i13, iiVar2, i11, kVar, iArr[i11], this.f6056a, fVar);
            int length = objArrCopyOf.length;
            int i14 = i12 + 1;
            int iD = p61.d(length, i14);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i12] = eVar;
            i11++;
            i12 = i14;
            i4 = i13;
            iiVar = iiVar2;
        }
        return v61.p(objArrCopyOf, i12);
    }

    public void d(boolean z2) {
        h6.d dVar = (h6.d) this.f6059d;
        synchronized (dVar) {
            try {
                if (this.f6056a) {
                    throw new IllegalStateException("editor is closed");
                }
                if (kotlin.jvm.internal.m.a(((h6.a) this.f6057b).f23109g, this)) {
                    h6.d.k(dVar, this, z2);
                }
                this.f6056a = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int e(int i4, int i10, int i11) {
        od.b bVar = (od.b) this.f6057b;
        return this.f6056a ? bVar.c(i10, i4) : bVar.c(i4, i10) ? (i11 << 1) | 1 : i11 << 1;
    }

    public ph.y f(int i4) {
        ph.y yVar;
        h6.d dVar = (h6.d) this.f6059d;
        synchronized (dVar) {
            if (this.f6056a) {
                throw new IllegalStateException("editor is closed");
            }
            ((boolean[]) this.f6058c)[i4] = true;
            Object obj = ((h6.a) this.f6057b).f23106d.get(i4);
            h6.c cVar = dVar.L;
            ph.y yVar2 = (ph.y) obj;
            if (!cVar.f(yVar2)) {
                t6.e.a(cVar.k(yVar2));
            }
            yVar = (ph.y) obj;
        }
        return yVar;
    }

    public synchronized void g() {
        try {
            if (this.f6056a) {
                return;
            }
            Boolean boolI = i();
            this.f6058c = boolI;
            if (boolI == null) {
                a6.o oVar = new a6.o(23);
                bb.n nVar = (bb.n) ((yb.c) this.f6057b);
                nVar.a(nVar.f2264c, oVar);
            }
            this.f6056a = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean h() {
        Boolean bool;
        try {
            g();
            bool = (Boolean) this.f6058c;
        } catch (Throwable th2) {
            throw th2;
        }
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.f6059d).f18359a.j();
    }

    public Boolean i() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ra.e eVar = ((FirebaseMessaging) this.f6059d).f18359a;
        eVar.a();
        Context context = eVar.f31526a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public fe.e j() throws id.e {
        fe.e eVar = (fe.e) this.f6059d;
        if (eVar != null) {
            return eVar;
        }
        int iE = 0;
        int iE2 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            iE2 = e(i4, 8, iE2);
        }
        int iE3 = e(8, 7, e(8, 8, e(7, 8, iE2)));
        for (int i10 = 5; i10 >= 0; i10--) {
            iE3 = e(8, i10, iE3);
        }
        int i11 = ((od.b) this.f6057b).f28607b;
        int i12 = i11 - 7;
        for (int i13 = i11 - 1; i13 >= i12; i13--) {
            iE = e(8, i13, iE);
        }
        for (int i14 = i11 - 8; i14 < i11; i14++) {
            iE = e(i14, 8, iE);
        }
        fe.e eVarA = fe.e.a(iE3, iE);
        if (eVarA == null) {
            eVarA = fe.e.a(iE3 ^ 21522, iE ^ 21522);
        }
        this.f6059d = eVarA;
        if (eVarA != null) {
            return eVarA;
        }
        throw id.e.a();
    }

    public fe.h k() throws id.e {
        fe.h hVar = (fe.h) this.f6058c;
        if (hVar != null) {
            return hVar;
        }
        int i4 = ((od.b) this.f6057b).f28607b;
        int i10 = (i4 - 17) / 4;
        if (i10 <= 6) {
            return fe.h.c(i10);
        }
        int i11 = i4 - 11;
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 5; i12 >= 0; i12--) {
            for (int i13 = i4 - 9; i13 >= i11; i13--) {
                iE2 = e(i13, i12, iE2);
            }
        }
        fe.h hVarB = fe.h.b(iE2);
        if (hVarB != null && (hVarB.f21728a * 4) + 17 == i4) {
            this.f6058c = hVarB;
            return hVarB;
        }
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = i4 - 9; i15 >= i11; i15--) {
                iE = e(i14, i15, iE);
            }
        }
        fe.h hVarB2 = fe.h.b(iE);
        if (hVarB2 == null || (hVarB2.f21728a * 4) + 17 != i4) {
            throw id.e.a();
        }
        this.f6058c = hVarB2;
        return hVarB2;
    }

    public void l() {
        if (((fe.e) this.f6059d) == null) {
            return;
        }
        int i4 = t.f.e(8)[((fe.e) this.f6059d).f21719b];
        od.b bVar = (od.b) this.f6057b;
        int i10 = bVar.f28607b;
        for (int i11 = 0; i11 < i10; i11++) {
            for (int i12 = 0; i12 < i10; i12++) {
                if (fe.d.a(i4, i11, i12)) {
                    bVar.b(i12, i11);
                }
            }
        }
    }

    public boolean m(String str, String str2) {
        synchronized (this) {
            try {
                if (!((jb.e) ((AtomicMarkableReference) this.f6057b).getReference()).b(str, str2)) {
                    return false;
                }
                AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.f6057b;
                atomicMarkableReference.set((jb.e) atomicMarkableReference.getReference(), true);
                androidx.lifecycle.h0 h0Var = new androidx.lifecycle.h0(this, 12);
                AtomicReference atomicReference = (AtomicReference) this.f6058c;
                while (!atomicReference.compareAndSet(null, h0Var)) {
                    if (atomicReference.get() != null) {
                        return true;
                    }
                }
                ((ib.d) ((nb.c) this.f6059d).f28446c).f23722b.a(h0Var);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String n() {
        if (!this.f6056a) {
            this.f6056a = true;
            a1 a1Var = (a1) this.f6059d;
            this.f6058c = a1Var.B().getString((String) this.f6057b, null);
        }
        return (String) this.f6058c;
    }

    public void o(String str) {
        SharedPreferences.Editor editorEdit = ((a1) this.f6059d).B().edit();
        editorEdit.putString((String) this.f6057b, str);
        editorEdit.apply();
        this.f6058c = str;
    }

    @Override // com.google.android.gms.internal.ads.r2
    public void z() {
        ((r2) this.f6057b).z();
        if (!this.f6056a) {
            return;
        }
        int i4 = 0;
        while (true) {
            SparseArray sparseArray = (SparseArray) this.f6059d;
            if (i4 >= sparseArray.size()) {
                return;
            }
            ((r7) sparseArray.valueAt(i4)).f12345i = true;
            i4++;
        }
    }

    public /* synthetic */ z(com.google.android.gms.internal.ads.q qVar, com.google.android.gms.internal.ads.k kVar, boolean z2, int[] iArr) {
        this.f6057b = qVar;
        this.f6058c = kVar;
        this.f6056a = z2;
        this.f6059d = iArr;
    }

    public z(kb kbVar) {
        this.f6056a = false;
        this.f6057b = null;
        this.f6058c = null;
        this.f6059d = kbVar;
    }

    public z(Object obj, ya yaVar) {
        this.f6056a = false;
        this.f6057b = obj;
        this.f6058c = yaVar;
        this.f6059d = null;
    }

    public z(int i4) {
        switch (i4) {
            case 10:
                this.f6057b = new Object();
                this.f6058c = new ArrayList();
                this.f6059d = new ArrayList();
                this.f6056a = true;
                break;
            case 11:
                this.f6057b = new Intent("android.intent.action.VIEW");
                this.f6058c = new kj.d(9);
                this.f6056a = true;
                break;
            default:
                this.f6057b = new ArrayList();
                this.f6058c = ((AtomicBoolean) me1.f10586b.f12909b).get() ? null : s80.I;
                this.f6059d = new HashMap();
                this.f6056a = false;
                break;
        }
    }

    public z(r2 r2Var, p7 p7Var) {
        this.f6057b = r2Var;
        this.f6058c = p7Var;
        this.f6059d = new SparseArray();
    }

    public z(a1 a1Var, String str) {
        this.f6059d = a1Var;
        w8.z.e(str);
        this.f6057b = str;
    }

    public z(Context context, Runnable runnable, Boolean bool) {
        AudioManager audioManagerF = context == null ? null : iz.f(context);
        if (audioManagerF != null && (bool == null || !bool.booleanValue())) {
            Spatializer spatializer = audioManagerF.getSpatializer();
            this.f6057b = spatializer;
            this.f6056a = spatializer.getImmersiveAudioLevel() != 0;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            Handler handler = new Handler(looperMyLooper);
            this.f6058c = handler;
            com.google.android.gms.internal.ads.k0 k0Var = new com.google.android.gms.internal.ads.k0(this, runnable);
            this.f6059d = k0Var;
            spatializer.addOnSpatializerStateChangedListener(new l0(handler, 0), k0Var);
            return;
        }
        this.f6057b = null;
        this.f6056a = false;
        this.f6058c = null;
        this.f6059d = null;
    }

    public z(od.b bVar) throws id.e {
        int i4 = bVar.f28607b;
        if (i4 >= 21 && (i4 & 3) == 1) {
            this.f6057b = bVar;
            return;
        }
        throw id.e.a();
    }

    public z(nb.c cVar, boolean z2) {
        this.f6059d = cVar;
        this.f6058c = new AtomicReference(null);
        this.f6056a = z2;
        this.f6057b = new AtomicMarkableReference(new jb.e(z2 ? 8192 : 1024), false);
    }

    public z(p.m mVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f6057b = intent;
        this.f6058c = new kj.d(9);
        this.f6056a = true;
        if (mVar != null) {
            intent.setPackage(mVar.f29543d.getPackageName());
            p.f fVar = mVar.f29542c;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", fVar);
            intent.putExtras(bundle);
        }
    }

    public z(h6.d dVar, h6.a aVar) {
        this.f6059d = dVar;
        this.f6057b = aVar;
        this.f6058c = new boolean[2];
    }

    public z(FirebaseMessaging firebaseMessaging, yb.c cVar) {
        this.f6059d = firebaseMessaging;
        this.f6057b = cVar;
    }
}
