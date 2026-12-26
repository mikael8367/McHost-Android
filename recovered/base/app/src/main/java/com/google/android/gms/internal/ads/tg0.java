package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.PatternSyntaxException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tg0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f13248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f13249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference f13250d = new AtomicReference("");

    public tg0(Context context, a8.a aVar, jy jyVar) {
        this.f13247a = context;
        this.f13248b = aVar;
        this.f13249c = jyVar;
    }

    public static final String c(String str) {
        String str2 = new String(Base64.decode((String) v7.r.f34166e.f34169c.a(yl.f15191rg), 10), StandardCharsets.UTF_8);
        String str3 = new String(Base64.decode(str, 0));
        z7.a0 a0Var = z7.d0.f36977l;
        char[] charArray = str3.toCharArray();
        for (int i4 = 0; i4 < charArray.length; i4++) {
            charArray[i4] = (char) (charArray[i4] ^ str2.charAt(i4 % str2.length()));
        }
        return new String(charArray);
    }

    public final String a() {
        ul ulVar = yl.f15124ng;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (!((Boolean) wlVar.a(ulVar)).booleanValue() || ((String) wlVar2.a(yl.f15157pg)).isEmpty() || ((String) wlVar2.a(yl.f15175qg)).isEmpty() || ((String) wlVar2.a(yl.f15191rg)).isEmpty()) {
            return null;
        }
        String str = (String) this.f13250d.get();
        if (!str.isEmpty()) {
            return str;
        }
        this.f13249c.execute(new g40(this, 13));
        return null;
    }

    public final String b() {
        String name;
        a8.a aVar = this.f13248b;
        String strC = null;
        if (aVar.f277d) {
            name = o10.class.getName();
        } else {
            try {
                name = (String) new JSONObject(c((String) v7.r.f34166e.f34169c.a(yl.f15157pg))).get(Integer.toString(aVar.f276c));
            } catch (ClassCastException | IllegalArgumentException | NullPointerException | JSONException e10) {
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15141og)).booleanValue()) {
                    u7.k.C.f33314h.d("SdkIE", e10);
                }
                name = null;
            }
        }
        if (TextUtils.isEmpty(name)) {
            return CommonGetHeaderBiddingToken.HB_TOKEN_VERSION;
        }
        try {
            strC = c((String) v7.r.f34166e.f34169c.a(yl.f15175qg));
        } catch (IllegalArgumentException e11) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15141og)).booleanValue()) {
                u7.k.C.f33314h.d("SdkIE", e11);
            }
        }
        if (TextUtils.isEmpty(strC)) {
            return "3";
        }
        try {
            for (Method method : this.f13247a.getClassLoader().loadClass(name).getDeclaredMethods()) {
                if (method.getName().matches(strC)) {
                    return UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
                }
            }
            return "0";
        } catch (ClassNotFoundException unused) {
            return "4";
        } catch (NoClassDefFoundError unused2) {
            return "6";
        } catch (SecurityException unused3) {
            return "7";
        } catch (PatternSyntaxException unused4) {
            return "5";
        }
    }
}
