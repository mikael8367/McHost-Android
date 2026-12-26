package com.google.firebase.auth;

import ab.a;
import ab.d;
import ab.l;
import ab.o;
import ab.s;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import bc.b;
import bf.f1;
import cf.j3;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.p000firebaseauthapi.d0;
import com.google.android.gms.internal.p000firebaseauthapi.f;
import com.google.android.gms.internal.p000firebaseauthapi.p0;
import com.google.android.gms.internal.p000firebaseauthapi.r;
import com.google.android.gms.internal.p000firebaseauthapi.t;
import com.google.android.gms.internal.p000firebaseauthapi.y0;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import l.c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q5.j;
import ra.e;
import v7.n;
import w8.z;
import we.m;
import za.a0;
import za.b0;
import za.p;
import za.v;
import za.w;
import za.x;
import za.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseAuth implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f18324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f18325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f18326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f18327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f18328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f18329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f18330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f18331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f18332i;
    public n j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RecaptchaAction f18333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RecaptchaAction f18334l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RecaptchaAction f18335m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f18336n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final s f18337o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final b f18338p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f18339q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Executor f18340r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Executor f18341s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Executor f18342t;

    /* JADX WARN: Code duplicated, block: B:4:0x00bc  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "arg" is null
    	at jadx.core.dex.instructions.args.RegisterArg.sameCodeVar(RegisterArg.java:193)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.extractConstNumber(SwitchOverStringVisitor.java:369)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.collectPart1RegionCases(SwitchOverStringVisitor.java:207)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:108)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public FirebaseAuth(e eVar, b bVar, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, Executor executor3) {
        d dVarS;
        p0 p0VarE;
        int i4 = 1;
        f fVar = new f(i4, false);
        fVar.f16406b = new r(eVar, scheduledExecutorService);
        fVar.f16407c = executor;
        eVar.a();
        Context context = eVar.f31526a;
        String strF = eVar.f();
        m mVar = new m();
        z.h(context);
        z.e(strF);
        mVar.f35032b = strF;
        Context applicationContext = context.getApplicationContext();
        mVar.f35031a = applicationContext;
        mVar.f35033c = applicationContext.getSharedPreferences("com.google.firebase.auth.api.Store." + strF, 0);
        mVar.f35034d = new j0("StorageHelpers", new String[0]);
        s sVar = s.f371c;
        this.f18325b = new CopyOnWriteArrayList();
        this.f18326c = new CopyOnWriteArrayList();
        this.f18327d = new CopyOnWriteArrayList();
        this.f18330g = new Object();
        this.f18331h = new Object();
        this.f18333k = RecaptchaAction.custom("getOobCode");
        this.f18334l = RecaptchaAction.custom("signInWithPassword");
        this.f18335m = RecaptchaAction.custom("signUpPassword");
        RecaptchaAction.custom("sendVerificationCode");
        RecaptchaAction.custom("mfaSmsEnrollment");
        RecaptchaAction.custom("mfaSmsSignIn");
        this.f18324a = eVar;
        this.f18328e = fVar;
        this.f18336n = mVar;
        z.h(sVar);
        this.f18337o = sVar;
        this.f18338p = bVar;
        this.f18340r = executor;
        this.f18341s = executor2;
        this.f18342t = executor3;
        String strY = mVar.y("com.google.firebase.auth.FIREBASE_USER");
        if (TextUtils.isEmpty(strY)) {
            dVarS = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strY);
                if (jSONObject.has(HandleInvocationsFromAdViewer.KEY_AD_TYPE) && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE))) {
                    dVarS = mVar.s(jSONObject);
                } else {
                    dVarS = null;
                }
            } catch (Exception unused) {
                j0 j0Var = (j0) mVar.f35034d;
                Log.i((String) j0Var.f6014c, j0Var.k("Failed to restore user data from persistent storage.", new Object[0]));
            }
        }
        this.f18329f = dVarS;
        if (dVarS != null) {
            String strY2 = mVar.y("com.google.firebase.auth.GET_TOKEN_RESPONSE." + dVarS.f333b.f387a);
            if (strY2 != null) {
                try {
                    p0VarE = p0.e(strY2);
                } catch (com.google.android.gms.internal.p000firebaseauthapi.e unused2) {
                    j0 j0Var2 = (j0) mVar.f35034d;
                    Log.i((String) j0Var2.f6014c, j0Var2.k("Failed to restore token data from persistent storage.", new Object[0]));
                    p0VarE = null;
                }
            } else {
                p0VarE = null;
            }
            if (p0VarE != null) {
                h(this, this.f18329f, p0VarE, false, false);
            }
        }
        o oVar = this.f18337o.f372a;
        oVar.getClass();
        e eVar2 = this.f18324a;
        eVar2.a();
        SharedPreferences sharedPreferences = eVar2.f31526a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        String string = sharedPreferences.getString("firebaseAppName", "");
        eVar2.a();
        if (eVar2.f31527b.equals(string)) {
            if (!sharedPreferences.contains("verifyAssertionRequest")) {
                if (!sharedPreferences.contains("recaptchaToken")) {
                    if (sharedPreferences.contains("statusCode")) {
                        Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", ""), null, null);
                        oVar.f368b = sharedPreferences.getLong("timestamp", 0L);
                        o.b(sharedPreferences);
                        oVar.f367a = Tasks.forException(t.a(status));
                        return;
                    }
                    return;
                }
                String string2 = sharedPreferences.getString("recaptchaToken", "");
                String string3 = sharedPreferences.getString("operation", "");
                oVar.f368b = sharedPreferences.getLong("timestamp", 0L);
                string3.getClass();
                if (string3.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA")) {
                    Tasks.forResult(string2);
                }
                o.b(sharedPreferences);
                return;
            }
            String string4 = sharedPreferences.getString("verifyAssertionRequest", "");
            y0 y0Var = (y0) j3.g(string4 == null ? null : Base64.decode(string4, 10), y0.CREATOR);
            String string5 = sharedPreferences.getString("operation", "");
            String string6 = sharedPreferences.getString("tenantId", null);
            String string7 = sharedPreferences.getString("firebaseUserUid", "");
            oVar.f368b = sharedPreferences.getLong("timestamp", 0L);
            if (string6 != null) {
                z.e(string6);
                synchronized (this.f18331h) {
                    this.f18332i = string6;
                }
                y0Var.J = string6;
            }
            string5.getClass();
            switch (string5.hashCode()) {
                case -98509410:
                    i4 = !string5.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE") ? -1 : 0;
                    break;
                case 175006864:
                    if (!string5.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK")) {
                        i4 = -1;
                    }
                    break;
                case 1450464913:
                    i4 = !string5.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN") ? -1 : 2;
                    break;
                default:
                    i4 = -1;
                    break;
            }
            switch (i4) {
                case 0:
                    if (!this.f18329f.f333b.f387a.equals(string7)) {
                        oVar.f367a = null;
                    } else {
                        oVar.f367a = j(this.f18329f, za.z.g(y0Var));
                    }
                    break;
                case 1:
                    if (!this.f18329f.f333b.f387a.equals(string7)) {
                        oVar.f367a = null;
                    } else {
                        oVar.f367a = e(this.f18329f, za.z.g(y0Var));
                    }
                    break;
                case 2:
                    oVar.f367a = c(za.z.g(y0Var));
                    break;
                default:
                    oVar.f367a = null;
                    break;
            }
            o.b(sharedPreferences);
        }
    }

    public static void g(FirebaseAuth firebaseAuth, d dVar) {
        if (dVar != null) {
            Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + dVar.f333b.f387a + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        firebaseAuth.f18342t.execute(new b0(firebaseAuth));
    }

    public static FirebaseAuth getInstance(e eVar) {
        x xVar = (x) eVar.b(x.class);
        z.h(xVar);
        return xVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bf  */
    public static void h(FirebaseAuth firebaseAuth, d dVar, p0 p0Var, boolean z2, boolean z8) {
        boolean z10;
        boolean z11;
        boolean z12;
        ArrayList arrayList;
        boolean z13;
        boolean z14;
        ArrayList arrayList2;
        z.h(dVar);
        z.h(p0Var);
        d dVar2 = firebaseAuth.f18329f;
        boolean z15 = dVar2 != null && dVar.f333b.f387a.equals(dVar2.f333b.f387a);
        if (z15 || !z8) {
            d dVar3 = firebaseAuth.f18329f;
            if (dVar3 == null) {
                z11 = true;
                z10 = true;
            } else {
                z10 = (z15 && dVar3.f332a.f16705b.equals(p0Var.f16705b)) ? false : true;
                z11 = !z15;
            }
            d dVar4 = firebaseAuth.f18329f;
            String string = null;
            if (dVar4 == null) {
                firebaseAuth.f18329f = dVar;
            } else if (dVar.f333b.f387a.equals(dVar4 == null ? null : dVar4.f333b.f387a)) {
                firebaseAuth.f18329f.l(dVar.f336e);
                if (!dVar.h()) {
                    firebaseAuth.f18329f.D = Boolean.FALSE;
                }
                ab.n nVar = dVar.H;
                if (nVar != null) {
                    arrayList2 = new ArrayList();
                    Iterator it = nVar.f363a.iterator();
                    while (it.hasNext()) {
                        arrayList2.add((p) it.next());
                    }
                    Iterator it2 = nVar.f364b.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add((za.r) it2.next());
                    }
                } else {
                    arrayList2 = new ArrayList();
                }
                List arrayList3 = dVar.I;
                firebaseAuth.f18329f.m(arrayList2);
                d dVar5 = firebaseAuth.f18329f;
                if (arrayList3 == null) {
                    dVar5.getClass();
                    arrayList3 = new ArrayList();
                }
                dVar5.I = arrayList3;
            } else {
                firebaseAuth.f18329f = dVar;
            }
            if (z2) {
                m mVar = firebaseAuth.f18336n;
                d dVar6 = firebaseAuth.f18329f;
                mVar.getClass();
                z.h(dVar6);
                j0 j0Var = (j0) mVar.f35034d;
                JSONObject jSONObject = new JSONObject();
                if (dVar6 instanceof d) {
                    try {
                        jSONObject.put("cachedTokenState", dVar6.f332a.f());
                        e eVarE = e.e(dVar6.f334c);
                        eVarE.a();
                        jSONObject.put("applicationName", eVarE.f31527b);
                        jSONObject.put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, "com.google.firebase.auth.internal.DefaultFirebaseUser");
                        if (dVar6.f336e != null) {
                            JSONArray jSONArray = new JSONArray();
                            ArrayList arrayList4 = dVar6.f336e;
                            int size = arrayList4.size();
                            if (arrayList4.size() > 30) {
                                z13 = true;
                                Log.w((String) j0Var.f6014c, j0Var.k("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(arrayList4.size())));
                                size = 30;
                            } else {
                                z13 = true;
                            }
                            int i4 = 0;
                            boolean z16 = false;
                            while (true) {
                                if (i4 >= size) {
                                    z12 = z11;
                                    break;
                                }
                                ab.z zVar = (ab.z) arrayList4.get(i4);
                                z12 = z11;
                                if (zVar.f388b.equals("firebase")) {
                                    z16 = z13;
                                }
                                if (i4 == size - 1 && !z16) {
                                    break;
                                }
                                jSONArray.put(zVar.f());
                                i4++;
                                z11 = z12;
                            }
                            if (!z16) {
                                int i10 = size - 1;
                                while (true) {
                                    if (i10 >= arrayList4.size() || i10 < 0) {
                                        z14 = z16;
                                        break;
                                    }
                                    ab.z zVar2 = (ab.z) arrayList4.get(i10);
                                    if (zVar2.f388b.equals("firebase")) {
                                        jSONArray.put(zVar2.f());
                                        z14 = z13;
                                        break;
                                    } else {
                                        if (i10 == arrayList4.size() - 1) {
                                            jSONArray.put(zVar2.f());
                                        }
                                        i10++;
                                    }
                                }
                                if (!z14) {
                                    Log.w((String) j0Var.f6014c, j0Var.k("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", Integer.valueOf(arrayList4.size()), Integer.valueOf(size)));
                                    if (arrayList4.size() < 5) {
                                        StringBuilder sb2 = new StringBuilder("Provider user info list:\n");
                                        int size2 = arrayList4.size();
                                        int i11 = 0;
                                        while (i11 < size2) {
                                            Object obj = arrayList4.get(i11);
                                            i11++;
                                            sb2.append("Provider - " + ((ab.z) obj).f388b + "\n");
                                        }
                                        Log.w((String) j0Var.f6014c, j0Var.k(sb2.toString(), new Object[0]));
                                    }
                                }
                            }
                            jSONObject.put("userInfos", jSONArray);
                        } else {
                            z12 = z11;
                        }
                        jSONObject.put("anonymous", dVar6.h());
                        jSONObject.put("version", CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);
                        ab.e eVar = dVar6.E;
                        if (eVar != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("lastSignInTimestamp", eVar.f338a);
                                jSONObject2.put("creationTimestamp", eVar.f339b);
                            } catch (JSONException unused) {
                            }
                            jSONObject.put("userMetadata", jSONObject2);
                        }
                        ab.n nVar2 = dVar6.H;
                        if (nVar2 != null) {
                            arrayList = new ArrayList();
                            Iterator it3 = nVar2.f363a.iterator();
                            while (it3.hasNext()) {
                                arrayList.add((p) it3.next());
                            }
                            Iterator it4 = nVar2.f364b.iterator();
                            while (it4.hasNext()) {
                                arrayList.add((za.r) it4.next());
                            }
                        } else {
                            arrayList = new ArrayList();
                        }
                        if (!arrayList.isEmpty()) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                                jSONArray2.put(((za.n) arrayList.get(i12)).f());
                            }
                            jSONObject.put("userMultiFactorInfo", jSONArray2);
                        }
                        List list = dVar6.I;
                        if (list != null && !list.isEmpty()) {
                            JSONArray jSONArray3 = new JSONArray();
                            for (int i13 = 0; i13 < list.size(); i13++) {
                                y yVar = (y) list.get(i13);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("credentialId", yVar.f37124a);
                                jSONObject3.put(MediationMetaData.KEY_NAME, yVar.f37125b);
                                jSONObject3.put("displayName", yVar.f37126c);
                                jSONArray3.put(jSONObject3);
                            }
                            jSONObject.put("passkeyInfo", jSONArray3);
                        }
                        string = jSONObject.toString();
                    } catch (Exception e10) {
                        Log.wtf((String) j0Var.f6014c, j0Var.k("Failed to turn object into JSON", new Object[0]), e10);
                        throw new com.google.android.gms.internal.p000firebaseauthapi.e(e10);
                    }
                } else {
                    z12 = z11;
                }
                if (!TextUtils.isEmpty(string)) {
                    mVar.w("com.google.firebase.auth.FIREBASE_USER", string);
                }
            } else {
                z12 = z11;
            }
            if (z10) {
                d dVar7 = firebaseAuth.f18329f;
                if (dVar7 != null) {
                    dVar7.f332a = p0Var;
                }
                i(firebaseAuth, dVar7);
            }
            if (z12) {
                g(firebaseAuth, firebaseAuth.f18329f);
            }
            if (z2) {
                m mVar2 = firebaseAuth.f18336n;
                mVar2.getClass();
                mVar2.w(c.h("com.google.firebase.auth.GET_TOKEN_RESPONSE.", dVar.f333b.f387a), p0Var.f());
            }
            d dVar8 = firebaseAuth.f18329f;
            if (dVar8 != null) {
                if (firebaseAuth.f18339q == null) {
                    e eVar2 = firebaseAuth.f18324a;
                    z.h(eVar2);
                    firebaseAuth.f18339q = new j(eVar2);
                }
                j jVar = firebaseAuth.f18339q;
                p0 p0Var2 = dVar8.f332a;
                jVar.getClass();
                if (p0Var2 == null) {
                    return;
                }
                Long l10 = p0Var2.f16706c;
                long jLongValue = l10 == null ? 0L : l10.longValue();
                if (jLongValue <= 0) {
                    jLongValue = 3600;
                }
                long jLongValue2 = (jLongValue * 1000) + p0Var2.f16708e.longValue();
                ab.f fVar = (ab.f) jVar.f30337b;
                fVar.f341a = jLongValue2;
                fVar.f342b = -1L;
            }
        }
    }

    public static void i(FirebaseAuth firebaseAuth, d dVar) {
        if (dVar != null) {
            Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + dVar.f333b.f387a + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        String str = dVar != null ? dVar.f332a.f16705b : null;
        gc.b bVar = new gc.b();
        bVar.f22231a = str;
        firebaseAuth.f18342t.execute(new b0(firebaseAuth, bVar));
    }

    public final void a(f1 f1Var) {
        this.f18326c.add(f1Var);
        this.f18342t.execute(new u8.j(13, this, f1Var, false));
    }

    public d b() {
        return this.f18329f;
    }

    public Task c(g9.f fVar) {
        za.b bVar;
        g9.f fVarF = fVar.f();
        boolean z2 = fVarF instanceof za.c;
        String str = this.f18332i;
        if (z2) {
            za.c cVar = (za.c) fVarF;
            String str2 = cVar.f37070c;
            if (TextUtils.isEmpty(str2)) {
                String str3 = cVar.f37068a;
                String str4 = cVar.f37069b;
                z.h(str4);
                String str5 = this.f18332i;
                return new w(this, str3, false, null, str4, str5).y(this, str5, this.f18334l);
            }
            z.e(str2);
            int i4 = za.b.f37063c;
            z.e(str2);
            try {
                bVar = new za.b(str2);
            } catch (IllegalArgumentException unused) {
                bVar = null;
            }
            return (bVar == null || TextUtils.equals(str, bVar.f37065b)) ? new v(this, false, null, cVar).y(this, str, this.f18333k) : Tasks.forException(t.a(new Status(17072, null, null, null)));
        }
        boolean z8 = fVarF instanceof za.o;
        e eVar = this.f18324a;
        f fVar2 = this.f18328e;
        if (!z8) {
            za.f fVar3 = new za.f(this);
            fVar2.getClass();
            com.google.android.gms.internal.p000firebaseauthapi.n nVar = new com.google.android.gms.internal.p000firebaseauthapi.n(fVarF, str, 2);
            nVar.e(eVar);
            nVar.f16994e = fVar3;
            return fVar2.r(nVar);
        }
        za.f fVar4 = new za.f(this);
        fVar2.getClass();
        d0.f16301a.clear();
        com.google.android.gms.internal.p000firebaseauthapi.p pVar = new com.google.android.gms.internal.p000firebaseauthapi.p((za.o) fVarF, str, 1);
        pVar.e(eVar);
        pVar.f16994e = fVar4;
        return fVar2.r(pVar);
    }

    public void d() {
        m mVar = this.f18336n;
        z.h(mVar);
        SharedPreferences sharedPreferences = (SharedPreferences) mVar.f35033c;
        d dVar = this.f18329f;
        if (dVar != null) {
            sharedPreferences.edit().remove(c.h("com.google.firebase.auth.GET_TOKEN_RESPONSE.", dVar.f333b.f387a)).apply();
            this.f18329f = null;
        }
        sharedPreferences.edit().remove("com.google.firebase.auth.FIREBASE_USER").apply();
        i(this, null);
        g(this, null);
        j jVar = this.f18339q;
        if (jVar != null) {
            ab.f fVar = (ab.f) jVar.f30337b;
            fVar.f343c.removeCallbacks(fVar.f344d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ab.r, za.e] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Task e(d dVar, g9.f fVar) {
        z.h(fVar);
        z.h(dVar);
        if (fVar instanceof za.c) {
            return new a0(this, dVar, (za.c) fVar.f(), 0).y(this, dVar.f(), this.f18335m);
        }
        return this.f18328e.s(this.f18324a, dVar, fVar.f(), null, new za.e(this, 0));
    }

    public final Task f(d dVar, boolean z2) {
        if (dVar == null) {
            return Tasks.forException(t.a(new Status(17495, null, null, null)));
        }
        p0 p0Var = dVar.f332a;
        if (p0Var.zzg() && !z2) {
            return Tasks.forResult(l.a(p0Var.f16705b));
        }
        String str = p0Var.f16704a;
        za.e eVar = new za.e(this, 1);
        f fVar = this.f18328e;
        fVar.getClass();
        com.google.android.gms.internal.p000firebaseauthapi.l lVar = new com.google.android.gms.internal.p000firebaseauthapi.l(str, 0);
        lVar.e(this.f18324a);
        lVar.f16993d = dVar;
        lVar.f16994e = eVar;
        lVar.f16995f = eVar;
        return fVar.r(lVar);
    }

    public final Task j(d dVar, za.z zVar) {
        za.b bVar;
        z.h(dVar);
        g9.f fVarF = zVar.f();
        boolean z2 = fVarF instanceof za.c;
        String str = this.f18332i;
        if (z2) {
            za.c cVar = (za.c) fVarF;
            if ("password".equals(!TextUtils.isEmpty(cVar.f37069b) ? "password" : "emailLink")) {
                String str2 = cVar.f37068a;
                String str3 = cVar.f37069b;
                z.e(str3);
                String strF = dVar.f();
                return new w(this, str2, true, dVar, str3, strF).y(this, strF, this.f18334l);
            }
            String str4 = cVar.f37070c;
            z.e(str4);
            int i4 = za.b.f37063c;
            z.e(str4);
            try {
                bVar = new za.b(str4);
            } catch (IllegalArgumentException unused) {
                bVar = null;
            }
            return (bVar == null || TextUtils.equals(str, bVar.f37065b)) ? new v(this, true, dVar, cVar).y(this, str, this.f18333k) : Tasks.forException(t.a(new Status(17072, null, null, null)));
        }
        boolean z8 = fVarF instanceof za.o;
        e eVar = this.f18324a;
        f fVar = this.f18328e;
        if (z8) {
            za.e eVar2 = new za.e(this, 0);
            fVar.getClass();
            d0.f16301a.clear();
            com.google.android.gms.internal.p000firebaseauthapi.p pVar = new com.google.android.gms.internal.p000firebaseauthapi.p((za.o) fVarF, str, 0);
            pVar.e(eVar);
            pVar.f16993d = dVar;
            pVar.f16994e = eVar2;
            pVar.f16995f = eVar2;
            return fVar.r(pVar);
        }
        String strF2 = dVar.f();
        za.e eVar3 = new za.e(this, 0);
        fVar.getClass();
        com.google.android.gms.internal.p000firebaseauthapi.n nVar = new com.google.android.gms.internal.p000firebaseauthapi.n(fVarF, strF2, 1);
        nVar.e(eVar);
        nVar.f16993d = dVar;
        nVar.f16994e = eVar3;
        nVar.f16995f = eVar3;
        return fVar.r(nVar);
    }

    public static FirebaseAuth getInstance() {
        x xVar = (x) e.d().b(x.class);
        z.h(xVar);
        return xVar.a();
    }
}
