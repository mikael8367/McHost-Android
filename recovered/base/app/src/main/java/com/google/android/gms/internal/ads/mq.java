package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Parcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mq implements y91 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10671b;

    public /* synthetic */ mq(iv0 iv0Var, tk0 tk0Var) {
        this.f10670a = 12;
        this.f10671b = iv0Var;
    }

    @Override // com.google.android.gms.internal.ads.y91
    public final ListenableFuture zza(Object obj) throws JSONException, ug0 {
        int length;
        cs1 cs1Var;
        r91 r91VarV;
        um0 um0Var;
        kr0 kr0Var;
        ip0 ip0Var;
        int i4 = 2;
        int i10 = 22;
        int i11 = 5;
        int i12 = 4;
        int i13 = 0;
        int i14 = 1;
        switch (this.f10670a) {
            case 0:
                kq kqVar = (kq) obj;
                my myVar = new my();
                lq lqVar = new lq(this, myVar);
                iq iqVar = (iq) this.f10671b;
                Parcel parcelG1 = kqVar.g1();
                vh.c(parcelG1, iqVar);
                vh.e(parcelG1, lqVar);
                kqVar.M1(parcelG1, 2);
                return myVar;
            case 1:
                zw zwVar = (zw) this.f10671b;
                Map map = (Map) obj;
                zwVar.getClass();
                if (map != null) {
                    try {
                        for (String str : map.keySet()) {
                            JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                            if (jSONArrayOptJSONArray != null) {
                                Object obj2 = zwVar.f15803h;
                                synchronized (obj2) {
                                    try {
                                        length = jSONArrayOptJSONArray.length();
                                        synchronized (obj2) {
                                            try {
                                                cs1Var = (cs1) zwVar.f15797b.get(str);
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                    break;
                                }
                                if (cs1Var == null) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 50);
                                    sb2.append("Cannot find the corresponding resource object for ");
                                    sb2.append(str);
                                    tt.k(sb2.toString());
                                } else {
                                    for (int i15 = 0; i15 < length; i15++) {
                                        String string = jSONArrayOptJSONArray.getJSONObject(i15).getString("threat_type");
                                        cs1Var.c();
                                        ((ds1) cs1Var.f6964b).F(string);
                                    }
                                    zwVar.f15801f |= length > 0;
                                }
                            }
                        }
                    } catch (JSONException e10) {
                        if (((Boolean) ln.f10279a.o()).booleanValue()) {
                            int i16 = z7.z.f37050b;
                            a8.m.b("Failed to get SafeBrowsing metadata", e10);
                        }
                        return r41.z(new Exception("Safebrowsing report transmission failed."));
                    }
                }
                if (zwVar.f15801f) {
                    synchronized (zwVar.f15803h) {
                        jr1 jr1Var = zwVar.f15796a;
                        jr1Var.c();
                        ((ks1) jr1Var.f6964b).N(10);
                        break;
                    }
                }
                boolean z2 = zwVar.f15801f;
                if (!(z2 && zwVar.f15802g.C) && (!(zwVar.f15805k && zwVar.f15802g.f6365f) && (z2 || !zwVar.f15802g.f6363d))) {
                    return na1.f10830b;
                }
                synchronized (zwVar.f15803h) {
                    try {
                        for (cs1 cs1Var2 : zwVar.f15797b.values()) {
                            jr1 jr1Var2 = zwVar.f15796a;
                            ds1 ds1Var = (ds1) cs1Var2.e();
                            jr1Var2.c();
                            ((ks1) jr1Var2.f6964b).G(ds1Var);
                        }
                        jr1 jr1Var3 = zwVar.f15796a;
                        ArrayList arrayList = zwVar.f15798c;
                        jr1Var3.c();
                        ((ks1) jr1Var3.f6964b).L(arrayList);
                        ArrayList arrayList2 = zwVar.f15799d;
                        jr1Var3.c();
                        ((ks1) jr1Var3.f6964b).M(arrayList2);
                        if (((Boolean) ln.f10279a.o()).booleanValue()) {
                            String strZ = ((ks1) jr1Var3.f6964b).z();
                            String strB = ((ks1) jr1Var3.f6964b).B();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(strZ).length() + 38 + String.valueOf(strB).length() + 15);
                            sb3.append("Sending SB report\n  url: ");
                            sb3.append(strZ);
                            sb3.append("\n  clickUrl: ");
                            sb3.append(strB);
                            sb3.append("\n  resources: \n");
                            StringBuilder sb4 = new StringBuilder(sb3.toString());
                            for (ds1 ds1Var2 : Collections.unmodifiableList(((ks1) jr1Var3.f6964b).A())) {
                                sb4.append("    [");
                                sb4.append(ds1Var2.A());
                                sb4.append("] ");
                                sb4.append(ds1Var2.z());
                            }
                            tt.k(sb4.toString());
                        }
                        z7.p pVarA = new z7.r(zwVar.f15800e).a(1, zwVar.f15802g.f6361b, null, ((ks1) jr1Var3.e()).b());
                        if (((Boolean) ln.f10279a.o()).booleanValue()) {
                            pVarA.f10714a.a(df.f7260b, ky.f9963a);
                        }
                        r91VarV = r41.V(pVarA, k6.f9697c, ky.f9970h);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    break;
                }
                return r91VarV;
            case 2:
                String str2 = (String) v7.r.f34166e.f34169c.a(yl.Wb);
                Uri.Builder builder = (Uri.Builder) this.f10671b;
                builder.appendQueryParameter(str2, "12");
                return r41.f(builder.toString());
            case 3:
                ((n8) this.f10671b).g((Throwable) obj);
                return na1.f10830b;
            case 4:
                return ((lh0) this.f10671b).b((qv) obj);
            case 5:
                ph0 ph0Var = (ph0) obj;
                return r41.f(new nq0(new fl0(((bh0) this.f10671b).f6576c, i12), hx.d(new InputStreamReader(ph0Var.f11654a), ph0Var.f11655b.I)));
            case 6:
                ch0 ch0Var = (ch0) this.f10671b;
                return r41.f(new nq0(new fl0(ch0Var.f6875d, i12), hx.d(new StringReader(((JSONObject) obj).toString()), ch0Var.f6885o)));
            case 7:
                String str3 = (String) obj;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                String str4 = (String) this.f10671b;
                try {
                    jSONObject3.put("headers", new JSONObject());
                    jSONObject3.put("body", str3);
                    jSONObject2.put("base_url", "");
                    jSONObject2.put("signals", new JSONObject(str4));
                    jSONObject.put("request", jSONObject2);
                    jSONObject.put("response", jSONObject3);
                    jSONObject.put("flags", new JSONObject());
                    return r41.f(jSONObject);
                } catch (JSONException e11) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e11.getCause())));
                }
            case 8:
                fm0 fm0Var = (fm0) this.f10671b;
                Throwable th5 = (Throwable) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15061k3)).booleanValue()) {
                    ho0 ho0Var = (ho0) fm0Var.f8042c;
                    ey eyVar = u7.k.C.f33314h;
                    int iZzb = ho0Var.zzb();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(iZzb).length() + 22);
                    sb5.append("OptionalSignalTimeout:");
                    sb5.append(iZzb);
                    eyVar.d(sb5.toString(), th5);
                }
                return na1.f10830b;
            case 9:
                Throwable th6 = (Throwable) obj;
                String str5 = "";
                ((jy) ((no0) this.f10671b).f10951c).k(new g40(th6, i10));
                if (th6 instanceof SecurityException) {
                    um0Var = new um0(str5, i4, i14);
                } else if (th6 instanceof IllegalStateException) {
                    um0Var = new um0(str5, 3, i14);
                } else if (th6 instanceof IllegalArgumentException) {
                    um0Var = new um0(str5, i12, i14);
                } else {
                    um0Var = th6 instanceof TimeoutException ? new um0(str5, i11, i14) : new um0(str5, i13, i14);
                }
                return r41.f(um0Var);
            case 10:
                return r41.f(new im0((String) ((rm0) this.f10671b).f12451c, i11));
            case 11:
                fj fjVar = (fj) this.f10671b;
                qr0 qr0Var = (qr0) obj;
                if (qr0Var == null || (kr0Var = qr0Var.f12161a) == null || (ip0Var = qr0Var.f12162b) == null) {
                    throw new ug0(1, "Empty prefetch");
                }
                ok okVarZ = tk.z();
                mk mkVarA = nk.A();
                mkVarA.c();
                ((nk) mkVarA.f6964b).B();
                qk qkVarA = qk.A();
                mkVarA.c();
                ((nk) mkVarA.f6964b).C(qkVarA);
                okVarZ.c();
                ((tk) okVarZ.f6964b).A((nk) mkVarA.e());
                kr0Var.f9908a.zza().f6806f.p((tk) okVarZ.e());
                return fjVar.n(kr0Var, ip0Var.f9121b);
            case 12:
                iv0 iv0Var = (iv0) this.f10671b;
                Exception exc = (Exception) obj;
                synchronized (iv0Var) {
                    try {
                        iv0Var.f9184b = true;
                        throw exc;
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            case 13:
                return r41.f(((vr0) this.f10671b).zza(obj));
            case 14:
                i01 i01Var = (i01) obj;
                if (i01Var != null) {
                    return r41.f(i01Var);
                }
                l01 l01Var = (l01) this.f10671b;
                l01Var.f10000f.b(51);
                return r41.T(ga1.s(r41.F(l01Var.f9999e, new k01(l01Var, l01Var.f10001g))), o30.f11165n, da1.f7227a);
            case 15:
                f31 f31Var = ((p21) this.f10671b).f11504b;
                f31Var.getClass();
                db1 db1VarF = r41.F(f31Var.f7850b, new e31(f31Var, i13));
                f31Var.f7851c.e(15314, db1VarF);
                return db1VarF;
            default:
                return ((x21) this.f10671b).f14407c.zzb();
        }
    }

    public /* synthetic */ mq(Object obj, int i4) {
        this.f10670a = i4;
        this.f10671b = obj;
    }

    public mq(l01 l01Var) {
        this.f10670a = 14;
        Objects.requireNonNull(l01Var);
        this.f10671b = l01Var;
    }

    public mq(v8.j jVar, iq iqVar) {
        this.f10670a = 0;
        this.f10671b = iqVar;
    }
}
