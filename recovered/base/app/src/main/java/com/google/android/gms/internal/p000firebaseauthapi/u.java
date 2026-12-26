package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bc.b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.j0;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final j0 f16851o = new j0("FirebaseAuth", new String[]{"GetAuthDomainTaskResponseHandler"});

    Uri.Builder a(Intent intent, String str, String str2);

    void b(Status status);

    HttpURLConnection c(URL url);

    void d(Uri uri, String str, b bVar);

    Context zza();

    String zza(String str);
}
