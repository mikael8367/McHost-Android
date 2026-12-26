package af;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import androidx.work.impl.WorkDatabase_Impl;
import cf.rc;
import cf.th;
import com.google.android.gms.internal.measurement.r4;
import com.google.android.gms.internal.p000firebaseauthapi.d4;
import com.google.android.gms.internal.p000firebaseauthapi.w8;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.auth.FirebaseAuth;
import com.mcdroid.data.db.AppDatabase_Impl;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y2 implements a6.h, Continuation, ch.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f946d;

    public /* synthetic */ y2(Object obj, Object obj2, Object obj3, Object obj4) {
        this.f943a = obj;
        this.f944b = obj2;
        this.f945c = obj3;
        this.f946d = obj4;
    }

    public void b(g4.m mVar) {
        if (((ArrayList) this.f943a).contains(mVar)) {
            throw new IllegalStateException("Fragment already added: " + mVar);
        }
        synchronized (((ArrayList) this.f943a)) {
            ((ArrayList) this.f943a).add(mVar);
        }
        mVar.G = true;
    }

    public g4.m c(String str) {
        g4.i0 i0Var = (g4.i0) ((HashMap) this.f944b).get(str);
        if (i0Var != null) {
            return i0Var.f21982c;
        }
        return null;
    }

    public g4.m d(String str) {
        for (g4.i0 i0Var : ((HashMap) this.f944b).values()) {
            if (i0Var != null) {
                g4.m mVarD = i0Var.f21982c;
                if (!str.equals(mVarD.f22025e)) {
                    mVarD = mVarD.P.f21927c.d(str);
                }
                if (mVarD != null) {
                    return mVarD;
                }
            }
        }
        return null;
    }

    public Boolean e(String serverId) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        SharedPreferences sharedPreferences = (SharedPreferences) this.f943a;
        if (sharedPreferences.contains(serverId)) {
            return Boolean.valueOf(sharedPreferences.getBoolean(serverId, false));
        }
        return null;
    }

    public ArrayList f() {
        ArrayList arrayList = new ArrayList();
        for (g4.i0 i0Var : ((HashMap) this.f944b).values()) {
            if (i0Var != null) {
                arrayList.add(i0Var);
            }
        }
        return arrayList;
    }

    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        for (g4.i0 i0Var : ((HashMap) this.f944b).values()) {
            if (i0Var != null) {
                arrayList.add(i0Var.f21982c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List h() {
        ArrayList arrayList;
        if (((ArrayList) this.f943a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.f943a)) {
            arrayList = new ArrayList((ArrayList) this.f943a);
        }
        return arrayList;
    }

    public t.n i(long j, t.n nVar, t.n nVar2) {
        if (((t.n) this.f945c) == null) {
            this.f945c = nVar.c();
        }
        t.n nVar3 = (t.n) this.f945c;
        if (nVar3 == null) {
            kotlin.jvm.internal.m.l("velocityVector");
            throw null;
        }
        int iB = nVar3.b();
        for (int i4 = 0; i4 < iB; i4++) {
            t.n nVar4 = (t.n) this.f945c;
            if (nVar4 == null) {
                kotlin.jvm.internal.m.l("velocityVector");
                throw null;
            }
            n6.a aVar = (n6.a) this.f943a;
            nVar.getClass();
            long j10 = j / 1000000;
            s.g0 g0VarA = ((s.h0) aVar.f28395b).a(nVar2.a(i4));
            long j11 = g0VarA.f31719c;
            nVar4.e(i4, (((Math.signum(g0VarA.f31717a) * s.b.a(j11 > 0 ? j10 / j11 : 1.0f).f31685b) * g0VarA.f31718b) / j11) * 1000.0f);
        }
        t.n nVar5 = (t.n) this.f945c;
        if (nVar5 != null) {
            return nVar5;
        }
        kotlin.jvm.internal.m.l("velocityVector");
        throw null;
    }

    public void j(a6.g gVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f943a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((a6.c) this.f944b).e(gVar);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    public void k(g4.i0 i0Var) {
        g4.m mVar = i0Var.f21982c;
        String str = mVar.f22025e;
        HashMap map = (HashMap) this.f944b;
        if (map.get(str) != null) {
            return;
        }
        map.put(mVar.f22025e, i0Var);
        if (g4.c0.G(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + mVar);
        }
    }

    public void l(g4.i0 i0Var) {
        g4.m mVar = i0Var.f21982c;
        if (mVar.W) {
            ((g4.f0) this.f946d).c(mVar);
        }
        if (((g4.i0) ((HashMap) this.f944b).put(mVar.f22025e, null)) != null && g4.c0.G(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + mVar);
        }
    }

    public b5.l m(String str, String str2) {
        return rc.i((AppDatabase_Impl) this.f943a, new String[]{"map_markers"}, new s2(str, 0, str2));
    }

    public Object n(final String str, final String str2, final double d10, final double d11, v vVar) {
        return th.J(vVar, (AppDatabase_Impl) this.f943a, new kg.c() { // from class: af.q2
            @Override // kg.c
            public final Object invoke(Object obj) throws Exception {
                String str3 = str2;
                double d12 = d10;
                double d13 = d11;
                g5.c cVarJ0 = ((g5.a) obj).j0("UPDATE map_sources SET dimension=?, centerX=?, centerZ=? WHERE id=?");
                try {
                    cVarJ0.x(1, str3);
                    cVarJ0.b(2, d12);
                    cVarJ0.b(3, d13);
                    String str4 = str;
                    if (str4 == null) {
                        cVarJ0.f(4);
                    } else {
                        cVarJ0.x(4, str4);
                    }
                    cVarJ0.c0();
                    return vf.r.f34459a;
                } finally {
                    cVarJ0.close();
                }
            }
        }, false, true);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fe A[Catch: NumberFormatException | JSONException -> 0x010b, NumberFormatException | JSONException -> 0x010b, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x010b, blocks: (B:10:0x0031, B:24:0x0065, B:24:0x0065, B:26:0x0072, B:26:0x0072, B:28:0x0084, B:28:0x0084, B:29:0x008d, B:29:0x008d, B:51:0x00fe, B:51:0x00fe, B:33:0x009a, B:33:0x009a, B:35:0x00a7, B:35:0x00a7, B:37:0x00b9, B:37:0x00b9, B:38:0x00c2, B:38:0x00c2, B:42:0x00ce, B:42:0x00ce, B:46:0x00de, B:46:0x00de, B:50:0x00f2, B:50:0x00f2), top: B:63:0x0031, outer: #1 }] */
    public Bundle o() {
        x9.a1 a1Var = (x9.a1) this.f946d;
        if (((Bundle) this.f945c) == null) {
            String str = (String) this.f943a;
            SharedPreferences sharedPreferencesB = a1Var.B();
            x9.j1 j1Var = (x9.j1) a1Var.f20791a;
            String string = sharedPreferencesB.getString(str, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i4);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                r4.a();
                                                if (j1Var.f35597d.K(null, x9.e0.P0)) {
                                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                    int length = jSONArray2.length();
                                                    long[] jArr = new long[length];
                                                    for (int i10 = 0; i10 < length; i10++) {
                                                        jArr[i10] = jSONArray2.optLong(i10);
                                                    }
                                                    bundle.putLongArray(string2, jArr);
                                                }
                                            } else {
                                                x9.t0 t0Var = j1Var.f35599f;
                                                x9.j1.l(t0Var);
                                                t0Var.f35750f.f(string3, "Unrecognized persisted bundle type. Type");
                                            }
                                        } else if (string3.equals("ia")) {
                                            r4.a();
                                            if (j1Var.f35597d.K(null, x9.e0.P0)) {
                                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                                int length2 = jSONArray3.length();
                                                int[] iArr = new int[length2];
                                                for (int i11 = 0; i11 < length2; i11++) {
                                                    iArr[i11] = jSONArray3.optInt(i11);
                                                }
                                                bundle.putIntArray(string2, iArr);
                                            }
                                        } else {
                                            x9.t0 t0Var2 = j1Var.f35599f;
                                            x9.j1.l(t0Var2);
                                            t0Var2.f35750f.f(string3, "Unrecognized persisted bundle type. Type");
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        x9.t0 t0Var3 = j1Var.f35599f;
                                        x9.j1.l(t0Var3);
                                        t0Var3.f35750f.f(string3, "Unrecognized persisted bundle type. Type");
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    x9.t0 t0Var4 = j1Var.f35599f;
                                    x9.j1.l(t0Var4);
                                    t0Var4.f35750f.f(string3, "Unrecognized persisted bundle type. Type");
                                }
                            } else if (string3.equals("d")) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                x9.t0 t0Var5 = j1Var.f35599f;
                                x9.j1.l(t0Var5);
                                t0Var5.f35750f.f(string3, "Unrecognized persisted bundle type. Type");
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            x9.t0 t0Var6 = j1Var.f35599f;
                            x9.j1.l(t0Var6);
                            t0Var6.f35750f.e("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f945c = bundle;
                } catch (JSONException unused2) {
                    x9.t0 t0Var7 = j1Var.f35599f;
                    x9.j1.l(t0Var7);
                    t0Var7.f35750f.e("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.f945c) == null) {
                this.f945c = (Bundle) this.f944b;
            }
        }
        Bundle bundle2 = (Bundle) this.f945c;
        w8.z.h(bundle2);
        return new Bundle(bundle2);
    }

    public d4 p() throws GeneralSecurityException {
        Integer num = (Integer) this.f943a;
        if (num == null) {
            throw new GeneralSecurityException("Key size is not set");
        }
        if (((Integer) this.f944b) == null) {
            throw new GeneralSecurityException("IV size is not set");
        }
        if (((com.google.android.gms.internal.p000firebaseauthapi.e3) this.f946d) == null) {
            throw new GeneralSecurityException("Variant is not set");
        }
        if (((Integer) this.f945c) != null) {
            return new d4(num.intValue(), ((Integer) this.f944b).intValue(), ((Integer) this.f945c).intValue(), (com.google.android.gms.internal.p000firebaseauthapi.e3) this.f946d);
        }
        throw new GeneralSecurityException("Tag size is not set");
    }

    public void q(int i4) throws GeneralSecurityException {
        if (i4 != 12 && i4 != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i4)));
        }
        this.f944b = Integer.valueOf(i4);
    }

    public void r(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 24 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i4)));
        }
        this.f943a = Integer.valueOf(i4);
    }

    public void s(Bundle bundle) {
        String str = (String) this.f943a;
        x9.a1 a1Var = (x9.a1) this.f946d;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences sharedPreferencesB = a1Var.B();
        x9.j1 j1Var = (x9.j1) a1Var.f20791a;
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        if (bundle2.size() == 0) {
            editorEdit.remove(str);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        r4.a();
                        if (j1Var.f35597d.K(null, x9.e0.P0)) {
                            if (obj instanceof String) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "l");
                            } else if (obj instanceof int[]) {
                                jSONObject.put("v", Arrays.toString((int[]) obj));
                                jSONObject.put("t", "ia");
                            } else if (obj instanceof long[]) {
                                jSONObject.put("v", Arrays.toString((long[]) obj));
                                jSONObject.put("t", "la");
                            } else if (obj instanceof Double) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "d");
                            } else {
                                x9.t0 t0Var = j1Var.f35599f;
                                x9.j1.l(t0Var);
                                t0Var.f35750f.f(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                x9.t0 t0Var2 = j1Var.f35599f;
                                x9.j1.l(t0Var2);
                                t0Var2.f35750f.f(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e10) {
                        x9.t0 t0Var3 = j1Var.f35599f;
                        x9.j1.l(t0Var3);
                        t0Var3.f35750f.f(e10, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f945c = bundle2;
    }

    public void t() {
        this.f945c = 16;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        v7.n nVar;
        v7.n nVar2;
        RecaptchaAction recaptchaAction = (RecaptchaAction) this.f943a;
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f944b;
        String str = (String) this.f945c;
        r8.i iVar = (r8.i) this.f946d;
        if (task.isSuccessful()) {
            return Tasks.forResult(task.getResult());
        }
        Exception exception = task.getException();
        w8.z.h(exception);
        SparseArray sparseArray = com.google.android.gms.internal.p000firebaseauthapi.t.f16821a;
        if (!(exception instanceof za.h ? ((za.h) exception).f37077b.endsWith("MISSING_RECAPTCHA_TOKEN") : false)) {
            Log.e("RecaptchaCallWrapper", "Initial task failed for action " + String.valueOf(recaptchaAction) + "with exception - " + exception.getMessage());
            return Tasks.forException(exception);
        }
        if (Log.isLoggable("RecaptchaCallWrapper", 4)) {
            Log.i("RecaptchaCallWrapper", "Falling back to recaptcha enterprise flow for action ".concat(String.valueOf(recaptchaAction)));
        }
        synchronized (firebaseAuth) {
            nVar = firebaseAuth.j;
        }
        if (nVar == null) {
            ra.e eVar = firebaseAuth.f18324a;
            ab.w wVar = new ab.w();
            v7.n nVar3 = new v7.n();
            nVar3.f34143a = new Object();
            nVar3.f34144b = new HashMap();
            nVar3.f34146d = eVar;
            nVar3.f34147e = firebaseAuth;
            nVar3.f34148f = wVar;
            synchronized (firebaseAuth) {
                firebaseAuth.j = nVar3;
            }
        }
        synchronized (firebaseAuth) {
            nVar2 = firebaseAuth.j;
        }
        return nVar2.u(str, Boolean.FALSE, recaptchaAction).continueWithTask(iVar).continueWithTask(new ic.v(str, nVar2, recaptchaAction, iVar, 2));
    }

    public y2(x9.a1 a1Var, String str) {
        this.f946d = a1Var;
        w8.z.e(str);
        this.f943a = str;
        this.f944b = new Bundle();
    }

    public y2(int i4) {
        switch (i4) {
            case 9:
                this.f943a = new ArrayList();
                this.f944b = new HashMap();
                this.f945c = new HashMap();
                break;
            default:
                this.f943a = new HashMap();
                this.f944b = new HashMap();
                this.f945c = new HashMap();
                this.f946d = new HashMap();
                break;
        }
    }

    public y2(w8 w8Var) {
        this.f943a = new HashMap(w8Var.f16929a);
        this.f944b = new HashMap(w8Var.f16930b);
        this.f945c = new HashMap(w8Var.f16931c);
        this.f946d = new HashMap(w8Var.f16932d);
    }
}
