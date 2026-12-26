package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qw1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final qw1 f12184c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fl0 f12186b;

    static {
        new qw1("");
        f12184c = new qw1("preload");
    }

    public qw1(String str) {
        fl0 fl0Var;
        this.f12185a = str;
        if (Build.VERSION.SDK_INT >= 31) {
            fl0Var = new fl0(20);
            fl0Var.f8039b = LogSessionId.LOG_SESSION_ID_NONE;
        } else {
            fl0Var = null;
        }
        this.f12186b = fl0Var;
    }
}
