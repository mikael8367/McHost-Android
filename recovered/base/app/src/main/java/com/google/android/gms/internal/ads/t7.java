package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f13149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13151f;

    public /* synthetic */ t7(int i4, int i10, int i11, int i12, int i13, int i14) {
        this.f13146a = i4;
        this.f13147b = i10;
        this.f13148c = i11;
        this.f13149d = i12;
        this.f13150e = i13;
        this.f13151f = i14;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static t7 a(String str) {
        iz.l(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i4 = 0;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i4 >= length) {
                if (i11 == -1 || i12 == -1 || i14 == -1) {
                    return null;
                }
                return new t7(i10, i11, i12, i13, i14, length);
            }
            String strI = r41.i(strArrSplit[i4].trim());
            switch (strI.hashCode()) {
                case 100571:
                    if (strI.equals("end")) {
                        i12 = i4;
                    }
                    break;
                case 3556653:
                    if (strI.equals("text")) {
                        i14 = i4;
                    }
                    break;
                case 102749521:
                    if (strI.equals("layer")) {
                        i10 = i4;
                    }
                    break;
                case 109757538:
                    if (strI.equals("start")) {
                        i11 = i4;
                    }
                    break;
                case 109780401:
                    if (strI.equals("style")) {
                        i13 = i4;
                    }
                    break;
            }
            i4++;
        }
    }
}
