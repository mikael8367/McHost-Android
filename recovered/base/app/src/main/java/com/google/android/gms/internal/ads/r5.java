package com.google.android.gms.internal.ads;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f12318a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f12319b = "media3.common";

    public static synchronized void a(String str) {
        if (f12318a.add(str)) {
            String str2 = f12319b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + str.length());
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(str);
            f12319b = sb2.toString();
        }
    }
}
