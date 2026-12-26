package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class on1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f11379a;

    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    public static String a(Context context) {
        String str = f11379a;
        if (str != null) {
            return str;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com"));
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        String str2 = resolveInfoResolveActivity != null ? resolveInfoResolveActivity.activityInfo.packageName : null;
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (packageManager.resolveService(intent2, 0) != null) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        if (arrayList.isEmpty()) {
            f11379a = null;
        } else if (arrayList.size() == 1) {
            f11379a = (String) arrayList.get(0);
        } else if (!TextUtils.isEmpty(str2)) {
            try {
                List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(intent, 64);
                if (listQueryIntentActivities2 != null && listQueryIntentActivities2.size() != 0) {
                    Iterator<ResolveInfo> it = listQueryIntentActivities2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ResolveInfo next = it.next();
                            IntentFilter intentFilter = next.filter;
                            if (intentFilter == null || intentFilter.countDataAuthorities() == 0 || intentFilter.countDataPaths() == 0 || next.activityInfo == null) {
                            }
                        } else if (arrayList.contains(str2)) {
                            f11379a = str2;
                        }
                        if (arrayList.contains("com.android.chrome")) {
                            f11379a = "com.android.chrome";
                        } else if (arrayList.contains("com.chrome.beta")) {
                            f11379a = "com.chrome.beta";
                        } else if (arrayList.contains("com.chrome.dev")) {
                            f11379a = "com.chrome.dev";
                        }
                    }
                } else if (arrayList.contains(str2)) {
                    f11379a = str2;
                } else if (arrayList.contains("com.android.chrome")) {
                    f11379a = "com.android.chrome";
                } else if (arrayList.contains("com.chrome.beta")) {
                    f11379a = "com.chrome.beta";
                } else if (arrayList.contains("com.chrome.dev")) {
                    f11379a = "com.chrome.dev";
                }
            } catch (RuntimeException unused) {
                Log.e("CustomTabsHelper", "Runtime exception while getting specialized handlers");
            }
        } else if (arrayList.contains("com.android.chrome")) {
            f11379a = "com.android.chrome";
        } else if (arrayList.contains("com.chrome.beta")) {
            f11379a = "com.chrome.beta";
        } else if (arrayList.contains("com.chrome.dev")) {
            f11379a = "com.chrome.dev";
        }
        return f11379a;
    }

    public static void b(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i4 * 8)));
        }
    }

    public static void c(gn1 gn1Var) throws GeneralSecurityException {
        int iOrdinal = gn1Var.ordinal();
        if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
            throw new GeneralSecurityException("Unsupported hash: ".concat(String.valueOf(gn1Var.name())));
        }
    }

    public static final void d(qo1 qo1Var, ArrayDeque arrayDeque) {
        if (!qo1Var.r()) {
            if (!(qo1Var instanceof iq1)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found ".concat(String.valueOf(qo1Var.getClass())));
            }
            iq1 iq1Var = (iq1) qo1Var;
            d(iq1Var.f9134d, arrayDeque);
            d(iq1Var.f9135e, arrayDeque);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(iq1.D, qo1Var.f());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iW = iq1.w(iBinarySearch + 1);
        if (arrayDeque.isEmpty() || ((qo1) arrayDeque.peek()).f() >= iW) {
            arrayDeque.push(qo1Var);
            return;
        }
        int iW2 = iq1.w(iBinarySearch);
        qo1 iq1Var2 = (qo1) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((qo1) arrayDeque.peek()).f() < iW2) {
            iq1Var2 = new iq1((qo1) arrayDeque.pop(), iq1Var2);
        }
        iq1 iq1Var3 = new iq1(iq1Var2, qo1Var);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(iq1.D, iq1Var3.f9133c);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((qo1) arrayDeque.peek()).f() >= iq1.w(iBinarySearch2 + 1)) {
                break;
            } else {
                iq1Var3 = new iq1((qo1) arrayDeque.pop(), iq1Var3);
            }
        }
        arrayDeque.push(iq1Var3);
    }

    public static void e(int i4) throws GeneralSecurityException {
        if (i4 < 2048) {
            throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size >= 2048-bit is supported", Integer.valueOf(i4)));
        }
        if (ne1.a() && i4 != 2048 && i4 != 3072) {
            throw new GeneralSecurityException(String.format("Modulus size is %d; only modulus size of 2048- or 3072-bit is supported in FIPS mode.", Integer.valueOf(i4)));
        }
    }

    public static void f(BigInteger bigInteger) throws GeneralSecurityException {
        if (!bigInteger.testBit(0)) {
            throw new GeneralSecurityException("Public exponent must be odd.");
        }
        if (bigInteger.compareTo(BigInteger.valueOf(65536L)) <= 0) {
            throw new GeneralSecurityException("Public exponent must be greater than 65536.");
        }
    }
}
