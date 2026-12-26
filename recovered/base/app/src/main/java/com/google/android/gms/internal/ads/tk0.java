package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tk0 implements q10, x91, xl0, ja1, yj1, j51, ve0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13270b;

    public /* synthetic */ tk0(fw1 fw1Var, Object obj, int i4) {
        this.f13269a = i4;
        this.f13270b = obj;
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public long a(cm1 cm1Var) {
        yj1 yj1Var = (yj1) this.f13270b;
        Uri uri = cm1Var.f6921a;
        Map map = Collections.EMPTY_MAP;
        try {
            return yj1Var.a(cm1Var);
        } finally {
            yj1Var.zzc();
            zzj();
        }
    }

    public void b(Object obj, Object... objArr) {
        List listAsList = Arrays.asList(objArr);
        boolean z2 = true;
        if (obj == null) {
            Iterator it = listAsList.iterator();
            StringBuilder sb2 = new StringBuilder("[");
            while (it.hasNext()) {
                if (!z2) {
                    sb2.append(", ");
                }
                sb2.append(it.next());
                z2 = false;
            }
            sb2.append(']');
            throw new NullPointerException("null key in entry: null=".concat(sb2.toString()));
        }
        Iterator it2 = listAsList.iterator();
        if (it2.hasNext()) {
            j61 j61Var = (j61) this.f13270b;
            if (j61Var == null) {
                j61Var = new j61();
                j61Var.f9296e = Math.min(Math.max(3, 1), 1073741823);
                this.f13270b = j61Var;
            }
            p61 p61VarM = (p61) j61Var.get(obj);
            if (p61VarM == null) {
                p61VarM = b71.m(listAsList instanceof Set ? Math.max(4, ((Set) listAsList).size()) : 4);
                j61 j61Var2 = (j61) this.f13270b;
                if (j61Var2 == null) {
                    j61Var2 = new j61();
                    j61Var2.f9296e = Math.min(Math.max(3, 1), 1073741823);
                    this.f13270b = j61Var2;
                }
                j61Var2.put(obj, p61VarM);
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                r41.m(obj, next);
                p61VarM.c(next);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zt1
    public int f(byte[] bArr, int i4, int i10) {
        return ((yj1) this.f13270b).f(bArr, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public void m(wt1 wt1Var) {
        wt1Var.getClass();
        ((yj1) this.f13270b).m(wt1Var);
    }

    @Override // com.google.android.gms.internal.ads.xl0
    public void p(q50 q50Var) {
        fq0 fq0Var = (fq0) this.f13270b;
        qd0 qd0Var = (qd0) q50Var;
        synchronized (fq0Var) {
            try {
                fq0Var.f8070d = qd0Var;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.I4)).booleanValue()) {
                    qd0Var.f12027u.f11731a = fq0Var.f8069c;
                }
                fq0Var.f8070d.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.q10
    public /* synthetic */ void q(String str, int i4, String str2, boolean z2) {
        u00 u00Var = (u00) this.f13270b;
        u00Var.S0();
        u00Var.P().z();
    }

    @Override // com.google.android.gms.internal.ads.j51
    /* JADX INFO: renamed from: zza, reason: collision with other method in class */
    public /* synthetic */ Object mo48zza() {
        int i4 = lu1.A;
        return (q) this.f13270b;
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        ((ms0) this.f13270b).zza();
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public Uri zzc() {
        return ((yj1) this.f13270b).zzc();
    }

    @Override // com.google.android.gms.internal.ads.yj1
    public void zzd() {
        ((yj1) this.f13270b).zzd();
    }

    @Override // com.google.android.gms.internal.ads.yj1, com.google.android.gms.internal.ads.kt1
    public Map zzj() {
        return ((yj1) this.f13270b).zzj();
    }

    public /* synthetic */ tk0(Object obj, int i4) {
        this.f13269a = i4;
        this.f13270b = obj;
    }

    @Override // com.google.android.gms.internal.ads.x91
    public ListenableFuture zza() {
        Bundle bundle;
        String str;
        HashMap map;
        w71 w71VarA;
        bo0 bo0Var = (bo0) this.f13270b;
        ul ulVar = yl.Ic;
        v7.r rVar = v7.r.f34166e;
        String lowerCase = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue() ? bo0Var.f6630e.f12493g.toLowerCase(Locale.ROOT) : bo0Var.f6630e.f12493g;
        if (((Boolean) rVar.f34169c.a(yl.f15260w2)).booleanValue()) {
            uf0 uf0Var = bo0Var.f6633h;
            synchronized (uf0Var) {
                bundle = new Bundle(uf0Var.f13580a);
            }
        } else {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (((Boolean) rVar.f34169c.a(yl.f15197s5)).booleanValue()) {
            ay ayVarN = u7.k.C.f33314h.g().n();
            str = (TextUtils.isEmpty(ayVarN.f6375e) || ayVarN.f6377g == null) ? "EMPTY" : ayVarN.b() ? "VALID" : "INVALID";
        } else {
            str = "";
        }
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = bo0Var.f6630e.f12508w;
        if (jSONArray != null) {
            HashMap map2 = new HashMap();
            for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i4);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                    String string = "";
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        string = jSONArrayOptJSONArray.getString(0);
                    }
                    String str3 = string;
                    if (!TextUtils.isEmpty(str3)) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        Bundle bundle3 = new Bundle();
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                bundle3.putString(next, jSONObjectOptJSONObject.optString(next, ""));
                            }
                        }
                        map2.put(str3, new ml0(str3, true, true, false, bundle3));
                    }
                } catch (JSONException e10) {
                    u7.k.C.f33314h.d("RecursiveRtbAdapterMap.parseAdapters", new JSONException("Malformed RTB adapter config."));
                    z7.z.l("Malformed RTB adapter config.", e10);
                }
            }
            bo0Var.a(arrayList, map2);
        } else if (((Boolean) rVar.f34169c.a(yl.F2)).booleanValue()) {
            jl0 jl0Var = bo0Var.f6628c;
            String str4 = bo0Var.f6634i;
            synchronized (jl0Var) {
                try {
                    w71 w71VarA2 = jl0Var.a(str4, lowerCase);
                    w71 w71VarI = jl0Var.i(lowerCase);
                    map = new HashMap();
                    Iterator it = w71VarA2.entrySet().iterator();
                    while (true) {
                        o51 o51Var = (o51) it;
                        if (!o51Var.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) o51Var.next();
                        String str5 = (String) entry.getKey();
                        if (w71VarI.containsKey(str5)) {
                            ml0 ml0Var = (ml0) w71VarI.get(str5);
                            List list = (List) entry.getValue();
                            map.put(str5, new ml0(str5, ml0Var.f10624b, ml0Var.f10625c, ml0Var.f10626d, (list == null || list.isEmpty()) ? new Bundle() : (Bundle) list.get(0)));
                        }
                    }
                    e81 e81VarA = w71VarI.entrySet().a();
                    while (true) {
                        o51 o51Var2 = (o51) e81VarA;
                        if (!o51Var2.hasNext()) {
                            break;
                        }
                        Map.Entry entry2 = (Map.Entry) o51Var2.next();
                        String str6 = (String) entry2.getKey();
                        if (!map.containsKey(str6) && ((ml0) entry2.getValue()).f10626d) {
                            map.put(str6, (ml0) entry2.getValue());
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            bo0Var.a(arrayList, map);
        } else {
            jl0 jl0Var2 = bo0Var.f6628c;
            Iterator it2 = jl0Var2.a(bo0Var.f6634i, lowerCase).entrySet().iterator();
            while (true) {
                o51 o51Var3 = (o51) it2;
                if (!o51Var3.hasNext()) {
                    break;
                }
                Map.Entry entry3 = (Map.Entry) o51Var3.next();
                String str7 = (String) entry3.getKey();
                List list2 = (List) entry3.getValue();
                Bundle bundle4 = bo0Var.f6630e.f12490d.I;
                arrayList.add(bo0Var.b(str7, list2, bundle4 != null ? bundle4.getBundle(str7) : null, true, true));
            }
            synchronized (jl0Var2) {
                w71VarA = TextUtils.isEmpty(u7.k.C.f33314h.g().n().f6375e) ? w71.f14129d : w71.a(jl0Var2.f9422b);
            }
            bo0Var.a(arrayList, w71VarA);
        }
        return r41.Z(arrayList).f(bo0Var.f6626a, new a70(arrayList, bundle2, str2));
    }

    public tk0(int i4) {
        this.f13269a = i4;
        switch (i4) {
            case 11:
                break;
            default:
                this.f13270b = new dh.b();
                break;
        }
    }

    public tk0(ai.a aVar, hx hxVar, Context context, View view, Activity activity, String str, HashMap map, zd zdVar, jz0 jz0Var) {
        this.f13269a = 9;
        ot1 ot1VarA = ot1.a(jz0Var);
        ot1 ot1VarB = ot1.b(str);
        ot1 ot1VarA2 = ot1.a(zdVar);
        mt1 mt1Var = (mt1) hxVar.f8822c;
        ot1 ot1Var = (ot1) aVar.f969b;
        mt1 mt1Var2 = (mt1) aVar.f976i;
        n11 n11Var = new n11(ot1VarA2, mt1Var, ot1Var, mt1Var2, 0);
        sp0 sp0Var = new sp0(ot1VarA2, mt1Var, mt1Var2, 2);
        ot1 ot1VarA3 = ot1.a(map);
        mt1 mt1Var3 = (mt1) hxVar.f8822c;
        mt1 mt1Var4 = (mt1) aVar.f976i;
        j11 j11Var = new j11(ot1VarA2, mt1Var3, ot1VarA3, mt1Var4, 2);
        n11 n11Var2 = new n11(ot1VarA2, mt1Var3, (ot1) aVar.f972e, mt1Var4, 1);
        h11 h11Var = new h11(ot1VarA2, mt1Var3, ot1VarA, ot1VarA3, mt1Var4, 2);
        sp0 sp0Var2 = new sp0(ot1VarA2, mt1Var3, mt1Var4, 3);
        ot1 ot1VarA4 = ot1.a(context);
        mt1 mt1Var5 = (mt1) hxVar.f8822c;
        mt1 mt1Var6 = (mt1) aVar.f976i;
        x30 x30Var = new x30(ot1VarA2, mt1Var5, ot1VarA, ot1VarA4, ot1VarA3, mt1Var6);
        ot1 ot1Var2 = (ot1) aVar.f969b;
        ot1 ot1Var3 = (ot1) aVar.f972e;
        p60 p60Var = new p60(ot1VarA2, mt1Var5, ot1VarA3, ot1Var2, ot1VarA, ot1Var3, mt1Var6);
        n11 n11Var3 = new n11(ot1VarA2, mt1Var5, ot1Var2, mt1Var6, 2);
        j50 j50Var = new j50(ot1VarA2, mt1Var5, ot1VarA3, ot1Var2, mt1Var6);
        j11 j11Var2 = new j11(ot1VarA2, ot1VarA3, ot1Var3, mt1Var6);
        int i4 = st1.f12923c;
        ArrayList arrayList = new ArrayList(11);
        List list = Collections.EMPTY_LIST;
        arrayList.add(n11Var);
        arrayList.add(sp0Var);
        arrayList.add(j11Var);
        arrayList.add(n11Var2);
        arrayList.add(h11Var);
        arrayList.add(sp0Var2);
        arrayList.add(x30Var);
        arrayList.add(p60Var);
        arrayList.add(n11Var3);
        arrayList.add(j50Var);
        arrayList.add(j11Var2);
        st1 st1Var = new st1(arrayList, list);
        ot1 ot1VarB2 = ot1.b(view);
        ot1 ot1VarB3 = ot1.b(activity);
        mt1 mt1Var7 = (mt1) hxVar.f8822c;
        mt1 mt1Var8 = (mt1) aVar.f976i;
        h11 h11Var2 = new h11(ot1VarA2, mt1Var7, ot1VarB2, ot1VarB3, mt1Var8, 0);
        mt1 mt1VarA = mt1.a(new hf0(ot1VarA4, 7));
        v11 v11Var = new v11(ot1VarA2, mt1Var7, mt1VarA, ot1VarB2, mt1Var8);
        j11 j11Var3 = new j11(ot1VarA2, mt1Var7, ot1VarA3, mt1Var8, 1);
        ArrayList arrayList2 = new ArrayList(12);
        List list2 = Collections.EMPTY_LIST;
        arrayList2.add(n11Var);
        arrayList2.add(sp0Var);
        arrayList2.add(n11Var2);
        arrayList2.add(h11Var2);
        arrayList2.add(v11Var);
        arrayList2.add(h11Var);
        arrayList2.add(sp0Var2);
        arrayList2.add(x30Var);
        arrayList2.add(p60Var);
        arrayList2.add(n11Var3);
        arrayList2.add(j50Var);
        arrayList2.add(j11Var3);
        st1 st1Var2 = new st1(arrayList2, list2);
        mt1 mt1Var9 = (mt1) hxVar.f8822c;
        mt1 mt1Var10 = (mt1) aVar.f976i;
        v11 v11Var2 = new v11(ot1VarA2, mt1Var9, ot1VarA3, mt1VarA, mt1Var10);
        h11 h11Var3 = new h11(ot1VarA2, mt1Var9, ot1VarA3, ot1VarA4, mt1Var10, 1);
        ArrayList arrayList3 = new ArrayList(13);
        List list3 = Collections.EMPTY_LIST;
        arrayList3.add(n11Var);
        arrayList3.add(sp0Var);
        arrayList3.add(n11Var2);
        arrayList3.add(h11Var2);
        arrayList3.add(v11Var);
        arrayList3.add(h11Var);
        arrayList3.add(sp0Var2);
        arrayList3.add(x30Var);
        arrayList3.add(p60Var);
        arrayList3.add(n11Var3);
        arrayList3.add(j50Var);
        arrayList3.add(v11Var2);
        arrayList3.add(h11Var3);
        this.f13270b = mt1.a(new x40((mt1) aVar.j, (mt1) aVar.f978l, (mt1) hxVar.f8822c, ot1VarA, ot1VarB, ot1VarA2, st1Var, st1Var2, new st1(arrayList3, list3), (mt1) aVar.f976i));
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
    }

    public tk0(yj1 yj1Var) {
        this.f13269a = 13;
        this.f13270b = yj1Var;
        Uri uri = Uri.EMPTY;
        Map map = Collections.EMPTY_MAP;
    }

    public tk0(HashMap map) {
        this.f13269a = 7;
        this.f13270b = com.google.android.recaptcha.internal.a.q(map);
    }

    @Override // com.google.android.gms.internal.ads.xl0, com.google.android.gms.internal.ads.sy1
    /* JADX INFO: renamed from: zza */
    public void mo39zza() {
        fq0 fq0Var = (fq0) this.f13270b;
        synchronized (fq0Var) {
            fq0Var.f8070d = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.ve0
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo33zza(Object obj) {
        gw1 gw1Var = (gw1) obj;
        switch (this.f13269a) {
            case 16:
                gw1Var.c((eu1) this.f13270b);
                break;
            default:
                sr srVar = (sr) this.f13270b;
                gw1Var.j(srVar);
                int i4 = srVar.f12911a;
                break;
        }
    }
}
