package ve;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import cf.n5;
import cf.uj;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONException;
import org.json.JSONObject;
import qf.a6;
import s.f0;
import xg.h1;
import xg.s0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f34319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6 f34320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.b f34321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f34322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f34323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f34324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile long f34325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h1 f34326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile long f34327i;
    public volatile boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f34328k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f34329l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f34330m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f34331n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f34332o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f34333p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SharedPreferences f34334q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s0 f34335r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final xg.g f34336s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final xg.g f34337t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final xg.g f34338u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final b5.l f34339v;

    public d0(Context context, a6 api) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(api, "api");
        this.f34319a = context;
        this.f34320b = api;
        this.f34321c = new dh.b();
        h1 h1VarC = xg.k.c(0L);
        this.f34322d = h1VarC;
        h1 h1VarC2 = xg.k.c(0);
        this.f34323e = h1VarC2;
        h1 h1VarC3 = xg.k.c(Boolean.FALSE);
        this.f34324f = h1VarC3;
        this.f34325g = 7200L;
        h1 h1VarC4 = xg.k.c(0L);
        this.f34326h = h1VarC4;
        this.f34327i = 1800L;
        this.f34334q = context.getSharedPreferences("time_lease_recovery", 0);
        this.f34335r = new s0(h1VarC);
        ag.c cVar = null;
        d6.f fVar = new d6.f(new uj(2, cVar, 3));
        int i4 = 3;
        xg.g gVarM = xg.k.m(new b5.l(h1VarC4, fVar, new u(i4, cVar, 1)));
        this.f34336s = gVarM;
        this.f34337t = xg.k.m(new b5.l(gVarM, h1VarC, new u(i4, cVar, 0)));
        xg.g gVarM2 = xg.k.m(new b5.l(h1VarC3, fVar, new s(this, null)));
        this.f34338u = gVarM2;
        this.f34339v = new b5.l(gVarM2, h1VarC2, new z(this, null));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a7 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:13:0x002b, B:32:0x009a, B:34:0x00a7, B:36:0x00b2), top: B:41:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, boolean z2, cg.c cVar) throws Throwable {
        m mVar;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        long j;
        JSONObject jSONObject;
        long jOptLong;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.D = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f34382f;
        bg.a aVar = bg.a.f2840a;
        int i11 = mVar.D;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mVar.f34377a = str;
                mutex = this.f34321c;
                mVar.f34378b = mutex;
                mVar.f34379c = z2;
                i4 = 0;
                mVar.f34380d = 0;
                mVar.D = 1;
                if (mutex.I(mVar) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = mVar.f34381e;
                mutex2 = mVar.f34378b;
                try {
                    n5.y(obj);
                    jSONObject = (JSONObject) obj;
                    b(jSONObject, j);
                    if (jSONObject.optBoolean("credited")) {
                        jOptLong = jSONObject.optLong("fallbackSeconds", 1800L);
                    } else {
                        jOptLong = 0;
                    }
                    Long l10 = new Long(jOptLong);
                    mutex2.Q(null);
                    return l10;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.Q(null);
                    throw th;
                }
            }
            int i12 = mVar.f34380d;
            z2 = mVar.f34379c;
            Mutex mutex3 = mVar.f34378b;
            String str2 = mVar.f34377a;
            n5.y(obj);
            mutex = mutex3;
            i4 = i12;
            str = str2;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            JSONObject jSONObjectPut = new JSONObject().put("nonce", str);
            if (z2) {
                jSONObjectPut.put("reason", "closed");
            }
            a6 a6Var = this.f34320b;
            kotlin.jvm.internal.m.c(jSONObjectPut);
            mVar.f34377a = null;
            mVar.f34378b = mutex;
            mVar.f34379c = z2;
            mVar.f34380d = i4;
            mVar.f34381e = jElapsedRealtime;
            mVar.D = 2;
            Object objA = a6Var.a("ad-fallback", jSONObjectPut, mVar);
            if (objA != aVar) {
                mutex2 = mutex;
                obj = objA;
                j = jElapsedRealtime;
                jSONObject = (JSONObject) obj;
                b(jSONObject, j);
                if (jSONObject.optBoolean("credited")) {
                    jOptLong = jSONObject.optLong("fallbackSeconds", 1800L);
                } else {
                    jOptLong = 0;
                }
                Long l11 = new Long(jOptLong);
                mutex2.Q(null);
                return l11;
            }
            return aVar;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.Q(null);
            throw th;
        }
    }

    public final void b(JSONObject jSONObject, long j) throws JSONException {
        this.f34328k = jSONObject.getString("verifiedUid");
        h1 h1Var = this.f34322d;
        long j10 = jSONObject.getLong("seconds");
        if (j10 < 0) {
            j10 = 0;
        }
        Long lValueOf = Long.valueOf(j10);
        h1Var.getClass();
        h1Var.k(null, lValueOf);
        h1 h1Var2 = this.f34324f;
        Boolean boolValueOf = Boolean.valueOf(jSONObject.getBoolean("premium"));
        h1Var2.getClass();
        h1Var2.k(null, boolValueOf);
        h1 h1Var3 = this.f34323e;
        int iOptInt = jSONObject.optInt("extraSlots", 0);
        Integer numValueOf = Integer.valueOf(iOptInt >= 0 ? iOptInt : 0);
        h1Var3.getClass();
        h1Var3.k(null, numValueOf);
        if (jSONObject.has("playWindowSeconds")) {
            this.j = true;
            h1 h1Var4 = this.f34326h;
            long j11 = jSONObject.getLong("playWindowSeconds");
            Long lValueOf2 = Long.valueOf(((j11 >= 0 ? j11 : 0L) * ((long) 1000)) + j);
            h1Var4.getClass();
            h1Var4.k(null, lValueOf2);
            jSONObject.optLong("playWindowAdSeconds", 7200L);
            this.f34327i = jSONObject.optLong("playWindowExtendBeforeSeconds", 1800L);
        }
        this.f34329l = ((long) 3600000) + j;
        if (jSONObject.has("leaseSeconds")) {
            this.f34330m = (jSONObject.getLong("leaseSeconds") * ((long) 1000)) + j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00be A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:40:0x00e9, B:21:0x0051, B:34:0x008e, B:36:0x00be, B:43:0x00fc, B:44:0x0103, B:28:0x0077, B:30:0x007b, B:45:0x0104, B:46:0x010b), top: B:49:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc A[Catch: all -> 0x003e, TRY_ENTER, TryCatch #0 {all -> 0x003e, blocks: (B:14:0x0039, B:40:0x00e9, B:21:0x0051, B:34:0x008e, B:36:0x00be, B:43:0x00fc, B:44:0x0103, B:28:0x0077, B:30:0x007b, B:45:0x0104, B:46:0x010b), top: B:49:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int, kotlinx.coroutines.sync.Mutex] */
    public final Object c(String str, cg.c cVar) {
        n nVar;
        Mutex mutex;
        int i4;
        String str2;
        int i10;
        String string;
        SharedPreferences.Editor editorEdit;
        long jElapsedRealtime;
        Object objA;
        String str3;
        String str4;
        long j;
        d0 d0Var;
        a6 a6Var = this.f34320b;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i11 = nVar.F;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                nVar.F = i11 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object obj = nVar.D;
        bg.a aVar = bg.a.f2840a;
        ?? r7 = nVar.F;
        int i12 = 0;
        try {
            if (r7 == 0) {
                n5.y(obj);
                nVar.f34383a = str;
                dh.b bVar = this.f34321c;
                nVar.f34384b = bVar;
                nVar.f34387e = 0;
                nVar.F = 1;
                if (bVar.I(nVar) != aVar) {
                    mutex = bVar;
                    i4 = 0;
                }
                return aVar;
            }
            if (r7 == 1) {
                int i13 = nVar.f34387e;
                mutex = nVar.f34384b;
                String str5 = nVar.f34383a;
                n5.y(obj);
                i4 = i13;
                str = str5;
            } else {
                if (r7 == 2) {
                    i12 = nVar.f34388f;
                    i10 = nVar.f34387e;
                    mutex = nVar.f34384b;
                    str2 = nVar.f34383a;
                    n5.y(obj);
                    string = UUID.randomUUID().toString();
                    kotlin.jvm.internal.m.e(string, "toString(...)");
                    editorEdit = this.f34334q.edit();
                    a6Var.getClass();
                    if (editorEdit.putString("uid", a6.b()).putString("run", string).putString("server", str2).commit()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    JSONObject jSONObjectM = m("lease", string, str2);
                    kotlin.jvm.internal.m.e(jSONObjectM, "payload(...)");
                    nVar.f34383a = str2;
                    nVar.f34384b = mutex;
                    nVar.f34385c = string;
                    nVar.f34386d = this;
                    nVar.f34387e = i10;
                    nVar.f34388f = i12;
                    nVar.C = jElapsedRealtime;
                    nVar.F = 3;
                    objA = a6Var.a("run", jSONObjectM, nVar);
                    if (objA != aVar) {
                        str3 = string;
                        str4 = str2;
                        j = jElapsedRealtime;
                        obj = objA;
                        d0Var = this;
                    }
                    return aVar;
                }
                if (r7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = nVar.C;
                d0Var = nVar.f34386d;
                str3 = nVar.f34385c;
                mutex = nVar.f34384b;
                str4 = nVar.f34383a;
                n5.y(obj);
            }
            d0Var.b((JSONObject) obj, j);
            this.f34332o = str3;
            this.f34333p = str4;
            this.f34331n = 0L;
            vf.r rVar = vf.r.f34459a;
            mutex.Q(null);
            return rVar;
            if (this.f34332o != null) {
                throw new IllegalStateException("A server time session is already active.");
            }
            nVar.f34383a = str;
            nVar.f34384b = mutex;
            nVar.f34387e = i4;
            nVar.f34388f = 0;
            nVar.F = 2;
            if (s(nVar) != aVar) {
                str2 = str;
                i10 = i4;
                string = UUID.randomUUID().toString();
                kotlin.jvm.internal.m.e(string, "toString(...)");
                editorEdit = this.f34334q.edit();
                a6Var.getClass();
                if (editorEdit.putString("uid", a6.b()).putString("run", string).putString("server", str2).commit()) {
                    throw new IllegalStateException("Check failed.");
                }
                jElapsedRealtime = SystemClock.elapsedRealtime();
                JSONObject jSONObjectM2 = m("lease", string, str2);
                kotlin.jvm.internal.m.e(jSONObjectM2, "payload(...)");
                nVar.f34383a = str2;
                nVar.f34384b = mutex;
                nVar.f34385c = string;
                nVar.f34386d = this;
                nVar.f34387e = i10;
                nVar.f34388f = i12;
                nVar.C = jElapsedRealtime;
                nVar.F = 3;
                objA = a6Var.a("run", jSONObjectM2, nVar);
                if (objA != aVar) {
                    str3 = string;
                    str4 = str2;
                    j = jElapsedRealtime;
                    obj = objA;
                    d0Var = this;
                    d0Var.b((JSONObject) obj, j);
                    this.f34332o = str3;
                    this.f34333p = str4;
                    this.f34331n = 0L;
                    vf.r rVar2 = vf.r.f34459a;
                    mutex.Q(null);
                    return rVar2;
                }
            }
            return aVar;
        } catch (Throwable th2) {
            r7.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d7 A[Catch: all -> 0x0039, TryCatch #5 {all -> 0x0039, blocks: (B:13:0x0034, B:40:0x00be, B:46:0x00c9, B:48:0x00cb, B:61:0x011c, B:51:0x00d7, B:53:0x00e5, B:55:0x00f9, B:58:0x010d), top: B:70:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5 A[Catch: all -> 0x0039, TryCatch #5 {all -> 0x0039, blocks: (B:13:0x0034, B:40:0x00be, B:46:0x00c9, B:48:0x00cb, B:61:0x011c, B:51:0x00d7, B:53:0x00e5, B:55:0x00f9, B:58:0x010d), top: B:70:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [qf.a6] */
    /* JADX WARN: Type inference failed for: r0v4, types: [dh.b, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r2v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ag.c, cg.c, ve.o] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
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
    public final Object d(long j, cg.c cVar) throws Throwable {
        ?? oVar;
        long j10;
        ?? r11;
        int i4;
        ?? r7;
        ?? r10;
        d0 d0Var;
        long j11;
        boolean z2;
        ?? r12;
        long jLongValue;
        if (cVar instanceof o) {
            o oVar2 = (o) cVar;
            int i10 = oVar2.D;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar2.D = i10 - Integer.MIN_VALUE;
                oVar = oVar2;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objA = oVar.f34394f;
        bg.a aVar = bg.a.f2840a;
        int i11 = oVar.D;
        try {
            try {
                if (i11 == 0) {
                    n5.y(objA);
                    ?? r13 = this.f34321c;
                    oVar.f34391c = r13;
                    j10 = j;
                    oVar.f34389a = j10;
                    oVar.f34393e = 0;
                    oVar.D = 1;
                    if (r13.I(oVar) != aVar) {
                        r11 = r13;
                        i4 = 0;
                    }
                    return aVar;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j11 = oVar.f34390b;
                    j10 = oVar.f34389a;
                    d0Var = oVar.f34392d;
                    r10 = oVar.f34391c;
                    try {
                        n5.y(objA);
                        r10 = r10;
                        d0Var.b((JSONObject) objA, j11);
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception unused) {
                    }
                    r7 = r10;
                    if (SystemClock.elapsedRealtime() >= this.f34330m) {
                        z2 = false;
                        r12 = r7;
                    } else {
                        if (!((Boolean) this.f34324f.getValue()).booleanValue() && ((Number) this.f34326h.getValue()).longValue() <= SystemClock.elapsedRealtime()) {
                            h1 h1Var = this.f34322d;
                            jLongValue = ((Number) h1Var.getValue()).longValue() - j10;
                            if (jLongValue < 0) {
                                jLongValue = 0;
                            }
                            Long l10 = new Long(jLongValue);
                            h1Var.getClass();
                            h1Var.k(null, l10);
                        }
                        z2 = true;
                        r12 = r10;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    r12.Q(null);
                    return boolValueOf;
                }
                i4 = oVar.f34393e;
                j10 = oVar.f34389a;
                Mutex mutex = oVar.f34391c;
                n5.y(objA);
                r11 = mutex;
                if (f() && this.f34332o != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (jElapsedRealtime >= this.f34330m - ((long) 30000) && jElapsedRealtime >= this.f34331n) {
                        this.f34331n = ((long) UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) + jElapsedRealtime;
                        try {
                            ?? r14 = this.f34320b;
                            String str = this.f34332o;
                            kotlin.jvm.internal.m.c(str);
                            String str2 = this.f34333p;
                            kotlin.jvm.internal.m.c(str2);
                            JSONObject jSONObjectM = m("lease", str, str2);
                            kotlin.jvm.internal.m.e(jSONObjectM, "payload(...)");
                            oVar.f34391c = r11;
                            oVar.f34392d = this;
                            oVar.f34389a = j10;
                            oVar.f34393e = i4;
                            oVar.f34390b = jElapsedRealtime;
                            oVar.D = 2;
                            objA = r14.a("run", jSONObjectM, oVar);
                            if (objA != aVar) {
                                d0Var = this;
                                r10 = r11;
                                j11 = jElapsedRealtime;
                                d0Var.b((JSONObject) objA, j11);
                                r7 = r10;
                                if (SystemClock.elapsedRealtime() >= this.f34330m) {
                                    if (!((Boolean) this.f34324f.getValue()).booleanValue()) {
                                        h1 h1Var2 = this.f34322d;
                                        jLongValue = ((Number) h1Var2.getValue()).longValue() - j10;
                                        if (jLongValue < 0) {
                                            jLongValue = 0;
                                        }
                                        Long l11 = new Long(jLongValue);
                                        h1Var2.getClass();
                                        h1Var2.k(null, l11);
                                    }
                                    z2 = true;
                                    r12 = r10;
                                }
                                Boolean boolValueOf2 = Boolean.valueOf(z2);
                                r12.Q(null);
                                return boolValueOf2;
                            }
                            return aVar;
                        } catch (CancellationException e11) {
                            throw e11;
                        } catch (Exception unused2) {
                            r10 = r11;
                        }
                    }
                    r10 = r11;
                    r7 = r10;
                    if (SystemClock.elapsedRealtime() >= this.f34330m) {
                        if (!((Boolean) this.f34324f.getValue()).booleanValue()) {
                            h1 h1Var3 = this.f34322d;
                            jLongValue = ((Number) h1Var3.getValue()).longValue() - j10;
                            if (jLongValue < 0) {
                                jLongValue = 0;
                            }
                            Long l12 = new Long(jLongValue);
                            h1Var3.getClass();
                            h1Var3.k(null, l12);
                        }
                        z2 = true;
                        r12 = r10;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z2);
                    r12.Q(null);
                    return boolValueOf3;
                }
                r7 = r11;
                z2 = false;
                r12 = r7;
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                r12.Q(null);
                return boolValueOf4;
            } catch (Throwable th2) {
                th = th2;
                oVar = r11;
                oVar.Q(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0096 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:27:0x008b, B:29:0x0096, B:30:0x00a0), top: B:37:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object e(String str, cg.c cVar) throws Throwable {
        p pVar;
        Mutex mutex;
        int i4;
        Throwable th2;
        Mutex mutex2;
        long j;
        JSONObject jSONObject;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.C = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object obj = pVar.f34399e;
        bg.a aVar = bg.a.f2840a;
        int i11 = pVar.C;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f34321c;
                pVar.f34395a = str;
                pVar.f34396b = mutex;
                i4 = 0;
                pVar.f34397c = 0;
                pVar.C = 1;
                if (mutex.I(pVar) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = pVar.f34398d;
                mutex2 = pVar.f34396b;
                try {
                    n5.y(obj);
                    jSONObject = (JSONObject) obj;
                    b(jSONObject, j);
                    if (jSONObject.optBoolean("credited")) {
                        this.f34325g = jSONObject.optLong("rewardSeconds", 7200L);
                    }
                    Boolean boolValueOf = Boolean.valueOf(jSONObject.getBoolean("credited"));
                    mutex2.Q(null);
                    return boolValueOf;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            int i12 = pVar.f34397c;
            Mutex mutex3 = pVar.f34396b;
            String str2 = pVar.f34395a;
            n5.y(obj);
            mutex = mutex3;
            i4 = i12;
            str = str2;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a6 a6Var = this.f34320b;
            JSONObject jSONObjectPut = new JSONObject().put("nonce", str);
            kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
            pVar.f34395a = null;
            pVar.f34396b = mutex;
            pVar.f34397c = i4;
            pVar.f34398d = jElapsedRealtime;
            pVar.C = 2;
            Object objA = a6Var.a("reward-status", jSONObjectPut, pVar);
            if (objA != aVar) {
                Mutex mutex4 = mutex;
                obj = objA;
                mutex2 = mutex4;
                j = jElapsedRealtime;
                jSONObject = (JSONObject) obj;
                b(jSONObject, j);
                if (jSONObject.optBoolean("credited")) {
                    this.f34325g = jSONObject.optLong("rewardSeconds", 7200L);
                }
                Boolean boolValueOf2 = Boolean.valueOf(jSONObject.getBoolean("credited"));
                mutex2.Q(null);
                return boolValueOf2;
            }
            return aVar;
        } catch (Throwable th4) {
            Mutex mutex5 = mutex;
            th2 = th4;
            mutex2 = mutex5;
            mutex2.Q(null);
            throw th2;
        }
    }

    public final boolean f() {
        String str = this.f34328k;
        if (str == null) {
            return false;
        }
        this.f34320b.getClass();
        return str.equals(a6.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(cg.c cVar) throws Throwable {
        q qVar;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        String str;
        d0 d0Var;
        long j;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.C;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.C = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object obj = qVar.f34405e;
        bg.a aVar = bg.a.f2840a;
        int i11 = qVar.C;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f34321c;
                qVar.f34401a = mutex;
                i4 = 0;
                qVar.f34403c = 0;
                qVar.C = 1;
                if (mutex.I(qVar) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = qVar.f34404d;
                d0Var = qVar.f34402b;
                mutex2 = qVar.f34401a;
                try {
                    n5.y(obj);
                    d0Var.b((JSONObject) obj, j);
                    this.f34334q.edit().remove("uid").remove("run").remove("server").commit();
                    mutex = mutex2;
                    mutex2 = mutex;
                    vf.r rVar = vf.r.f34459a;
                    mutex2.Q(null);
                    return rVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = qVar.f34403c;
            Mutex mutex3 = qVar.f34401a;
            n5.y(obj);
            mutex = mutex3;
            String str2 = this.f34332o;
            if (str2 != null && (str = this.f34333p) != null) {
                this.f34332o = null;
                this.f34333p = null;
                this.f34330m = 0L;
                if (f()) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    a6 a6Var = this.f34320b;
                    JSONObject jSONObjectM = m("stop", str2, str);
                    kotlin.jvm.internal.m.e(jSONObjectM, "payload(...)");
                    qVar.f34401a = mutex;
                    qVar.f34402b = this;
                    qVar.f34403c = i4;
                    qVar.f34404d = jElapsedRealtime;
                    qVar.C = 2;
                    Object objA = a6Var.a("run", jSONObjectM, qVar);
                    if (objA != aVar) {
                        mutex2 = mutex;
                        obj = objA;
                        d0Var = this;
                        j = jElapsedRealtime;
                        d0Var.b((JSONObject) obj, j);
                        this.f34334q.edit().remove("uid").remove("run").remove("server").commit();
                        mutex = mutex2;
                    }
                    return aVar;
                }
            }
            mutex2 = mutex;
            vf.r rVar2 = vf.r.f34459a;
            mutex2.Q(null);
            return rVar2;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(cg.c cVar) {
        r rVar;
        int iIntValue;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i4 = rVar.f34409c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                rVar.f34409c = i4 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, cVar);
            }
        } else {
            rVar = new r(this, cVar);
        }
        Object objK = rVar.f34407a;
        Object obj = bg.a.f2840a;
        int i10 = rVar.f34409c;
        if (i10 == 0) {
            n5.y(objK);
            rVar.f34409c = 1;
            objK = k();
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objK);
        }
        if (((Boolean) objK).booleanValue()) {
            iIntValue = 999;
        } else {
            iIntValue = (f() ? ((Number) this.f34323e.getValue()).intValue() : 0) + 2;
        }
        return new Integer(iIntValue);
    }

    public final Long i() {
        return new Long(f() ? ((Number) this.f34322d.getValue()).longValue() : 0L);
    }

    public final void j() {
        this.f34328k = null;
        this.f34329l = 0L;
        h1 h1Var = this.f34324f;
        Boolean bool = Boolean.FALSE;
        h1Var.getClass();
        h1Var.k(null, bool);
        h1 h1Var2 = this.f34322d;
        h1Var2.getClass();
        h1Var2.k(null, 0L);
        h1 h1Var3 = this.f34323e;
        h1Var3.getClass();
        h1Var3.k(null, 0);
        h1 h1Var4 = this.f34326h;
        h1Var4.getClass();
        h1Var4.k(null, 0L);
        a6 a6Var = this.f34320b;
        a6Var.f30516d.j(null);
        a6Var.f30518f = false;
    }

    public final Boolean k() {
        return Boolean.valueOf(f() && ((Boolean) this.f34324f.getValue()).booleanValue() && SystemClock.elapsedRealtime() < this.f34329l);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(cg.c cVar) throws Throwable {
        t tVar;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        long j;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f34418f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f34418f = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object obj = tVar.f34416d;
        bg.a aVar = bg.a.f2840a;
        int i11 = tVar.f34418f;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f34321c;
                tVar.f34413a = mutex;
                i4 = 0;
                tVar.f34414b = 0;
                tVar.f34418f = 1;
                if (mutex.I(tVar) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = tVar.f34415c;
                mutex2 = tVar.f34413a;
                try {
                    n5.y(obj);
                    JSONObject jSONObject = (JSONObject) obj;
                    b(jSONObject, j);
                    Long l10 = new Long(jSONObject.optLong("welcomeSeconds"));
                    mutex2.Q(null);
                    return l10;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = tVar.f34414b;
            Mutex mutex3 = tVar.f34413a;
            n5.y(obj);
            mutex = mutex3;
            JSONObject jSONObject2 = new JSONObject();
            String strM = qf.t.m(this.f34319a);
            if (strM != null) {
                jSONObject2.put("device", strM);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a6 a6Var = this.f34320b;
            tVar.f34413a = mutex;
            tVar.f34414b = i4;
            tVar.f34415c = jElapsedRealtime;
            tVar.f34418f = 2;
            Object objA = a6Var.a("welcome", jSONObject2, tVar);
            if (objA != aVar) {
                mutex2 = mutex;
                obj = objA;
                j = jElapsedRealtime;
                JSONObject jSONObject3 = (JSONObject) obj;
                b(jSONObject3, j);
                Long l11 = new Long(jSONObject3.optLong("welcomeSeconds"));
                mutex2.Q(null);
                return l11;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    public final JSONObject m(String str, String str2, String str3) throws JSONException {
        String strM;
        JSONObject jSONObjectPut = f0.t(HandleInvocationsFromAdViewer.KEY_ACTION, str, "runId", str2).put("serverId", str3);
        if (str.equals("lease") && (strM = qf.t.m(this.f34319a)) != null) {
            jSONObjectPut.put("device", strM);
        }
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(cg.c cVar) {
        v vVar;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            int i4 = vVar.f34424c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                vVar.f34424c = i4 - Integer.MIN_VALUE;
            } else {
                vVar = new v(this, cVar);
            }
        } else {
            vVar = new v(this, cVar);
        }
        Object objI = vVar.f34422a;
        Object obj = bg.a.f2840a;
        int i10 = vVar.f34424c;
        if (i10 == 0) {
            n5.y(objI);
            vVar.f34424c = 1;
            objI = i();
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objI);
        }
        return new Long(u() + ((Number) objI).longValue());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(cg.c cVar) throws Throwable {
        w wVar;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        Object objA;
        if (cVar instanceof w) {
            wVar = (w) cVar;
            int i10 = wVar.f34430f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                wVar.f34430f = i10 - Integer.MIN_VALUE;
            } else {
                wVar = new w(this, cVar);
            }
        } else {
            wVar = new w(this, cVar);
        }
        Object obj = wVar.f34428d;
        Object obj2 = bg.a.f2840a;
        int i11 = wVar.f34430f;
        int i12 = 0;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f34321c;
                wVar.f34425a = mutex;
                wVar.f34426b = 0;
                wVar.f34430f = 1;
                if (mutex.I(wVar) != obj2) {
                    i4 = 0;
                }
                return obj2;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = wVar.f34425a;
                    try {
                        n5.y(obj);
                        String string = ((JSONObject) obj).getString("nonce");
                        mutex2.Q(null);
                        kotlin.jvm.internal.m.c(string);
                        return string;
                    } catch (Throwable th3) {
                        th2 = th3;
                        mutex2.Q(null);
                        throw th2;
                    }
                }
                i12 = wVar.f34427c;
                i4 = wVar.f34426b;
                Mutex mutex3 = wVar.f34425a;
                try {
                    n5.y(obj);
                    mutex = mutex3;
                    a6 a6Var = this.f34320b;
                    JSONObject jSONObjectPut = new JSONObject().put("kind", "window");
                    kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                    wVar.f34425a = mutex;
                    wVar.f34426b = i4;
                    wVar.f34427c = i12;
                    wVar.f34430f = 3;
                    objA = a6Var.a("reward-intent", jSONObjectPut, wVar);
                    if (objA != obj2) {
                        mutex2 = mutex;
                        obj = objA;
                        String string2 = ((JSONObject) obj).getString("nonce");
                        mutex2.Q(null);
                        kotlin.jvm.internal.m.c(string2);
                        return string2;
                    }
                    return obj2;
                } catch (Throwable th4) {
                    th2 = th4;
                    mutex2 = mutex3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = wVar.f34426b;
            Mutex mutex4 = wVar.f34425a;
            n5.y(obj);
            mutex = mutex4;
            wVar.f34425a = mutex;
            wVar.f34426b = i4;
            wVar.f34427c = 0;
            wVar.f34430f = 2;
            if (s(wVar) != obj2) {
                a6 a6Var2 = this.f34320b;
                JSONObject jSONObjectPut2 = new JSONObject().put("kind", "window");
                kotlin.jvm.internal.m.e(jSONObjectPut2, "put(...)");
                wVar.f34425a = mutex;
                wVar.f34426b = i4;
                wVar.f34427c = i12;
                wVar.f34430f = 3;
                objA = a6Var2.a("reward-intent", jSONObjectPut2, wVar);
                if (objA != obj2) {
                    mutex2 = mutex;
                    obj = objA;
                    String string3 = ((JSONObject) obj).getString("nonce");
                    mutex2.Q(null);
                    kotlin.jvm.internal.m.c(string3);
                    return string3;
                }
            }
            return obj2;
        } catch (Throwable th5) {
            mutex2 = mutex;
            th2 = th5;
            mutex2.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(String str, cg.c cVar) {
        x xVar;
        if (cVar instanceof x) {
            xVar = (x) cVar;
            int i4 = xVar.f34433c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xVar.f34433c = i4 - Integer.MIN_VALUE;
            } else {
                xVar = new x(this, cVar);
            }
        } else {
            xVar = new x(this, cVar);
        }
        Object objA = xVar.f34431a;
        bg.a aVar = bg.a.f2840a;
        int i10 = xVar.f34433c;
        try {
            if (i10 == 0) {
                n5.y(objA);
                a6 a6Var = this.f34320b;
                JSONObject jSONObjectPut = new JSONObject().put(MediationMetaData.KEY_NAME, str);
                kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                xVar.f34433c = 1;
                objA = a6Var.a("metric", jSONObjectPut, xVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objA);
            }
        } catch (Throwable th2) {
            n5.i(th2);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(String str, long j, cg.c cVar) {
        y yVar;
        if (cVar instanceof y) {
            yVar = (y) cVar;
            int i4 = yVar.f34436c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                yVar.f34436c = i4 - Integer.MIN_VALUE;
            } else {
                yVar = new y(this, cVar);
            }
        } else {
            yVar = new y(this, cVar);
        }
        Object obj = yVar.f34434a;
        Object obj2 = bg.a.f2840a;
        int i10 = yVar.f34436c;
        try {
            if (i10 == 0) {
                n5.y(obj);
                if (!kotlin.jvm.internal.m.a(str, this.f34328k)) {
                    j();
                }
                yVar.f34436c = 1;
                if (r(yVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception unused) {
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(cg.c cVar) {
        a0 a0Var;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        if (cVar instanceof a0) {
            a0Var = (a0) cVar;
            int i10 = a0Var.f34294e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                a0Var.f34294e = i10 - Integer.MIN_VALUE;
            } else {
                a0Var = new a0(this, cVar);
            }
        } else {
            a0Var = new a0(this, cVar);
        }
        Object obj = a0Var.f34292c;
        Object obj2 = bg.a.f2840a;
        int i11 = a0Var.f34294e;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f34321c;
                a0Var.f34290a = mutex;
                i4 = 0;
                a0Var.f34291b = 0;
                a0Var.f34294e = 1;
                if (mutex.I(a0Var) != obj2) {
                }
                return obj2;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = a0Var.f34290a;
                try {
                    n5.y(obj);
                    vf.r rVar = vf.r.f34459a;
                    mutex2.Q(null);
                    return rVar;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = a0Var.f34291b;
            Mutex mutex3 = a0Var.f34290a;
            n5.y(obj);
            mutex = mutex3;
            a0Var.f34290a = mutex;
            a0Var.f34291b = i4;
            a0Var.f34294e = 2;
            if (s(a0Var) != obj2) {
                mutex2 = mutex;
                vf.r rVar2 = vf.r.f34459a;
                mutex2.Q(null);
                return rVar2;
            }
            return obj2;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010b  */
    /* JADX WARN: Code duplicated, block: B:49:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0155  */
    /* JADX WARN: Code duplicated, block: B:59:0x0171  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f9, code lost:
    
        if (r14.a("migrate", r11, r2) == r3) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x013f, code lost:
    
        if (r14.a("run", r4, r2) == r3) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(cg.c r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ve.d0.s(cg.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(cg.c cVar) throws Throwable {
        c0 c0Var;
        Mutex mutex;
        int i4;
        Mutex mutex2;
        Throwable th2;
        long j;
        if (cVar instanceof c0) {
            c0Var = (c0) cVar;
            int i10 = c0Var.f34312f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0Var.f34312f = i10 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(this, cVar);
            }
        } else {
            c0Var = new c0(this, cVar);
        }
        Object obj = c0Var.f34310d;
        bg.a aVar = bg.a.f2840a;
        int i11 = c0Var.f34312f;
        try {
            if (i11 == 0) {
                n5.y(obj);
                mutex = this.f34321c;
                c0Var.f34307a = mutex;
                i4 = 0;
                c0Var.f34308b = 0;
                c0Var.f34312f = 1;
                if (mutex.I(c0Var) != aVar) {
                }
                return aVar;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = c0Var.f34309c;
                mutex2 = c0Var.f34307a;
                try {
                    n5.y(obj);
                    JSONObject jSONObject = (JSONObject) obj;
                    b(jSONObject, j);
                    Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("welcomeAvailable"));
                    mutex2.Q(null);
                    return boolValueOf;
                } catch (Throwable th3) {
                    th2 = th3;
                    mutex2.Q(null);
                    throw th2;
                }
            }
            i4 = c0Var.f34308b;
            Mutex mutex3 = c0Var.f34307a;
            n5.y(obj);
            mutex = mutex3;
            JSONObject jSONObjectPut = new JSONObject().put("check", true);
            String strM = qf.t.m(this.f34319a);
            if (strM != null) {
                jSONObjectPut.put("device", strM);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a6 a6Var = this.f34320b;
            kotlin.jvm.internal.m.c(jSONObjectPut);
            c0Var.f34307a = mutex;
            c0Var.f34308b = i4;
            c0Var.f34309c = jElapsedRealtime;
            c0Var.f34312f = 2;
            Object objA = a6Var.a("welcome", jSONObjectPut, c0Var);
            if (objA != aVar) {
                mutex2 = mutex;
                obj = objA;
                j = jElapsedRealtime;
                JSONObject jSONObject2 = (JSONObject) obj;
                b(jSONObject2, j);
                Boolean boolValueOf2 = Boolean.valueOf(jSONObject2.optBoolean("welcomeAvailable"));
                mutex2.Q(null);
                return boolValueOf2;
            }
            return aVar;
        } catch (Throwable th4) {
            mutex2 = mutex;
            th2 = th4;
            mutex2.Q(null);
            throw th2;
        }
    }

    public final long u() {
        if (f()) {
            long jLongValue = (((Number) this.f34326h.getValue()).longValue() - SystemClock.elapsedRealtime()) / ((long) 1000);
            if (jLongValue >= 0) {
                return jLongValue;
            }
        }
        return 0L;
    }
}
