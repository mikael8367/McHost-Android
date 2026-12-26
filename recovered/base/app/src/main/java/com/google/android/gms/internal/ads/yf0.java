package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yf0 implements n70, r80, d80 {
    public v7.z1 C;
    public JSONObject G;
    public JSONObject H;
    public boolean I;
    public boolean J;
    public boolean K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gg0 f14859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14861c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h70 f14864f;
    public String D = "";
    public String E = "";
    public String F = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14862d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xf0 f14863e = xf0.f14565a;

    public yf0(gg0 gg0Var, rq0 rq0Var, String str) {
        this.f14859a = gg0Var;
        this.f14861c = str;
        this.f14860b = rq0Var.f12493g;
    }

    public static JSONObject c(v7.z1 z1Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorDomain", z1Var.f34187c);
        jSONObject.put("errorCode", z1Var.f34185a);
        jSONObject.put("errorDescription", z1Var.f34186b);
        v7.z1 z1Var2 = z1Var.f34188d;
        jSONObject.put("underlyingError", z1Var2 == null ? null : c(z1Var2));
        return jSONObject;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectB;
        IBinder iBinder;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", this.f14863e);
        jSONObject.put("format", hq0.a(this.f14862d));
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14900ab)).booleanValue()) {
            jSONObject.put("isOutOfContext", this.I);
            if (this.I) {
                jSONObject.put("shown", this.J);
            }
        }
        h70 h70Var = this.f14864f;
        if (h70Var != null) {
            jSONObjectB = b(h70Var);
        } else {
            v7.z1 z1Var = this.C;
            JSONObject jSONObjectB2 = null;
            if (z1Var != null && (iBinder = z1Var.f34189e) != null) {
                h70 h70Var2 = (h70) iBinder;
                jSONObjectB2 = b(h70Var2);
                if (h70Var2.f8585e.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(c(this.C));
                    jSONObjectB2.put("errors", jSONArray);
                }
            }
            jSONObjectB = jSONObjectB2;
        }
        jSONObject.put("responseInfo", jSONObjectB);
        return jSONObject;
    }

    public final JSONObject b(h70 h70Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("winningAdapterClassName", h70Var.f8581a);
        jSONObject.put("responseSecsSinceEpoch", h70Var.f8586f);
        jSONObject.put("responseId", h70Var.f8582b);
        ul ulVar = yl.Ta;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            String str = h70Var.C;
            if (!TextUtils.isEmpty(str)) {
                String strValueOf = String.valueOf(str);
                int i4 = z7.z.f37050b;
                a8.m.a("Bidding data: ".concat(strValueOf));
                jSONObject.put("biddingData", new JSONObject(str));
            }
        }
        if (!TextUtils.isEmpty(this.D)) {
            jSONObject.put("adRequestUrl", this.D);
        }
        if (!TextUtils.isEmpty(this.E)) {
            jSONObject.put("postBody", this.E);
        }
        if (!TextUtils.isEmpty(this.F)) {
            jSONObject.put("adResponseBody", this.F);
        }
        Object obj = this.G;
        if (obj != null) {
            jSONObject.put("adResponseHeaders", obj);
        }
        Object obj2 = this.H;
        if (obj2 != null) {
            jSONObject.put("transactionExtras", obj2);
        }
        if (((Boolean) rVar.f34169c.a(yl.Wa)).booleanValue()) {
            jSONObject.put("hasExceededMemoryLimit", this.K);
        }
        JSONArray jSONArray = new JSONArray();
        for (v7.g3 g3Var : h70Var.f8585e) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("adapterClassName", g3Var.f34096a);
            jSONObject2.put("latencyMillis", g3Var.f34097b);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Ua)).booleanValue()) {
                jSONObject2.put("credentials", v7.p.f34156g.f34157a.m(g3Var.f34099d));
            }
            v7.z1 z1Var = g3Var.f34098c;
            jSONObject2.put("error", z1Var == null ? null : c(z1Var));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("adNetworks", jSONArray);
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void g(qv qvVar) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14900ab)).booleanValue()) {
            return;
        }
        gg0 gg0Var = this.f14859a;
        if (gg0Var.f()) {
            gg0Var.c(this.f14860b, this);
        }
    }

    @Override // com.google.android.gms.internal.ads.r80
    public final void h(nq0 nq0Var) {
        gg0 gg0Var = this.f14859a;
        if (gg0Var.f()) {
            hx hxVar = nq0Var.f10971b;
            List list = (List) hxVar.f8821b;
            if (!list.isEmpty()) {
                this.f14862d = ((hq0) list.get(0)).f8731b;
            }
            jq0 jq0Var = (jq0) hxVar.f8822c;
            String str = jq0Var.f9476l;
            if (!TextUtils.isEmpty(str)) {
                this.D = str;
            }
            String str2 = jq0Var.f9477m;
            if (!TextUtils.isEmpty(str2)) {
                this.E = str2;
            }
            JSONObject jSONObject = jq0Var.f9480p;
            if (jSONObject.length() > 0) {
                this.H = jSONObject;
            }
            ul ulVar = yl.Wa;
            v7.r rVar = v7.r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                if (gg0Var.f8292w >= ((Long) rVar.f34169c.a(yl.Xa)).longValue()) {
                    this.K = true;
                    return;
                }
                String str3 = jq0Var.f9478n;
                if (!TextUtils.isEmpty(str3)) {
                    this.F = str3;
                }
                JSONObject jSONObject2 = jq0Var.f9479o;
                if (jSONObject2.length() > 0) {
                    this.G = jSONObject2;
                }
                JSONObject jSONObject3 = this.G;
                int length = jSONObject3 != null ? jSONObject3.toString().length() : 0;
                if (!TextUtils.isEmpty(this.F)) {
                    length += this.F.length();
                }
                long j = length;
                synchronized (gg0Var) {
                    gg0Var.f8292w += j;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.n70
    public final void m(v7.z1 z1Var) {
        gg0 gg0Var = this.f14859a;
        if (gg0Var.f()) {
            this.f14863e = xf0.f14567c;
            this.C = z1Var;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14900ab)).booleanValue()) {
                gg0Var.c(this.f14860b, this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.d80
    public final void z(q50 q50Var) {
        gg0 gg0Var = this.f14859a;
        if (gg0Var.f()) {
            this.f14864f = q50Var.f11931f;
            this.f14863e = xf0.f14566b;
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14900ab)).booleanValue()) {
                gg0Var.c(this.f14860b, this);
            }
        }
    }
}
