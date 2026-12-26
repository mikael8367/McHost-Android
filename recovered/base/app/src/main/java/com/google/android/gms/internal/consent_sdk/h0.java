package com.google.android.gms.internal.consent_sdk;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f15957a;

    public static p a(Context context, String str) {
        String strConcat;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("/", -1);
        int length = strArrSplit.length;
        if (length == 1) {
            String strValueOf = String.valueOf(context.getPackageName());
            str2 = strArrSplit[0];
            strConcat = strValueOf.concat("_preferences");
        } else {
            if (length != 2) {
                return null;
            }
            strConcat = strArrSplit[0];
            str2 = strArrSplit[1];
        }
        if (TextUtils.isEmpty(strConcat) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new p(strConcat, str2);
    }

    public static void b(int i4, int i10) {
        String strC;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strC = b0.c("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(l.c.e(i10, "negative size: "));
                }
                strC = b0.c("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static void c(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void d(int i4, int i10) {
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(f(i4, i10, "index"));
        }
    }

    public static void e(int i4, int i10, int i11) {
        String strF;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strF = f(i4, i11, "start index");
            } else {
                strF = (i10 < 0 || i10 > i11) ? f(i10, i11, "end index") : b0.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static String f(int i4, int i10, String str) {
        if (i4 < 0) {
            return b0.c("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return b0.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(l.c.e(i10, "negative size: "));
    }
}
