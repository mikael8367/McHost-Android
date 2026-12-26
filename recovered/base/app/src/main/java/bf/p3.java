package bf;

import android.content.Context;
import cf.kj;
import cf.n5;
import cf.rc;
import com.fatfrog.mchost.R;
import com.google.firebase.auth.FirebaseAuth;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.WebSocket;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p3 extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f2648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xg.s0 f2649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xg.s0 f2650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.h1 f2651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.h1 f2652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.h1 f2653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xg.h1 f2654g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.h1 f2655h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xg.h1 f2656i;
    public final xg.h1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final xg.h1 f2657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final xg.h1 f2658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final xg.h1 f2659m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final xg.h1 f2660n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public WebSocket f2661o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ug.b2 f2662p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f2663q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f2664r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashSet f2665s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final f1 f2666t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f2667u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f2668v;

    /* JADX WARN: Code duplicated, block: B:15:0x009d  */
    public p3(c2 host, kj repository) {
        String str;
        Object objI;
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(repository, "repository");
        this.f2648a = host;
        b5.l lVarB = repository.b();
        n4.a aVarJ = androidx.lifecycle.t0.j(this);
        xg.e1 e1VarA = xg.z0.a(2);
        wf.t tVar = wf.t.f35060a;
        this.f2649b = xg.k.x(lVarB, aVarJ, e1VarA, tVar);
        this.f2650c = xg.k.x(rc.i((AppDatabase_Impl) host.f2370e.f2795b, new String[]{"remote_bindings"}, new af.l(15)), androidx.lifecycle.t0.j(this), xg.z0.a(2), tVar);
        this.f2651d = xg.k.c(tVar);
        this.f2652e = xg.k.c(tVar);
        this.f2653f = xg.k.c(tVar);
        this.f2654g = xg.k.c(null);
        this.f2655h = xg.k.c(null);
        this.f2656i = xg.k.c(null);
        this.j = xg.k.c(Boolean.FALSE);
        this.f2657k = xg.k.c(tVar);
        this.f2658l = xg.k.c(tVar);
        Context context = qf.c.f30553c;
        if (context != null) {
            try {
                objI = context.getString(R.string.t_771e05f27b);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            str = (String) (objI instanceof vf.h ? null : objI);
            str = str == null ? "Disconnected" : str;
        }
        this.f2659m = xg.k.c(str);
        this.f2660n = xg.k.c("");
        host.f2367b.getClass();
        this.f2664r = q0.d();
        this.f2665s = new LinkedHashSet();
        f1 f1Var = new f1(this, 1);
        this.f2666t = f1Var;
        FirebaseAuth.getInstance().a(f1Var);
        this.f2667u = "";
        this.f2668v = -1L;
    }

    public static final void a(p3 p3Var, long j, String str, kg.a aVar) {
        ug.e0.D(androidx.lifecycle.t0.j(p3Var), null, null, new j3(p3Var, j, str, aVar, null), 3);
    }

    public static Set e(JSONArray jSONArray) {
        Object objI;
        pg.g gVarL = cf.l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            try {
                String string = jSONArray.getString(it.nextInt());
                kotlin.jvm.internal.m.e(string, "getString(...)");
                objI = g2.valueOf(string);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            g2 g2Var = (g2) objI;
            if (g2Var != null) {
                arrayList.add(g2Var);
            }
        }
        return wf.m.S0(arrayList);
    }

    public final ug.b2 b(kg.c cVar) {
        ug.b2 b2VarD = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new a0.k(this, cVar, (ag.c) null), 3);
        this.f2665s.add(b2VarD);
        b2VarD.invokeOnCompletion(new af.t2(7, this, b2VarD));
        return b2VarD;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0052  */
    public final void c() {
        String str;
        Object objI;
        String str2;
        Object objI2;
        this.f2663q++;
        ug.b2 b2Var = this.f2662p;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        WebSocket webSocket = this.f2661o;
        if (webSocket != null) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.t_6638d98c2c);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str2 = (String) objI2;
                if (str2 == null) {
                    str2 = "Viewer left";
                }
            } else {
                str2 = "Viewer left";
            }
            webSocket.e(1000, str2);
        }
        this.f2661o = null;
        xg.h1 h1Var = this.f2659m;
        Context context2 = qf.c.f30553c;
        if (context2 != null) {
            try {
                objI = context2.getString(R.string.t_771e05f27b);
            } catch (Throwable th3) {
                objI = n5.i(th3);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str = (String) objI;
            if (str == null) {
                str = "Disconnected";
            }
        } else {
            str = "Disconnected";
        }
        h1Var.getClass();
        h1Var.k(null, str);
    }

    public final void d(String sid) {
        kotlin.jvm.internal.m.f(sid, "sid");
        b(new af.i1(this, sid, null, 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object f(cg.c cVar) throws JSONException {
        o3 o3Var;
        String str;
        if (cVar instanceof o3) {
            o3Var = (o3) cVar;
            int i4 = o3Var.f2628d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                o3Var.f2628d = i4 - Integer.MIN_VALUE;
            } else {
                o3Var = new o3(this, cVar);
            }
        } else {
            o3Var = new o3(this, cVar);
        }
        Object obj = o3Var.f2626b;
        bg.a aVar = bg.a.f2840a;
        int i10 = o3Var.f2628d;
        xg.h1 h1Var = this.f2651d;
        vf.r rVar = vf.r.f34459a;
        c2 c2Var = this.f2648a;
        int i11 = 1;
        if (i10 == 0) {
            n5.y(obj);
            c2Var.f2367b.getClass();
            String strD = q0.d();
            if (strD == null) {
                h1Var.getClass();
                h1Var.k(null, wf.t.f35060a);
                return rVar;
            }
            q0 q0Var = c2Var.f2367b;
            o3Var.f2625a = strD;
            o3Var.f2628d = 1;
            Object objA = q0Var.a("list", new JSONObject(), o3Var);
            if (objA == aVar) {
                return aVar;
            }
            str = strD;
            obj = objA;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = o3Var.f2625a;
            n5.y(obj);
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
        JSONArray jSONArray = (JSONArray) obj;
        c2Var.f2367b.getClass();
        if (!kotlin.jvm.internal.m.a(q0.d(), str)) {
            return rVar;
        }
        pg.g gVarL = cf.l3.L(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
        pg.f it = gVarL.iterator();
        while (it.f29952c) {
            JSONObject jSONObject = jSONArray.getJSONObject(it.nextInt());
            String string = jSONObject.getString("id");
            String strI = a4.a.i(string, "getString(...)", jSONObject, "local_id", "getString(...)");
            String string2 = jSONObject.getString(MediationMetaData.KEY_NAME);
            String strI2 = a4.a.i(string2, "getString(...)", jSONObject, "software", "getString(...)");
            boolean z2 = jSONObject.getBoolean("owned");
            boolean z8 = jSONObject.getInt("enabled") == i11 ? i11 : 0;
            String string3 = jSONObject.getString("state");
            String strI3 = a4.a.i(string3, "getString(...)", jSONObject, "availability", "getString(...)");
            JSONArray jSONArray2 = jSONObject.getJSONArray("permissions");
            kotlin.jvm.internal.m.e(jSONArray2, "getJSONArray(...)");
            arrayList.add(new g3(string, strI, string2, strI2, z2, z8, string3, strI3, e(jSONArray2)));
            i11 = 1;
        }
        h1Var.getClass();
        h1Var.k(null, arrayList);
        return rVar;
    }

    @Override // androidx.lifecycle.z0
    public final void onCleared() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        firebaseAuth.f18326c.remove(this.f2666t);
        c();
    }
}
