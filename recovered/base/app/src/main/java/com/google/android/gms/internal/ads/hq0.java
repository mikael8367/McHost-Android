package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hq0 {
    public final ax A;
    public final AbstractCollection A0;
    public final String B;
    public final boolean B0;
    public final JSONObject C;
    public final r71 C0;
    public final JSONObject D;
    public final boolean D0;
    public final String E;
    public final int E0;
    public final String F;
    public final String F0;
    public final String G;
    public final String G0;
    public final String H;
    public final Bundle H0;
    public final String I;
    public final boolean I0;
    public final boolean J;
    public final String J0;
    public final boolean K;
    public final JSONArray K0;
    public final boolean L;
    public final int L0;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final int Q;
    public final int R;
    public final boolean S;
    public final boolean T;
    public final String U;
    public final sq0 V;
    public final boolean W;
    public final boolean X;
    public final int Y;
    public final String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f8729a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f8730a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8731b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final String f8732b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8733c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f8734c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8735d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final uu f8736d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8737e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final v7.f3 f8738e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f8739f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final String f8740f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f8741g;
    public final boolean g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f8742h;
    public final JSONObject h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f8743i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f8744i0;
    public final String j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final JSONObject f8745j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f8746k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final boolean f8747k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ew f8748l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final String f8749l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f8750m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final boolean f8751m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final List f8752n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final String f8753n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List f8754o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final String f8755o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f8756p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final String f8757p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8758q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final boolean f8759q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f8760r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public final boolean f8761r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final lq0 f8762s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final int f8763s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f8764t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final String f8765t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List f8766u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final AbstractCollection f8767u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final JSONObject f8768v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final boolean f8769v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f8770w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final HashMap f8771w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f8772x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final xc.c f8773x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f8774y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final a8.k f8775y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final String f8776z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final double f8777z0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:380:0x0a9c A[PHI: r17 r104 r105 r106
      0x0a9c: PHI (r17v16 java.util.List) = 
      (r17v10 java.util.List)
      (r17v11 java.util.List)
      (r17v12 java.util.List)
      (r17v13 java.util.List)
      (r17v14 java.util.List)
      (r17v15 java.util.List)
      (r17v18 java.util.List)
     binds: [B:400:0x0b92, B:397:0x0b36, B:394:0x0b1a, B:391:0x0aff, B:385:0x0acf, B:382:0x0ab4, B:379:0x0a9a] A[DONT_GENERATE, DONT_INLINE]
      0x0a9c: PHI (r104v14 java.util.List) = 
      (r104v8 java.util.List)
      (r104v9 java.util.List)
      (r104v10 java.util.List)
      (r104v11 java.util.List)
      (r104v12 java.util.List)
      (r104v13 java.util.List)
      (r104v18 java.util.List)
     binds: [B:400:0x0b92, B:397:0x0b36, B:394:0x0b1a, B:391:0x0aff, B:385:0x0acf, B:382:0x0ab4, B:379:0x0a9a] A[DONT_GENERATE, DONT_INLINE]
      0x0a9c: PHI (r105v14 java.util.List) = 
      (r105v8 java.util.List)
      (r105v9 java.util.List)
      (r105v10 java.util.List)
      (r105v11 java.util.List)
      (r105v12 java.util.List)
      (r105v13 java.util.List)
      (r105v16 java.util.List)
     binds: [B:400:0x0b92, B:397:0x0b36, B:394:0x0b1a, B:391:0x0aff, B:385:0x0acf, B:382:0x0ab4, B:379:0x0a9a] A[DONT_GENERATE, DONT_INLINE]
      0x0a9c: PHI (r106v14 java.util.List) = 
      (r106v8 java.util.List)
      (r106v9 java.util.List)
      (r106v10 java.util.List)
      (r106v11 java.util.List)
      (r106v12 java.util.List)
      (r106v13 java.util.List)
      (r106v16 java.util.List)
     binds: [B:400:0x0b92, B:397:0x0b36, B:394:0x0b1a, B:391:0x0aff, B:385:0x0acf, B:382:0x0ab4, B:379:0x0a9a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:435:0x0cf2 A[PHI: r17 r104 r105 r106
      0x0cf2: PHI (r17v86 java.util.List) = 
      (r17v3 java.util.List)
      (r17v4 java.util.List)
      (r17v5 java.util.List)
      (r17v6 java.util.List)
      (r17v7 java.util.List)
      (r17v8 java.util.List)
      (r17v9 java.util.List)
      (r17v16 java.util.List)
      (r17v87 java.util.List)
     binds: [B:433:0x0cea, B:430:0x0ccb, B:427:0x0cac, B:421:0x0c62, B:418:0x0c46, B:415:0x0c2a, B:412:0x0c0c, B:380:0x0a9c, B:12:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0cf2: PHI (r104v99 java.util.List) = 
      (r104v1 java.util.List)
      (r104v2 java.util.List)
      (r104v3 java.util.List)
      (r104v4 java.util.List)
      (r104v5 java.util.List)
      (r104v6 java.util.List)
      (r104v7 java.util.List)
      (r104v14 java.util.List)
      (r104v100 java.util.List)
     binds: [B:433:0x0cea, B:430:0x0ccb, B:427:0x0cac, B:421:0x0c62, B:418:0x0c46, B:415:0x0c2a, B:412:0x0c0c, B:380:0x0a9c, B:12:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0cf2: PHI (r105v55 java.util.List) = 
      (r105v1 java.util.List)
      (r105v2 java.util.List)
      (r105v3 java.util.List)
      (r105v4 java.util.List)
      (r105v5 java.util.List)
      (r105v6 java.util.List)
      (r105v7 java.util.List)
      (r105v14 java.util.List)
      (r105v56 java.util.List)
     binds: [B:433:0x0cea, B:430:0x0ccb, B:427:0x0cac, B:421:0x0c62, B:418:0x0c46, B:415:0x0c2a, B:412:0x0c0c, B:380:0x0a9c, B:12:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0cf2: PHI (r106v56 java.util.List) = 
      (r106v1 java.util.List)
      (r106v2 java.util.List)
      (r106v3 java.util.List)
      (r106v4 java.util.List)
      (r106v5 java.util.List)
      (r106v6 java.util.List)
      (r106v7 java.util.List)
      (r106v14 java.util.List)
      (r106v57 java.util.List)
     binds: [B:433:0x0cea, B:430:0x0ccb, B:427:0x0cac, B:421:0x0c62, B:418:0x0c46, B:415:0x0c2a, B:412:0x0c0c, B:380:0x0a9c, B:12:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public hq0(JsonReader jsonReader) throws IOException {
        List list;
        List list2;
        List list3;
        ff0 ff0Var;
        List listR = Collections.EMPTY_LIST;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        s61 s61Var = v61.f13811b;
        r71 r71Var = r71.f12346e;
        HashMap map = new HashMap();
        Bundle bundle = new Bundle();
        jsonReader.beginObject();
        List listR2 = listR;
        List listA = listR2;
        List listR3 = listA;
        List listA2 = listR3;
        JSONObject jSONObjectS = jSONObject;
        JSONObject jSONObjectS2 = jSONObject2;
        JSONObject jSONObjectS3 = jSONObject3;
        JSONObject jSONObjectS4 = jSONObject4;
        JSONObject jSONObjectS5 = jSONObject5;
        JSONObject jSONObjectS6 = jSONObject6;
        AbstractCollection abstractCollectionR = r71Var;
        AbstractCollection abstractCollectionR2 = abstractCollectionR;
        AbstractCollection abstractCollectionP = abstractCollectionR2;
        HashMap map2 = map;
        Bundle bundle2 = bundle;
        String strNextString = "";
        String strNextString2 = strNextString;
        String strNextString3 = strNextString2;
        String strNextString4 = strNextString3;
        String strNextString5 = strNextString4;
        String string = strNextString5;
        String strNextString6 = string;
        String strNextString7 = strNextString6;
        String strNextString8 = strNextString7;
        String strNextString9 = strNextString8;
        String strNextString10 = strNextString9;
        String strNextString11 = strNextString10;
        String strNextString12 = strNextString11;
        String strNextString13 = strNextString12;
        String strNextString14 = strNextString13;
        String strNextString15 = strNextString14;
        String strNextString16 = strNextString15;
        String strNextString17 = strNextString16;
        String strNextString18 = strNextString17;
        String strNextString19 = strNextString18;
        String strNextString20 = strNextString19;
        String strNextString21 = strNextString20;
        String strNextString22 = strNextString21;
        double dNextDouble = 0.0d;
        int i4 = 0;
        int i10 = 0;
        ew ewVarE = null;
        int iNextInt = 0;
        lq0 lq0Var = null;
        ax axVar = null;
        boolean zNextBoolean = false;
        boolean zNextBoolean2 = false;
        boolean zNextBoolean3 = false;
        boolean zNextBoolean4 = false;
        boolean zNextBoolean5 = false;
        boolean zNextBoolean6 = false;
        boolean zNextBoolean7 = false;
        int i11 = -1;
        int iNextInt2 = 0;
        boolean zNextBoolean8 = false;
        boolean zNextBoolean9 = false;
        boolean zNextBoolean10 = false;
        int iNextInt3 = 0;
        int iNextInt4 = -1;
        boolean zNextBoolean11 = false;
        uu uuVar = null;
        v7.f3 f3Var = null;
        boolean zNextBoolean12 = false;
        boolean zNextBoolean13 = false;
        boolean zNextBoolean14 = false;
        String strNextString23 = null;
        boolean zNextBoolean15 = false;
        boolean zNextBoolean16 = false;
        boolean zNextBoolean17 = false;
        boolean zNextBoolean18 = false;
        int iNextInt5 = 0;
        boolean zNextBoolean19 = false;
        xc.c cVar = null;
        a8.k kVar = null;
        int i12 = 2;
        boolean zNextBoolean20 = false;
        boolean zNextBoolean21 = false;
        int iNextInt6 = -1;
        boolean zNextBoolean22 = true;
        JSONArray jSONArrayT = null;
        List listR4 = listA2;
        List listR5 = listR4;
        List listR6 = listR5;
        List listR7 = listR6;
        List listR8 = listR7;
        List listR9 = listR8;
        List listR10 = listR9;
        List listR11 = listR10;
        List listR12 = listR11;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            String str = strNextName == null ? "" : strNextName;
            String str2 = "id";
            switch (str.hashCode()) {
                case -2138196627:
                    String str3 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str3.equals("ad_source_instance_name")) {
                        strNextString14 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1980587809:
                    String str4 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str4.equals("debug_signals")) {
                        jSONObjectS2 = kb.a2.s(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1965512151:
                    String str5 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str5.equals("omid_settings")) {
                        jSONObjectS4 = kb.a2.s(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1964744830:
                    String str6 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str6.equals("offline_ad_config") && ((Boolean) yl.f14971ea.d()).booleanValue()) {
                        JSONObject jSONObjectS7 = kb.a2.s(jsonReader);
                        kVar = new a8.k(jSONObjectS7.optInt("impression_prerequisite", 0), jSONObjectS7.optInt("click_prerequisite", 0), jSONObjectS7.optBoolean("notification_flow_enabled", false));
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1871425831:
                    String str7 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str7.equals("recursive_server_response_data")) {
                        strNextString17 = jsonReader.nextString();
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1843156475:
                    String str8 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str8.equals("is_consent")) {
                        zNextBoolean18 = jsonReader.nextBoolean();
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1840512279:
                    String str9 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str9.equals("presentation_urls")) {
                        abstractCollectionR2 = kb.a2.r(jsonReader);
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1828733410:
                    String str10 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (!str10.equals("network_ping_config")) {
                        jsonReader.skipValue();
                    } else if (((Boolean) yl.f14935ca.d()).booleanValue()) {
                        JSONObject jSONObjectOptJSONObject = kb.a2.s(jsonReader).optJSONObject("ping_strategy");
                        cVar = new xc.c(jSONObjectOptJSONObject == null ? new a8.l(1, 0, 1.0d, false) : new a8.l(jSONObjectOptJSONObject.optInt("max_attempts", 1), jSONObjectOptJSONObject.optInt("initial_backoff_ms", 0), jSONObjectOptJSONObject.optDouble("backoff_multiplier", 1.0d), jSONObjectOptJSONObject.optBoolean("buffer_after_max_attempts", false)), 2);
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1812055556:
                    String str11 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str11.equals("play_prewarm_options")) {
                        JSONObject jSONObjectS8 = kb.a2.s(jsonReader);
                        uu uuVar2 = new uu(jSONObjectS8.optBoolean("enable_prewarming", false), jSONObjectS8.optString("prefetch_url", ""), jSONObjectS8.optBoolean("skip_offline_notification_flow", false), jSONObjectS8.optBoolean("enable_hsdp_service", false), jSONObjectS8.optString("target_package", ""), jSONObjectS8.optInt("hsdp_invocation_callback_bitmask", 0), jSONObjectS8.optString("referrer", ""), jSONObjectS8.optString("extra_query_params", "{}"));
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        uuVar = uuVar2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1785028569:
                    String str12 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str12.equals("parallel_key")) {
                        strNextString19 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1776946669:
                    String str13 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str13.equals("ad_source_name")) {
                        strNextString12 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1732897806:
                    String str14 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (!str14.equals("post_click_lifecycle_interaction_macroed_params")) {
                        jsonReader.skipValue();
                    } else if (((Boolean) yl.Le.d()).booleanValue()) {
                        strNextString21 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    } else {
                        jsonReader.skipValue();
                    }
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1662989631:
                    String str15 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str15.equals("is_interscroller")) {
                        zNextBoolean12 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1620552059:
                    String str16 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str16.equals("preload_sort_type")) {
                        int iNextInt7 = jsonReader.nextInt();
                        int[] iArr = {1, 2, 3};
                        int i13 = 0;
                        while (true) {
                            if (i13 < 3) {
                                int i14 = iArr[i13];
                                int i15 = i14 - 1;
                                if (i14 == 0) {
                                    throw null;
                                }
                                if (i15 == iNextInt7) {
                                    i12 = i14;
                                } else {
                                    i13++;
                                }
                            } else {
                                i12 = 2;
                            }
                        }
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    } else {
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    break;
                case -1620470467:
                    String str17 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str17.equals("backend_query_id")) {
                        strNextString9 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1550155393:
                    String str18 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str18.equals("nofill_urls")) {
                        listR11 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1456307492:
                    String str19 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str19.equals("post_click_lifecycle_interaction_label")) {
                        if (((Boolean) yl.Le.d()).booleanValue()) {
                            strNextString20 = jsonReader.nextString();
                            listR12 = list;
                            listR10 = list3;
                            listR9 = list2;
                            listR11 = listR11;
                        } else {
                            jsonReader.skipValue();
                            listR12 = list;
                            listR10 = list3;
                            listR9 = list2;
                            listR11 = listR11;
                        }
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1440104884:
                    String str20 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str20.equals("is_custom_close_blocked")) {
                        zNextBoolean6 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1439500848:
                    String str21 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str21.equals("orientation")) {
                        String strNextString24 = jsonReader.nextString();
                        i11 = "landscape".equalsIgnoreCase(strNextString24) ? 6 : "portrait".equalsIgnoreCase(strNextString24) ? 7 : -1;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1428969291:
                    String str22 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str22.equals("enable_omid")) {
                        zNextBoolean8 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1406227629:
                    String str23 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str23.equals("buffer_click_url_as_ready_to_ping")) {
                        zNextBoolean16 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1403779768:
                    String str24 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str24.equals("showable_impression_type")) {
                        iNextInt3 = jsonReader.nextInt();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1375413093:
                    String str25 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str25.equals("ad_cover")) {
                        jSONObjectS5 = kb.a2.s(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1360811658:
                    String str26 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str26.equals("ad_sizes")) {
                        listA2 = iq0.a(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1306015996:
                    String str27 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str27.equals("adapters")) {
                        listR3 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1303332046:
                    String str28 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str28.equals("test_mode_enabled")) {
                        zNextBoolean5 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1289032093:
                    String str29 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str29.equals(HandleInvocationsFromAdViewer.KEY_EXTRAS)) {
                        jSONObjectS3 = kb.a2.s(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1240082064:
                    String str30 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str30.equals("ad_event_value")) {
                        JSONObject jSONObjectS9 = kb.a2.s(jsonReader);
                        v7.f3 f3Var2 = new v7.f3(jSONObjectS9.getInt("type_num"), jSONObjectS9.getInt("precision_num"), jSONObjectS9.getLong("value"), jSONObjectS9.getString(InAppPurchaseMetaData.KEY_CURRENCY));
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        f3Var = f3Var2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1234181075:
                    String str31 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str31.equals("allow_pub_rendered_attribution")) {
                        zNextBoolean = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1168140544:
                    String str32 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str32.equals("presentation_error_urls")) {
                        listR12 = kb.a2.r(jsonReader);
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1152230954:
                    String str33 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str33.equals("ad_type")) {
                        String strNextString25 = jsonReader.nextString();
                        i4 = "banner".equals(strNextString25) ? 1 : "interstitial".equals(strNextString25) ? 2 : "native_express".equals(strNextString25) ? 3 : "native".equals(strNextString25) ? 4 : "rewarded".equals(strNextString25) ? 5 : "app_open_ad".equals(strNextString25) ? 6 : "rewarded_interstitial".equals(strNextString25) ? 7 : 0;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1146534047:
                    String str34 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str34.equals("is_scroll_aware")) {
                        zNextBoolean10 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1115838944:
                    String str35 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str35.equals("fill_urls")) {
                        listR10 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1081936678:
                    String str36 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str36.equals("allocation_id")) {
                        strNextString3 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1078050970:
                    String str37 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str37.equals("video_complete_urls")) {
                        listR9 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -1051269058:
                    String str38 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str38.equals("active_view")) {
                        string = kb.a2.s(jsonReader).toString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -982608540:
                    String str39 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str39.equals("valid_from_timestamp")) {
                        strNextString2 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -972056451:
                    String str40 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str40.equals("ad_source_instance_id")) {
                        strNextString15 = jsonReader.nextString();
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -776859333:
                    String str41 = str;
                    list = listR12;
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    if (str41.equals("click_urls")) {
                        listR4 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -652881372:
                    String str42 = str;
                    list = listR12;
                    jsonReader = jsonReader;
                    if (str42.equals("on_device_storage_configs")) {
                        if (((Boolean) yl.X8.d()).booleanValue()) {
                            s61 s61Var2 = v61.f13811b;
                            String str43 = "initialCapacity";
                            r41.w(4, "initialCapacity");
                            Object[] objArrCopyOf = new Object[4];
                            jsonReader.beginArray();
                            int i16 = 0;
                            while (jsonReader.hasNext()) {
                                r71 r71Var2 = r71.f12346e;
                                jsonReader.beginObject();
                                r71 r71VarP = r71Var2;
                                Long lValueOf = null;
                                while (jsonReader.hasNext()) {
                                    String strNextName2 = jsonReader.nextName();
                                    if (Objects.equals(strNextName2, str2)) {
                                        lValueOf = Long.valueOf(jsonReader.nextLong());
                                    } else {
                                        if (Objects.equals(strNextName2, "event_types")) {
                                            r41.w(4, str43);
                                            Object[] objArrCopyOf2 = new Object[4];
                                            jsonReader.beginArray();
                                            int i17 = 0;
                                            while (jsonReader.hasNext()) {
                                                Integer numValueOf = Integer.valueOf(jsonReader.nextInt());
                                                String str44 = str43;
                                                int length = objArrCopyOf2.length;
                                                String str45 = str2;
                                                int i18 = i17 + 1;
                                                List list4 = listR11;
                                                int iD = p61.d(length, i18);
                                                if (iD > length) {
                                                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iD);
                                                }
                                                objArrCopyOf2[i17] = numValueOf;
                                                i17 = i18;
                                                str43 = str44;
                                                str2 = str45;
                                                listR11 = list4;
                                            }
                                            jsonReader.endArray();
                                            r71VarP = v61.p(objArrCopyOf2, i17);
                                        } else {
                                            jsonReader.skipValue();
                                        }
                                        jsonReader = jsonReader;
                                    }
                                }
                                List list5 = listR11;
                                String str46 = str43;
                                String str47 = str2;
                                jsonReader.endObject();
                                if (lValueOf == null || r71VarP.isEmpty()) {
                                    ff0Var = null;
                                } else {
                                    long jLongValue = lValueOf.longValue();
                                    r71 r71Var3 = r71VarP;
                                    int i19 = r71Var3.f12348d;
                                    int[] iArr2 = new int[i19];
                                    for (int i20 = 0; i20 < i19; i20++) {
                                        iArr2[i20] = ((Integer) r71Var3.get(i20)).intValue();
                                    }
                                    ff0Var = new ff0(jLongValue, iArr2);
                                }
                                if (ff0Var != null) {
                                    int length2 = objArrCopyOf.length;
                                    int i21 = i16;
                                    int i22 = i21 + 1;
                                    int iD2 = p61.d(length2, i22);
                                    objArrCopyOf = iD2 > length2 ? Arrays.copyOf(objArrCopyOf, iD2) : objArrCopyOf;
                                    objArrCopyOf[i21] = ff0Var;
                                    i16 = i22;
                                }
                                str43 = str46;
                                str2 = str47;
                                listR11 = list5;
                                listR10 = listR10;
                                listR9 = listR9;
                            }
                            list2 = listR9;
                            list3 = listR10;
                            listR11 = listR11;
                            jsonReader.endArray();
                            abstractCollectionP = v61.p(objArrCopyOf, i16);
                            listR12 = list;
                            listR10 = list3;
                            listR9 = list2;
                            listR11 = listR11;
                        } else {
                            list2 = listR9;
                            list3 = listR10;
                            listR11 = listR11;
                            jsonReader.skipValue();
                            listR12 = list;
                            listR10 = list3;
                            listR9 = list2;
                            listR11 = listR11;
                        }
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -570101180:
                    String str48 = str;
                    list = listR12;
                    if (str48.equals("late_load_urls")) {
                        abstractCollectionR = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -544216775:
                    String str49 = str;
                    list = listR12;
                    if (str49.equals("safe_browsing")) {
                        JSONObject jSONObjectS10 = kb.a2.s(jsonReader);
                        ax axVar2 = new ax(jSONObjectS10.optString("click_string", ""), jSONObjectS10.optString("report_url", ""), jSONObjectS10.optBoolean("rendered_ad_enabled", false), jSONObjectS10.optBoolean("non_malicious_reporting_enabled", false), kb.a2.p(jSONObjectS10.optJSONArray("allowed_headers"), null), jSONObjectS10.optBoolean("protection_enabled", false), jSONObjectS10.optBoolean("malicious_reporting_enabled", false), kb.a2.p(jSONObjectS10.optJSONArray("webview_permissions"), null));
                        listR11 = listR11;
                        listR12 = list;
                        axVar = axVar2;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -437057161:
                    String str50 = str;
                    list = listR12;
                    if (str50.equals("imp_urls")) {
                        listR5 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -404433734:
                    String str51 = str;
                    list = listR12;
                    if (str51.equals("rtb_native_required_assets")) {
                        jSONObjectS6 = kb.a2.s(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -404326515:
                    String str52 = str;
                    list = listR12;
                    if (str52.equals("render_timeout_ms")) {
                        iNextInt2 = jsonReader.nextInt();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -397704715:
                    String str53 = str;
                    list = listR12;
                    if (str53.equals("ad_close_time_ms")) {
                        iNextInt4 = jsonReader.nextInt();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -388807511:
                    String str54 = str;
                    list = listR12;
                    if (str54.equals("content_url")) {
                        strNextString23 = jsonReader.nextString();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -369773488:
                    String str55 = str;
                    list = listR12;
                    if (str55.equals("is_close_button_enabled")) {
                        jsonReader.nextBoolean();
                        list2 = listR9;
                        list3 = listR10;
                        listR11 = listR11;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -213449460:
                    String str56 = str;
                    list = listR12;
                    if (str56.equals("force_disable_hardware_acceleration")) {
                        zNextBoolean15 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -213424028:
                    String str57 = str;
                    list = listR12;
                    if (str57.equals("watermark")) {
                        strNextString8 = jsonReader.nextString();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -180214626:
                    String str58 = str;
                    list = listR12;
                    if (str58.equals("native_required_asset_viewability")) {
                        zNextBoolean14 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -154616268:
                    String str59 = str;
                    list = listR12;
                    if (str59.equals("is_offline_ad")) {
                        zNextBoolean13 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case -29338502:
                    String str60 = str;
                    list = listR12;
                    if (str60.equals("allow_custom_click_gesture")) {
                        zNextBoolean3 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 3107:
                    String str61 = str;
                    list = listR12;
                    if (str61.equals("ad")) {
                        lq0Var = new lq0(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    } else {
                        list2 = listR9;
                        list3 = listR10;
                        listR11 = listR11;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    break;
                case 3355:
                    String str62 = str;
                    list = listR12;
                    if (str62.equals("id")) {
                        strNextString4 = jsonReader.nextString();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 3076010:
                    String str63 = str;
                    list = listR12;
                    if (str63.equals("data")) {
                        jSONObjectS = kb.a2.s(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 37109963:
                    String str64 = str;
                    list = listR12;
                    if (str64.equals("request_id")) {
                        strNextString16 = jsonReader.nextString();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 63195984:
                    String str65 = str;
                    list = listR12;
                    if (str65.equals("render_test_label")) {
                        zNextBoolean4 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 107433883:
                    String str66 = str;
                    list = listR12;
                    if (str66.equals("qdata")) {
                        strNextString5 = jsonReader.nextString();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 230323073:
                    String str67 = str;
                    list = listR12;
                    if (str67.equals("ad_load_urls")) {
                        listR6 = kb.a2.r(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 281223176:
                    String str68 = str;
                    list = listR12;
                    if (str68.equals("is_secondary_analytics_logging_enabled")) {
                        zNextBoolean22 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 418392395:
                    String str69 = str;
                    list = listR12;
                    if (str69.equals("is_closable_area_disabled")) {
                        zNextBoolean7 = jsonReader.nextBoolean();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 542250332:
                    String str70 = str;
                    list = listR12;
                    if (str70.equals("consent_form_action_identifier")) {
                        iNextInt5 = jsonReader.nextInt();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 549176928:
                    String str71 = str;
                    list = listR12;
                    if (str71.equals("presentation_error_timeout_ms")) {
                        iNextInt = jsonReader.nextInt();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 597473788:
                    String str72 = str;
                    list = listR12;
                    if (str72.equals("debug_dialog_string")) {
                        strNextString6 = jsonReader.nextString();
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 639133141:
                    String str73 = str;
                    list = listR12;
                    if (str73.equals("response_info_extras_override")) {
                        if (((Boolean) yl.Y7.d()).booleanValue()) {
                            try {
                                Bundle bundleX = kb.a2.x(kb.a2.s(jsonReader));
                                if (bundleX != null) {
                                    bundle2 = bundleX;
                                }
                                listR12 = list;
                            } catch (IllegalStateException unused) {
                                jsonReader.skipValue();
                                list2 = listR9;
                                list3 = listR10;
                                listR11 = listR11;
                                listR12 = list;
                                listR10 = list3;
                                listR9 = list2;
                            }
                            listR11 = listR11;
                        } else {
                            jsonReader.skipValue();
                        }
                        list2 = listR9;
                        list3 = listR10;
                        listR11 = listR11;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 754887508:
                    String str74 = str;
                    list = listR12;
                    if (str74.equals("container_sizes")) {
                        listA = iq0.a(jsonReader);
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 791122864:
                    String str75 = str;
                    list = listR12;
                    if (str75.equals("impression_type")) {
                        int iNextInt8 = jsonReader.nextInt();
                        i10 = (iNextInt8 == 0 || iNextInt8 == 1 || iNextInt8 == 3 || iNextInt8 == 4) ? iNextInt8 : 0;
                        listR12 = list;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 805095541:
                    if (!str.equals("analytics_event_name_to_parameters_map")) {
                        list = listR12;
                        list2 = listR9;
                        list3 = listR10;
                        listR11 = listR11;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    } else if (((Boolean) yl.V0.d()).booleanValue()) {
                        HashMap map3 = new HashMap();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            HashMap map4 = new HashMap();
                            jsonReader.beginObject();
                            while (jsonReader.hasNext()) {
                                map4.put(jsonReader.nextName(), jsonReader.nextString());
                                listR12 = listR12;
                            }
                            jsonReader.endObject();
                            map3.put(strNextName3, map4);
                        }
                        jsonReader.endObject();
                        listR11 = listR11;
                        map2 = map3;
                        listR11 = listR11;
                    } else {
                        list = listR12;
                        jsonReader.skipValue();
                        list2 = listR9;
                        list3 = listR10;
                        listR11 = listR11;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    break;
                case 1010584092:
                    if (str.equals("transaction_id")) {
                        strNextString = jsonReader.nextString();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1100650276:
                    if (str.equals("rewards")) {
                        ewVarE = ew.e(kb.a2.t(jsonReader));
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1141602460:
                    if (str.equals("adapter_response_info_key")) {
                        strNextString18 = jsonReader.nextString();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1186014765:
                    if (str.equals("cache_hit_urls")) {
                        kb.a2.r(jsonReader);
                        list2 = listR9;
                        list3 = listR10;
                        listR11 = listR11;
                        list = listR12;
                        listR12 = list;
                        listR10 = list3;
                        listR9 = list2;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1303622534:
                    if (str.equals("preload_sort_value")) {
                        listR11 = listR11;
                        dNextDouble = jsonReader.nextDouble();
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1320579560:
                    if (str.equals("base_creative_conversion_url")) {
                        if (((Boolean) yl.Le.d()).booleanValue()) {
                            strNextString22 = jsonReader.nextString();
                            listR11 = listR11;
                            listR11 = listR11;
                        } else {
                            jsonReader.skipValue();
                            list2 = listR9;
                            list3 = listR10;
                            listR11 = listR11;
                            list = listR12;
                            listR12 = list;
                            listR10 = list3;
                            listR9 = list2;
                            listR11 = listR11;
                        }
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1321720943:
                    if (str.equals("allow_pub_owned_ad_view")) {
                        zNextBoolean2 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1422388341:
                    if (str.equals("is_collapsible")) {
                        zNextBoolean17 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1437255331:
                    if (str.equals("ad_source_id")) {
                        strNextString13 = jsonReader.nextString();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1556932485:
                    if (str.equals("post_click_lifecycle_monitoring_duration_ms")) {
                        if (((Boolean) yl.Je.d()).booleanValue()) {
                            iNextInt6 = jsonReader.nextInt();
                            listR11 = listR11;
                            listR11 = listR11;
                        } else {
                            jsonReader.skipValue();
                            list2 = listR9;
                            list3 = listR10;
                            listR11 = listR11;
                            list = listR12;
                            listR12 = list;
                            listR10 = list3;
                            listR9 = list2;
                            listR11 = listR11;
                        }
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1565514205:
                    if (str.equals("adapter_only_third_party_impression")) {
                        zNextBoolean21 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1637553475:
                    if (str.equals("bid_response")) {
                        strNextString7 = jsonReader.nextString();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1638957285:
                    if (str.equals("video_start_urls")) {
                        listR7 = kb.a2.r(jsonReader);
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1686319423:
                    if (str.equals("ad_network_class_name")) {
                        strNextString11 = jsonReader.nextString();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1688341040:
                    if (str.equals("video_reward_urls")) {
                        listR8 = kb.a2.r(jsonReader);
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1799285870:
                    if (str.equals("use_third_party_container_height")) {
                        zNextBoolean11 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1839650832:
                    if (str.equals("renderers")) {
                        listR = kb.a2.r(jsonReader);
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 1875425491:
                    if (str.equals("is_analytics_logging_enabled")) {
                        zNextBoolean9 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 2004337096:
                    if (str.equals("recursive_signal_collection")) {
                        jSONArrayT = kb.a2.t(jsonReader);
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 2068142375:
                    if (str.equals("rule_line_external_id")) {
                        strNextString10 = jsonReader.nextString();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 2072888499:
                    if (str.equals("manual_tracking_urls")) {
                        listR11 = listR11;
                        listR2 = kb.a2.r(jsonReader);
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 2075506442:
                    if (str.equals("render_serially")) {
                        zNextBoolean19 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                case 2117205836:
                    if (str.equals("flow_control")) {
                        zNextBoolean20 = jsonReader.nextBoolean();
                        listR11 = listR11;
                        listR11 = listR11;
                    }
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
                default:
                    list2 = listR9;
                    list3 = listR10;
                    listR11 = listR11;
                    list = listR12;
                    jsonReader.skipValue();
                    listR12 = list;
                    listR10 = list3;
                    listR9 = list2;
                    listR11 = listR11;
                    break;
            }
        }
        jsonReader.endObject();
        this.f8729a = listR;
        this.f8731b = i4;
        this.f8733c = listR4;
        this.f8735d = listR5;
        this.f8739f = listR6;
        this.f8737e = i10;
        this.f8741g = listR7;
        this.f8742h = listR8;
        this.f8743i = listR9;
        this.j = strNextString;
        this.f8746k = strNextString2;
        this.f8748l = ewVarE;
        this.f8750m = listR10;
        this.f8752n = listR11;
        this.f8754o = listR12;
        this.f8756p = listR2;
        this.f8758q = iNextInt;
        this.f8760r = listA;
        this.f8762s = lq0Var;
        this.f8764t = listR3;
        this.f8766u = listA2;
        this.f8770w = strNextString3;
        this.f8768v = jSONObjectS;
        this.f8772x = strNextString4;
        this.f8774y = strNextString5;
        this.f8776z = string;
        this.A = axVar;
        this.B = strNextString6;
        this.C = jSONObjectS2;
        this.D = jSONObjectS3;
        this.J = zNextBoolean;
        this.K = zNextBoolean2;
        this.L = zNextBoolean3;
        this.M = zNextBoolean4;
        this.N = zNextBoolean5;
        this.O = zNextBoolean6;
        this.P = zNextBoolean7;
        this.Q = i11;
        this.R = iNextInt2;
        this.T = zNextBoolean8;
        this.U = strNextString7;
        this.V = new sq0(jSONObjectS4, 0);
        this.W = zNextBoolean9;
        this.X = zNextBoolean10;
        this.Y = iNextInt3;
        this.Z = strNextString8;
        this.f8730a0 = iNextInt4;
        this.f8732b0 = strNextString9;
        this.f8734c0 = zNextBoolean11;
        this.f8736d0 = uuVar;
        this.f8738e0 = f3Var;
        this.f8740f0 = strNextString10;
        this.g0 = zNextBoolean12;
        this.h0 = jSONObjectS5;
        this.E = strNextString11;
        this.F = strNextString12;
        this.G = strNextString13;
        this.H = strNextString14;
        this.I = strNextString15;
        this.f8744i0 = zNextBoolean13;
        this.f8745j0 = jSONObjectS6;
        this.f8747k0 = zNextBoolean14;
        this.f8749l0 = strNextString23;
        this.f8751m0 = zNextBoolean15;
        this.S = zNextBoolean16;
        this.f8753n0 = strNextString16;
        this.f8755o0 = strNextString17;
        this.f8757p0 = strNextString18;
        this.f8759q0 = zNextBoolean17;
        this.f8761r0 = zNextBoolean18;
        this.f8763s0 = iNextInt5;
        this.f8767u0 = abstractCollectionR;
        this.f8765t0 = strNextString19;
        this.f8769v0 = zNextBoolean19;
        this.f8771w0 = map2;
        this.f8773x0 = cVar;
        this.f8775y0 = kVar;
        this.f8777z0 = dNextDouble;
        this.L0 = i12;
        this.A0 = abstractCollectionR2;
        this.B0 = zNextBoolean20;
        this.C0 = abstractCollectionP;
        this.D0 = zNextBoolean21;
        this.E0 = iNextInt6;
        this.F0 = strNextString20;
        this.G0 = strNextString21;
        this.J0 = strNextString22;
        this.H0 = bundle2;
        this.I0 = zNextBoolean22;
        this.K0 = jSONArrayT;
    }

    public static String a(int i4) {
        switch (i4) {
            case 1:
                return "BANNER";
            case 2:
                return "INTERSTITIAL";
            case 3:
                return "NATIVE_EXPRESS";
            case 4:
                return "NATIVE";
            case 5:
                return "REWARDED";
            case 6:
                return "APP_OPEN_AD";
            case 7:
                return "REWARDED_INTERSTITIAL";
            default:
                return "UNKNOWN";
        }
    }

    public final boolean b() {
        return this.f8744i0 || this.f8775y0 != null;
    }
}
