package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.device.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zj0 implements vi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o20 f15686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ra1 f15687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hx f15688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final br0 f15689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final nd0 f15690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qe0 f15691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a8.a f15692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f15693h;

    public zj0(o20 o20Var, ra1 ra1Var, hx hxVar, br0 br0Var, nd0 nd0Var, qe0 qe0Var, a8.a aVar, Context context, mr mrVar) {
        this.f15692g = aVar;
        this.f15693h = context;
        this.f15686a = o20Var;
        this.f15687b = ra1Var;
        this.f15688c = hxVar;
        this.f15689d = br0Var;
        this.f15690e = nd0Var;
        this.f15691f = qe0Var;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.X2)).booleanValue()) {
            hc.u(u7.k.C.f33316k, this.f15691f, "rendering-native-ads-native-js-webview-start");
        }
        ListenableFuture listenableFutureB = this.f15689d.b();
        bs bsVar = new bs(11, this, hq0Var);
        ra1 ra1Var = this.f15687b;
        return r41.T(r41.T(listenableFutureB, bsVar, ra1Var), new v50(8, this, nq0Var, hq0Var), ra1Var);
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        lq0 lq0Var = hq0Var.f8762s;
        return (lq0Var == null || lq0Var.f10303c == null) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:103:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:107:0x03ba A[PHI: r26
      0x03ba: PHI (r26v4 com.google.android.gms.internal.ads.qe0) = 
      (r26v3 com.google.android.gms.internal.ads.qe0)
      (r26v3 com.google.android.gms.internal.ads.qe0)
      (r26v3 com.google.android.gms.internal.ads.qe0)
      (r26v3 com.google.android.gms.internal.ads.qe0)
      (r26v10 com.google.android.gms.internal.ads.qe0)
      (r26v10 com.google.android.gms.internal.ads.qe0)
      (r26v10 com.google.android.gms.internal.ads.qe0)
     binds: [B:100:0x039e, B:102:0x03a6, B:104:0x03b2, B:106:0x03b8, B:176:0x03ba, B:173:0x03ba, B:116:0x03e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x0441  */
    /* JADX WARN: Code duplicated, block: B:127:0x0451  */
    /* JADX WARN: Code duplicated, block: B:129:0x0465  */
    /* JADX WARN: Code duplicated, block: B:130:0x0475  */
    /* JADX WARN: Code duplicated, block: B:133:0x0483  */
    /* JADX WARN: Code duplicated, block: B:135:0x048b  */
    /* JADX WARN: Code duplicated, block: B:138:0x049a  */
    /* JADX WARN: Code duplicated, block: B:140:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:141:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:143:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:144:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:146:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:147:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:159:0x0545  */
    /* JADX WARN: Code duplicated, block: B:160:0x0548  */
    /* JADX WARN: Code duplicated, block: B:162:0x055a  */
    /* JADX WARN: Code duplicated, block: B:165:0x0580  */
    /* JADX WARN: Code duplicated, block: B:170:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x0177  */
    /* JADX WARN: Code duplicated, block: B:49:0x0185  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:54:0x01df  */
    /* JADX WARN: Code duplicated, block: B:58:0x022e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0238  */
    /* JADX WARN: Code duplicated, block: B:67:0x0285  */
    /* JADX WARN: Code duplicated, block: B:68:0x0289  */
    /* JADX WARN: Code duplicated, block: B:71:0x0295  */
    /* JADX WARN: Code duplicated, block: B:73:0x029b  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:80:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:86:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0320  */
    /* JADX WARN: Code duplicated, block: B:90:0x032e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0362  */
    /* JADX WARN: Code duplicated, block: B:96:0x0366  */
    /* JADX WARN: Code duplicated, block: B:98:0x0372  */
    public final ca1 c(final nq0 nq0Var, final hq0 hq0Var, final JSONObject jSONObject) {
        u7.a aVar;
        zw zwVar;
        ListenableFuture listenableFuture;
        hx hxVar;
        qe0 qe0Var;
        String str;
        u7.a aVar2;
        zw zwVar2;
        rc0 rc0Var;
        String str2;
        Executor executor;
        jq0 jq0Var;
        ListenableFuture listenableFutureT;
        int i4;
        v7.e3 e3Var;
        na1 na1Var;
        ListenableFuture listenableFutureB;
        ListenableFuture listenableFutureB2;
        JSONObject jSONObjectOptJSONObject;
        String str3;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        ListenableFuture listenableFutureE;
        ListenableFuture listenableFuture2;
        String[] strArr;
        JSONObject jSONObjectA;
        boolean z2;
        JSONObject jSONObjectOptJSONObject3;
        String str4;
        ListenableFuture listenableFutureD;
        u7.a aVar3;
        qe0 qe0Var2;
        ListenableFuture listenableFutureF;
        zq0 zq0Var;
        Executor executor2;
        JSONArray jSONArrayOptJSONArray2;
        ArrayList arrayList;
        int length;
        int i10;
        ListenableFuture listenableFuture3;
        ListenableFuture listenableFutureV;
        JSONObject jSONObjectOptJSONObject4;
        JSONArray jSONArray;
        String strOptString;
        int i11;
        String strOptString2;
        String str5;
        String str6;
        Future futureV;
        JSONObject jSONObjectOptJSONObject5;
        String strOptString3;
        ul ulVar;
        v7.r rVar;
        ListenableFuture listenableFutureT2;
        final ListenableFuture listenableFuture4;
        ArrayList arrayList2;
        String str7;
        JSONObject jSONObjectOptJSONObject6;
        JSONArray jSONArrayOptJSONArray3;
        JSONObject jSONObjectOptJSONObject7;
        String strOptString4;
        boolean z8;
        xc0 xc0Var;
        q91 q91VarT;
        String str8;
        zw zwVar3;
        ul ulVar2 = yl.Y2;
        v7.r rVar2 = v7.r.f34166e;
        wl wlVar = rVar2.f34169c;
        wl wlVar2 = rVar2.f34169c;
        if (((Boolean) wlVar.a(ulVar2)).booleanValue()) {
            hc.u(u7.k.C.f33316k, this.f15691f, "rendering-webview-creation-start");
        }
        final ListenableFuture listenableFutureB3 = this.f15689d.b();
        boolean zBooleanValue = ((Boolean) wlVar2.a(yl.Jf)).booleanValue();
        Context context = this.f15693h;
        if (zBooleanValue) {
            ax axVar = hq0Var.A;
            if (axVar != null) {
                lq0 lq0Var = hq0Var.f8762s;
                zwVar3 = new zw(context, this.f15692g, axVar, lq0Var == null ? null : lq0Var.f10302b);
            } else {
                zwVar3 = null;
            }
            aVar = new u7.a(context, zwVar3);
            zwVar = zwVar3;
        } else {
            aVar = new u7.a(context, null);
            zwVar = null;
        }
        u7.a aVar4 = aVar;
        hx hxVar2 = this.f15688c;
        ra1 ra1Var = (ra1) hxVar2.f8821b;
        rc0 rc0Var2 = (rc0) hxVar2.f8822c;
        xn xnVar = rc0Var2.f12382h;
        if (((Boolean) wlVar2.a(yl.X2)).booleanValue()) {
            hc.u(u7.k.C.f33316k, (qe0) hxVar2.f8824e, "rendering-native-assets-loading-start");
        }
        ListenableFuture listenableFutureI = ((jy) ra1Var).I(new mc0(hxVar2, nq0Var, hq0Var, jSONObject, 0));
        hxVar2.v(46, listenableFutureI);
        Executor executor3 = rc0Var2.f12381g;
        qe0 qe0Var3 = rc0Var2.f12391r;
        final ListenableFuture listenableFutureA = rc0Var2.a(jSONObject.optJSONArray("images"), xnVar.f14599b, xnVar.f14601d, 47);
        hxVar2.v(48, listenableFutureA);
        jq0 jq0Var2 = (jq0) nq0Var.f10971b.f8822c;
        if (((Boolean) wlVar2.a(yl.Mb)).booleanValue()) {
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("images");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                listenableFuture = listenableFutureI;
                hxVar = hxVar2;
                qe0Var = qe0Var3;
                str = "images";
                aVar2 = aVar4;
                zwVar2 = zwVar;
                rc0Var = rc0Var2;
                str2 = "html";
                executor = executor3;
                jq0Var = jq0Var2;
                listenableFutureT = na1.f10830b;
            } else {
                JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray4.optJSONObject(0);
                if (jSONObjectOptJSONObject8 == null) {
                    na1Var = na1.f10830b;
                } else if (((Boolean) wlVar2.a(yl.f14966e5)).booleanValue() && jSONObjectOptJSONObject8.has((String) wlVar2.a(yl.f14984f5))) {
                    na1Var = na1.f10830b;
                } else {
                    String strOptString5 = jSONObjectOptJSONObject8.optString("base_url");
                    String strOptString6 = jSONObjectOptJSONObject8.optString("html");
                    int iOptInt = jSONObjectOptJSONObject8.optInt("width", 0);
                    int iOptInt2 = jSONObjectOptJSONObject8.optInt("height", 0);
                    if (iOptInt == 0) {
                        if (iOptInt2 != 0) {
                            i4 = 0;
                        } else {
                            e3Var = v7.e3.e();
                        }
                        if (TextUtils.isEmpty(strOptString6)) {
                            qe0Var = qe0Var3;
                            str = "images";
                            aVar2 = aVar4;
                            zwVar2 = zwVar;
                            rc0Var = rc0Var2;
                            str2 = "html";
                            listenableFuture = listenableFutureI;
                            hxVar = r4;
                            executor = executor3;
                            jq0Var = jq0Var2;
                            listenableFutureT = na1.f10830b;
                        } else {
                            if (((Boolean) wlVar2.a(yl.f14928c3)).booleanValue()) {
                                hc.u(u7.k.C.f33316k, qe0Var3, "native-assets-loading-image-composition-start");
                            }
                            str2 = "html";
                            qe0Var = qe0Var3;
                            str = "images";
                            zw zwVar4 = zwVar;
                            listenableFuture = listenableFutureI;
                            hxVar = hxVar2;
                            rc0Var = rc0Var2;
                            jq0Var = jq0Var2;
                            aVar2 = aVar4;
                            zwVar2 = zwVar4;
                            q91 q91VarT2 = r41.T(na1.f10830b, new pc0(rc0Var2, e3Var, hq0Var, jq0Var2, aVar4, zwVar4, strOptString5, strOptString6, 0), ky.f9968f);
                            listenableFutureT = r41.T(q91VarT2, new qc0(q91VarT2, 0), ky.f9970h);
                            if (((Boolean) wlVar2.a(yl.f14946d3)).booleanValue()) {
                                executor = executor3;
                                s80.p(listenableFutureT, "NativeAssetsLoader.loadImageHtml", executor);
                            } else {
                                executor = executor3;
                            }
                        }
                    } else {
                        i4 = iOptInt;
                    }
                    e3Var = new v7.e3(rc0Var2.f12375a, new p7.g(i4, iOptInt2));
                    if (TextUtils.isEmpty(strOptString6)) {
                        if (((Boolean) wlVar2.a(yl.f14928c3)).booleanValue()) {
                            hc.u(u7.k.C.f33316k, qe0Var3, "native-assets-loading-image-composition-start");
                        }
                        str2 = "html";
                        qe0Var = qe0Var3;
                        str = "images";
                        zw zwVar5 = zwVar;
                        listenableFuture = listenableFutureI;
                        hxVar = hxVar2;
                        rc0Var = rc0Var2;
                        jq0Var = jq0Var2;
                        aVar2 = aVar4;
                        zwVar2 = zwVar5;
                        q91 q91VarT3 = r41.T(na1.f10830b, new pc0(rc0Var2, e3Var, hq0Var, jq0Var2, aVar4, zwVar5, strOptString5, strOptString6, 0), ky.f9968f);
                        listenableFutureT = r41.T(q91VarT3, new qc0(q91VarT3, 0), ky.f9970h);
                        if (((Boolean) wlVar2.a(yl.f14946d3)).booleanValue()) {
                            executor = executor3;
                            s80.p(listenableFutureT, "NativeAssetsLoader.loadImageHtml", executor);
                        } else {
                            executor = executor3;
                        }
                    } else {
                        qe0Var = qe0Var3;
                        str = "images";
                        aVar2 = aVar4;
                        zwVar2 = zwVar;
                        rc0Var = rc0Var2;
                        str2 = "html";
                        listenableFuture = listenableFutureI;
                        hxVar = r4;
                        executor = executor3;
                        jq0Var = jq0Var2;
                        listenableFutureT = na1.f10830b;
                    }
                }
            }
            final hx hxVar3 = hxVar;
            hxVar3.v(50, listenableFutureT);
            listenableFutureB = rc0Var.b(jSONObject.optJSONObject("secondary_image"), xnVar.f14599b, 51);
            hxVar3.v(52, listenableFutureB);
            listenableFutureB2 = rc0Var.b(jSONObject.optJSONObject("app_icon"), xnVar.f14599b, 53);
            hxVar3.v(54, listenableFutureB2);
            jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
            str3 = "image";
            if (jSONObjectOptJSONObject == null) {
                listenableFutureE = na1.f10830b;
            } else {
                jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str);
                jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
                if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
                    jSONArrayOptJSONArray = new JSONArray();
                    jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
                }
                listenableFutureE = rc0Var.e("NativeAssetsLoader.loadAttributionInfo", jSONObjectOptJSONObject.optBoolean("require"), r41.V(rc0Var.a(jSONArrayOptJSONArray, false, true, 55), new cs(1, rc0Var, jSONObjectOptJSONObject), executor));
            }
            listenableFuture2 = listenableFutureE;
            hxVar3.v(56, listenableFuture2);
            strArr = new String[]{"html_containers", "instream"};
            jSONObjectA = kb.a2.A(jSONObject, strArr);
            if (jSONObjectA == null) {
                jSONObjectOptJSONObject3 = null;
                z2 = true;
            } else {
                z2 = true;
                jSONObjectOptJSONObject3 = jSONObjectA.optJSONObject(strArr[1]);
            }
            str4 = MimeTypes.BASE_TYPE_VIDEO;
            if (jSONObjectOptJSONObject3 == null) {
                jSONObjectOptJSONObject7 = jSONObject.optJSONObject(MimeTypes.BASE_TYPE_VIDEO);
                if (jSONObjectOptJSONObject7 == null) {
                    listenableFutureD = na1.f10830b;
                } else {
                    strOptString4 = jSONObjectOptJSONObject7.optString("vast_xml");
                    if (((Boolean) wlVar2.a(yl.Lb)).booleanValue() || !jSONObjectOptJSONObject7.has(str2)) {
                        z8 = false;
                    } else {
                        z8 = z2;
                    }
                    if (TextUtils.isEmpty(strOptString4) || z8) {
                        if (z8) {
                            q91VarT = rc0Var.d(jSONObjectOptJSONObject7, hq0Var, jq0Var, aVar2, zwVar2);
                            listenableFutureB2 = listenableFutureB2;
                        } else {
                            u7.a aVar5 = aVar2;
                            xc0Var = rc0Var.f12383i;
                            xc0Var.getClass();
                            if (((Boolean) wlVar2.a(yl.f14928c3)).booleanValue()) {
                                hc.u(u7.k.C.f33316k, xc0Var.j, "native-assets-loading-video-start");
                            }
                            na1 na1Var2 = na1.f10830b;
                            v50 v50Var = new v50(1, xc0Var, aVar5, zwVar2);
                            Executor executor4 = xc0Var.f14510b;
                            aVar2 = aVar5;
                            q91VarT = r41.T(r41.T(na1Var2, v50Var, executor4), new bs(4, xc0Var, jSONObjectOptJSONObject7), executor4);
                        }
                        ListenableFuture listenableFutureR = r41.R(q91VarT, ((Integer) wlVar2.a(yl.V4)).intValue(), TimeUnit.SECONDS, rc0Var.f12384k);
                        if (true != z8) {
                            str8 = "NativeAssetsLoader.loadVideoView";
                        } else {
                            str8 = "NativeAssetsLoader.loadVideoHtml";
                        }
                        listenableFutureD = rc0Var.e(str8, false, listenableFutureR);
                        aVar3 = aVar2;
                    } else {
                        int i12 = z7.z.f37050b;
                        a8.m.f("Required field 'vast_xml' or 'html' is missing");
                        listenableFutureD = na1.f10830b;
                    }
                }
                listenableFuture2 = listenableFuture2;
                str4 = MimeTypes.BASE_TYPE_VIDEO;
                ra1Var = ra1Var;
                str3 = str3;
                aVar3 = aVar2;
                listenableFutureB2 = listenableFutureB2;
            } else {
                listenableFuture2 = listenableFuture2;
                str4 = MimeTypes.BASE_TYPE_VIDEO;
                ra1Var = ra1Var;
                str3 = str3;
                u7.a aVar6 = aVar2;
                listenableFutureB2 = listenableFutureB2;
                listenableFutureD = rc0Var.d(jSONObjectOptJSONObject3, hq0Var, jq0Var, aVar6, zwVar2);
                aVar3 = aVar6;
            }
            hxVar3.v(58, listenableFutureD);
            int i13 = 3;
            if (((Boolean) wlVar2.a(yl.f14904af)).booleanValue()) {
                str7 = str4;
                if (jSONObject.has(str7)) {
                    jSONObjectOptJSONObject6 = jSONObject.optJSONObject(str7);
                    if (jSONObjectOptJSONObject6.has("flags") || (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject6.optJSONArray("flags")) == null) {
                        qe0Var2 = qe0Var;
                        listenableFutureF = r41.f(new Bundle());
                    } else {
                        int i14 = 0;
                        while (true) {
                            if (i14 < jSONArrayOptJSONArray3.length()) {
                                JSONObject jSONObjectOptJSONObject9 = jSONArrayOptJSONArray3.optJSONObject(i14);
                                if (jSONObjectOptJSONObject9 == null || !jSONObjectOptJSONObject9.optString("key").equals("afma_video_player_type")) {
                                    i14++;
                                    qe0Var = qe0Var;
                                    i13 = 3;
                                } else {
                                    try {
                                        if (Integer.parseInt(jSONObjectOptJSONObject9.optString("value")) == i13) {
                                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
                                                qe0Var2 = qe0Var;
                                                hc.u(u7.k.C.f33316k, qe0Var2, "native-assets-loading-media-start");
                                            } else {
                                                qe0Var2 = qe0Var;
                                            }
                                            my myVar = new my();
                                            listenableFutureD.a(new ka1(0, listenableFutureD, new ds(rc0Var, myVar)), ky.f9968f);
                                            hxVar3.v(61, myVar);
                                            listenableFutureF = myVar;
                                        }
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                            }
                            qe0Var2 = qe0Var;
                            listenableFutureF = r41.f(new Bundle());
                        }
                    }
                } else {
                    qe0Var2 = qe0Var;
                    listenableFutureF = r41.f(new Bundle());
                }
            } else {
                qe0Var2 = qe0Var;
                listenableFutureF = r41.f(new Bundle());
            }
            zq0Var = (zq0) hxVar3.f8823d;
            executor2 = (Executor) zq0Var.f15752b;
            jSONArrayOptJSONArray2 = jSONObject.optJSONArray("custom_assets");
            if (jSONArrayOptJSONArray2 == null) {
                listenableFutureV = r41.f(Collections.EMPTY_LIST);
                listenableFutureD = listenableFutureD;
                listenableFuture3 = listenableFutureB;
            } else {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, (qe0) zq0Var.f15754d, "native-assets-loading-custom-start");
                }
                arrayList = new ArrayList();
                length = jSONArrayOptJSONArray2.length();
                i10 = 0;
                while (i10 < length) {
                    int i15 = length;
                    jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i10);
                    if (jSONObjectOptJSONObject4 == null) {
                        futureV = na1.f10830b;
                        jSONArray = jSONArrayOptJSONArray2;
                    } else {
                        jSONArray = jSONArrayOptJSONArray2;
                        strOptString = jSONObjectOptJSONObject4.optString(MediationMetaData.KEY_NAME);
                        if (strOptString == null) {
                            futureV = na1.f10830b;
                        } else {
                            i11 = i10;
                            strOptString2 = jSONObjectOptJSONObject4.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                            listenableFutureB = listenableFutureB;
                            if ("string".equals(strOptString2)) {
                                futureV = r41.f(new sc0(strOptString, jSONObjectOptJSONObject4.optString("string_value")));
                                str6 = str3;
                            } else {
                                str5 = str3;
                                if (str5.equals(strOptString2)) {
                                    rc0 rc0Var3 = (rc0) zq0Var.f15753c;
                                    str6 = str5;
                                    futureV = r41.V(rc0Var3.b(jSONObjectOptJSONObject4.optJSONObject("image_value"), rc0Var3.f12382h.f14599b, 0), new pp(strOptString, 2), executor2);
                                } else {
                                    str6 = str5;
                                    futureV = na1.f10830b;
                                }
                            }
                        }
                        arrayList.add(futureV);
                        i10 = i11 + 1;
                        length = i15;
                        jSONArrayOptJSONArray2 = jSONArray;
                        zq0Var = zq0Var;
                        listenableFutureB = listenableFutureB;
                        str3 = str6;
                    }
                    i11 = i10;
                    str6 = str3;
                    arrayList.add(futureV);
                    i10 = i11 + 1;
                    length = i15;
                    jSONArrayOptJSONArray2 = jSONArray;
                    zq0Var = zq0Var;
                    listenableFutureB = listenableFutureB;
                    str3 = str6;
                }
                listenableFuture3 = listenableFutureB;
                listenableFutureV = r41.V(r41.Y(arrayList), k6.f9703i, executor2);
            }
            hxVar3.v(63, listenableFutureV);
            if (jSONObject.optBoolean("enable_omid") || (jSONObjectOptJSONObject5 = jSONObject.optJSONObject("omid_settings")) == null) {
                listenableFutureT2 = na1.f10830b;
            } else {
                strOptString3 = jSONObjectOptJSONObject5.optString("omid_html");
                if (TextUtils.isEmpty(strOptString3)) {
                    listenableFutureT2 = na1.f10830b;
                } else {
                    ulVar = yl.f14928c3;
                    rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, qe0Var2, "native-assets-loading-omid-start");
                    }
                    listenableFutureT2 = r41.T(na1.f10830b, new zr(rc0Var, strOptString3, zwVar2, aVar3), ky.f9968f);
                    if (((Boolean) rVar.f34169c.a(yl.f14946d3)).booleanValue()) {
                        s80.p(listenableFutureT2, "NativeAssetsLoader.omidWebView", executor);
                    }
                }
            }
            listenableFuture4 = listenableFutureT2;
            hxVar3.v(65, listenableFuture4);
            arrayList2 = new ArrayList();
            final ListenableFuture listenableFuture5 = listenableFuture;
            arrayList2.add(listenableFuture5);
            arrayList2.add(listenableFutureA);
            arrayList2.add(listenableFutureT);
            final ListenableFuture listenableFuture6 = listenableFuture3;
            arrayList2.add(listenableFuture6);
            final ListenableFuture listenableFuture7 = listenableFutureB2;
            arrayList2.add(listenableFuture7);
            final ListenableFuture listenableFuture8 = listenableFuture2;
            arrayList2.add(listenableFuture8);
            final ListenableFuture listenableFuture9 = listenableFutureD;
            arrayList2.add(listenableFuture9);
            final ListenableFuture listenableFuture10 = listenableFutureF;
            arrayList2.add(listenableFuture10);
            arrayList2.add(listenableFutureV);
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue() || jSONObject.optInt("template_id") == 3) {
                arrayList2.add(listenableFuture4);
            }
            v61 v61VarN = v61.n(arrayList2);
            final zw zwVar6 = zwVar2;
            final ListenableFuture listenableFuture11 = listenableFutureV;
            final ListenableFuture listenableFuture12 = listenableFutureT;
            Callable callable = new Callable() { // from class: com.google.android.gms.internal.ads.lc0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    JSONArray jSONArrayOptJSONArray5;
                    List listN;
                    JSONObject jSONObjectOptJSONObject10;
                    hx hxVar4 = hxVar3;
                    ListenableFuture listenableFuture13 = listenableFuture5;
                    ListenableFuture listenableFuture14 = listenableFutureA;
                    ListenableFuture listenableFuture15 = listenableFuture7;
                    ListenableFuture listenableFuture16 = listenableFuture6;
                    ListenableFuture listenableFuture17 = listenableFuture8;
                    JSONObject jSONObject2 = jSONObject;
                    ListenableFuture listenableFuture18 = listenableFuture9;
                    ListenableFuture listenableFuture19 = listenableFuture10;
                    ListenableFuture listenableFuture20 = listenableFuture12;
                    ListenableFuture listenableFuture21 = listenableFuture4;
                    ListenableFuture listenableFuture22 = listenableFuture11;
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.X2)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, (qe0) hxVar4.f8824e, "rendering-native-assets-loading-end");
                    }
                    ib0 ib0Var = (ib0) listenableFuture13.get();
                    List list = (List) listenableFuture14.get();
                    synchronized (ib0Var) {
                        ib0Var.f8986e = list;
                    }
                    go goVar = (go) listenableFuture15.get();
                    synchronized (ib0Var) {
                        ib0Var.f8999s = goVar;
                    }
                    go goVar2 = (go) listenableFuture16.get();
                    synchronized (ib0Var) {
                        ib0Var.f9000t = goVar2;
                    }
                    ao aoVar = (ao) listenableFuture17.get();
                    synchronized (ib0Var) {
                        ib0Var.f8984c = aoVar;
                    }
                    JSONObject jSONObjectOptJSONObject11 = jSONObject2.optJSONObject("mute");
                    if (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray5 = jSONObjectOptJSONObject11.optJSONArray("reasons")) == null || jSONArrayOptJSONArray5.length() <= 0) {
                        s61 s61Var = v61.f13811b;
                        listN = r71.f12346e;
                    } else {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i16 = 0; i16 < jSONArrayOptJSONArray5.length(); i16++) {
                            v7.m2 m2VarF = rc0.f(jSONArrayOptJSONArray5.optJSONObject(i16));
                            if (m2VarF != null) {
                                arrayList3.add(m2VarF);
                            }
                        }
                        listN = v61.n(arrayList3);
                    }
                    synchronized (ib0Var) {
                        ib0Var.f8987f = listN;
                    }
                    JSONObject jSONObjectOptJSONObject12 = jSONObject2.optJSONObject("mute");
                    v7.m2 m2VarF2 = (jSONObjectOptJSONObject12 == null || (jSONObjectOptJSONObject10 = jSONObjectOptJSONObject12.optJSONObject("default_reason")) == null) ? null : rc0.f(jSONObjectOptJSONObject10);
                    synchronized (ib0Var) {
                        ib0Var.f8988g = m2VarF2;
                    }
                    u00 u00Var = (u00) listenableFuture18.get();
                    if (u00Var != null) {
                        synchronized (ib0Var) {
                            ib0Var.f8990i = u00Var;
                        }
                        View viewB = u00Var.B();
                        synchronized (ib0Var) {
                            ib0Var.f8995o = viewB;
                        }
                        m10 m10VarZzh = u00Var.zzh();
                        synchronized (ib0Var) {
                            ib0Var.f8983b = m10VarZzh;
                        }
                    }
                    ib0Var.d().putAll((Bundle) listenableFuture19.get());
                    u00 u00Var2 = (u00) listenableFuture20.get();
                    if (u00Var2 != null) {
                        synchronized (ib0Var) {
                            ib0Var.j = u00Var2;
                        }
                        View viewB2 = u00Var2.B();
                        synchronized (ib0Var) {
                            ib0Var.f8996p = viewB2;
                        }
                    }
                    if (!((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                        u00 u00Var3 = (u00) listenableFuture21.get();
                        if (u00Var3 != null) {
                            synchronized (ib0Var) {
                                ib0Var.f8991k = u00Var3;
                            }
                        }
                    } else {
                        synchronized (ib0Var) {
                            ib0Var.f8993m = listenableFuture21;
                        }
                        my myVar2 = new my();
                        synchronized (ib0Var) {
                            ib0Var.f8994n = myVar2;
                        }
                    }
                    for (sc0 sc0Var : (List) listenableFuture22.get()) {
                        if (sc0Var.f12800a != 1) {
                            String str9 = sc0Var.f12801b;
                            vn vnVar = sc0Var.f12803d;
                            synchronized (ib0Var) {
                                if (vnVar == null) {
                                    ib0Var.f9002v.remove(str9);
                                } else {
                                    ib0Var.f9002v.put(str9, vnVar);
                                }
                            }
                        } else {
                            ib0Var.o(sc0Var.f12801b, sc0Var.f12802c);
                        }
                    }
                    return ib0Var;
                }
            };
            final ca1 ca1Var = new ca1(v61VarN, false, false);
            ca1Var.L = new ba1(ca1Var, callable, ra1Var);
            ca1Var.w();
            r71 r71VarO = v61.o(new ListenableFuture[]{listenableFutureB3, ca1Var});
            final u7.a aVar7 = aVar3;
            Callable callable2 = new Callable() { // from class: com.google.android.gms.internal.ads.yj0
                /* JADX WARN: Code duplicated, block: B:52:0x0952  */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v56 */
                /* JADX WARN: Type inference failed for: r0v58, types: [com.google.android.gms.internal.ads.ji0, com.google.android.gms.internal.ads.se0] */
                /* JADX WARN: Type inference failed for: r0v74 */
                @Override // java.util.concurrent.Callable
                public final Object call() throws Throwable {
                    zj0 zj0Var;
                    final int i16;
                    ?? r7;
                    zj0 zj0Var2 = this.f14879a;
                    ca1 ca1Var2 = ca1Var;
                    ListenableFuture listenableFuture13 = listenableFutureB3;
                    nq0 nq0Var2 = nq0Var;
                    hq0 hq0Var2 = hq0Var;
                    JSONObject jSONObject2 = jSONObject;
                    u7.a aVar8 = aVar7;
                    bx bxVar = zwVar6;
                    ib0 ib0Var = (ib0) ca1Var2.get();
                    kd0 kd0Var = (kd0) listenableFuture13.get();
                    ul ulVar3 = yl.Y2;
                    v7.r rVar3 = v7.r.f34166e;
                    if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, zj0Var2.f15691f, "rendering-webview-creation-end");
                    }
                    o20 o20Var = zj0Var2.f15686a;
                    zq0 zq0Var2 = new zq0(nq0Var2, hq0Var2, (String) null);
                    wy0 wy0Var = new wy0(ib0Var, 21);
                    int i17 = 12;
                    hx hxVar4 = new hx(jSONObject2, kd0Var, aVar8, bxVar, i17);
                    q20 q20Var = o20Var.f11114b;
                    o20 o20Var2 = o20Var.f11115c;
                    mt1 mt1VarA = mt1.a(new j30(q20Var.J0, i17));
                    y50 y50Var = new y50(zq0Var2, 0);
                    wa0 wa0Var = new wa0(hxVar4, 0);
                    xa0 xa0Var = new xa0(mt1.a(new ox(y50Var, wa0Var, 14)), 0);
                    mt1 mt1VarA2 = mt1.a(new q30(xa0Var, 11));
                    k20 k20Var = q20Var.f11848h;
                    ha0 ha0Var = iz.f9214k;
                    mt1 mt1VarA3 = mt1.a(new fx(k20Var, mt1VarA2, ha0Var, 1));
                    mt1 mt1VarA4 = mt1.a(new k40(q20Var.f11847g, mt1VarA3, 0));
                    int i18 = 3;
                    mt1 mt1VarA5 = mt1.a(new x10(mt1VarA3, mt1VarA, i18));
                    mt1 mt1Var = q20Var.f11839c;
                    mt1 mt1Var2 = q20Var.f11845f;
                    mt1 mt1VarA6 = mt1.a(new o40(mt1VarA, mt1VarA4, mt1Var, mt1VarA5, mt1Var2));
                    mt1 mt1VarA7 = mt1.a(new x10(mt1VarA6, mt1VarA2, 5));
                    ha0 ha0Var2 = new ha0(i18);
                    y50 y50Var2 = new y50(zq0Var2, 3);
                    mt1 mt1VarA8 = mt1.a(new y60(o20Var2.f11120h, y50Var, ha0Var2, y50Var2, mt1Var2, q20Var.f11856m, q20Var.R));
                    mt1 mt1VarA9 = mt1.a(new m60(mt1VarA8, 8));
                    int i19 = st1.f12923c;
                    ArrayList arrayList3 = new ArrayList(1);
                    ArrayList arrayList4 = new ArrayList(3);
                    arrayList4.add(o20Var2.f11128q);
                    arrayList4.add(o20Var2.f11129r);
                    arrayList4.add(mt1VarA7);
                    arrayList3.add(mt1VarA9);
                    mt1 mt1VarA10 = mt1.a(new j70(new st1(arrayList3, arrayList4), 3));
                    mt1 mt1VarA11 = mt1.a(s80.f12723e);
                    mt1 mt1Var3 = q20Var.f11839c;
                    mt1 mt1VarA12 = mt1.a(new k40(mt1VarA11, (rt1) mt1Var3, 4));
                    y50 y50Var3 = new y50(zq0Var2, 2);
                    e20 e20Var = q20Var.f11847g;
                    mt1 mt1VarA13 = mt1.a(new j30(e20Var, 24));
                    mt1 mt1VarA14 = mt1.a(r41.G);
                    mt1 mt1VarA15 = mt1.a(new x30(e20Var, q20Var.G, mt1VarA13, mt1VarA14, q20Var.G0, q20Var.f11841d));
                    mt1 mt1VarA16 = mt1.a(new x30(q20Var.O, q20Var.N, y50Var, y50Var3, mt1VarA15, o20Var2.f11117e));
                    ha0 ha0Var3 = new ha0(5);
                    mt1 mt1VarA17 = mt1.a(new k40(mt1VarA11, (rt1) mt1Var3, 9));
                    mt1 mt1VarA18 = mt1.a(s80.f12724f);
                    xa0 xa0Var2 = new xa0(mt1VarA18, 3);
                    ArrayList arrayList5 = new ArrayList(2);
                    ArrayList arrayList6 = new ArrayList(1);
                    arrayList6.add(o20Var2.f11134w);
                    arrayList5.add(mt1VarA17);
                    arrayList5.add(xa0Var2);
                    mt1 mt1VarA19 = mt1.a(new fx(new st1(arrayList5, arrayList6), y50Var, y50Var2, 5));
                    mt1 mt1VarA20 = mt1.a(new q30(y50Var2, 8));
                    mt1 mt1VarA21 = mt1.a(new f40(q20Var.f11847g, q20Var.f11839c, q20Var.f11841d, y50Var2, y50Var, o20Var2.f11124m, mt1VarA16, ha0Var3, ha0Var2, q20Var.K, o20Var2.f11125n, o20Var2.f11117e, o20Var2.f11133v, mt1VarA19, mt1VarA20, o20Var2.f11122k));
                    h20 h20Var = new h20(mt1VarA21, 24);
                    m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var.f11838b0, 0)), 12);
                    ArrayList arrayList7 = new ArrayList(4);
                    ArrayList arrayList8 = new ArrayList(2);
                    arrayList7.add(o20Var2.f11130s);
                    arrayList8.add(o20Var2.f11131t);
                    arrayList8.add(o20Var2.f11132u);
                    arrayList7.add(mt1VarA12);
                    arrayList7.add(h20Var);
                    arrayList7.add(m60Var);
                    mt1 mt1VarA22 = mt1.a(new j70(new st1(arrayList7, arrayList8), 4));
                    mt1 mt1VarA23 = mt1.a(new y60(q20Var.f11847g, q20Var.F0, q20Var.f11856m, y50Var2, y50Var, q20Var.M, ha0Var));
                    mt1 mt1VarA24 = mt1.a(new m60(mt1VarA23, 5));
                    mt1 mt1VarA25 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 3));
                    mt1 mt1VarA26 = mt1.a(new m60(mt1.a(new d50(q20Var.B0, o20Var2.f11116d, 1)), 3));
                    h20 h20Var2 = new h20(mt1VarA21, 23);
                    ArrayList arrayList9 = new ArrayList(5);
                    ArrayList arrayList10 = new ArrayList(3);
                    arrayList9.add(o20Var2.f11135x);
                    arrayList9.add(o20Var2.f11136y);
                    arrayList10.add(o20Var2.f11137z);
                    arrayList10.add(o20Var2.A);
                    arrayList9.add(mt1VarA24);
                    arrayList9.add(mt1VarA25);
                    arrayList10.add(mt1VarA26);
                    arrayList9.add(h20Var2);
                    mt1 mt1VarA27 = mt1.a(new j70(new st1(arrayList9, arrayList10), 0));
                    mt1 mt1VarA28 = mt1.a(new x10(mt1VarA6, mt1VarA2, 4));
                    int i20 = 6;
                    mt1 mt1VarA29 = mt1.a(new m60(mt1VarA23, i20));
                    mt1 mt1VarA30 = mt1.a(new m60(mt1VarA8, 7));
                    mt1 mt1Var4 = q20Var.f11839c;
                    mt1 mt1VarA31 = mt1.a(new k40(mt1VarA11, (rt1) mt1Var4, i20));
                    mt1 mt1VarA32 = mt1.a(new j30(o20Var2.f11119g, 14));
                    h20 h20Var3 = new h20(mt1VarA19, 12);
                    h20 h20Var4 = new h20(mt1VarA21, 26);
                    q30 q30Var = new q30(wy0Var, 13);
                    xa0 xa0Var3 = new xa0(mt1.a(new fx(q30Var, xa0Var, mt1Var4, 7)), 2);
                    ArrayList arrayList11 = new ArrayList(9);
                    ArrayList arrayList12 = new ArrayList(3);
                    arrayList11.add(o20Var2.B);
                    arrayList11.add(o20Var2.C);
                    arrayList12.add(o20Var2.D);
                    arrayList12.add(o20Var2.E);
                    arrayList12.add(mt1VarA28);
                    arrayList11.add(mt1VarA29);
                    arrayList11.add(mt1VarA30);
                    arrayList11.add(mt1VarA31);
                    arrayList11.add(mt1VarA32);
                    arrayList11.add(h20Var3);
                    arrayList11.add(h20Var4);
                    arrayList11.add(xa0Var3);
                    mt1 mt1VarA33 = mt1.a(new j70(new st1(arrayList11, arrayList12), 2));
                    h20 h20Var5 = new h20(mt1VarA21, 29);
                    ArrayList arrayList13 = new ArrayList(1);
                    ArrayList arrayList14 = new ArrayList(1);
                    arrayList14.add(o20Var2.F);
                    arrayList13.add(h20Var5);
                    mt1 mt1VarA34 = mt1.a(new j70(new st1(arrayList13, arrayList14), 19));
                    h20 h20Var6 = new h20(mt1.a(new z30(y50Var, q20Var.O, 1)), 22);
                    ArrayList arrayList15 = new ArrayList(1);
                    new ArrayList(1).add(o20Var2.G);
                    arrayList15.add(h20Var6);
                    mt1 mt1VarA35 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 10));
                    ArrayList arrayList16 = new ArrayList(1);
                    ArrayList arrayList17 = new ArrayList(1);
                    arrayList17.add(o20Var2.H);
                    arrayList16.add(mt1VarA35);
                    mt1 mt1VarA36 = mt1.a(new j70(new st1(arrayList16, arrayList17), 20));
                    mt1 mt1VarA37 = mt1.a(new m60(mt1VarA8, 9));
                    h20 h20Var7 = new h20(mt1VarA21, 27);
                    ArrayList arrayList18 = new ArrayList(7);
                    ArrayList arrayList19 = new ArrayList(4);
                    arrayList18.add(o20Var2.I);
                    arrayList19.add(o20Var2.J);
                    arrayList18.add(o20Var2.K);
                    arrayList18.add(o20Var2.L);
                    arrayList19.add(o20Var2.M);
                    arrayList19.add(o20Var2.N);
                    arrayList19.add(o20Var2.O);
                    arrayList18.add(o20Var2.P);
                    arrayList18.add(o20Var2.Q);
                    arrayList18.add(mt1VarA37);
                    arrayList18.add(h20Var7);
                    mt1 mt1VarA38 = mt1.a(new j70(new st1(arrayList18, arrayList19), 5));
                    m60 m60Var2 = new m60(mt1.a(new h20(mt1VarA22, 11)), 1);
                    mt1 mt1VarA39 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 8));
                    ArrayList arrayList20 = new ArrayList(2);
                    ArrayList arrayList21 = new ArrayList(1);
                    arrayList21.add(o20Var2.S);
                    arrayList20.add(m60Var2);
                    arrayList20.add(mt1VarA39);
                    mt1 mt1VarA40 = mt1.a(new j70(new st1(arrayList20, arrayList21), 9));
                    List list = Collections.EMPTY_LIST;
                    new ArrayList(1).add(o20Var2.T);
                    mt1 mt1VarA41 = mt1.a(new m60(mt1VarA23, 4));
                    ArrayList arrayList22 = new ArrayList(1);
                    List list2 = Collections.EMPTY_LIST;
                    arrayList22.add(mt1VarA41);
                    mt1 mt1VarA42 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 5));
                    h20 h20Var8 = new h20(mt1VarA21, 25);
                    ArrayList arrayList23 = new ArrayList(2);
                    new ArrayList(1).add(o20Var2.U);
                    arrayList23.add(mt1VarA42);
                    arrayList23.add(h20Var8);
                    mt1 mt1VarA43 = mt1.a(new m60(mt1VarA23, 0));
                    ArrayList arrayList24 = new ArrayList(1);
                    List list3 = Collections.EMPTY_LIST;
                    arrayList24.add(mt1VarA43);
                    y50 y50Var4 = new y50(zq0Var2, 1);
                    j50 j50Var = new j50(y50Var, y50Var4, o20Var2.f11121i, y50Var3, o20Var2.f11118f);
                    ArrayList arrayList25 = new ArrayList(1);
                    ArrayList arrayList26 = new ArrayList(1);
                    arrayList26.add(o20Var2.W);
                    arrayList25.add(o20Var2.X);
                    d60 d60Var = new d60(y50Var2, y50Var, mt1VarA10, mt1VarA38, o20Var2.V, j50Var, mt1VarA11, new j70(new st1(arrayList25, arrayList26), 6), mt1VarA34, mt1VarA20, q20Var.f11865q0);
                    wa0 wa0Var2 = new wa0(hxVar4, 1);
                    mt1 mt1VarA44 = mt1.a(new wb0(wa0Var2, q20Var.f11845f));
                    mt1 mt1VarA45 = mt1.a(new x10(mt1VarA6, mt1VarA2, 6));
                    List list4 = Collections.EMPTY_LIST;
                    ArrayList arrayList27 = new ArrayList(2);
                    arrayList27.add(o20Var2.Y);
                    arrayList27.add(mt1VarA45);
                    st1 st1Var = new st1(list4, arrayList27);
                    mt1 mt1Var5 = o20Var2.f11120h;
                    mt1 mt1VarA46 = mt1.a(new fx(mt1Var5, st1Var, y50Var, 6));
                    mt1 mt1VarA47 = mt1.a(new wa0(hxVar4, 2));
                    mt1 mt1VarA48 = mt1.a(new wa0(hxVar4, 3));
                    qa0 qa0Var = o20Var2.j;
                    mt1 mt1Var6 = q20Var.K;
                    k20 k20Var2 = q20Var.f11848h;
                    g70 g70Var = o20Var2.f11116d;
                    mt1 mt1Var7 = q20Var.f11845f;
                    xa0 xa0Var4 = new xa0(mt1.a(new ua0(mt1Var5, qa0Var, wa0Var, wa0Var2, q30Var, mt1Var6, mt1VarA33, mt1VarA27, mt1VarA36, y50Var, k20Var2, g70Var, mt1VarA6, mt1VarA44, mt1Var7, mt1VarA46, q20Var.O, o20Var2.f11117e, q20Var.P, mt1VarA14, q20Var.O0, mt1VarA19, mt1VarA47, mt1VarA48, mt1VarA20)), 1);
                    mt1 mt1VarA49 = mt1.a(new j30(k20Var2, 18));
                    mt1 mt1Var8 = q20Var.f11839c;
                    mt1 mt1VarA50 = mt1.a(new ya0(mt1VarA49, mt1Var8, mt1Var5, mt1Var7, 0));
                    mt1 mt1Var9 = o20Var2.f11126o;
                    mm mmVar = new mm(mt1Var9, wa0Var2, mt1VarA50, xa0Var4);
                    wb0 wb0Var = new wb0(mt1Var9, wa0Var2);
                    mt1 mt1VarA51 = mt1.a(new q30(new ab0(q30Var, 0), 12));
                    sb0 sb0Var = new sb0(q20Var.G, g70Var, xa0Var, q30Var, mmVar, wb0Var, mt1Var8, mt1VarA51);
                    mn0 mn0Var = new mn0();
                    mt1 mt1VarA52 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 1));
                    mt1 mt1VarA53 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 0));
                    mt1 mt1VarA54 = mt1.a(new mm((rt1) y50Var4, (rt1) mn0Var, (rt1) q30Var, (rt1) q20Var.f11856m, 9));
                    mt1 mt1VarA55 = mt1.a(new ox(mn0Var, q30Var, 17));
                    e20 e20Var2 = q20Var.f11847g;
                    mt1 mt1VarA56 = mt1.a(new mm(e20Var2, q30Var, sb0Var, mn0Var, 8));
                    mn0.a(mn0Var, mt1.a(new fb0(d60Var, mt1Var8, q30Var, xa0Var4, sb0Var, xa0Var, qa0Var, mt1VarA52, mt1VarA53, mt1VarA54, mt1VarA55, mt1VarA56, new nb0(e20Var2, g70Var), mt1Var6, k20Var2, e20Var2, mt1VarA51, mt1VarA18, q20Var.P0)));
                    mt1 mt1Var10 = o20Var2.Z;
                    mt1 mt1Var11 = o20Var2.R;
                    mt1 mt1VarA57 = mt1.a(new sb0(mt1VarA27, mt1VarA22, mt1Var10, mt1VarA40, mt1Var11, y50Var, y50Var3, mt1VarA15));
                    mt1 mt1VarA58 = mt1.a(new j50(q20Var.f11839c, mt1VarA50, mt1.a(new z30(o20Var2.f11120h, y50Var)), mt1VarA15, mt1VarA20, 5));
                    mt1 mt1VarA59 = mt1.a(new x40(mt1VarA27, mt1VarA22, mt1Var10, mt1VarA40, mt1Var11, mt1VarA36, q20Var.f11856m, q20Var.O, q20Var.M, mt1VarA15));
                    if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                        u7.k.C.f33316k.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        zj0Var = zj0Var2;
                        qe0 qe0Var4 = zj0Var.f15691f;
                        qe0Var4.c(jCurrentTimeMillis, "rendering-ad-component-creation-end");
                        qe0Var4.c(jCurrentTimeMillis, "rendering-configure-webview-start");
                    } else {
                        zj0Var = zj0Var2;
                    }
                    mb0 mb0Var = (mb0) o20Var2.f11112a.f11258b;
                    nn1.c(mb0Var);
                    nn1.c(ib0Var);
                    nn1.c(kd0Var);
                    ir irVar = new ir(mb0Var, ib0Var, kd0Var, mt1.b(mt1VarA56));
                    if (((vo) irVar.f9138b) != null) {
                        ((kd0) irVar.f9139c).b("/nativeAdCustomClick", irVar);
                    }
                    id0 id0Var = (id0) mt1VarA57.zzb();
                    y70 y70Var = id0Var.f9013b;
                    fd0 fd0Var = kd0Var.f9783a;
                    Objects.requireNonNull(y70Var);
                    hd0 hd0Var = new hd0(y70Var, 0);
                    i70 i70Var = id0Var.f9012a;
                    e80 e80Var = id0Var.f9014c;
                    i80 i80Var = id0Var.f9015d;
                    z80 z80Var = id0Var.f9016e;
                    synchronized (fd0Var) {
                        fd0Var.f7983a = i70Var;
                        fd0Var.f7984b = e80Var;
                        fd0Var.f7985c = i80Var;
                        fd0Var.f7986d = z80Var;
                        fd0Var.f7987e = hd0Var;
                    }
                    hq0 hq0Var3 = id0Var.f9017f;
                    jq0 jq0Var3 = id0Var.f9018g;
                    w30 w30Var = id0Var.f9019h;
                    synchronized (kd0Var) {
                        try {
                            r91 r91Var = kd0Var.f9795n;
                            if (r91Var == null) {
                                i16 = 0;
                                r7 = 0;
                            } else {
                                i16 = 0;
                                r7 = 0;
                                try {
                                    r91Var.a(new ka1(i16, r91Var, new hx(14, kd0Var, hq0Var3, jq0Var3, w30Var, false)), kd0Var.f9787e);
                                } catch (Throwable th2) {
                                    th = th2;
                                    kd0Var = kd0Var;
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    final vc0 vc0Var = (vc0) mt1VarA58.zzb();
                    u00 u00VarH = r11.h();
                    if (u00VarH == null) {
                        vc0Var.getClass();
                    } else {
                        t90 t90Var = vc0Var.f13867c;
                        t90Var.A1(u00VarH.B());
                        tc0 tc0Var = new tc0(u00VarH, 1);
                        Executor executor5 = vc0Var.f13865a;
                        t90Var.r1(tc0Var, executor5);
                        t90Var.r1(new tc0(u00VarH, i16), executor5);
                        p40 p40Var = vc0Var.f13866b;
                        t90Var.r1(p40Var, executor5);
                        p40Var.f11516a = u00VarH;
                        o10 o10VarP = u00VarH.P();
                        if (((Boolean) rVar3.f34169c.a(yl.Sb)).booleanValue() && o10VarP != 0) {
                            w30 w30Var2 = vc0Var.f13868d;
                            o10VarP.e("/click");
                            v90 v90Var = o10VarP.G;
                            np npVar = sp.f12872a;
                            o10VarP.c("/click", new qp(i16, v90Var, w30Var2));
                            o10VarP.x(w30Var2, r7, r7);
                        }
                        u00VarH.C0("/trackActiveViewUnit", new tp() { // from class: com.google.android.gms.internal.ads.uc0
                            @Override // com.google.android.gms.internal.ads.tp
                            public final void e(Object obj, Map map) {
                                switch (i16) {
                                    case 0:
                                        p40 p40Var2 = vc0Var.f13866b;
                                        p40Var2.f11520e = true;
                                        p40Var2.b();
                                        break;
                                    default:
                                        vc0Var.f13866b.f11520e = false;
                                        break;
                                }
                            }
                        });
                        final int i21 = 1;
                        u00VarH.C0("/untrackActiveViewUnit", new tp() { // from class: com.google.android.gms.internal.ads.uc0
                            @Override // com.google.android.gms.internal.ads.tp
                            public final void e(Object obj, Map map) {
                                switch (i21) {
                                    case 0:
                                        p40 p40Var2 = vc0Var.f13866b;
                                        p40Var2.f11520e = true;
                                        p40Var2.b();
                                        break;
                                    default:
                                        vc0Var.f13866b.f11520e = false;
                                        break;
                                }
                            }
                        });
                        u00VarH.P().W = vc0Var.f13869e;
                    }
                    md0 md0Var = (md0) mt1VarA59.zzb();
                    nd0 nd0Var = zj0Var.f15690e;
                    u00 u00VarI = ib0Var.i();
                    md0Var.getClass();
                    ld0 ld0Var = nd0Var.f10867a;
                    y70 y70Var2 = md0Var.f10576b;
                    Objects.requireNonNull(y70Var2);
                    hd0 hd0Var2 = new hd0(y70Var2, 1);
                    i70 i70Var2 = md0Var.f10575a;
                    e80 e80Var2 = md0Var.f10577c;
                    i80 i80Var2 = md0Var.f10578d;
                    z80 z80Var2 = md0Var.f10579e;
                    u90 u90Var = md0Var.f10580f;
                    synchronized (ld0Var) {
                        synchronized (ld0Var) {
                            ld0Var.f7983a = i70Var2;
                            ld0Var.f7984b = e80Var2;
                            ld0Var.f7985c = i80Var2;
                            ld0Var.f7986d = z80Var2;
                            ld0Var.f7987e = hd0Var2;
                        }
                        if (((Boolean) rVar3.f34169c.a(yl.Tb)).booleanValue() && u00VarI != null && u00VarI.P() != null) {
                            o10 o10VarP2 = u00VarI.P();
                            w30 w30Var3 = md0Var.j;
                            ji0 ji0Var = md0Var.f10583i;
                            o10VarP2.t(w30Var3, ji0Var, md0Var.f10582h);
                            o10VarP2.x(w30Var3, ji0Var, md0Var.f10581g);
                        }
                        if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                            hc.u(u7.k.C.f33316k, zj0Var.f15691f, "rendering-configure-webview-end");
                        }
                        return (db0) mn0Var.zzb();
                    }
                    ld0Var.f10111f = u90Var;
                    if (((Boolean) rVar3.f34169c.a(yl.Tb)).booleanValue()) {
                        o10 o10VarP3 = u00VarI.P();
                        w30 w30Var4 = md0Var.j;
                        ji0 ji0Var2 = md0Var.f10583i;
                        o10VarP3.t(w30Var4, ji0Var2, md0Var.f10582h);
                        o10VarP3.x(w30Var4, ji0Var2, md0Var.f10581g);
                    }
                    if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, zj0Var.f15691f, "rendering-configure-webview-end");
                    }
                    return (db0) mn0Var.zzb();
                }
            };
            ca1 ca1Var2 = new ca1(r71VarO, true, false);
            ca1Var2.L = new ba1(ca1Var2, callable2, this.f15687b);
            ca1Var2.w();
            return ca1Var2;
        }
        na1Var = na1.f10830b;
        listenableFuture = listenableFutureI;
        hxVar = hxVar2;
        qe0Var = qe0Var3;
        str = "images";
        aVar2 = aVar4;
        zwVar2 = zwVar;
        rc0Var = rc0Var2;
        str2 = "html";
        listenableFutureT = na1Var;
        executor = executor3;
        jq0Var = jq0Var2;
        final hx hxVar4 = hxVar;
        hxVar4.v(50, listenableFutureT);
        listenableFutureB = rc0Var.b(jSONObject.optJSONObject("secondary_image"), xnVar.f14599b, 51);
        hxVar4.v(52, listenableFutureB);
        listenableFutureB2 = rc0Var.b(jSONObject.optJSONObject("app_icon"), xnVar.f14599b, 53);
        hxVar4.v(54, listenableFutureB2);
        jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        str3 = "image";
        if (jSONObjectOptJSONObject == null) {
            listenableFutureE = na1.f10830b;
        } else {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(str);
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
            }
            listenableFutureE = rc0Var.e("NativeAssetsLoader.loadAttributionInfo", jSONObjectOptJSONObject.optBoolean("require"), r41.V(rc0Var.a(jSONArrayOptJSONArray, false, true, 55), new cs(1, rc0Var, jSONObjectOptJSONObject), executor));
        }
        listenableFuture2 = listenableFutureE;
        hxVar4.v(56, listenableFuture2);
        strArr = new String[]{"html_containers", "instream"};
        jSONObjectA = kb.a2.A(jSONObject, strArr);
        if (jSONObjectA == null) {
            jSONObjectOptJSONObject3 = null;
            z2 = true;
        } else {
            z2 = true;
            jSONObjectOptJSONObject3 = jSONObjectA.optJSONObject(strArr[1]);
        }
        str4 = MimeTypes.BASE_TYPE_VIDEO;
        if (jSONObjectOptJSONObject3 == null) {
            jSONObjectOptJSONObject7 = jSONObject.optJSONObject(MimeTypes.BASE_TYPE_VIDEO);
            if (jSONObjectOptJSONObject7 == null) {
                listenableFutureD = na1.f10830b;
            } else {
                strOptString4 = jSONObjectOptJSONObject7.optString("vast_xml");
                if (((Boolean) wlVar2.a(yl.Lb)).booleanValue()) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (TextUtils.isEmpty(strOptString4)) {
                }
                if (z8) {
                    q91VarT = rc0Var.d(jSONObjectOptJSONObject7, hq0Var, jq0Var, aVar2, zwVar2);
                    listenableFutureB2 = listenableFutureB2;
                } else {
                    u7.a aVar8 = aVar2;
                    xc0Var = rc0Var.f12383i;
                    xc0Var.getClass();
                    if (((Boolean) wlVar2.a(yl.f14928c3)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, xc0Var.j, "native-assets-loading-video-start");
                    }
                    na1 na1Var3 = na1.f10830b;
                    v50 v50Var2 = new v50(1, xc0Var, aVar8, zwVar2);
                    Executor executor5 = xc0Var.f14510b;
                    aVar2 = aVar8;
                    q91VarT = r41.T(r41.T(na1Var3, v50Var2, executor5), new bs(4, xc0Var, jSONObjectOptJSONObject7), executor5);
                }
                ListenableFuture listenableFutureR2 = r41.R(q91VarT, ((Integer) wlVar2.a(yl.V4)).intValue(), TimeUnit.SECONDS, rc0Var.f12384k);
                if (true != z8) {
                    str8 = "NativeAssetsLoader.loadVideoView";
                } else {
                    str8 = "NativeAssetsLoader.loadVideoHtml";
                }
                listenableFutureD = rc0Var.e(str8, false, listenableFutureR2);
                aVar3 = aVar2;
            }
            listenableFuture2 = listenableFuture2;
            str4 = MimeTypes.BASE_TYPE_VIDEO;
            ra1Var = ra1Var;
            str3 = str3;
            aVar3 = aVar2;
            listenableFutureB2 = listenableFutureB2;
        } else {
            listenableFuture2 = listenableFuture2;
            str4 = MimeTypes.BASE_TYPE_VIDEO;
            ra1Var = ra1Var;
            str3 = str3;
            u7.a aVar9 = aVar2;
            listenableFutureB2 = listenableFutureB2;
            listenableFutureD = rc0Var.d(jSONObjectOptJSONObject3, hq0Var, jq0Var, aVar9, zwVar2);
            aVar3 = aVar9;
        }
        hxVar4.v(58, listenableFutureD);
        int i16 = 3;
        if (((Boolean) wlVar2.a(yl.f14904af)).booleanValue()) {
            str7 = str4;
            if (jSONObject.has(str7)) {
                jSONObjectOptJSONObject6 = jSONObject.optJSONObject(str7);
                if (jSONObjectOptJSONObject6.has("flags")) {
                    qe0Var2 = qe0Var;
                    listenableFutureF = r41.f(new Bundle());
                } else {
                    qe0Var2 = qe0Var;
                    listenableFutureF = r41.f(new Bundle());
                }
            } else {
                qe0Var2 = qe0Var;
                listenableFutureF = r41.f(new Bundle());
            }
        } else {
            qe0Var2 = qe0Var;
            listenableFutureF = r41.f(new Bundle());
        }
        zq0Var = (zq0) hxVar4.f8823d;
        executor2 = (Executor) zq0Var.f15752b;
        jSONArrayOptJSONArray2 = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray2 == null) {
            listenableFutureV = r41.f(Collections.EMPTY_LIST);
            listenableFutureD = listenableFutureD;
            listenableFuture3 = listenableFutureB;
        } else {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14928c3)).booleanValue()) {
                hc.u(u7.k.C.f33316k, (qe0) zq0Var.f15754d, "native-assets-loading-custom-start");
            }
            arrayList = new ArrayList();
            length = jSONArrayOptJSONArray2.length();
            i10 = 0;
            while (i10 < length) {
                int i17 = length;
                jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i10);
                if (jSONObjectOptJSONObject4 == null) {
                    futureV = na1.f10830b;
                    jSONArray = jSONArrayOptJSONArray2;
                } else {
                    jSONArray = jSONArrayOptJSONArray2;
                    strOptString = jSONObjectOptJSONObject4.optString(MediationMetaData.KEY_NAME);
                    if (strOptString == null) {
                        futureV = na1.f10830b;
                    } else {
                        i11 = i10;
                        strOptString2 = jSONObjectOptJSONObject4.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                        listenableFutureB = listenableFutureB;
                        if ("string".equals(strOptString2)) {
                            futureV = r41.f(new sc0(strOptString, jSONObjectOptJSONObject4.optString("string_value")));
                            str6 = str3;
                        } else {
                            str5 = str3;
                            if (str5.equals(strOptString2)) {
                                rc0 rc0Var4 = (rc0) zq0Var.f15753c;
                                str6 = str5;
                                futureV = r41.V(rc0Var4.b(jSONObjectOptJSONObject4.optJSONObject("image_value"), rc0Var4.f12382h.f14599b, 0), new pp(strOptString, 2), executor2);
                            } else {
                                str6 = str5;
                                futureV = na1.f10830b;
                            }
                        }
                    }
                    arrayList.add(futureV);
                    i10 = i11 + 1;
                    length = i17;
                    jSONArrayOptJSONArray2 = jSONArray;
                    zq0Var = zq0Var;
                    listenableFutureB = listenableFutureB;
                    str3 = str6;
                }
                i11 = i10;
                str6 = str3;
                arrayList.add(futureV);
                i10 = i11 + 1;
                length = i17;
                jSONArrayOptJSONArray2 = jSONArray;
                zq0Var = zq0Var;
                listenableFutureB = listenableFutureB;
                str3 = str6;
            }
            listenableFuture3 = listenableFutureB;
            listenableFutureV = r41.V(r41.Y(arrayList), k6.f9703i, executor2);
        }
        hxVar4.v(63, listenableFutureV);
        if (jSONObject.optBoolean("enable_omid")) {
            listenableFutureT2 = na1.f10830b;
        } else {
            strOptString3 = jSONObjectOptJSONObject5.optString("omid_html");
            if (TextUtils.isEmpty(strOptString3)) {
                listenableFutureT2 = na1.f10830b;
            } else {
                ulVar = yl.f14928c3;
                rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, qe0Var2, "native-assets-loading-omid-start");
                }
                listenableFutureT2 = r41.T(na1.f10830b, new zr(rc0Var, strOptString3, zwVar2, aVar3), ky.f9968f);
                if (((Boolean) rVar.f34169c.a(yl.f14946d3)).booleanValue()) {
                    s80.p(listenableFutureT2, "NativeAssetsLoader.omidWebView", executor);
                }
            }
        }
        listenableFuture4 = listenableFutureT2;
        hxVar4.v(65, listenableFuture4);
        arrayList2 = new ArrayList();
        final ListenableFuture listenableFuture13 = listenableFuture;
        arrayList2.add(listenableFuture13);
        arrayList2.add(listenableFutureA);
        arrayList2.add(listenableFutureT);
        final ListenableFuture listenableFuture14 = listenableFuture3;
        arrayList2.add(listenableFuture14);
        final ListenableFuture listenableFuture15 = listenableFutureB2;
        arrayList2.add(listenableFuture15);
        final ListenableFuture listenableFuture16 = listenableFuture2;
        arrayList2.add(listenableFuture16);
        final ListenableFuture listenableFuture17 = listenableFutureD;
        arrayList2.add(listenableFuture17);
        final ListenableFuture listenableFuture18 = listenableFutureF;
        arrayList2.add(listenableFuture18);
        arrayList2.add(listenableFutureV);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue()) {
            arrayList2.add(listenableFuture4);
        } else {
            arrayList2.add(listenableFuture4);
        }
        v61 v61VarN2 = v61.n(arrayList2);
        final zw zwVar7 = zwVar2;
        final ListenableFuture listenableFuture19 = listenableFutureV;
        final ListenableFuture listenableFuture110 = listenableFutureT;
        Callable callable3 = new Callable() { // from class: com.google.android.gms.internal.ads.lc0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                JSONArray jSONArrayOptJSONArray5;
                List listN;
                JSONObject jSONObjectOptJSONObject10;
                hx hxVar5 = hxVar4;
                ListenableFuture listenableFuture111 = listenableFuture13;
                ListenableFuture listenableFuture112 = listenableFutureA;
                ListenableFuture listenableFuture113 = listenableFuture15;
                ListenableFuture listenableFuture114 = listenableFuture14;
                ListenableFuture listenableFuture115 = listenableFuture16;
                JSONObject jSONObject2 = jSONObject;
                ListenableFuture listenableFuture116 = listenableFuture17;
                ListenableFuture listenableFuture117 = listenableFuture18;
                ListenableFuture listenableFuture20 = listenableFuture110;
                ListenableFuture listenableFuture21 = listenableFuture4;
                ListenableFuture listenableFuture22 = listenableFuture19;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.X2)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, (qe0) hxVar5.f8824e, "rendering-native-assets-loading-end");
                }
                ib0 ib0Var = (ib0) listenableFuture111.get();
                List list = (List) listenableFuture112.get();
                synchronized (ib0Var) {
                    ib0Var.f8986e = list;
                }
                go goVar = (go) listenableFuture113.get();
                synchronized (ib0Var) {
                    ib0Var.f8999s = goVar;
                }
                go goVar2 = (go) listenableFuture114.get();
                synchronized (ib0Var) {
                    ib0Var.f9000t = goVar2;
                }
                ao aoVar = (ao) listenableFuture115.get();
                synchronized (ib0Var) {
                    ib0Var.f8984c = aoVar;
                }
                JSONObject jSONObjectOptJSONObject11 = jSONObject2.optJSONObject("mute");
                if (jSONObjectOptJSONObject11 == null || (jSONArrayOptJSONArray5 = jSONObjectOptJSONObject11.optJSONArray("reasons")) == null || jSONArrayOptJSONArray5.length() <= 0) {
                    s61 s61Var = v61.f13811b;
                    listN = r71.f12346e;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray5.length(); i18++) {
                        v7.m2 m2VarF = rc0.f(jSONArrayOptJSONArray5.optJSONObject(i18));
                        if (m2VarF != null) {
                            arrayList3.add(m2VarF);
                        }
                    }
                    listN = v61.n(arrayList3);
                }
                synchronized (ib0Var) {
                    ib0Var.f8987f = listN;
                }
                JSONObject jSONObjectOptJSONObject12 = jSONObject2.optJSONObject("mute");
                v7.m2 m2VarF2 = (jSONObjectOptJSONObject12 == null || (jSONObjectOptJSONObject10 = jSONObjectOptJSONObject12.optJSONObject("default_reason")) == null) ? null : rc0.f(jSONObjectOptJSONObject10);
                synchronized (ib0Var) {
                    ib0Var.f8988g = m2VarF2;
                }
                u00 u00Var = (u00) listenableFuture116.get();
                if (u00Var != null) {
                    synchronized (ib0Var) {
                        ib0Var.f8990i = u00Var;
                    }
                    View viewB = u00Var.B();
                    synchronized (ib0Var) {
                        ib0Var.f8995o = viewB;
                    }
                    m10 m10VarZzh = u00Var.zzh();
                    synchronized (ib0Var) {
                        ib0Var.f8983b = m10VarZzh;
                    }
                }
                ib0Var.d().putAll((Bundle) listenableFuture117.get());
                u00 u00Var2 = (u00) listenableFuture20.get();
                if (u00Var2 != null) {
                    synchronized (ib0Var) {
                        ib0Var.j = u00Var2;
                    }
                    View viewB2 = u00Var2.B();
                    synchronized (ib0Var) {
                        ib0Var.f8996p = viewB2;
                    }
                }
                if (!((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue() || jSONObject2.optInt("template_id") == 3) {
                    u00 u00Var3 = (u00) listenableFuture21.get();
                    if (u00Var3 != null) {
                        synchronized (ib0Var) {
                            ib0Var.f8991k = u00Var3;
                        }
                    }
                } else {
                    synchronized (ib0Var) {
                        ib0Var.f8993m = listenableFuture21;
                    }
                    my myVar2 = new my();
                    synchronized (ib0Var) {
                        ib0Var.f8994n = myVar2;
                    }
                }
                for (sc0 sc0Var : (List) listenableFuture22.get()) {
                    if (sc0Var.f12800a != 1) {
                        String str9 = sc0Var.f12801b;
                        vn vnVar = sc0Var.f12803d;
                        synchronized (ib0Var) {
                            if (vnVar == null) {
                                ib0Var.f9002v.remove(str9);
                            } else {
                                ib0Var.f9002v.put(str9, vnVar);
                            }
                        }
                    } else {
                        ib0Var.o(sc0Var.f12801b, sc0Var.f12802c);
                    }
                }
                return ib0Var;
            }
        };
        final ca1 ca1Var3 = new ca1(v61VarN2, false, false);
        ca1Var3.L = new ba1(ca1Var3, callable3, ra1Var);
        ca1Var3.w();
        r71 r71VarO2 = v61.o(new ListenableFuture[]{listenableFutureB3, ca1Var3});
        final u7.a aVar10 = aVar3;
        Callable callable4 = new Callable() { // from class: com.google.android.gms.internal.ads.yj0
            /* JADX WARN: Code duplicated, block: B:52:0x0952  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v56 */
            /* JADX WARN: Type inference failed for: r0v58, types: [com.google.android.gms.internal.ads.ji0, com.google.android.gms.internal.ads.se0] */
            /* JADX WARN: Type inference failed for: r0v74 */
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                zj0 zj0Var;
                final int i18;
                ?? r7;
                zj0 zj0Var2 = this.f14879a;
                ca1 ca1Var4 = ca1Var3;
                ListenableFuture listenableFuture111 = listenableFutureB3;
                nq0 nq0Var2 = nq0Var;
                hq0 hq0Var2 = hq0Var;
                JSONObject jSONObject2 = jSONObject;
                u7.a aVar11 = aVar10;
                bx bxVar = zwVar7;
                ib0 ib0Var = (ib0) ca1Var4.get();
                kd0 kd0Var = (kd0) listenableFuture111.get();
                ul ulVar3 = yl.Y2;
                v7.r rVar3 = v7.r.f34166e;
                if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, zj0Var2.f15691f, "rendering-webview-creation-end");
                }
                o20 o20Var = zj0Var2.f15686a;
                zq0 zq0Var2 = new zq0(nq0Var2, hq0Var2, (String) null);
                wy0 wy0Var = new wy0(ib0Var, 21);
                int i19 = 12;
                hx hxVar5 = new hx(jSONObject2, kd0Var, aVar11, bxVar, i19);
                q20 q20Var = o20Var.f11114b;
                o20 o20Var2 = o20Var.f11115c;
                mt1 mt1VarA = mt1.a(new j30(q20Var.J0, i19));
                y50 y50Var = new y50(zq0Var2, 0);
                wa0 wa0Var = new wa0(hxVar5, 0);
                xa0 xa0Var = new xa0(mt1.a(new ox(y50Var, wa0Var, 14)), 0);
                mt1 mt1VarA2 = mt1.a(new q30(xa0Var, 11));
                k20 k20Var = q20Var.f11848h;
                ha0 ha0Var = iz.f9214k;
                mt1 mt1VarA3 = mt1.a(new fx(k20Var, mt1VarA2, ha0Var, 1));
                mt1 mt1VarA4 = mt1.a(new k40(q20Var.f11847g, mt1VarA3, 0));
                int i110 = 3;
                mt1 mt1VarA5 = mt1.a(new x10(mt1VarA3, mt1VarA, i110));
                mt1 mt1Var = q20Var.f11839c;
                mt1 mt1Var2 = q20Var.f11845f;
                mt1 mt1VarA6 = mt1.a(new o40(mt1VarA, mt1VarA4, mt1Var, mt1VarA5, mt1Var2));
                mt1 mt1VarA7 = mt1.a(new x10(mt1VarA6, mt1VarA2, 5));
                ha0 ha0Var2 = new ha0(i110);
                y50 y50Var2 = new y50(zq0Var2, 3);
                mt1 mt1VarA8 = mt1.a(new y60(o20Var2.f11120h, y50Var, ha0Var2, y50Var2, mt1Var2, q20Var.f11856m, q20Var.R));
                mt1 mt1VarA9 = mt1.a(new m60(mt1VarA8, 8));
                int i111 = st1.f12923c;
                ArrayList arrayList3 = new ArrayList(1);
                ArrayList arrayList4 = new ArrayList(3);
                arrayList4.add(o20Var2.f11128q);
                arrayList4.add(o20Var2.f11129r);
                arrayList4.add(mt1VarA7);
                arrayList3.add(mt1VarA9);
                mt1 mt1VarA10 = mt1.a(new j70(new st1(arrayList3, arrayList4), 3));
                mt1 mt1VarA11 = mt1.a(s80.f12723e);
                mt1 mt1Var3 = q20Var.f11839c;
                mt1 mt1VarA12 = mt1.a(new k40(mt1VarA11, (rt1) mt1Var3, 4));
                y50 y50Var3 = new y50(zq0Var2, 2);
                e20 e20Var = q20Var.f11847g;
                mt1 mt1VarA13 = mt1.a(new j30(e20Var, 24));
                mt1 mt1VarA14 = mt1.a(r41.G);
                mt1 mt1VarA15 = mt1.a(new x30(e20Var, q20Var.G, mt1VarA13, mt1VarA14, q20Var.G0, q20Var.f11841d));
                mt1 mt1VarA16 = mt1.a(new x30(q20Var.O, q20Var.N, y50Var, y50Var3, mt1VarA15, o20Var2.f11117e));
                ha0 ha0Var3 = new ha0(5);
                mt1 mt1VarA17 = mt1.a(new k40(mt1VarA11, (rt1) mt1Var3, 9));
                mt1 mt1VarA18 = mt1.a(s80.f12724f);
                xa0 xa0Var2 = new xa0(mt1VarA18, 3);
                ArrayList arrayList5 = new ArrayList(2);
                ArrayList arrayList6 = new ArrayList(1);
                arrayList6.add(o20Var2.f11134w);
                arrayList5.add(mt1VarA17);
                arrayList5.add(xa0Var2);
                mt1 mt1VarA19 = mt1.a(new fx(new st1(arrayList5, arrayList6), y50Var, y50Var2, 5));
                mt1 mt1VarA20 = mt1.a(new q30(y50Var2, 8));
                mt1 mt1VarA21 = mt1.a(new f40(q20Var.f11847g, q20Var.f11839c, q20Var.f11841d, y50Var2, y50Var, o20Var2.f11124m, mt1VarA16, ha0Var3, ha0Var2, q20Var.K, o20Var2.f11125n, o20Var2.f11117e, o20Var2.f11133v, mt1VarA19, mt1VarA20, o20Var2.f11122k));
                h20 h20Var = new h20(mt1VarA21, 24);
                m60 m60Var = new m60(mt1.a(new z30(y50Var, q20Var.f11838b0, 0)), 12);
                ArrayList arrayList7 = new ArrayList(4);
                ArrayList arrayList8 = new ArrayList(2);
                arrayList7.add(o20Var2.f11130s);
                arrayList8.add(o20Var2.f11131t);
                arrayList8.add(o20Var2.f11132u);
                arrayList7.add(mt1VarA12);
                arrayList7.add(h20Var);
                arrayList7.add(m60Var);
                mt1 mt1VarA22 = mt1.a(new j70(new st1(arrayList7, arrayList8), 4));
                mt1 mt1VarA23 = mt1.a(new y60(q20Var.f11847g, q20Var.F0, q20Var.f11856m, y50Var2, y50Var, q20Var.M, ha0Var));
                mt1 mt1VarA24 = mt1.a(new m60(mt1VarA23, 5));
                mt1 mt1VarA25 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 3));
                mt1 mt1VarA26 = mt1.a(new m60(mt1.a(new d50(q20Var.B0, o20Var2.f11116d, 1)), 3));
                h20 h20Var2 = new h20(mt1VarA21, 23);
                ArrayList arrayList9 = new ArrayList(5);
                ArrayList arrayList10 = new ArrayList(3);
                arrayList9.add(o20Var2.f11135x);
                arrayList9.add(o20Var2.f11136y);
                arrayList10.add(o20Var2.f11137z);
                arrayList10.add(o20Var2.A);
                arrayList9.add(mt1VarA24);
                arrayList9.add(mt1VarA25);
                arrayList10.add(mt1VarA26);
                arrayList9.add(h20Var2);
                mt1 mt1VarA27 = mt1.a(new j70(new st1(arrayList9, arrayList10), 0));
                mt1 mt1VarA28 = mt1.a(new x10(mt1VarA6, mt1VarA2, 4));
                int i20 = 6;
                mt1 mt1VarA29 = mt1.a(new m60(mt1VarA23, i20));
                mt1 mt1VarA30 = mt1.a(new m60(mt1VarA8, 7));
                mt1 mt1Var4 = q20Var.f11839c;
                mt1 mt1VarA31 = mt1.a(new k40(mt1VarA11, (rt1) mt1Var4, i20));
                mt1 mt1VarA32 = mt1.a(new j30(o20Var2.f11119g, 14));
                h20 h20Var3 = new h20(mt1VarA19, 12);
                h20 h20Var4 = new h20(mt1VarA21, 26);
                q30 q30Var = new q30(wy0Var, 13);
                xa0 xa0Var3 = new xa0(mt1.a(new fx(q30Var, xa0Var, mt1Var4, 7)), 2);
                ArrayList arrayList11 = new ArrayList(9);
                ArrayList arrayList12 = new ArrayList(3);
                arrayList11.add(o20Var2.B);
                arrayList11.add(o20Var2.C);
                arrayList12.add(o20Var2.D);
                arrayList12.add(o20Var2.E);
                arrayList12.add(mt1VarA28);
                arrayList11.add(mt1VarA29);
                arrayList11.add(mt1VarA30);
                arrayList11.add(mt1VarA31);
                arrayList11.add(mt1VarA32);
                arrayList11.add(h20Var3);
                arrayList11.add(h20Var4);
                arrayList11.add(xa0Var3);
                mt1 mt1VarA33 = mt1.a(new j70(new st1(arrayList11, arrayList12), 2));
                h20 h20Var5 = new h20(mt1VarA21, 29);
                ArrayList arrayList13 = new ArrayList(1);
                ArrayList arrayList14 = new ArrayList(1);
                arrayList14.add(o20Var2.F);
                arrayList13.add(h20Var5);
                mt1 mt1VarA34 = mt1.a(new j70(new st1(arrayList13, arrayList14), 19));
                h20 h20Var6 = new h20(mt1.a(new z30(y50Var, q20Var.O, 1)), 22);
                ArrayList arrayList15 = new ArrayList(1);
                new ArrayList(1).add(o20Var2.G);
                arrayList15.add(h20Var6);
                mt1 mt1VarA35 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 10));
                ArrayList arrayList16 = new ArrayList(1);
                ArrayList arrayList17 = new ArrayList(1);
                arrayList17.add(o20Var2.H);
                arrayList16.add(mt1VarA35);
                mt1 mt1VarA36 = mt1.a(new j70(new st1(arrayList16, arrayList17), 20));
                mt1 mt1VarA37 = mt1.a(new m60(mt1VarA8, 9));
                h20 h20Var7 = new h20(mt1VarA21, 27);
                ArrayList arrayList18 = new ArrayList(7);
                ArrayList arrayList19 = new ArrayList(4);
                arrayList18.add(o20Var2.I);
                arrayList19.add(o20Var2.J);
                arrayList18.add(o20Var2.K);
                arrayList18.add(o20Var2.L);
                arrayList19.add(o20Var2.M);
                arrayList19.add(o20Var2.N);
                arrayList19.add(o20Var2.O);
                arrayList18.add(o20Var2.P);
                arrayList18.add(o20Var2.Q);
                arrayList18.add(mt1VarA37);
                arrayList18.add(h20Var7);
                mt1 mt1VarA38 = mt1.a(new j70(new st1(arrayList18, arrayList19), 5));
                m60 m60Var2 = new m60(mt1.a(new h20(mt1VarA22, 11)), 1);
                mt1 mt1VarA39 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 8));
                ArrayList arrayList20 = new ArrayList(2);
                ArrayList arrayList21 = new ArrayList(1);
                arrayList21.add(o20Var2.S);
                arrayList20.add(m60Var2);
                arrayList20.add(mt1VarA39);
                mt1 mt1VarA40 = mt1.a(new j70(new st1(arrayList20, arrayList21), 9));
                List list = Collections.EMPTY_LIST;
                new ArrayList(1).add(o20Var2.T);
                mt1 mt1VarA41 = mt1.a(new m60(mt1VarA23, 4));
                ArrayList arrayList22 = new ArrayList(1);
                List list2 = Collections.EMPTY_LIST;
                arrayList22.add(mt1VarA41);
                mt1 mt1VarA42 = mt1.a(new k40(mt1VarA11, (rt1) q20Var.f11839c, 5));
                h20 h20Var8 = new h20(mt1VarA21, 25);
                ArrayList arrayList23 = new ArrayList(2);
                new ArrayList(1).add(o20Var2.U);
                arrayList23.add(mt1VarA42);
                arrayList23.add(h20Var8);
                mt1 mt1VarA43 = mt1.a(new m60(mt1VarA23, 0));
                ArrayList arrayList24 = new ArrayList(1);
                List list3 = Collections.EMPTY_LIST;
                arrayList24.add(mt1VarA43);
                y50 y50Var4 = new y50(zq0Var2, 1);
                j50 j50Var = new j50(y50Var, y50Var4, o20Var2.f11121i, y50Var3, o20Var2.f11118f);
                ArrayList arrayList25 = new ArrayList(1);
                ArrayList arrayList26 = new ArrayList(1);
                arrayList26.add(o20Var2.W);
                arrayList25.add(o20Var2.X);
                d60 d60Var = new d60(y50Var2, y50Var, mt1VarA10, mt1VarA38, o20Var2.V, j50Var, mt1VarA11, new j70(new st1(arrayList25, arrayList26), 6), mt1VarA34, mt1VarA20, q20Var.f11865q0);
                wa0 wa0Var2 = new wa0(hxVar5, 1);
                mt1 mt1VarA44 = mt1.a(new wb0(wa0Var2, q20Var.f11845f));
                mt1 mt1VarA45 = mt1.a(new x10(mt1VarA6, mt1VarA2, 6));
                List list4 = Collections.EMPTY_LIST;
                ArrayList arrayList27 = new ArrayList(2);
                arrayList27.add(o20Var2.Y);
                arrayList27.add(mt1VarA45);
                st1 st1Var = new st1(list4, arrayList27);
                mt1 mt1Var5 = o20Var2.f11120h;
                mt1 mt1VarA46 = mt1.a(new fx(mt1Var5, st1Var, y50Var, 6));
                mt1 mt1VarA47 = mt1.a(new wa0(hxVar5, 2));
                mt1 mt1VarA48 = mt1.a(new wa0(hxVar5, 3));
                qa0 qa0Var = o20Var2.j;
                mt1 mt1Var6 = q20Var.K;
                k20 k20Var2 = q20Var.f11848h;
                g70 g70Var = o20Var2.f11116d;
                mt1 mt1Var7 = q20Var.f11845f;
                xa0 xa0Var4 = new xa0(mt1.a(new ua0(mt1Var5, qa0Var, wa0Var, wa0Var2, q30Var, mt1Var6, mt1VarA33, mt1VarA27, mt1VarA36, y50Var, k20Var2, g70Var, mt1VarA6, mt1VarA44, mt1Var7, mt1VarA46, q20Var.O, o20Var2.f11117e, q20Var.P, mt1VarA14, q20Var.O0, mt1VarA19, mt1VarA47, mt1VarA48, mt1VarA20)), 1);
                mt1 mt1VarA49 = mt1.a(new j30(k20Var2, 18));
                mt1 mt1Var8 = q20Var.f11839c;
                mt1 mt1VarA50 = mt1.a(new ya0(mt1VarA49, mt1Var8, mt1Var5, mt1Var7, 0));
                mt1 mt1Var9 = o20Var2.f11126o;
                mm mmVar = new mm(mt1Var9, wa0Var2, mt1VarA50, xa0Var4);
                wb0 wb0Var = new wb0(mt1Var9, wa0Var2);
                mt1 mt1VarA51 = mt1.a(new q30(new ab0(q30Var, 0), 12));
                sb0 sb0Var = new sb0(q20Var.G, g70Var, xa0Var, q30Var, mmVar, wb0Var, mt1Var8, mt1VarA51);
                mn0 mn0Var = new mn0();
                mt1 mt1VarA52 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 1));
                mt1 mt1VarA53 = mt1.a(new bd0(y50Var4, mn0Var, q30Var, 0));
                mt1 mt1VarA54 = mt1.a(new mm((rt1) y50Var4, (rt1) mn0Var, (rt1) q30Var, (rt1) q20Var.f11856m, 9));
                mt1 mt1VarA55 = mt1.a(new ox(mn0Var, q30Var, 17));
                e20 e20Var2 = q20Var.f11847g;
                mt1 mt1VarA56 = mt1.a(new mm(e20Var2, q30Var, sb0Var, mn0Var, 8));
                mn0.a(mn0Var, mt1.a(new fb0(d60Var, mt1Var8, q30Var, xa0Var4, sb0Var, xa0Var, qa0Var, mt1VarA52, mt1VarA53, mt1VarA54, mt1VarA55, mt1VarA56, new nb0(e20Var2, g70Var), mt1Var6, k20Var2, e20Var2, mt1VarA51, mt1VarA18, q20Var.P0)));
                mt1 mt1Var10 = o20Var2.Z;
                mt1 mt1Var11 = o20Var2.R;
                mt1 mt1VarA57 = mt1.a(new sb0(mt1VarA27, mt1VarA22, mt1Var10, mt1VarA40, mt1Var11, y50Var, y50Var3, mt1VarA15));
                mt1 mt1VarA58 = mt1.a(new j50(q20Var.f11839c, mt1VarA50, mt1.a(new z30(o20Var2.f11120h, y50Var)), mt1VarA15, mt1VarA20, 5));
                mt1 mt1VarA59 = mt1.a(new x40(mt1VarA27, mt1VarA22, mt1Var10, mt1VarA40, mt1Var11, mt1VarA36, q20Var.f11856m, q20Var.O, q20Var.M, mt1VarA15));
                if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                    u7.k.C.f33316k.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    zj0Var = zj0Var2;
                    qe0 qe0Var4 = zj0Var.f15691f;
                    qe0Var4.c(jCurrentTimeMillis, "rendering-ad-component-creation-end");
                    qe0Var4.c(jCurrentTimeMillis, "rendering-configure-webview-start");
                } else {
                    zj0Var = zj0Var2;
                }
                mb0 mb0Var = (mb0) o20Var2.f11112a.f11258b;
                nn1.c(mb0Var);
                nn1.c(ib0Var);
                nn1.c(kd0Var);
                ir irVar = new ir(mb0Var, ib0Var, kd0Var, mt1.b(mt1VarA56));
                if (((vo) irVar.f9138b) != null) {
                    ((kd0) irVar.f9139c).b("/nativeAdCustomClick", irVar);
                }
                id0 id0Var = (id0) mt1VarA57.zzb();
                y70 y70Var = id0Var.f9013b;
                fd0 fd0Var = kd0Var.f9783a;
                Objects.requireNonNull(y70Var);
                hd0 hd0Var = new hd0(y70Var, 0);
                i70 i70Var = id0Var.f9012a;
                e80 e80Var = id0Var.f9014c;
                i80 i80Var = id0Var.f9015d;
                z80 z80Var = id0Var.f9016e;
                synchronized (fd0Var) {
                    fd0Var.f7983a = i70Var;
                    fd0Var.f7984b = e80Var;
                    fd0Var.f7985c = i80Var;
                    fd0Var.f7986d = z80Var;
                    fd0Var.f7987e = hd0Var;
                }
                hq0 hq0Var3 = id0Var.f9017f;
                jq0 jq0Var3 = id0Var.f9018g;
                w30 w30Var = id0Var.f9019h;
                synchronized (kd0Var) {
                    try {
                        r91 r91Var = kd0Var.f9795n;
                        if (r91Var == null) {
                            i18 = 0;
                            r7 = 0;
                        } else {
                            i18 = 0;
                            r7 = 0;
                            try {
                                r91Var.a(new ka1(i18, r91Var, new hx(14, kd0Var, hq0Var3, jq0Var3, w30Var, false)), kd0Var.f9787e);
                            } catch (Throwable th2) {
                                th = th2;
                                kd0Var = kd0Var;
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                final vc0 vc0Var = (vc0) mt1VarA58.zzb();
                u00 u00VarH = r11.h();
                if (u00VarH == null) {
                    vc0Var.getClass();
                } else {
                    t90 t90Var = vc0Var.f13867c;
                    t90Var.A1(u00VarH.B());
                    tc0 tc0Var = new tc0(u00VarH, 1);
                    Executor executor6 = vc0Var.f13865a;
                    t90Var.r1(tc0Var, executor6);
                    t90Var.r1(new tc0(u00VarH, i18), executor6);
                    p40 p40Var = vc0Var.f13866b;
                    t90Var.r1(p40Var, executor6);
                    p40Var.f11516a = u00VarH;
                    o10 o10VarP = u00VarH.P();
                    if (((Boolean) rVar3.f34169c.a(yl.Sb)).booleanValue() && o10VarP != 0) {
                        w30 w30Var2 = vc0Var.f13868d;
                        o10VarP.e("/click");
                        v90 v90Var = o10VarP.G;
                        np npVar = sp.f12872a;
                        o10VarP.c("/click", new qp(i18, v90Var, w30Var2));
                        o10VarP.x(w30Var2, r7, r7);
                    }
                    u00VarH.C0("/trackActiveViewUnit", new tp() { // from class: com.google.android.gms.internal.ads.uc0
                        @Override // com.google.android.gms.internal.ads.tp
                        public final void e(Object obj, Map map) {
                            switch (i18) {
                                case 0:
                                    p40 p40Var2 = vc0Var.f13866b;
                                    p40Var2.f11520e = true;
                                    p40Var2.b();
                                    break;
                                default:
                                    vc0Var.f13866b.f11520e = false;
                                    break;
                            }
                        }
                    });
                    final int i21 = 1;
                    u00VarH.C0("/untrackActiveViewUnit", new tp() { // from class: com.google.android.gms.internal.ads.uc0
                        @Override // com.google.android.gms.internal.ads.tp
                        public final void e(Object obj, Map map) {
                            switch (i21) {
                                case 0:
                                    p40 p40Var2 = vc0Var.f13866b;
                                    p40Var2.f11520e = true;
                                    p40Var2.b();
                                    break;
                                default:
                                    vc0Var.f13866b.f11520e = false;
                                    break;
                            }
                        }
                    });
                    u00VarH.P().W = vc0Var.f13869e;
                }
                md0 md0Var = (md0) mt1VarA59.zzb();
                nd0 nd0Var = zj0Var.f15690e;
                u00 u00VarI = ib0Var.i();
                md0Var.getClass();
                ld0 ld0Var = nd0Var.f10867a;
                y70 y70Var2 = md0Var.f10576b;
                Objects.requireNonNull(y70Var2);
                hd0 hd0Var2 = new hd0(y70Var2, 1);
                i70 i70Var2 = md0Var.f10575a;
                e80 e80Var2 = md0Var.f10577c;
                i80 i80Var2 = md0Var.f10578d;
                z80 z80Var2 = md0Var.f10579e;
                u90 u90Var = md0Var.f10580f;
                synchronized (ld0Var) {
                    synchronized (ld0Var) {
                        ld0Var.f7983a = i70Var2;
                        ld0Var.f7984b = e80Var2;
                        ld0Var.f7985c = i80Var2;
                        ld0Var.f7986d = z80Var2;
                        ld0Var.f7987e = hd0Var2;
                    }
                    if (((Boolean) rVar3.f34169c.a(yl.Tb)).booleanValue() && u00VarI != null && u00VarI.P() != null) {
                        o10 o10VarP3 = u00VarI.P();
                        w30 w30Var4 = md0Var.j;
                        ji0 ji0Var2 = md0Var.f10583i;
                        o10VarP3.t(w30Var4, ji0Var2, md0Var.f10582h);
                        o10VarP3.x(w30Var4, ji0Var2, md0Var.f10581g);
                    }
                    if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                        hc.u(u7.k.C.f33316k, zj0Var.f15691f, "rendering-configure-webview-end");
                    }
                    return (db0) mn0Var.zzb();
                }
                ld0Var.f10111f = u90Var;
                if (((Boolean) rVar3.f34169c.a(yl.Tb)).booleanValue()) {
                    o10 o10VarP4 = u00VarI.P();
                    w30 w30Var5 = md0Var.j;
                    ji0 ji0Var3 = md0Var.f10583i;
                    o10VarP4.t(w30Var5, ji0Var3, md0Var.f10582h);
                    o10VarP4.x(w30Var5, ji0Var3, md0Var.f10581g);
                }
                if (((Boolean) rVar3.f34169c.a(ulVar3)).booleanValue()) {
                    hc.u(u7.k.C.f33316k, zj0Var.f15691f, "rendering-configure-webview-end");
                }
                return (db0) mn0Var.zzb();
            }
        };
        ca1 ca1Var4 = new ca1(r71VarO2, true, false);
        ca1Var4.L = new ba1(ca1Var4, callable4, this.f15687b);
        ca1Var4.w();
        return ca1Var4;
    }
}
