package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f12040c = {"/aclk", "/pcs/click", "/dbm/clk"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f12041a = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final of f12042b;

    public qf(of ofVar) {
        this.f12042b = ofVar;
    }

    public static Uri d(Uri uri, String str) throws rf {
        try {
            if (uri == null) {
                throw null;
            }
            int i4 = 0;
            try {
                if (uri.getHost().equals("ad.doubleclick.net") && uri.getPath().contains(";")) {
                    if (uri.toString().contains("dc_ms=")) {
                        throw new rf("Parameter already exists: dc_ms");
                    }
                    String string = uri.toString();
                    int iIndexOf = string.indexOf(35);
                    String strSubstring = iIndexOf == -1 ? string : string.substring(0, iIndexOf);
                    String strSubstring2 = iIndexOf == -1 ? "" : string.substring(iIndexOf);
                    String[] strArrSplit = strSubstring.split(";", -1);
                    int i10 = 1;
                    if (strArrSplit.length <= 1) {
                        StringBuilder sb2 = new StringBuilder(strSubstring.length() + 7 + String.valueOf(str).length() + 1 + String.valueOf(strSubstring2).length());
                        sb2.append(strSubstring);
                        sb2.append(";dc_ms=");
                        sb2.append(str);
                        sb2.append(";");
                        sb2.append(strSubstring2);
                        return Uri.parse(sb2.toString());
                    }
                    int i11 = 1;
                    while (true) {
                        if (i11 >= strArrSplit.length) {
                            i11 = -1;
                            break;
                        }
                        if (strArrSplit[i11].startsWith("adurl=") || strArrSplit[i11].equals("adurl")) {
                            break;
                            break;
                        }
                        i11++;
                    }
                    StringBuilder sb3 = new StringBuilder(strArrSplit[0]);
                    if (i11 != -1) {
                        while (i10 < strArrSplit.length) {
                            sb3.append(";");
                            if (i10 == i11) {
                                sb3.append("dc_ms");
                                sb3.append("=");
                                sb3.append(str);
                                sb3.append(";");
                            }
                            sb3.append(strArrSplit[i10]);
                            i10++;
                        }
                    } else {
                        while (i10 < strArrSplit.length) {
                            sb3.append(";");
                            sb3.append(strArrSplit[i10]);
                            i10++;
                        }
                        sb3.append(";");
                        sb3.append("dc_ms");
                        sb3.append("=");
                        sb3.append(str);
                        sb3.append(";");
                    }
                    sb3.append(strSubstring2);
                    return Uri.parse(sb3.toString());
                }
            } catch (NullPointerException unused) {
            }
            if (uri.getQueryParameter("ms") != null) {
                throw new rf("Query parameter already exists: ms");
            }
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null && !encodedQuery.isEmpty()) {
                String[] strArrSplit2 = encodedQuery.split("&", -1);
                int i12 = 0;
                while (true) {
                    if (i12 >= strArrSplit2.length) {
                        i12 = -1;
                        break;
                    }
                    if (strArrSplit2[i12].startsWith("adurl=") || strArrSplit2[i12].equals("adurl")) {
                        break;
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    return uri.buildUpon().appendQueryParameter("ms", str).build();
                }
                StringBuilder sb4 = new StringBuilder();
                while (true) {
                    int length = strArrSplit2.length;
                    if (i4 >= length) {
                        return uri.buildUpon().encodedQuery(sb4.toString()).build();
                    }
                    if (i4 == i12) {
                        sb4.append("ms");
                        sb4.append("=");
                        sb4.append(str);
                        sb4.append("&");
                    }
                    sb4.append(strArrSplit2[i4]);
                    if (i4 < length - 1) {
                        sb4.append("&");
                    }
                    i4++;
                }
            }
            return uri.buildUpon().appendQueryParameter("ms", str).build();
        } catch (UnsupportedOperationException unused2) {
            throw new rf("Provided Uri is not in a valid state");
        }
    }

    public final boolean a(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            String[] strArr = this.f12041a;
            for (int i4 = 0; i4 < 3; i4++) {
                if (host.endsWith(strArr[i4])) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    public final Uri b(Uri uri, Context context, View view, Activity activity) throws rf {
        try {
            return d(uri, this.f12042b.c(context, uri.getQueryParameter("ai"), view, activity));
        } catch (UnsupportedOperationException unused) {
            throw new rf("Provided Uri is not in a valid state");
        }
    }

    public final boolean c(Uri uri) {
        if (a(uri)) {
            for (int i4 = 0; i4 < 3; i4++) {
                if (uri.getPath().endsWith(f12040c[i4])) {
                    return true;
                }
            }
        }
        return false;
    }
}
