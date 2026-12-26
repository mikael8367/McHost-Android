package bf;

import android.content.SharedPreferences;
import cf.n5;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qf.h5;
import qf.y4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c2 f2533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h5 f2534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y4 f2535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.h1 f2536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.h1 f2537e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final xg.h1 f2538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final xg.h1 f2539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final xg.h1 f2540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xg.h1 f2541i;
    public final xg.h1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final xg.h1 f2542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ug.b2 f2543l;

    public l0(c2 host, h5 ads, y4 credits) {
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(ads, "ads");
        kotlin.jvm.internal.m.f(credits, "credits");
        this.f2533a = host;
        this.f2534b = ads;
        this.f2535c = credits;
        this.f2536d = xg.k.c(wf.t.f35060a);
        this.f2537e = xg.k.c(null);
        this.f2538f = xg.k.c(null);
        this.f2539g = xg.k.c(null);
        Boolean bool = Boolean.FALSE;
        this.f2540h = xg.k.c(bool);
        this.f2541i = xg.k.c(null);
        this.j = xg.k.c(null);
        this.f2542k = xg.k.c(bool);
    }

    public final ug.b2 a(kg.c cVar) {
        return ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new a0.k(this, cVar, (ag.c) null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(cg.c cVar) throws JSONException {
        j0 j0Var;
        String str;
        Object objI;
        if (cVar instanceof j0) {
            j0Var = (j0) cVar;
            int i4 = j0Var.f2502d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                j0Var.f2502d = i4 - Integer.MIN_VALUE;
            } else {
                j0Var = new j0(this, cVar);
            }
        } else {
            j0Var = new j0(this, cVar);
        }
        Object obj = j0Var.f2500b;
        bg.a aVar = bg.a.f2840a;
        int i10 = j0Var.f2502d;
        xg.h1 h1Var = this.f2536d;
        vf.r rVar = vf.r.f34459a;
        c2 c2Var = this.f2533a;
        if (i10 == 0) {
            n5.y(obj);
            c2Var.f2367b.getClass();
            String strD = q0.d();
            if (strD == null) {
                h1Var.getClass();
                h1Var.k(null, wf.t.f35060a);
                return rVar;
            }
            SharedPreferences sharedPreferences = c2Var.f2371f;
            if (sharedPreferences.getBoolean("member:".concat(strD), false) || !sharedPreferences.getBoolean("memberChecked:".concat(strD), false)) {
                q0 q0Var = c2Var.f2367b;
                j0Var.f2499a = strD;
                j0Var.f2502d = 1;
                Object objA = q0Var.a("list", new JSONObject(), j0Var);
                if (objA == aVar) {
                    return aVar;
                }
                str = strD;
                obj = objA;
            }
            return rVar;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = j0Var.f2499a;
        n5.y(obj);
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type org.json.JSONArray");
        JSONArray jSONArray = (JSONArray) obj;
        c2Var.f2367b.getClass();
        if (kotlin.jvm.internal.m.a(q0.d(), str)) {
            pg.g gVarL = cf.l3.L(0, jSONArray.length());
            ArrayList arrayList = new ArrayList(wf.n.T(gVarL, 10));
            pg.f it = gVarL.iterator();
            while (it.f29952c) {
                arrayList.add(jSONArray.getJSONObject(it.nextInt()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = arrayList.get(i11);
                i11++;
                if (!((JSONObject) obj2).optBoolean("owned")) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(wf.n.T(arrayList2, 10));
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                int i13 = i12 + 1;
                JSONObject d10 = (JSONObject) arrayList2.get(i12);
                kotlin.jvm.internal.m.f(d10, "d");
                JSONArray jSONArrayOptJSONArray = d10.optJSONArray("permissions");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                JSONArray jSONArray2 = jSONArrayOptJSONArray;
                JSONArray jSONArrayOptJSONArray2 = d10.optJSONArray("players");
                if (jSONArrayOptJSONArray2 == null) {
                    jSONArrayOptJSONArray2 = new JSONArray();
                }
                String string = d10.getString("id");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                String strOptString = d10.optString(MediationMetaData.KEY_NAME);
                kotlin.jvm.internal.m.e(strOptString, "optString(...)");
                String strOptString2 = d10.optString("software");
                kotlin.jvm.internal.m.e(strOptString2, "optString(...)");
                ArrayList arrayList4 = arrayList2;
                String strOptString3 = d10.optString("state", "OFFLINE");
                kotlin.jvm.internal.m.e(strOptString3, "optString(...)");
                String strOptString4 = d10.optString("address");
                kotlin.jvm.internal.m.e(strOptString4, "optString(...)");
                String strOptString5 = d10.optString("bedrock");
                kotlin.jvm.internal.m.e(strOptString5, "optString(...)");
                boolean zA = kotlin.jvm.internal.m.a(d10.optString("mode"), "HOME");
                pg.g gVarL2 = cf.l3.L(0, jSONArrayOptJSONArray2.length());
                ArrayList arrayList5 = new ArrayList(wf.n.T(gVarL2, 10));
                pg.f it2 = gVarL2.iterator();
                while (it2.f29952c) {
                    arrayList5.add(jSONArrayOptJSONArray2.getString(it2.nextInt()));
                }
                int iOptInt = d10.optInt("max_players");
                pg.g gVarL3 = cf.l3.L(0, jSONArray2.length());
                ArrayList arrayList6 = new ArrayList();
                pg.f it3 = gVarL3.iterator();
                while (it3.f29952c) {
                    try {
                        String string2 = jSONArray2.getString(it3.nextInt());
                        kotlin.jvm.internal.m.e(string2, "getString(...)");
                        objI = g2.valueOf(string2);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    if (objI instanceof vf.h) {
                        objI = null;
                    }
                    g2 g2Var = (g2) objI;
                    if (g2Var != null) {
                        arrayList6.add(g2Var);
                    }
                }
                arrayList3.add(new e(string, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, zA, arrayList5, iOptInt, wf.m.S0(arrayList6), d10.optBoolean("ownerPremium", true), d10.optBoolean("notify", true), d10.optLong("playWindowSeconds", 0L), d10.optLong("playWindowExtendBeforeSeconds", 1800L)));
                rVar = rVar;
                i12 = i13;
                arrayList2 = arrayList4;
            }
            vf.r rVar2 = rVar;
            c2Var.q(str, !arrayList3.isEmpty());
            h1Var.getClass();
            h1Var.k(null, arrayList3);
            return rVar2;
        }
        return rVar;
    }

    public final void c(boolean z2) {
        ug.b2 b2Var = this.f2543l;
        ag.c cVar = null;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        if (z2) {
            this.f2543l = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new i0(this, cVar, 1), 3);
        }
    }
}
