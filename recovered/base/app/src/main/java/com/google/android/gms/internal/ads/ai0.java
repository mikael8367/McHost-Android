package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ai0 implements vr0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f6237e = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ms0 f6239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qs0 f6240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y10 f6241d;

    public ai0(String str, qs0 qs0Var, ms0 ms0Var, y10 y10Var) {
        this.f6238a = str;
        this.f6240c = qs0Var;
        this.f6239b = ms0Var;
        this.f6241d = y10Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    @Override // com.google.android.gms.internal.ads.vr0
    public final Object zza(Object obj) throws ug0 {
        ug0 ug0Var;
        String str;
        JSONObject jSONObject;
        String strConcat;
        String str2;
        zh0 zh0Var = (zh0) obj;
        int iOptInt = zh0Var.f15677a.optInt("http_timeout_millis", 60000);
        rv rvVar = zh0Var.f15678b;
        int i4 = rvVar.f12532g;
        String str3 = rvVar.f12537m;
        String str4 = rvVar.f12528c;
        ms0 ms0Var = this.f6239b;
        qs0 qs0Var = this.f6240c;
        int i10 = 1;
        String strJoin = "";
        if (i4 != -2) {
            if (i4 == 1) {
                List list = rvVar.f12526a;
                if (list != null) {
                    strJoin = TextUtils.join(", ", list);
                    int i11 = z7.z.f37050b;
                    a8.m.c(strJoin);
                }
                ug0Var = new ug0(2, "Error building request URL: ".concat(String.valueOf(strJoin)));
            } else {
                ug0Var = new ug0(1);
            }
            ms0Var.b(ug0Var);
            ms0Var.a(false);
            qs0Var.a(ms0Var);
            throw ug0Var;
        }
        HashMap map = new HashMap();
        if (rvVar.f12530e) {
            String str5 = this.f6238a;
            if (TextUtils.isEmpty(str5)) {
                str = str3;
            } else if (((Boolean) v7.r.f34166e.f34169c.a(yl.I1)).booleanValue()) {
                if (TextUtils.isEmpty(str5)) {
                    strConcat = "";
                } else {
                    Matcher matcher = f6237e.matcher(str5);
                    strConcat = "";
                    while (matcher.find()) {
                        String strGroup = matcher.group(i10);
                        if (strGroup != null) {
                            Locale locale = Locale.ROOT;
                            str2 = str3;
                            if (strGroup.toLowerCase(locale).startsWith("id=") || strGroup.toLowerCase(locale).startsWith("ide=")) {
                                if (!TextUtils.isEmpty(strConcat)) {
                                    strConcat = strConcat.concat("; ");
                                }
                                strConcat = strConcat.concat(strGroup);
                            }
                        } else {
                            str2 = str3;
                        }
                        str3 = str2;
                        i10 = 1;
                    }
                }
                str = str3;
                if (!TextUtils.isEmpty(strConcat)) {
                    map.put("Cookie", strConcat);
                }
            } else {
                str = str3;
                map.put("Cookie", str5);
            }
        } else {
            str = str3;
        }
        if (rvVar.f12529d && (jSONObject = zh0Var.f15677a) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pii");
            if (jSONObjectOptJSONObject != null) {
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos", ""))) {
                    map.put("x-afma-drt-cookie", jSONObjectOptJSONObject.optString("doritos", ""));
                }
                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("doritos_v2", ""))) {
                    map.put("x-afma-drt-v2-cookie", jSONObjectOptJSONObject.optString("doritos_v2", ""));
                }
            } else {
                z7.z.k("DSID signal does not exist.");
            }
        }
        byte[] bArr = null;
        if (((Boolean) qm.f12097a.o()).booleanValue()) {
            y10 y10Var = this.f6241d;
            y10Var.a();
            ys1 ys1Var = y10Var.f14702c;
            String strEncodeToString = ys1Var != null ? Base64.encodeToString(ys1Var.b(), 10) : null;
            if (!TextUtils.isEmpty(strEncodeToString)) {
                map.put((String) v7.r.f34166e.f34169c.a(yl.f15267wa), strEncodeToString);
            }
        }
        byte[] bArr2 = new byte[0];
        if (!TextUtils.isEmpty(str4)) {
            byte[] bytes = str4.getBytes(StandardCharsets.UTF_8);
            if (rvVar.f12536l) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        gZIPOutputStream.write(bytes);
                        gZIPOutputStream.finish();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        gZIPOutputStream.close();
                        bArr = byteArray;
                    } catch (Throwable th2) {
                        try {
                            gZIPOutputStream.close();
                            throw th2;
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                            throw th2;
                        }
                    }
                } catch (IOException e10) {
                    z7.z.l("gzip compression failed, sending uncompressed.", e10);
                    u7.k.C.f33314h.d("PrepareRequestFunction.apply", e10);
                }
                if (bArr != null) {
                    map.put("Content-Encoding", "gzip");
                    bArr2 = bArr;
                } else {
                    bArr2 = bytes;
                }
            } else {
                bArr2 = bytes;
            }
        }
        String str6 = !TextUtils.isEmpty(str) ? str : "";
        ms0Var.a(true);
        qs0Var.a(ms0Var);
        return new xh0(rvVar.f12531f, iOptInt, map, bArr2, str6);
    }
}
