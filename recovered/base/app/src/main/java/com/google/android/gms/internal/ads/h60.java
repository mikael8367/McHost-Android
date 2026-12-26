package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.Spanned;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class h60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f8574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f8575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f8576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f8577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f8578e;

    static {
        String str = zr0.f15760a;
        f8574a = Integer.toString(0, 36);
        f8575b = Integer.toString(1, 36);
        f8576c = Integer.toString(2, 36);
        f8577d = Integer.toString(3, 36);
        f8578e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i4, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f8574a, spanned.getSpanStart(obj));
        bundle2.putInt(f8575b, spanned.getSpanEnd(obj));
        bundle2.putInt(f8576c, spanned.getSpanFlags(obj));
        bundle2.putInt(f8577d, i4);
        if (bundle != null) {
            bundle2.putBundle(f8578e, bundle);
        }
        return bundle2;
    }
}
