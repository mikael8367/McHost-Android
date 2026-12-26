package we;

import a2.b0;
import a2.o;
import a2.p;
import af.p2;
import af.x2;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import bb.u;
import cf.j5;
import cf.th;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.ja1;
import com.google.android.gms.internal.ads.ms0;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.p20;
import com.google.android.gms.internal.ads.qs0;
import com.google.android.gms.internal.ads.qx;
import com.google.android.gms.internal.ads.vf0;
import com.google.android.gms.internal.ads.xm;
import com.google.android.gms.internal.ads.xx;
import com.google.android.gms.internal.ads.y80;
import com.google.android.gms.internal.ads.yb1;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.measurement.ne;
import com.google.android.gms.internal.measurement.yb;
import com.google.android.gms.internal.p000firebaseauthapi.c0;
import com.google.android.gms.internal.p000firebaseauthapi.e3;
import com.google.android.gms.internal.p000firebaseauthapi.f1;
import com.google.android.gms.internal.p000firebaseauthapi.g3;
import com.google.android.gms.internal.p000firebaseauthapi.h0;
import com.google.android.gms.internal.p000firebaseauthapi.i7;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.android.gms.internal.p000firebaseauthapi.k0;
import com.google.android.gms.internal.p000firebaseauthapi.l0;
import com.google.android.gms.internal.p000firebaseauthapi.m0;
import com.google.android.gms.internal.p000firebaseauthapi.m3;
import com.google.android.gms.internal.p000firebaseauthapi.o0;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.android.gms.internal.p000firebaseauthapi.u0;
import com.google.android.gms.internal.p000firebaseauthapi.v6;
import com.google.android.gms.internal.p000firebaseauthapi.w0;
import com.google.android.gms.internal.p000firebaseauthapi.x;
import com.google.android.gms.internal.p000firebaseauthapi.y;
import com.google.android.gms.internal.p000firebaseauthapi.y2;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import com.mcdroid.data.db.AppDatabase_Impl;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.f0;
import l0.n1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pa.s0;
import q.q;
import v7.n;
import v7.r;
import w8.z;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p, c0, x, ja1, bb.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f34993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f34994f;

    public /* synthetic */ d(int i4) {
        this.f34989a = i4;
    }

    public static d i(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        d dVar = new d(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) dVar.f34993e)) {
            try {
                ((ArrayDeque) dVar.f34993e).clear();
                String string = ((SharedPreferences) dVar.f34990b).getString((String) dVar.f34991c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) dVar.f34992d)) {
                    String[] strArrSplit = string.split((String) dVar.f34992d, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) dVar.f34993e).add(str);
                        }
                    }
                    return dVar;
                }
                return dVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static Exception m(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    public static d t(String str, f1 f1Var, e3 e3Var, m3 m3Var, Integer num) throws GeneralSecurityException {
        m3 m3Var2 = m3.f16644e;
        if (num != null && m3Var.equals(m3Var2)) {
            throw new GeneralSecurityException("Cannot set idRequirement for OutputPrefixType RAW");
        }
        if (num == null && !m3Var.equals(m3Var2)) {
            throw new GeneralSecurityException("Cannot have null idRequirement unless OutputPrefixType is RAW");
        }
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("typeURL " + str + " contains non-ascii character at position " + i4);
            }
        }
        return new d(str, f1Var, e3Var, m3Var, num, 7);
    }

    @Override // a2.p
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.f34994f;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((o) arrayList.get(i4)).f107a.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    @Override // a2.p
    public float b() {
        return ((Number) this.f34992d.getValue()).floatValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, vf.d] */
    @Override // a2.p
    public float c() {
        return ((Number) this.f34993e.getValue()).floatValue();
    }

    public void d(j6.f fVar, Class cls) {
        ((ArrayList) this.f34993e).add(new vf.g(fVar, cls));
    }

    public void e(m6.a aVar, Class cls) {
        ((ArrayList) this.f34991c).add(new vf.g(aVar, cls));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void f(y yVar) {
        switch (this.f34989a) {
            case 3:
                m0 m0Var = (m0) this.f34991c;
                u0 u0Var = (u0) yVar;
                d dVar = (d) this.f34990b;
                if (dVar.v("EMAIL")) {
                    m0Var.f16625b = null;
                }
                if (dVar.v("DISPLAY_NAME")) {
                    m0Var.f16627d = null;
                } else {
                    String str = (String) dVar.f34991c;
                    if (str != null) {
                        m0Var.f16627d = str;
                    }
                }
                if (dVar.v("PHOTO_URL")) {
                    m0Var.f16628e = null;
                } else {
                    String str2 = (String) dVar.f34992d;
                    if (str2 != null) {
                        m0Var.f16628e = str2;
                    }
                }
                if (!TextUtils.isEmpty(null)) {
                    byte[] bytes = "redacted".getBytes();
                    z.e(bytes == null ? null : Base64.encodeToString(bytes, 0));
                }
                if (dVar.v("delete_passkey")) {
                    w0 w0Var = h0.f16465b;
                    y2 y2Var = y2.f16968e;
                    z.h(y2Var);
                    m0Var.f16635m = y2Var;
                }
                l0 l0Var = u0Var.f16852a;
                List arrayList = l0Var != null ? l0Var.f16586a : null;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                l0 l0Var2 = new l0();
                m0Var.f16629f = l0Var2;
                l0Var2.f16586a.addAll(arrayList);
                bc0 bc0Var = (bc0) this.f34992d;
                p0 p0Var = (p0) this.f34993e;
                z.h(p0Var);
                String str3 = u0Var.f16853b;
                String str4 = u0Var.f16854c;
                if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                    p0Var = new p0(str4, str3, Long.valueOf(u0Var.f16855d), p0Var.f16707d);
                }
                bc0Var.l(p0Var, m0Var);
                break;
            default:
                v6 v6Var = (v6) this.f34990b;
                List list = ((k0) yVar).f16559a.f16586a;
                if (list == null || list.isEmpty()) {
                    v6Var.zza("No users");
                } else {
                    i7.n((bc0) this.f34991c, (m0) list.get(0), (p0) this.f34992d, v6Var, (i7) this.f34994f, (d) this.f34993e);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        String message = th2.getMessage();
        if (((Boolean) r.f34166e.f34169c.a(yl.T8)).booleanValue()) {
            u7.k.C.f33314h.e("SignalGeneratorImpl.generateSignals", th2);
        } else {
            u7.k.C.f33314h.d("SignalGeneratorImpl.generateSignals", th2);
        }
        qs0 qs0VarR4 = h8.i.r4((ListenableFuture) this.f34990b, (xx) this.f34991c);
        if (((Boolean) xm.f14595e.o()).booleanValue() && qs0VarR4 != null) {
            ms0 ms0Var = (ms0) this.f34993e;
            ms0Var.b(th2);
            ms0Var.a(false);
            qs0VarR4.a(ms0Var);
            qs0VarR4.h();
        }
        qx qxVar = (qx) this.f34992d;
        if (qxVar == null) {
            return;
        }
        try {
            if (!"Unknown format is no longer supported.".equals(message)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 16);
                sb2.append("Internal error. ");
                sb2.append(message);
                message = sb2.toString();
            }
            qxVar.zza(message);
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.d("", e10);
        }
    }

    @Override // bb.e
    public Object h(n nVar) {
        return FirebaseAuthRegistrar.lambda$getComponents$0((u) this.f34990b, (u) this.f34991c, (u) this.f34992d, (u) this.f34993e, (u) this.f34994f, nVar);
    }

    public int j(int i4) {
        ui.a aVar = (ui.a) this.f34994f;
        yb1 yb1Var = aVar.f33654n;
        short[] sArr = (short[]) this.f34990b;
        if (yb1Var.a(sArr, 0) == 0) {
            return aVar.f33654n.b(((short[][]) this.f34991c)[i4]) + 2;
        }
        return aVar.f33654n.a(sArr, 1) == 0 ? aVar.f33654n.b(((short[][]) this.f34992d)[i4]) + 10 : aVar.f33654n.b((short[]) this.f34993e) + 18;
    }

    public void k() {
        Set set = (Set) this.f34990b;
        if (set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                n1 n1Var = (n1) it.next();
                it.remove();
                n1Var.a();
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public void l() {
        ArrayList arrayList = (ArrayList) this.f34991c;
        Set set = (Set) this.f34990b;
        ArrayList arrayList2 = (ArrayList) this.f34992d;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onForgotten");
            try {
                q qVar = (q) this.f34994f;
                int size = arrayList2.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList2.get(size);
                    f0.a(set).remove(obj);
                    if (obj instanceof n1) {
                        ((n1) obj).e();
                    }
                    if (obj instanceof l0.i) {
                        if (qVar == null || !qVar.c(obj)) {
                            ((l0.i) obj).c();
                        } else {
                            ((l0.i) obj).b();
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:onRemembered");
        try {
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                n1 n1Var = (n1) arrayList.get(i4);
                set.remove(n1Var);
                n1Var.g();
            }
            Trace.endSection();
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public boolean n() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ra.e eVar = (ra.e) this.f34991c;
        eVar.a();
        Context context = eVar.f31526a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public Object o(String str, cg.c cVar) {
        return th.J(cVar, (AppDatabase_Impl) this.f34990b, new p2(str, 24), true, false);
    }

    public Task p() {
        Task taskForException;
        int i4;
        boolean zN = n();
        if (zN && ((vf0) this.f34994f).q() >= 261200000) {
            final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new a8.b("Firebase-Messaging-Network-Io", 2));
            final int i10 = 1;
            Task taskContinueWithTask = ((cc.c) ((cc.d) this.f34992d)).d().continueWithTask(executorServiceNewSingleThreadExecutor, new Continuation(this) { // from class: ic.n

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ we.d f23795b;

                {
                    this.f23795b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    switch (i10) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(we.d.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            we.d dVar = this.f23795b;
                            ra.e eVar = (ra.e) dVar.f34991c;
                            eVar.a();
                            ra.h hVar = eVar.f31528c;
                            String str3 = hVar.f31540a;
                            eVar.a();
                            u8.b bVar = new u8.b(vf0.p(eVar), hVar.f31541b, str3, str, str2);
                            o9.d dVar2 = (o9.d) dVar.f34990b;
                            dVar2.getClass();
                            com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                            mVarD.f6018a = new v8.d[]{u8.h.f33354a};
                            mVarD.f6021d = new j7(17, dVar2, bVar, false);
                            mVarD.f6020c = 39001;
                            return dVar2.c(0, mVarD.c()).continueWith(executorServiceNewSingleThreadExecutor, new o(str, 0));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(we.d.m(task));
                            }
                            String str4 = ((cc.a) task.getResult()).f3125a;
                            we.d dVar3 = this.f23795b;
                            return ((cc.c) ((cc.d) dVar3.f34992d)).c().continueWithTask(executorServiceNewSingleThreadExecutor, new o(str4, dVar3));
                    }
                }
            });
            final int i11 = 0;
            return taskContinueWithTask.continueWithTask(executorServiceNewSingleThreadExecutor, new Continuation(this) { // from class: ic.n

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ we.d f23795b;

                {
                    this.f23795b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    switch (i11) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(we.d.m(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            we.d dVar = this.f23795b;
                            ra.e eVar = (ra.e) dVar.f34991c;
                            eVar.a();
                            ra.h hVar = eVar.f31528c;
                            String str3 = hVar.f31540a;
                            eVar.a();
                            u8.b bVar = new u8.b(vf0.p(eVar), hVar.f31541b, str3, str, str2);
                            o9.d dVar2 = (o9.d) dVar.f34990b;
                            dVar2.getClass();
                            com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
                            mVarD.f6018a = new v8.d[]{u8.h.f33354a};
                            mVarD.f6021d = new j7(17, dVar2, bVar, false);
                            mVarD.f6020c = 39001;
                            return dVar2.c(0, mVarD.c()).continueWith(executorServiceNewSingleThreadExecutor, new o(str, 0));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(we.d.m(task));
                            }
                            String str4 = ((cc.a) task.getResult()).f3125a;
                            we.d dVar3 = this.f23795b;
                            return ((cc.c) ((cc.d) dVar3.f34992d)).c().continueWithTask(executorServiceNewSingleThreadExecutor, new o(str4, dVar3));
                    }
                }
            });
        }
        n nVar = (n) this.f34993e;
        String strP = vf0.p((ra.e) nVar.f34143a);
        Bundle bundle = new Bundle();
        try {
            nVar.p(strP, bundle, zN);
            u8.c cVar = (u8.c) nVar.f34145c;
            u8.d dVar = u8.d.f33348b;
            com.google.android.gms.internal.consent_sdk.a aVar = cVar.f33343c;
            if (aVar.n() < 12000000) {
                taskForException = aVar.m() != 0 ? cVar.b(bundle).continueWithTask(dVar, new u0.m(cVar, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                u8.m mVarO = u8.m.o(cVar.f33342b);
                synchronized (mVarO) {
                    i4 = mVarO.f33374b;
                    mVarO.f33374b = i4 + 1;
                }
                taskForException = mVarO.s(new u8.l(i4, 1, bundle, 1)).continueWith(dVar, kj.e.f26115c);
            }
        } catch (InterruptedException | ExecutionException e10) {
            taskForException = Tasks.forException(e10);
        }
        return taskForException.continueWith(new i3.d(0), new b7.b(nVar, 11));
    }

    public void q() {
        short[][] sArr = (short[][]) this.f34991c;
        yb1.c((short[]) this.f34990b);
        for (short[] sArr2 : sArr) {
            yb1.c(sArr2);
        }
        for (int i4 = 0; i4 < sArr.length; i4++) {
            yb1.c(((short[][]) this.f34992d)[i4]);
        }
        yb1.c((short[]) this.f34993e);
    }

    public void r(a7.a aVar, a7.g gVar) {
        d7.r rVar = (d7.r) this.f34994f;
        d7.i iVar = (d7.i) this.f34990b;
        String str = (String) this.f34991c;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        a7.e eVar = (a7.e) this.f34993e;
        if (eVar == null) {
            throw new NullPointerException("Null transformer");
        }
        a7.c cVar = (a7.c) this.f34992d;
        i7.d dVar = rVar.f19476c;
        d7.i iVarB = iVar.b(aVar.f266b);
        p20 p20Var = new p20();
        p20Var.f11499f = new HashMap();
        p20Var.f11497d = Long.valueOf(rVar.f19474a.b());
        p20Var.f11498e = Long.valueOf(rVar.f19475b.b());
        p20Var.f11494a = str;
        p20Var.f11496c = new d7.m(cVar, (byte[]) eVar.apply(aVar.f265a));
        p20Var.f11495b = null;
        a7.b bVar = aVar.f267c;
        if (bVar != null) {
            p20Var.f11500g = bVar.f268a;
        }
        i7.b bVar2 = (i7.b) dVar;
        bVar2.f23674b.execute(new i7.a(bVar2, iVarB, gVar, p20Var.b(), 0));
    }

    public void s(LinkedHashSet linkedHashSet, s1.m mVar) {
        if (linkedHashSet.add(mVar)) {
            if (((LinkedHashSet) this.f34993e).size() + ((LinkedHashSet) this.f34992d).size() + ((LinkedHashSet) this.f34991c).size() == 1) {
                ((t1.p) this.f34990b).invoke((a2.a) this.f34994f);
            }
        }
    }

    public void u(HttpURLConnection httpURLConnection) {
        zb.e eVar;
        String str;
        ra.e eVar2 = (ra.e) this.f34993e;
        String strY = l.c.y((String) this.f34992d, "/FirebaseCore-Android");
        if (((y80) this.f34991c) == null) {
            this.f34991c = new y80((Context) this.f34990b);
        }
        httpURLConnection.setRequestProperty("X-Android-Package", ((y80) this.f34991c).f14794a);
        httpURLConnection.setRequestProperty("X-Android-Cert", ((y80) this.f34991c).f14795b);
        httpURLConnection.setRequestProperty("Accept-Language", g3.u());
        httpURLConnection.setRequestProperty("X-Client-Version", strY);
        httpURLConnection.setRequestProperty("X-Firebase-Locale", (String) this.f34994f);
        eVar2.a();
        httpURLConnection.setRequestProperty("X-Firebase-GMPID", eVar2.f31528c.f31541b);
        za.x xVar = (za.x) eVar2.b(za.x.class);
        if (xVar == null || (eVar = (zb.e) xVar.f37117c.get()) == null) {
            str = null;
        } else {
            try {
                zb.c cVar = (zb.c) eVar;
                str = (String) Tasks.await(!j5.x(cVar.f37138b) ? Tasks.forResult("") : Tasks.call(cVar.f37141e, new zb.b(cVar, 0)));
            } catch (InterruptedException | ExecutionException e10) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + e10.getMessage());
                str = null;
            }
        }
        httpURLConnection.setRequestProperty("X-Firebase-Client", str);
        za.x xVar2 = (za.x) eVar2.b(za.x.class);
        if (xVar2 != null && xVar2.f37116b.get() != null) {
            throw new ClassCastException();
        }
        if (!TextUtils.isEmpty(null)) {
            httpURLConnection.setRequestProperty("X-Firebase-AppCheck", null);
        }
        this.f34994f = null;
    }

    public boolean v(String str) {
        z.e(str);
        return ((o0) this.f34993e).f16678a.contains(str);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void zza(String str) {
        switch (this.f34989a) {
            case 3:
                ((v6) this.f34994f).zza(str);
                break;
            default:
                ((v6) this.f34990b).zza(str);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        qx qxVar = (qx) this.f34992d;
        ms0 ms0Var = (ms0) this.f34993e;
        ListenableFuture listenableFuture = (ListenableFuture) this.f34990b;
        h8.i iVar = (h8.i) this.f34994f;
        AtomicBoolean atomicBoolean = iVar.Y;
        h8.m mVar = (h8.m) obj;
        qs0 qs0VarR4 = h8.i.r4(listenableFuture, (xx) this.f34991c);
        atomicBoolean.set(true);
        if (!((Boolean) r.f34166e.f34169c.a(yl.N8)).booleanValue()) {
            if (qxVar != null) {
                try {
                    qxVar.zza("QueryInfo generation has been disabled.");
                } catch (RemoteException e10) {
                    String strConcat = "QueryInfo generation has been disabled.".concat(e10.toString());
                    int i4 = z7.z.f37050b;
                    a8.m.c(strConcat);
                }
            }
            if (!((Boolean) xm.f14595e.o()).booleanValue() || qs0VarR4 == null) {
                return;
            }
            ms0Var.m("QueryInfo generation has been disabled.");
            ms0Var.a(false);
            qs0VarR4.a(ms0Var);
            qs0VarR4.h();
            return;
        }
        try {
            if (mVar == null) {
                if (qxVar != null) {
                    qxVar.B3(null, null, null);
                }
                ms0Var.a(true);
                if (!((Boolean) xm.f14595e.o()).booleanValue() || qs0VarR4 == null) {
                    return;
                }
                qs0VarR4.a(ms0Var);
                qs0VarR4.h();
                return;
            }
            try {
                if (TextUtils.isEmpty(new JSONObject(mVar.f23178b).optString("request_id", ""))) {
                    int i10 = z7.z.f37050b;
                    a8.m.f("The request ID is empty in request JSON.");
                    if (qxVar != null) {
                        qxVar.zza("Internal error: request ID is empty in request JSON.");
                    }
                    ms0Var.m("Request ID empty");
                    ms0Var.a(false);
                    if (!((Boolean) xm.f14595e.o()).booleanValue() || qs0VarR4 == null) {
                        return;
                    }
                    qs0VarR4.a(ms0Var);
                    qs0VarR4.h();
                    return;
                }
                Bundle bundle = mVar.f23180d;
                boolean z2 = iVar.M;
                String str = iVar.N;
                String str2 = iVar.O;
                if (z2 && bundle != null && bundle.getInt(str2, -1) == -1) {
                    bundle.putInt(str2, iVar.P.get());
                }
                if (iVar.L && bundle != null && TextUtils.isEmpty(bundle.getString(str))) {
                    if (TextUtils.isEmpty(iVar.R)) {
                        iVar.R = u7.k.C.f33309c.E(iVar.f23164c, iVar.Q.f274a);
                    }
                    bundle.putString(str, iVar.R);
                }
                if (qxVar != null) {
                    qxVar.B3(mVar.f23177a, bundle, mVar.f23178b);
                }
                ms0Var.a(true);
                if (!((Boolean) xm.f14595e.o()).booleanValue() || qs0VarR4 == null) {
                    return;
                }
                qs0VarR4.a(ms0Var);
                qs0VarR4.h();
            } catch (JSONException e11) {
                int i11 = z7.z.f37050b;
                a8.m.f("Failed to create JSON object from the request string.");
                if (qxVar != null) {
                    String string = e11.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 33);
                    sb2.append("Internal error for request JSON: ");
                    sb2.append(string);
                    qxVar.zza(sb2.toString());
                }
                ms0Var.b(e11);
                ms0Var.a(false);
                u7.k.C.f33314h.d("SignalGeneratorImpl.generateSignals.onSuccess", e11);
                if (!((Boolean) xm.f14595e.o()).booleanValue() || qs0VarR4 == null) {
                    return;
                }
                qs0VarR4.a(ms0Var);
                qs0VarR4.h();
            }
        } catch (RemoteException e12) {
            ms0Var.b(e12);
            ms0Var.a(false);
            int i12 = z7.z.f37050b;
            a8.m.d("", e12);
            u7.k.C.f33314h.d("SignalGeneratorImpl.generateSignals.onSuccess", e12);
        } finally {
            if (((Boolean) xm.f14595e.o()).booleanValue() && qs0VarR4 != null) {
                qs0VarR4.a(ms0Var);
                qs0VarR4.h();
            }
        }
    }

    public /* synthetic */ d(Object obj, Serializable serializable, Object obj2, Object obj3, Object obj4, int i4) {
        this.f34989a = i4;
        this.f34990b = obj;
        this.f34991c = serializable;
        this.f34992d = obj2;
        this.f34993e = obj3;
        this.f34994f = obj4;
    }

    public d(ui.a aVar) {
        this.f34989a = 15;
        this.f34994f = aVar;
        this.f34990b = new short[2];
        Class cls = Short.TYPE;
        this.f34991c = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.f34992d = (short[][]) Array.newInstance((Class<?>) cls, 16, 8);
        this.f34993e = new short[256];
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public String zza() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("returnSecureToken", true);
        o0 o0Var = (o0) this.f34994f;
        if (!o0Var.f16678a.isEmpty()) {
            ArrayList arrayList = o0Var.f16678a;
            JSONArray jSONArray = new JSONArray();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                jSONArray.put(arrayList.get(i4));
            }
            jSONObject.put("deleteProvider", jSONArray);
        }
        ArrayList arrayList2 = ((o0) this.f34993e).f16678a;
        int size = arrayList2.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            String str = (String) arrayList2.get(i10);
            str.getClass();
            int i11 = 2;
            switch (str) {
                case "DISPLAY_NAME":
                    break;
                case "EMAIL":
                    i11 = 1;
                    break;
                case "PHOTO_URL":
                    i11 = 4;
                    break;
                case "PASSWORD":
                    i11 = 5;
                    break;
                default:
                    i11 = 0;
                    break;
            }
            iArr[i10] = i11;
        }
        if (size > 0) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i12 = 0; i12 < size; i12++) {
                jSONArray2.put(iArr[i12]);
            }
            jSONObject.put("deleteAttribute", jSONArray2);
        }
        String str2 = (String) this.f34990b;
        if (str2 != null) {
            jSONObject.put("idToken", str2);
        }
        String str3 = (String) this.f34991c;
        if (str3 != null) {
            jSONObject.put("displayName", str3);
        }
        String str4 = (String) this.f34992d;
        if (str4 != null) {
            jSONObject.put("photoUrl", str4);
        }
        return jSONObject.toString();
    }

    public d(Context context, ra.e eVar, cc.d dVar, n nVar, vf0 vf0Var) {
        this.f34989a = 12;
        this.f34990b = new o9.d(context, o9.d.H, com.google.android.gms.common.api.b.f5942l, com.google.android.gms.common.api.h.f5951c);
        this.f34991c = eVar;
        this.f34992d = dVar;
        this.f34993e = nVar;
        this.f34994f = vf0Var;
    }

    public d(bc0 bc0Var, m0 m0Var, p0 p0Var, v6 v6Var, i7 i7Var, d dVar) {
        this.f34989a = 3;
        this.f34990b = dVar;
        this.f34991c = m0Var;
        this.f34992d = bc0Var;
        this.f34993e = p0Var;
        this.f34994f = v6Var;
        Objects.requireNonNull(i7Var);
    }

    public d(i7 i7Var, v6 v6Var, bc0 bc0Var, p0 p0Var, d dVar) {
        this.f34989a = 4;
        this.f34990b = v6Var;
        this.f34991c = bc0Var;
        this.f34992d = p0Var;
        this.f34993e = dVar;
        Objects.requireNonNull(i7Var);
        this.f34994f = i7Var;
    }

    public d(h8.i iVar, ListenableFuture listenableFuture, xx xxVar, qx qxVar, ms0 ms0Var) {
        this.f34989a = 11;
        this.f34990b = listenableFuture;
        this.f34991c = xxVar;
        this.f34992d = qxVar;
        this.f34993e = ms0Var;
        this.f34994f = iVar;
    }

    public d(s0 s0Var, ne neVar, HashMap map) {
        this.f34989a = 8;
        this.f34990b = new ConcurrentHashMap();
        s0Var.getClass();
        this.f34991c = s0Var;
        neVar.getClass();
        this.f34992d = neVar;
        this.f34994f = map;
        th.i(!map.isEmpty());
        this.f34993e = yb.f17828c;
    }

    public d(t1.p pVar) {
        this.f34989a = 2;
        this.f34990b = pVar;
        this.f34991c = new LinkedHashSet();
        this.f34992d = new LinkedHashSet();
        this.f34993e = new LinkedHashSet();
        this.f34994f = new a2.a(this, 3);
    }

    public d(Context context, ra.e eVar, String str) {
        this.f34989a = 5;
        z.h(context);
        this.f34990b = context;
        z.h(eVar);
        this.f34993e = eVar;
        this.f34992d = "Android/Fallback/".concat(str);
    }

    public d(AppDatabase_Impl appDatabase_Impl) {
        this.f34989a = 0;
        this.f34990b = appDatabase_Impl;
        this.f34991c = new x2(5);
        this.f34992d = new oa0(7, new x2(6), new c(0));
        this.f34993e = new oa0(7, new x2(7), new c(1));
        this.f34994f = new oa0(7, new x2(8), new c(2));
    }

    public d(a2.g gVar, b0 b0Var, List list, m2.b bVar, f2.h hVar) {
        String strSubstring;
        int i4;
        a2.g gVar2 = gVar;
        b0 b0Var2 = b0Var;
        this.f34989a = 1;
        this.f34990b = gVar2;
        this.f34991c = list;
        vf.e eVar = vf.e.f34443b;
        this.f34992d = j5.y(eVar, new a2.m(this, 1));
        this.f34993e = j5.y(eVar, new a2.m(this, 0));
        a2.q qVar = b0Var2.f62b;
        a2.g gVar3 = a2.h.f83a;
        int length = gVar2.f79a.length();
        List list2 = gVar2.f81c;
        t tVar = t.f35060a;
        list2 = list2 == null ? tVar : list2;
        ArrayList arrayList = new ArrayList();
        int size = list2.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            a2.e eVar2 = (a2.e) list2.get(i10);
            a2.q qVar2 = (a2.q) eVar2.f72a;
            int i12 = eVar2.f73b;
            int i13 = eVar2.f74c;
            if (i12 != i11) {
                arrayList.add(new a2.e(qVar, i11, i12));
            }
            arrayList.add(new a2.e(qVar.a(qVar2), i12, i13));
            i10++;
            i11 = i13;
        }
        if (i11 != length) {
            arrayList.add(new a2.e(qVar, i11, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new a2.e(qVar, 0, 0));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int i14 = 0;
        for (int size2 = arrayList.size(); i14 < size2; size2 = size2) {
            a2.e eVar3 = (a2.e) arrayList.get(i14);
            int i15 = eVar3.f73b;
            int i16 = eVar3.f74c;
            if (i15 != i16) {
                strSubstring = gVar2.f79a.substring(i15, i16);
                kotlin.jvm.internal.m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            String str = strSubstring;
            List listB = a2.h.b(gVar2, i15, i16);
            a2.q qVar3 = (a2.q) eVar3.f72a;
            if (qVar3.f111b == Integer.MIN_VALUE) {
                qVar3 = new a2.q(qVar3.f110a, qVar.f111b, qVar3.f112c, qVar3.f113d, qVar3.f114e, qVar3.f115f, qVar3.f116g, qVar3.f117h, qVar3.f118i);
            }
            b0 b0Var3 = new b0(b0Var2.f61a, qVar.a(qVar3));
            List list3 = listB == null ? tVar : listB;
            List list4 = (List) this.f34991c;
            ArrayList arrayList3 = new ArrayList(list4.size());
            int size3 = list4.size();
            int i17 = 0;
            while (i17 < size3) {
                Object obj = list4.get(i17);
                a2.q qVar4 = qVar;
                a2.e eVar4 = (a2.e) obj;
                b0 b0Var4 = b0Var3;
                if (a2.h.c(i15, i16, eVar4.f73b, eVar4.f74c)) {
                    arrayList3.add(obj);
                }
                i17++;
                b0Var3 = b0Var4;
                qVar = qVar4;
            }
            a2.q qVar5 = qVar;
            b0 b0Var5 = b0Var3;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int i18 = 0;
            for (int size4 = arrayList3.size(); i18 < size4; size4 = size4) {
                a2.e eVar5 = (a2.e) arrayList3.get(i18);
                int i19 = eVar5.f73b;
                if (i15 <= i19 && (i4 = eVar5.f74c) <= i16) {
                    arrayList4.add(new a2.e(eVar5.f72a, i19 - i15, i4 - i15));
                    i18++;
                } else {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
                }
            }
            arrayList2.add(new o(new i2.c(str, b0Var5, list3, arrayList4, hVar, bVar), i15, i16));
            i14++;
            gVar2 = gVar;
            b0Var2 = b0Var;
            qVar = qVar5;
        }
        this.f34994f = arrayList2;
    }

    public d(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f34989a = 13;
        this.f34993e = new ArrayDeque();
        this.f34990b = sharedPreferences;
        this.f34991c = "topic_operation_queue";
        this.f34992d = ",";
        this.f34994f = scheduledThreadPoolExecutor;
    }

    public d(e6.b bVar) {
        this.f34989a = 10;
        this.f34990b = wf.m.P0(bVar.f20722a);
        this.f34991c = wf.m.P0(bVar.f20723b);
        this.f34992d = wf.m.P0(bVar.f20724c);
        this.f34993e = wf.m.P0(bVar.f20725d);
        this.f34994f = wf.m.P0(bVar.f20726e);
    }

    public d(HashSet hashSet) {
        this.f34989a = 14;
        this.f34990b = hashSet;
        this.f34991c = new ArrayList();
        this.f34992d = new ArrayList();
        this.f34993e = new ArrayList();
    }
}
