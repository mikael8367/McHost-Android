package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ch0 f6801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rq0 f6802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final es0 f6803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.common.api.internal.n f6804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nk0 f6805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b90 f6806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public nq0 f6807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zq0 f6808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b70 f6809i;
    public final Executor j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final lh0 f6810k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final aj0 f6811l;

    public c60(ch0 ch0Var, rq0 rq0Var, es0 es0Var, com.google.android.gms.common.api.internal.n nVar, nk0 nk0Var, b90 b90Var, nq0 nq0Var, zq0 zq0Var, b70 b70Var, jy jyVar, lh0 lh0Var, aj0 aj0Var) {
        this.f6801a = ch0Var;
        this.f6802b = rq0Var;
        this.f6803c = es0Var;
        this.f6804d = nVar;
        this.f6805e = nk0Var;
        this.f6806f = b90Var;
        this.f6807g = nq0Var;
        this.f6808h = zq0Var;
        this.f6809i = b70Var;
        this.j = jyVar;
        this.f6810k = lh0Var;
        this.f6811l = aj0Var;
    }

    public final bs0 a(ListenableFuture listenableFuture) {
        if (this.f6807g != null) {
            es0 es0Var = this.f6803c;
            cs0 cs0Var = cs0.SERVER_TRANSACTION;
            Objects.requireNonNull(es0Var);
            return new fj(es0Var, cs0Var, null, es0.f7709d, Collections.EMPTY_LIST, r41.f(this.f6807g)).q();
        }
        fj fjVar = u7.k.C.j;
        fjVar.getClass();
        ul ulVar = yl.f15263w5;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            synchronized (fjVar.f8023c) {
                try {
                    fjVar.u();
                    ScheduledFuture scheduledFuture = (ScheduledFuture) fjVar.f8021a;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    fjVar.f8021a = ky.f9966d.schedule((g) fjVar.f8022b, ((Long) rVar.f34169c.a(yl.f15279x5)).longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f6803c.a(listenableFuture, cs0.SERVER_TRANSACTION).h(new mq(this.f6810k, 4)).q();
    }

    /* JADX WARN: Code duplicated, block: B:118:0x027a A[Catch: all -> 0x00fb, TRY_LEAVE, TryCatch #11 {all -> 0x00fb, blocks: (B:31:0x009a, B:33:0x00b9, B:35:0x00c1, B:37:0x00ce, B:39:0x00e6, B:43:0x0112, B:46:0x011d, B:48:0x0125, B:50:0x012c, B:54:0x0135, B:63:0x016d, B:57:0x0149, B:62:0x0158, B:65:0x0172, B:42:0x00fe, B:66:0x0186, B:73:0x01a5, B:76:0x01ad, B:80:0x01d0, B:82:0x01e6, B:86:0x0208, B:88:0x021f, B:91:0x0233, B:96:0x0246, B:97:0x0247, B:98:0x0254, B:102:0x0259, B:103:0x025a, B:108:0x0270, B:121:0x0281, B:112:0x0274, B:115:0x0277, B:117:0x0279, B:118:0x027a, B:120:0x0280, B:127:0x0294, B:87:0x0212, B:83:0x01f9, B:79:0x01bc, B:70:0x0194, B:71:0x0199, B:119:0x027b, B:104:0x025b, B:106:0x0265, B:92:0x0234, B:94:0x023e), top: B:186:0x009a, inners: #2, #5, #6, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0288  */
    /* JADX WARN: Code duplicated, block: B:130:0x0297  */
    /* JADX WARN: Code duplicated, block: B:132:0x029f  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:155:0x0312  */
    /* JADX WARN: Code duplicated, block: B:176:0x027b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0208 A[Catch: all -> 0x00fb, TryCatch #11 {all -> 0x00fb, blocks: (B:31:0x009a, B:33:0x00b9, B:35:0x00c1, B:37:0x00ce, B:39:0x00e6, B:43:0x0112, B:46:0x011d, B:48:0x0125, B:50:0x012c, B:54:0x0135, B:63:0x016d, B:57:0x0149, B:62:0x0158, B:65:0x0172, B:42:0x00fe, B:66:0x0186, B:73:0x01a5, B:76:0x01ad, B:80:0x01d0, B:82:0x01e6, B:86:0x0208, B:88:0x021f, B:91:0x0233, B:96:0x0246, B:97:0x0247, B:98:0x0254, B:102:0x0259, B:103:0x025a, B:108:0x0270, B:121:0x0281, B:112:0x0274, B:115:0x0277, B:117:0x0279, B:118:0x027a, B:120:0x0280, B:127:0x0294, B:87:0x0212, B:83:0x01f9, B:79:0x01bc, B:70:0x0194, B:71:0x0199, B:119:0x027b, B:104:0x025b, B:106:0x0265, B:92:0x0234, B:94:0x023e), top: B:186:0x009a, inners: #2, #5, #6, #7, #10 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0212 A[Catch: all -> 0x00fb, TryCatch #11 {all -> 0x00fb, blocks: (B:31:0x009a, B:33:0x00b9, B:35:0x00c1, B:37:0x00ce, B:39:0x00e6, B:43:0x0112, B:46:0x011d, B:48:0x0125, B:50:0x012c, B:54:0x0135, B:63:0x016d, B:57:0x0149, B:62:0x0158, B:65:0x0172, B:42:0x00fe, B:66:0x0186, B:73:0x01a5, B:76:0x01ad, B:80:0x01d0, B:82:0x01e6, B:86:0x0208, B:88:0x021f, B:91:0x0233, B:96:0x0246, B:97:0x0247, B:98:0x0254, B:102:0x0259, B:103:0x025a, B:108:0x0270, B:121:0x0281, B:112:0x0274, B:115:0x0277, B:117:0x0279, B:118:0x027a, B:120:0x0280, B:127:0x0294, B:87:0x0212, B:83:0x01f9, B:79:0x01bc, B:70:0x0194, B:71:0x0199, B:119:0x027b, B:104:0x025b, B:106:0x0265, B:92:0x0234, B:94:0x023e), top: B:186:0x009a, inners: #2, #5, #6, #7, #10 }] */
    public final bs0 b() {
        v7.o0 o0Var;
        g91 g91VarZ;
        String strOptString;
        String strOptString2;
        String strOptString3;
        int i4;
        String str;
        Pair pair;
        String str2;
        List listAsList;
        String string;
        rq0 rq0Var = this.f6802b;
        if (!rq0Var.f12507v) {
            v7.b3 b3Var = rq0Var.f12490d;
            if (b3Var.T != null || b3Var.O != null) {
                es0 es0Var = this.f6803c;
                cs0 cs0Var = cs0.PRELOADED_LOADER;
                Objects.requireNonNull(es0Var);
                ch0 ch0Var = this.f6801a;
                ul ulVar = yl.X2;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    ch0Var.f6885o = ch0Var.f6875d.f12505t;
                    hc.u(u7.k.C.f33316k, ch0Var.f6880i, "scar-preloader-ready");
                }
                String strA = ch0Var.f6875d.f12490d.T;
                if (TextUtils.isEmpty(strA)) {
                    o0Var = ch0Var.f6875d.f12490d.O;
                    if (o0Var != null) {
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14951d8)).booleanValue()) {
                            String str3 = o0Var.f34153a;
                            String str4 = o0Var.f34154b;
                            strOptString = "";
                            strOptString = new JSONObject(str3).optString("request_id", "");
                            strOptString2 = "";
                            strOptString2 = new JSONObject(str4).optString("request_id", "");
                            if (TextUtils.isEmpty(strOptString2)) {
                            }
                            ch0Var.f6880i.f12031a.put("ridmm", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                            g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                        }
                        g91VarZ = ch0Var.a(o0Var.f34153a, ch0Var.c(o0Var.f34154b));
                    } else {
                        g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                    }
                } else {
                    String strSubstring = "";
                    try {
                        strSubstring = new JSONObject(strA).optString("request_id", "");
                    } catch (JSONException unused) {
                    }
                    ul ulVar2 = yl.f15084l8;
                    if (((Boolean) rVar.f34169c.a(ulVar2)).booleanValue() && strSubstring.isEmpty()) {
                        int iLastIndexOf = strA.lastIndexOf("&request_id=");
                        strSubstring = iLastIndexOf != -1 ? strA.substring(iLastIndexOf + 12) : "";
                    }
                    String str5 = strSubstring;
                    if (TextUtils.isEmpty(str5)) {
                        g91VarZ = r41.z(new mk0(15, "Invalid ad string."));
                    } else {
                        synchronized (ch0Var.f6882l) {
                            try {
                                h8.v vVar = (h8.v) ch0Var.f6872a.U.zzb();
                                qe0 qe0Var = ch0Var.f6880i;
                                String strA2 = vVar.a(str5, qe0Var);
                                if (((Boolean) rVar.f34169c.a(ulVar2)).booleanValue() && !TextUtils.isEmpty(strA2)) {
                                    try {
                                        JSONObject jSONObjectOptJSONObject = new JSONObject(strA2).optJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS);
                                        if (jSONObjectOptJSONObject != null) {
                                            String strOptString4 = jSONObjectOptJSONObject.optString("query_info_type", "");
                                            if (((Boolean) rVar.f34169c.a(yl.f15117n8)).booleanValue()) {
                                                listAsList = Arrays.asList(((String) rVar.f34169c.a(yl.f15133o8)).split(","));
                                            } else {
                                                listAsList = Arrays.asList(((String) rVar.f34169c.a(yl.m8)).split(","));
                                            }
                                            if (listAsList.contains(z7.e0.r(strOptString4))) {
                                                int iLastIndexOf2 = strA.lastIndexOf("&");
                                                String strSubstring2 = iLastIndexOf2 != -1 ? strA.substring(0, iLastIndexOf2) : null;
                                                if (!TextUtils.isEmpty(strSubstring2)) {
                                                    try {
                                                        byte[] bArrDecode = Base64.decode(strSubstring2, 11);
                                                        byte[] bytes = str5.getBytes(StandardCharsets.UTF_8);
                                                        if (TextUtils.isEmpty(strA2)) {
                                                            string = null;
                                                        } else {
                                                            try {
                                                                string = new JSONObject(strA2).getString("arek");
                                                            } catch (JSONException e10) {
                                                                z7.z.k("Failed to get key from QueryJSONMap".concat(e10.toString()));
                                                                u7.k.C.f33314h.d("CryptoUtils.getKeyFromQueryJsonMap", e10);
                                                                string = null;
                                                            }
                                                        }
                                                        strA = wq0.a(bArrDecode, bytes, string, qe0Var);
                                                    } catch (IllegalArgumentException e11) {
                                                        z7.z.k("Failed to decode the adResponse. ".concat(e11.toString()));
                                                        u7.k.C.f33314h.d("PreloadedLoader.decryptAdResponseIfNecessary", e11);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (JSONException unused2) {
                                    }
                                }
                                if (TextUtils.isEmpty(strA)) {
                                    strOptString3 = "";
                                } else {
                                    try {
                                        strOptString3 = new JSONObject(strA).optString("render_id", "");
                                    } catch (JSONException unused3) {
                                        strOptString3 = "";
                                    }
                                }
                                String str6 = strOptString3;
                                if (TextUtils.isEmpty(str6)) {
                                    i4 = 0;
                                    str = null;
                                    if (str != null) {
                                        pair = new Pair(str, Integer.valueOf(i4));
                                    } else {
                                        pair = new Pair("", 0);
                                    }
                                    str2 = (String) pair.first;
                                    int iIntValue = ((Integer) pair.second).intValue();
                                    if (TextUtils.isEmpty(str2)) {
                                        synchronized (vVar) {
                                            vVar.f23217e.remove(str5);
                                            if (TextUtils.isEmpty(strA2)) {
                                                o0Var = ch0Var.f6875d.f12490d.O;
                                                if (o0Var != null) {
                                                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14951d8)).booleanValue()) {
                                                        String str7 = o0Var.f34153a;
                                                        String str8 = o0Var.f34154b;
                                                        strOptString = "";
                                                        strOptString = new JSONObject(str7).optString("request_id", "");
                                                        strOptString2 = "";
                                                        strOptString2 = new JSONObject(str8).optString("request_id", "");
                                                        if (TextUtils.isEmpty(strOptString2)) {
                                                        }
                                                        ch0Var.f6880i.f12031a.put("ridmm", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                                                        g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                    }
                                                    g91VarZ = ch0Var.a(o0Var.f34153a, ch0Var.c(o0Var.f34154b));
                                                } else {
                                                    g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                }
                                            } else {
                                                g91VarZ = ch0Var.a(strA, ch0Var.c(strA2));
                                            }
                                        }
                                    } else {
                                        synchronized (vVar) {
                                            vVar.f23217e.remove(str5);
                                            if (TextUtils.isEmpty(strA2)) {
                                                g91VarZ = ch0Var.a(strA, ch0Var.c(strA2));
                                            } else {
                                                o0Var = ch0Var.f6875d.f12490d.O;
                                                if (o0Var != null) {
                                                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14951d8)).booleanValue()) {
                                                        String str9 = o0Var.f34153a;
                                                        String str10 = o0Var.f34154b;
                                                        strOptString = "";
                                                        strOptString = new JSONObject(str9).optString("request_id", "");
                                                        strOptString2 = "";
                                                        strOptString2 = new JSONObject(str10).optString("request_id", "");
                                                        if (TextUtils.isEmpty(strOptString2)) {
                                                        }
                                                        ch0Var.f6880i.f12031a.put("ridmm", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                                                        g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                    }
                                                    g91VarZ = ch0Var.a(o0Var.f34153a, ch0Var.c(o0Var.f34154b));
                                                } else {
                                                    g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    String str11 = "";
                                    try {
                                        str11 = new String(Base64.decode(str6, 0), StandardCharsets.UTF_8);
                                    } catch (IllegalArgumentException e12) {
                                        z7.z.k("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(str6)));
                                        u7.k.C.f33314h.d("PreloadedLoader.decodeRenderId", e12);
                                    }
                                    List listO = b1.p.d(new u41(':')).o(str11);
                                    if (listO.size() == 2) {
                                        str = (String) listO.get(0);
                                        i4 = Integer.parseInt((String) listO.get(1));
                                    } else {
                                        z7.z.k("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(str6)));
                                        i4 = 0;
                                        str = null;
                                    }
                                    if (str != null) {
                                        pair = new Pair(str, Integer.valueOf(i4));
                                    } else {
                                        pair = new Pair("", 0);
                                    }
                                    str2 = (String) pair.first;
                                    int iIntValue2 = ((Integer) pair.second).intValue();
                                    if (TextUtils.isEmpty(str2) || iIntValue2 <= 0) {
                                        synchronized (vVar) {
                                            vVar.f23217e.remove(str5);
                                        }
                                        if (TextUtils.isEmpty(strA2)) {
                                            g91VarZ = ch0Var.a(strA, ch0Var.c(strA2));
                                        } else {
                                            o0Var = ch0Var.f6875d.f12490d.O;
                                            if (o0Var != null) {
                                                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14951d8)).booleanValue()) {
                                                    String str12 = o0Var.f34153a;
                                                    String str13 = o0Var.f34154b;
                                                    strOptString = "";
                                                    try {
                                                        strOptString = new JSONObject(str12).optString("request_id", "");
                                                    } catch (JSONException unused4) {
                                                    }
                                                    strOptString2 = "";
                                                    try {
                                                        strOptString2 = new JSONObject(str13).optString("request_id", "");
                                                    } catch (JSONException unused5) {
                                                    }
                                                    if (TextUtils.isEmpty(strOptString2) && strOptString.equals(strOptString2)) {
                                                        h8.v vVar2 = (h8.v) ch0Var.f6872a.U.zzb();
                                                        synchronized (vVar2) {
                                                            vVar2.f23217e.remove(strOptString);
                                                        }
                                                        ch0Var.f6880i.f12031a.put("request_id", strOptString);
                                                    } else {
                                                        ch0Var.f6880i.f12031a.put("ridmm", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                                                        g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                    }
                                                }
                                                g91VarZ = ch0Var.a(o0Var.f34153a, ch0Var.c(o0Var.f34154b));
                                            } else {
                                                g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                            }
                                        }
                                    } else {
                                        synchronized (vVar) {
                                            try {
                                                h8.u uVar = (h8.u) vVar.f23217e.get(str5);
                                                if (uVar == null || !uVar.f23212c.contains(str2)) {
                                                    synchronized (vVar) {
                                                        try {
                                                            h8.u uVar2 = (h8.u) vVar.f23217e.get(str5);
                                                            if (uVar2 != null) {
                                                                HashSet hashSet = uVar2.f23212c;
                                                                hashSet.add(str2);
                                                                if (hashSet.size() < iIntValue2) {
                                                                }
                                                            }
                                                            synchronized (vVar) {
                                                                vVar.f23217e.remove(str5);
                                                            }
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                    }
                                                    if (TextUtils.isEmpty(strA2)) {
                                                        g91VarZ = ch0Var.a(strA, ch0Var.c(strA2));
                                                    } else {
                                                        o0Var = ch0Var.f6875d.f12490d.O;
                                                        if (o0Var != null) {
                                                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14951d8)).booleanValue()) {
                                                                String str14 = o0Var.f34153a;
                                                                String str15 = o0Var.f34154b;
                                                                strOptString = "";
                                                                strOptString = new JSONObject(str14).optString("request_id", "");
                                                                strOptString2 = "";
                                                                strOptString2 = new JSONObject(str15).optString("request_id", "");
                                                                if (TextUtils.isEmpty(strOptString2)) {
                                                                }
                                                                ch0Var.f6880i.f12031a.put("ridmm", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
                                                                g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                            }
                                                            g91VarZ = ch0Var.a(o0Var.f34153a, ch0Var.c(o0Var.f34154b));
                                                        } else {
                                                            g91VarZ = r41.z(new mk0(14, "Mismatch request IDs."));
                                                        }
                                                    }
                                                } else {
                                                    g91VarZ = r41.z(new mk0(10, "The ad has already been shown."));
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                }
                return new fj(es0Var, cs0Var, null, es0.f7709d, Collections.EMPTY_LIST, g91VarZ).q();
            }
        }
        return a(this.f6809i.j());
    }

    public final bs0 c(ListenableFuture listenableFuture) {
        fj fjVarH = this.f6803c.a(listenableFuture, cs0.RENDERER).f(new dl0(this, 17)).h(this.f6805e);
        ul ulVar = yl.P6;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            long jIntValue = ((Integer) rVar.f34169c.a(yl.Q6)).intValue();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            fjVarH = fjVarH.p(jIntValue);
        }
        return fjVarH.q();
    }
}
