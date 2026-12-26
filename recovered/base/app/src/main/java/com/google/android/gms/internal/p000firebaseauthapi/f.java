package com.google.android.gms.internal.p000firebaseauthapi;

import a2.a0;
import ab.d;
import ab.r;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import bf.e2;
import bf.x0;
import bi.b;
import cf.e1;
import cf.hj;
import cf.j5;
import cf.n5;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.n;
import com.google.android.gms.internal.ads.b2;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.ur;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.auth.FirebaseAuth;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.di.ServiceProvider;
import d1.s;
import g2.j;
import g2.u;
import ga.h;
import h5.e;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Mac;
import k9.g;
import n8.a;
import org.json.JSONObject;
import pa.f0;
import pa.g0;
import pa.n0;
import pa.y;
import qf.k0;
import s1.l1;
import s1.z0;
import sg.i;
import w6.c;
import w8.z;
import wf.m;
import xg.h1;
import za.o;
import za.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements z6, s8, OnCompleteListener, e, a, y, SuccessContinuation, qb.a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16407c;

    public /* synthetic */ f(int i4, Object obj, Object obj2) {
        this.f16405a = i4;
        this.f16406b = obj;
        this.f16407c = obj2;
    }

    public static d n(ra.e eVar, m0 m0Var) {
        z.h(eVar);
        z.h(m0Var);
        ArrayList arrayList = new ArrayList();
        ab.z zVar = new ab.z();
        z.e("firebase");
        String str = m0Var.f16624a;
        z.e(str);
        zVar.f387a = str;
        zVar.f388b = "firebase";
        zVar.f392f = m0Var.f16625b;
        zVar.f389c = m0Var.f16627d;
        Uri uri = !TextUtils.isEmpty(m0Var.f16628e) ? Uri.parse(m0Var.f16628e) : null;
        if (uri != null) {
            zVar.f390d = uri.toString();
            zVar.f391e = uri;
        }
        zVar.D = m0Var.f16626c;
        zVar.E = null;
        zVar.C = m0Var.f16630g;
        arrayList.add(zVar);
        List list = m0Var.f16629f.f16586a;
        if (list != null && !list.isEmpty()) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                s0 s0Var = (s0) list.get(i4);
                ab.z zVar2 = new ab.z();
                z.h(s0Var);
                zVar2.f387a = s0Var.f16790a;
                String str2 = s0Var.f16793d;
                z.e(str2);
                zVar2.f388b = str2;
                zVar2.f389c = s0Var.f16791b;
                String str3 = s0Var.f16792c;
                Uri uri2 = !TextUtils.isEmpty(str3) ? Uri.parse(str3) : null;
                if (uri2 != null) {
                    zVar2.f390d = uri2.toString();
                    zVar2.f391e = uri2;
                }
                zVar2.f392f = s0Var.f16796g;
                zVar2.C = s0Var.f16795f;
                zVar2.D = false;
                zVar2.E = s0Var.f16794e;
                arrayList.add(zVar2);
            }
        }
        d dVar = new d(eVar, arrayList);
        dVar.E = new ab.e(m0Var.f16632i, m0Var.f16631h);
        dVar.F = m0Var.j;
        dVar.G = m0Var.f16633k;
        dVar.m(hj.y(m0Var.f16634l));
        List arrayList2 = m0Var.f16635m;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        dVar.I = arrayList2;
        return dVar;
    }

    public static f p(tf tfVar) throws GeneralSecurityException {
        int i4 = e7.f16395a[tfVar.ordinal()];
        if (i4 == 1) {
            boolean z2 = false;
            return new f(4, new e3("HmacSha256", z2, 22), tf.f16847a, z2);
        }
        if (i4 == 2) {
            boolean z8 = false;
            return new f(4, new e3("HmacSha384", z8, 22), tf.f16848b, z8);
        }
        if (i4 != 3) {
            throw new GeneralSecurityException("invalid curve type: ".concat(String.valueOf(tfVar)));
        }
        boolean z10 = false;
        return new f(4, new e3("HmacSha512", z10, 22), tf.f16849c, z10);
    }

    @Override // h5.e
    public String I() {
        return (String) this.f16406b;
    }

    @Override // n8.a
    public Task a() {
        return ((g) this.f16406b).a().continueWithTask(new xc.c(this, 21));
    }

    public void b(androidx.compose.ui.node.a aVar) {
        if (!aVar.C()) {
            throw new IllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        ((l1) this.f16407c).add(aVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z6
    public byte[] c(byte[] bArr, bc0 bc0Var) throws GeneralSecurityException {
        tf tfVar = (tf) this.f16406b;
        byte[] bArrB = ((d) bc0Var.f6535b).b();
        ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec(g3.v(bArrB), b8.B(tfVar));
        uf ufVar = uf.f16884f;
        ECPrivateKey eCPrivateKey = (ECPrivateKey) ((KeyFactory) ufVar.f16885a.a("EC")).generatePrivate(eCPrivateKeySpec);
        ECParameterSpec eCParameterSpecB = b8.B(tfVar);
        byte[] bArrP = b8.P(eCPrivateKey, (ECPublicKey) ((KeyFactory) ufVar.f16885a.a("EC")).generatePublic(new ECPublicKeySpec(b8.C(eCParameterSpecB.getCurve(), sf.f16817a, bArr), eCParameterSpecB)));
        byte[] bArrJ = g3.J(bArr, ((d) bc0Var.f6536c).b());
        byte[] bArrJ2 = g3.J(d7.f16322m, zza());
        e3 e3Var = (e3) this.f16407c;
        int macLength = Mac.getInstance(e3Var.f16381b).getMacLength();
        byte[] bArr2 = d7.f16324o;
        Charset charset = y8.f16988a;
        return e3Var.a(macLength, e3Var.b(g3.J(bArr2, bArrJ2, "eae_prk".getBytes(charset), bArrP), null), g3.J(d7.b(2, macLength), bArr2, bArrJ2, "shared_secret".getBytes(charset), bArrJ));
    }

    @Override // pa.y
    public ListenableFuture call() {
        g0 g0Var = (g0) this.f16406b;
        int i4 = g0.f29853e;
        if (g0Var.compareAndSet(f0.f29844a, f0.f29846c)) {
            return ((y) this.f16407c).call();
        }
        n0 n0Var = n0.D;
        return n0Var != null ? n0Var : new n0();
    }

    @Override // qb.a
    public StackTraceElement[] d(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        qb.a[] aVarArr = (qb.a[]) this.f16406b;
        StackTraceElement[] stackTraceElementArrD = stackTraceElementArr;
        for (int i4 = 0; i4 < 1; i4++) {
            qb.a aVar = aVarArr[i4];
            if (stackTraceElementArrD.length <= 1024) {
                break;
            }
            stackTraceElementArrD = aVar.d(stackTraceElementArr);
        }
        return stackTraceElementArrD.length > 1024 ? ((kj.e) this.f16407c).d(stackTraceElementArrD) : stackTraceElementArrD;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s8
    public Object e(i3 i3Var) throws GeneralSecurityException {
        q8 q8Var = (q8) this.f16406b;
        t8 t8Var = (t8) this.f16407c;
        g3 g3VarA = i3Var.a();
        r8 r8Var = new r8(g3VarA.getClass(), t8Var.zza());
        HashMap map = q8Var.f16754a;
        if (map.containsKey(r8Var)) {
            return ((p8) map.get(r8Var)).f16729c.b(g3VarA);
        }
        throw new GeneralSecurityException(s.f0.o("No PrimitiveConstructor for ", String.valueOf(r8Var), " available, see https://developers.google.com/tink/faq/registration_errors"));
    }

    public u f(List list) {
        j jVar;
        Exception e10;
        try {
            int size = list.size();
            int i4 = 0;
            jVar = null;
            while (i4 < size) {
                try {
                    j jVar2 = (j) list.get(i4);
                    try {
                        jVar2.a((b2) this.f16407c);
                        i4++;
                        jVar = jVar2;
                    } catch (Exception e11) {
                        e10 = e11;
                        jVar = jVar2;
                        StringBuilder sb2 = new StringBuilder();
                        StringBuilder sb3 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb3.append(((b) ((b2) this.f16407c).f6416f).c());
                        sb3.append(", composition=");
                        sb3.append(((b2) this.f16407c).c());
                        sb3.append(", selection=");
                        b2 b2Var = (b2) this.f16407c;
                        sb3.append((Object) a0.g(e1.b(b2Var.f6412b, b2Var.f6413c)));
                        sb3.append("):");
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        m.r0(list, sb2, "\n", new b0.d(7, jVar, this), 60);
                        String string = sb2.toString();
                        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
                        throw new RuntimeException(string, e10);
                    }
                } catch (Exception e12) {
                    e10 = e12;
                }
            }
            a2.g gVar = new a2.g(6, ((b) ((b2) this.f16407c).f6416f).toString(), null);
            b2 b2Var2 = (b2) this.f16407c;
            long jB = e1.b(b2Var2.f6412b, b2Var2.f6413c);
            a0 a0Var = a0.f(((u) this.f16406b).f21873b) ? null : new a0(jB);
            u uVar = new u(gVar, a0Var != null ? a0Var.f52a : e1.b(a0.d(jB), a0.e(jB)), ((b2) this.f16407c).c());
            this.f16406b = uVar;
            return uVar;
        } catch (Exception e13) {
            jVar = null;
            e10 = e13;
        }
    }

    public void g() {
        String str = (String) this.f16406b;
        try {
            nb.c cVar = (nb.c) this.f16407c;
            cVar.getClass();
            new File((File) cVar.f28446c, str).createNewFile();
        } catch (IOException e10) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e10);
        }
    }

    public s h() {
        return ((f1.b) this.f16407c).f21507a.f21505c;
    }

    public long i() {
        return ((f1.b) this.f16407c).f21507a.f21506d;
    }

    public void j(int i4, Bundle bundle) {
        Locale locale = Locale.US;
        String str = "Analytics listener received message. ID: " + i4 + ", Extras: " + bundle;
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
        String string = bundle.getString(MediationMetaData.KEY_NAME);
        if (string != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            fb.b bVar = "clx".equals(bundle2.getString("_o")) ? (x0) this.f16406b : (q5.j) this.f16407c;
            if (bVar == null) {
                return;
            }
            bVar.d(bundle2, string);
        }
    }

    @Override // h5.e
    public void k(h5.d dVar) {
        we.c.f(dVar, (Object[]) this.f16407c);
    }

    public boolean l(androidx.compose.ui.node.a aVar) {
        if (aVar.C()) {
            return ((l1) this.f16407c).remove(aVar);
        }
        throw new IllegalStateException("DepthSortedSet.remove called on an unattached node");
    }

    public void m(long j) {
        ((f1.b) this.f16407c).f21507a.f21506d = j;
    }

    public n o() {
        return new n(Collections.unmodifiableMap((HashMap) this.f16406b), Collections.unmodifiableMap((HashMap) this.f16407c));
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        h hVar = (h) this.f16406b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16407c;
        synchronized (hVar.f22186f) {
            hVar.f22185e.remove(taskCompletionSource);
        }
    }

    @Override // w6.c
    public void onInstallReferrerSetupFinished(int i4) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.f16407c;
        w6.a aVar = (w6.a) this.f16406b;
        if (i4 == 0) {
            try {
                String string = ((Bundle) aVar.b().f28400a).getString("install_referrer");
                i iVar = k0.f30762a;
                String strB = k0.b(string);
                if (strB != null) {
                    sharedPreferences.edit().putString("code", strB).apply();
                }
                String strA = bf.h.a(string);
                if (strA != null) {
                    sharedPreferences.edit().putString(ServiceProvider.NAMED_REMOTE, strA).apply();
                    h1 h1Var = e2.f2422a;
                    h1Var.getClass();
                    h1Var.k(null, strA);
                }
            } catch (Exception unused) {
            } catch (Throwable th2) {
                try {
                    aVar.a();
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                throw th2;
            }
        }
        if (i4 != 1) {
            sharedPreferences.edit().putBoolean("checked", true).apply();
        }
        try {
            aVar.a();
        } catch (Throwable th4) {
            n5.i(th4);
        }
    }

    public t5 q() throws GeneralSecurityException {
        Integer num = (Integer) this.f16406b;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (((e3) this.f16407c) != null) {
            return new t5(num.intValue(), (e3) this.f16407c);
        }
        throw new GeneralSecurityException("Variant is not set");
    }

    public Task r(z zVar) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Executor executor = (Executor) this.f16407c;
        a0 a0Var = new a0();
        a0Var.f16180a = this;
        a0Var.f16181b = zVar;
        a0Var.f16182c = taskCompletionSource;
        executor.execute(a0Var);
        return taskCompletionSource.getTask();
    }

    public Task s(ra.e eVar, d dVar, g9.f fVar, String str, r rVar) {
        z.h(eVar);
        z.h(fVar);
        z.h(dVar);
        z.h(rVar);
        ArrayList arrayList = dVar.f337f;
        if (arrayList != null && arrayList.contains(fVar.e())) {
            return Tasks.forException(t.a(new Status(17015, null, null, null)));
        }
        if (fVar instanceof za.c) {
            za.c cVar = (za.c) fVar;
            if (TextUtils.isEmpty(cVar.f37070c)) {
                m mVar = new m(cVar, str);
                mVar.f16992c = eVar;
                mVar.f16993d = dVar;
                mVar.f16994e = rVar;
                mVar.f16995f = rVar;
                return r(mVar);
            }
            l lVar = new l(cVar);
            lVar.f16992c = eVar;
            lVar.f16993d = dVar;
            lVar.f16994e = rVar;
            lVar.f16995f = rVar;
            return r(lVar);
        }
        if (!(fVar instanceof o)) {
            n nVar = new n(fVar);
            nVar.f16992c = eVar;
            nVar.f16993d = dVar;
            nVar.f16994e = rVar;
            nVar.f16995f = rVar;
            return r(nVar);
        }
        d0.f16301a.clear();
        l lVar2 = new l((o) fVar);
        lVar2.f16992c = eVar;
        lVar2.f16993d = dVar;
        lVar2.f16994e = rVar;
        lVar2.f16995f = rVar;
        return r(lVar2);
    }

    public void t(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 32 && i4 != 48 && i4 != 64) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(i4)));
        }
        this.f16406b = Integer.valueOf(i4);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task then(Object obj) throws Throwable {
        FileWriter fileWriter;
        com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f16407c;
        JSONObject jSONObject = (JSONObject) ((ib.d) this.f16406b).f23723c.f23717a.submit(new b6.d(this, 2)).get();
        FileWriter fileWriter2 = null;
        if (jSONObject != null) {
            pb.a aVarU = ((n6.a) dVar.f15909c).u(jSONObject);
            n6.d dVar2 = (n6.d) dVar.f15911e;
            long j = aVarU.f29898c;
            dVar2.getClass();
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) dVar2.f28400a);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter2 = fileWriter;
                        hb.f.b(fileWriter2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e10) {
                    e = e10;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                }
            } catch (Exception e11) {
                e = e11;
                fileWriter = null;
            } catch (Throwable th3) {
                th = th3;
                hb.f.b(fileWriter2, "Failed to close settings writer.");
                throw th;
            }
            hb.f.b(fileWriter, "Failed to close settings writer.");
            com.google.android.gms.internal.consent_sdk.d.d("Loaded settings: ", jSONObject);
            String str = ((pb.c) dVar.f15908b).f29907f;
            SharedPreferences.Editor editorEdit = ((Context) dVar.f15907a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            ((AtomicReference) dVar.f15914h).set(aVarU);
            ((TaskCompletionSource) ((AtomicReference) dVar.f15915i).get()).trySetResult(aVarU);
        }
        return Tasks.forResult(null);
    }

    public String toString() {
        switch (this.f16405a) {
            case 10:
                return "Bounds{lower=" + ((x2.c) this.f16406b) + " upper=" + ((x2.c) this.f16407c) + "}";
            case 17:
                return String.format("VersionTagsTuple<%s, %s>", (xi.c) this.f16406b, (HashMap) this.f16407c);
            case 24:
                return ((y) this.f16407c).toString();
            case 29:
                return ((l1) this.f16407c).toString();
            default:
                return super.toString();
        }
    }

    public void u(de deVar) throws IOException {
        if (!((SharedPreferences.Editor) this.f16407c).putString((String) this.f16406b, b8.w(deVar.c())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    public void v(Enum r7, Object obj) {
        ((HashMap) this.f16406b).put(r7, obj);
        ((HashMap) this.f16407c).put(obj, r7);
    }

    public void w(Object obj, Status status) {
        ur urVarA;
        z zVar = (z) this.f16406b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f16407c;
        z.i(taskCompletionSource, "completion source cannot be null");
        if (status == null) {
            taskCompletionSource.setResult(obj);
            return;
        }
        if (zVar.f17000l == null) {
            g9.f fVar = zVar.j;
            if (fVar == null) {
                taskCompletionSource.setException(t.a(status));
                return;
            }
            String str = zVar.f16999k;
            SparseArray sparseArray = t.f16821a;
            int i4 = status.f5938a;
            if (i4 == 17012 || i4 == 17007 || i4 == 17025) {
                Pair pair = (Pair) t.f16821a.get(i4);
                za.i iVar = new za.i(t.b(i4), t.c(pair != null ? (String) pair.second : "An internal error has occurred.", status));
                iVar.f37078c = fVar;
                iVar.f37079d = str;
                urVarA = iVar;
            } else {
                urVarA = t.a(status);
            }
            taskCompletionSource.setException(urVarA);
            return;
        }
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(zVar.f16992c);
        f fVar2 = zVar.f17000l;
        if ("reauthenticateWithCredential".equals(zVar.a()) || "reauthenticateWithCredentialWithData".equals(zVar.a())) {
            d dVar = zVar.f16993d;
        }
        SparseArray sparseArray2 = t.f16821a;
        firebaseAuth.getClass();
        fVar2.getClass();
        Pair pair2 = (Pair) t.f16821a.get(17078);
        String str2 = (String) pair2.first;
        String str3 = (String) pair2.second;
        List list = (List) fVar2.f16407c;
        ArrayList arrayListY = hj.y(list);
        ArrayList arrayList = new ArrayList();
        int size = arrayListY.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayListY.get(i11);
            i11++;
            za.n nVar = (za.n) obj2;
            if (nVar instanceof p) {
                arrayList.add((p) nVar);
            }
        }
        ArrayList arrayListY2 = hj.y(list);
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayListY2.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj3 = arrayListY2.get(i12);
            i12++;
            za.n nVar2 = (za.n) obj3;
            if (nVar2 instanceof za.r) {
                arrayList2.add((za.r) nVar2);
            }
        }
        ArrayList arrayListY3 = hj.y(list);
        z.e((String) fVar2.f16406b);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayListY3.size();
        while (i10 < size3) {
            Object obj4 = arrayListY3.get(i10);
            i10++;
            za.n nVar3 = (za.n) obj4;
            if (nVar3 instanceof p) {
                arrayList3.add((p) nVar3);
            } else {
                if (!(nVar3 instanceof za.r)) {
                    throw new IllegalArgumentException("MultiFactorInfo must be either PhoneMultiFactorInfo or TotpMultiFactorInfo. The factorId of this MultiFactorInfo: ".concat(nVar3.e()));
                }
                arrayList4.add((za.r) nVar3);
            }
        }
        ra.e eVar = firebaseAuth.f18324a;
        eVar.a();
        z.e(eVar.f31527b);
        taskCompletionSource.setException(new za.g(str2, str3));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.z6
    public byte[] zza() throws GeneralSecurityException {
        int i4 = e7.f16395a[((tf) this.f16406b).ordinal()];
        if (i4 == 1) {
            return d7.f16313c;
        }
        if (i4 == 2) {
            return d7.f16314d;
        }
        if (i4 == 3) {
            return d7.f16315e;
        }
        throw new GeneralSecurityException("Could not determine HPKE KEM ID");
    }

    public /* synthetic */ f(int i4, Object obj, Object obj2, boolean z2) {
        this.f16405a = i4;
        this.f16407c = obj;
        this.f16406b = obj2;
    }

    public /* synthetic */ f(int i4, boolean z2) {
        this.f16405a = i4;
    }

    public f(Context context) {
        k9.e eVar;
        this.f16405a = 18;
        this.f16406b = new g(context, v8.f.f34210b);
        synchronized (k9.e.class) {
            try {
                if (k9.e.f25503e == null) {
                    k9.e.f25503e = new k9.e(context.getApplicationContext());
                }
                eVar = k9.e.f25503e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f16407c = eVar;
    }

    public f(Context context, String str, String str2) {
        this.f16405a = 5;
        if (str != null) {
            this.f16406b = str;
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                this.f16407c = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
                return;
            } else {
                this.f16407c = applicationContext.getSharedPreferences(str2, 0).edit();
                return;
            }
        }
        throw new IllegalArgumentException("keysetName cannot be null");
    }

    public f(String str, List list, za.z zVar) {
        this.f16405a = 0;
        this.f16406b = str;
        this.f16407c = list;
    }

    public f(String str) {
        this.f16405a = 14;
        this.f16406b = str;
        this.f16407c = null;
    }

    @Override // w6.c
    public void onInstallReferrerServiceDisconnected() {
    }

    public f(qb.a[] aVarArr) {
        this.f16405a = 27;
        this.f16406b = aVarArr;
        this.f16407c = new kj.e(12);
    }

    public f(w6.a aVar, SharedPreferences sharedPreferences) {
        this.f16405a = 28;
        i iVar = k0.f30762a;
        this.f16406b = aVar;
        this.f16407c = sharedPreferences;
    }

    public f(f1.b bVar) {
        this.f16405a = 11;
        this.f16407c = bVar;
        this.f16406b = new r8.i(this);
    }

    public f(int i4) {
        this.f16405a = i4;
        switch (i4) {
            case 29:
                this.f16406b = j5.y(vf.e.f34443b, s1.i.f31836c);
                this.f16407c = new l1(new z0(1));
                break;
            default:
                this.f16406b = new LinkedHashMap();
                this.f16407c = new LinkedHashMap();
                break;
        }
    }
}
