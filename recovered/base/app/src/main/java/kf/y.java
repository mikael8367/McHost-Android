package kf;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bf.a3;
import cf.l3;
import cf.n5;
import com.fatfrog.mchost.R;
import java.io.File;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import l0.w0;
import l0.x0;
import lf.a4;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import qf.a1;
import qf.d4;
import qf.g4;
import qf.j1;
import qf.m1;
import qf.n1;
import qf.q4;
import qf.r5;
import qf.z0;
import t1.y0;
import xg.h1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26072b;

    public /* synthetic */ y(Object obj, int i4) {
        this.f26071a = i4;
        this.f26072b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0156  */
    @Override // kg.c
    public final Object invoke(Object obj) throws JSONException {
        Object objI;
        int i4 = this.f26071a;
        int i10 = 6;
        int i11 = 1;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.f26072b;
        switch (i4) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                r4.a0.k((r4.a0) obj2, "plugins/".concat(it), null, 6);
                return rVar;
            case 1:
                q4 info = (q4) obj;
                kotlin.jvm.internal.m.f(info, "info");
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String str = info.f30962a;
                sg.i iVar = qf.k0.f30762a;
                intent.putExtra("android.intent.extra.TEXT", qf.c.b(new Object[]{str, "https://play.google.com/store/apps/details?id=com.fatfrog.mchost&referrer=" + Uri.encode("mchost_ref=".concat(str))}, R.string.invite_share, "Play Minecraft with me on McHost! Install the app and enter my code %1$s in Profile – you get 2 hours of server time for free: %2$s"));
                ((Context) obj2).startActivity(Intent.createChooser(intent, null));
                return rVar;
            case 2:
                h1 h1Var = ((lf.j) obj2).f27058d;
                h1Var.k(null, lf.h.a((lf.h) h1Var.getValue(), false, false, (String) obj, null, false, false, 119));
                return rVar;
            case 3:
                File it2 = (File) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                ((gf.i) obj2).c(it2);
                return rVar;
            case 4:
                l0.d0 DisposableEffect = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect, "$this$DisposableEffect");
                return new a3((gf.u) obj2, i10);
            case 5:
                a4 a4Var = (a4) obj2;
                y1.j semantics = (y1.j) obj;
                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                y1.s.d(semantics, a4Var.f26671a + ' ' + a4Var.f26672b);
                return rVar;
            case 6:
                String it3 = (String) obj;
                kotlin.jvm.internal.m.f(it3, "it");
                ((t1.h) ((y0) obj2)).a(new a2.g(6, it3, null));
                return rVar;
            case 7:
                ((w0) obj2).i(((Integer) obj).intValue());
                return rVar;
            case 8:
                ((x0) obj2).i(((Integer) obj).intValue() * 20);
                return rVar;
            case 9:
                p3.c cVar = (p3.c) obj2;
                j3.e e10 = (j3.e) obj;
                kotlin.jvm.internal.m.f(e10, "e");
                cVar.e().execute(new p3.a(cVar, e10, i11));
                return rVar;
            case 10:
                qf.s0 s0Var = (qf.s0) obj2;
                l0.d0 DisposableEffect2 = (l0.d0) obj;
                kotlin.jvm.internal.m.f(DisposableEffect2, "$this$DisposableEffect");
                a1.f30497a.add(s0Var);
                return new z0(s0Var);
            case 11:
                r5 update = (r5) obj;
                kotlin.jvm.internal.m.f(update, "$this$update");
                String name = ((m1) obj2).f30821b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                ZoneId zoneId = update.f30993b;
                JSONObject jSONObject = update.f30992a;
                kotlin.jvm.internal.m.f(name, "name");
                update.b(jCurrentTimeMillis);
                LinkedHashMap linkedHashMap = update.f30994c;
                if (!linkedHashMap.containsKey(name)) {
                    linkedHashMap.put(name, Long.valueOf(jCurrentTimeMillis));
                    JSONObject jSONObjectOptJSONObject = update.d().optJSONObject(name);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                        update.d().put(name, jSONObjectOptJSONObject);
                    }
                    jSONObjectOptJSONObject.put("n", jSONObjectOptJSONObject.optInt("n") + 1).put("last", jCurrentTimeMillis);
                    if (linkedHashMap.size() > jSONObject.optInt("peak")) {
                        jSONObject.put("peak", linkedHashMap.size()).put("peakAt", jCurrentTimeMillis);
                    }
                    String string = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(zoneId).toLocalDate().toString();
                    kotlin.jvm.internal.m.e(string, "toString(...)");
                    JSONArray jSONArrayOptJSONArray = update.c().optJSONArray(string);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                        update.c().put(string, jSONArrayOptJSONArray);
                    }
                    Iterable iterableL = l3.L(0, jSONArrayOptJSONArray.length());
                    if (!(iterableL instanceof Collection) || !((Collection) iterableL).isEmpty()) {
                        pg.f it4 = iterableL.iterator();
                        while (true) {
                            if (it4.f29952c) {
                                if (kotlin.jvm.internal.m.a(jSONArrayOptJSONArray.optString(it4.nextInt()), name)) {
                                }
                            } else if (jSONArrayOptJSONArray.length() < 200) {
                                jSONArrayOptJSONArray.put(name);
                            }
                        }
                    } else if (jSONArrayOptJSONArray.length() < 200) {
                        jSONArrayOptJSONArray.put(name);
                    }
                    LocalDate localDateMinusDays = Instant.ofEpochMilli(jCurrentTimeMillis).atZone(zoneId).toLocalDate().minusDays(8L);
                    Iterator<String> itKeys = update.c().keys();
                    kotlin.jvm.internal.m.e(itKeys, "keys(...)");
                    for (String str2 : rg.l.K(rg.l.B(itKeys))) {
                        try {
                            objI = Boolean.valueOf(LocalDate.parse(str2).compareTo((ChronoLocalDate) localDateMinusDays) < 0);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        Object obj3 = Boolean.TRUE;
                        if (objI instanceof vf.h) {
                            objI = obj3;
                        }
                        if (((Boolean) objI).booleanValue()) {
                            update.c().remove(str2);
                        }
                        break;
                    }
                    JSONObject jSONObjectD = update.d();
                    if (jSONObjectD.length() > 200) {
                        Iterator<String> itKeys2 = jSONObjectD.keys();
                        kotlin.jvm.internal.m.e(itKeys2, "keys(...)");
                        int i12 = 2;
                        Iterator it5 = rg.l.K(rg.l.J(new rg.b(rg.l.C(rg.l.B(itKeys2), new y(update, 14)), new qf.w(jSONObjectD, i12), i12), jSONObjectD.length() - 200)).iterator();
                        while (it5.hasNext()) {
                            jSONObjectD.remove((String) it5.next());
                        }
                    }
                }
                return rVar;
            case 12:
                r5 update2 = (r5) obj;
                kotlin.jvm.internal.m.f(update2, "$this$update");
                update2.e(System.currentTimeMillis(), ((n1) obj2).f30840b);
                return rVar;
            case 13:
                j1 it6 = (j1) obj;
                kotlin.jvm.internal.m.f(it6, "it");
                d4 d4Var = d4.f30589a;
                d4.d(((g4) obj2).f30660a, it6.f30739a, it6.f30746h);
                return rVar;
            case 14:
                return Boolean.valueOf(!((r5) obj2).f30994c.containsKey((String) obj));
            case 15:
                return obj == ((wf.a) obj2) ? "(this Collection)" : String.valueOf(obj);
            default:
                wf.f fVar = (wf.f) obj2;
                Map.Entry it7 = (Map.Entry) obj;
                kotlin.jvm.internal.m.f(it7, "it");
                StringBuilder sb2 = new StringBuilder();
                Object key = it7.getKey();
                sb2.append(key == fVar ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = it7.getValue();
                sb2.append(value != fVar ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
        }
    }
}
