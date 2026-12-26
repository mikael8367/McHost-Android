package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sa extends cf.t5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f17638h;

    public /* synthetic */ sa(int i4) {
        this.f17638h = i4;
    }

    @Override // cf.t5
    public com.google.android.gms.common.api.c c(Context context, Looper looper, v7.n nVar, Object obj, com.google.android.gms.common.api.j jVar, com.google.android.gms.common.api.k kVar) {
        switch (this.f17638h) {
            case 0:
                return new xa(context, looper, 51, nVar, jVar, kVar, 0);
            case 5:
                return new l9.h(context, looper, nVar, (o8.b) obj, (com.google.android.gms.common.api.internal.p) jVar, (com.google.android.gms.common.api.internal.p) kVar);
            case 6:
                return new r8.e(context, looper, nVar, (GoogleSignInOptions) obj, (com.google.android.gms.common.api.internal.p) jVar, (com.google.android.gms.common.api.internal.p) kVar);
            case 11:
                nVar.getClass();
                Integer num = (Integer) nVar.f34148f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new aa.a(context, looper, nVar, bundle, jVar, kVar);
            case 12:
                throw s.f0.k(obj);
            default:
                return super.c(context, looper, nVar, obj, jVar, kVar);
        }
    }

    @Override // cf.t5
    public com.google.android.gms.common.api.c d(Context context, Looper looper, v7.n nVar, Object obj, com.google.android.gms.common.api.internal.p pVar, com.google.android.gms.common.api.internal.p pVar2) {
        switch (this.f17638h) {
            case 1:
                com.google.android.gms.common.api.a apiOptions = (com.google.android.gms.common.api.a) obj;
                kotlin.jvm.internal.m.f(context, "context");
                kotlin.jvm.internal.m.f(looper, "looper");
                kotlin.jvm.internal.m.f(apiOptions, "apiOptions");
                return new i9.e(context, looper, 352, nVar, pVar, pVar2, 0);
            case 2:
                return new k9.b(context, looper, 300, nVar, pVar, pVar2, 0);
            case 3:
                return new l9.d(context, looper, nVar, pVar, pVar2);
            case 4:
                return new l9.j(context, looper, (p8.j) obj, nVar, pVar, pVar2);
            case 5:
            case 6:
            default:
                return super.d(context, looper, nVar, obj, pVar, pVar2);
            case 7:
                return new o9.b(context, looper, 457, nVar, pVar, pVar2, 0);
            case 8:
                com.google.android.gms.common.api.a apiOptions2 = (com.google.android.gms.common.api.a) obj;
                kotlin.jvm.internal.m.f(context, "context");
                kotlin.jvm.internal.m.f(looper, "looper");
                kotlin.jvm.internal.m.f(apiOptions2, "apiOptions");
                return new t8.f(context, looper, 381, nVar, pVar, pVar2, 0);
            case 9:
                return new y8.a(context, looper, 449, nVar, pVar, pVar2, 0);
            case 10:
                return new y8.e(context, looper, nVar, (w8.o) obj, pVar, pVar2);
        }
    }
}
