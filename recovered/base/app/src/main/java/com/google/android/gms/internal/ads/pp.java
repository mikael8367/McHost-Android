package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pp implements y41 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f11730b;

    public /* synthetic */ pp(String str, int i4) {
        this.f11729a = i4;
        this.f11730b = str;
    }

    @Override // com.google.android.gms.internal.ads.y41
    public final Object apply(Object obj) {
        int i4 = this.f11729a;
        String strReplace = this.f11730b;
        switch (i4) {
            case 0:
                String str = (String) obj;
                np npVar = sp.f12872a;
                if (str == null) {
                    return strReplace;
                }
                if (((Boolean) bn.f6609f.o()).booleanValue()) {
                    String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                    String host = Uri.parse(strReplace).getHost();
                    for (int i10 = 0; i10 < 3; i10++) {
                        if (!host.endsWith(strArr[i10])) {
                        }
                    }
                    return strReplace;
                }
                String str2 = (String) bn.f6604a.o();
                String str3 = (String) bn.f6605b.o();
                if (!TextUtils.isEmpty(str2)) {
                    strReplace = strReplace.replace(str2, str);
                }
                if (TextUtils.isEmpty(str3)) {
                    return strReplace;
                }
                Uri uri = Uri.parse(strReplace);
                return TextUtils.isEmpty(uri.getQueryParameter(str3)) ? uri.buildUpon().appendQueryParameter(str3, str).toString() : strReplace;
            case 1:
                Throwable th2 = (Throwable) obj;
                np npVar2 = sp.f12872a;
                if (((Boolean) bn.f6612i.o()).booleanValue()) {
                    u7.k.C.f33314h.d("prepareClickUrl.attestation2", th2);
                }
                return strReplace;
            case 2:
                return new sc0(strReplace, (vn) obj);
            default:
                Throwable th3 = (Throwable) obj;
                on0 on0Var = bo0.j;
                int i11 = z7.z.f37050b;
                a8.m.c("Error calling adapter: ".concat(String.valueOf(strReplace)));
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14958df)).booleanValue()) {
                    u7.k.C.f33314h.e("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(strReplace)), th3);
                    return null;
                }
                u7.k.C.f33314h.d("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(strReplace)), th3);
                return null;
        }
    }
}
