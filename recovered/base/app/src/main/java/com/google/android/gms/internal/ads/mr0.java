package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mr0 implements lr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f10685a;

    public mr0(v7.b3 b3Var, String str, int i4, String str2, v7.h3 h3Var) {
        HashSet hashSet = new HashSet(Arrays.asList(str2.split(",")));
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        arrayList.add(str);
        if (hashSet.contains("networkType")) {
            arrayList.add(Integer.valueOf(i4));
        }
        if (hashSet.contains("birthday")) {
            arrayList.add(Long.valueOf(b3Var.f34025b));
        }
        if (hashSet.contains(HandleInvocationsFromAdViewer.KEY_EXTRAS)) {
            arrayList.add(a(b3Var.f34026c));
        } else if (hashSet.contains("npa")) {
            arrayList.add(b3Var.f34026c.getString("npa"));
        }
        if (hashSet.contains("gender")) {
            arrayList.add(Integer.valueOf(b3Var.f34027d));
        }
        if (hashSet.contains("keywords")) {
            List list = b3Var.f34028e;
            if (list != null) {
                arrayList.add(list.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("isTestDevice")) {
            arrayList.add(Boolean.valueOf(b3Var.f34029f));
        }
        if (hashSet.contains("tagForChildDirectedTreatment")) {
            arrayList.add(Integer.valueOf(b3Var.C));
        }
        if (hashSet.contains("manualImpressionsEnabled")) {
            arrayList.add(Boolean.valueOf(b3Var.D));
        }
        if (hashSet.contains("publisherProvidedId")) {
            arrayList.add(b3Var.E);
        }
        if (hashSet.contains("location")) {
            Location location = b3Var.G;
            if (location != null) {
                arrayList.add(location.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("contentUrl")) {
            arrayList.add(b3Var.H);
        }
        if (hashSet.contains("networkExtras")) {
            arrayList.add(a(b3Var.I));
        }
        if (hashSet.contains("customTargeting")) {
            arrayList.add(a(b3Var.J));
        }
        if (hashSet.contains("categoryExclusions")) {
            List list2 = b3Var.K;
            if (list2 != null) {
                arrayList.add(list2.toString());
            } else {
                arrayList.add(null);
            }
        }
        if (hashSet.contains("requestAgent")) {
            arrayList.add(b3Var.L);
        }
        if (hashSet.contains("requestPackage")) {
            arrayList.add(b3Var.M);
        }
        if (hashSet.contains("isDesignedForFamilies")) {
            arrayList.add(Boolean.valueOf(b3Var.N));
        }
        if (hashSet.contains("tagForUnderAgeOfConsent")) {
            arrayList.add(Integer.valueOf(b3Var.P));
        }
        if (hashSet.contains("maxAdContentRating")) {
            arrayList.add(b3Var.Q);
        }
        if (hashSet.contains("orientation")) {
            if (h3Var != null) {
                arrayList.add(Integer.valueOf(h3Var.f34107a));
            } else {
                arrayList.add(null);
            }
        }
        this.f10685a = arrayList.toArray();
    }

    public static String a(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        while (it.hasNext()) {
            Object obj = bundle.get((String) it.next());
            if (obj == null) {
                strA = "null";
            } else {
                strA = obj instanceof Bundle ? a((Bundle) obj) : obj.toString();
            }
            sb2.append(strA);
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mr0) {
            return Arrays.equals(this.f10685a, ((mr0) obj).f10685a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f10685a);
    }

    public final String toString() {
        Object[] objArr = this.f10685a;
        int iHashCode = Arrays.hashCode(objArr);
        String string = Arrays.toString(objArr);
        StringBuilder sb2 = new StringBuilder(String.valueOf(iHashCode).length() + 10 + String.valueOf(string).length() + 1);
        sb2.append("[PoolKey#");
        sb2.append(iHashCode);
        sb2.append(" ");
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
