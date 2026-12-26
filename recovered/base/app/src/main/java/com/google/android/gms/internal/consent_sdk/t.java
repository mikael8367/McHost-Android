package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;
import android.webkit.WebView;
import com.google.android.gms.internal.ads.c10;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends WebView {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f16084d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f16085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c10 f16086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16087c;

    public t(u uVar, Handler handler, c10 c10Var) {
        super(uVar);
        this.f16087c = false;
        this.f16085a = handler;
        this.f16086b = c10Var;
    }

    public final void a(String str, String str2) {
        this.f16085a.post(new n(1, this, str + "(" + str2 + ");"));
    }
}
