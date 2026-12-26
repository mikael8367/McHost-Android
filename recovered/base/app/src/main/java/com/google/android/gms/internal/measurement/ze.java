package com.google.android.gms.internal.measurement;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f17874a = Pattern.compile("(\\w+).*");

    public static String a(la.s sVar) {
        if (sVar.isEmpty()) {
            return null;
        }
        ea.r rVar = new ea.r("+", 2);
        la.d dVarListIterator = sVar.listIterator(0);
        StringBuilder sb2 = new StringBuilder();
        rVar.a(sb2, dVarListIterator);
        return "transform=".concat(String.valueOf(sb2.toString()));
    }
}
