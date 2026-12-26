package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16037a;

    public n1(int i4, String str) {
        super(str);
        this.f16037a = i4;
    }

    public final ja.c a() {
        if (getCause() == null) {
            Log.w("UserMessagingPlatform", super.getMessage());
        } else {
            Log.w("UserMessagingPlatform", super.getMessage(), getCause());
        }
        return new ja.c(this.f16037a, super.getMessage());
    }

    public n1(int i4, String str, IOException iOException) {
        super(str, iOException);
        this.f16037a = i4;
    }
}
