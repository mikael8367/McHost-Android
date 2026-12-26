package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class cm implements f90 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6918b;

    public /* synthetic */ cm(String str, String str2, boolean z2) {
        this.f6917a = str;
        this.f6918b = str2;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        ((k90) obj).zzc(this.f6917a, this.f6918b);
    }

    public cm(String str, String str2) {
        if (str2 == null) {
            throw new NullPointerException("Suffix must be provided.");
        }
        this.f6917a = str;
        this.f6918b = str2;
    }

    public cm(com.google.android.gms.internal.p000firebaseauthapi.j7 j7Var) {
        Context context = (Context) j7Var.f16542b;
        int iE = hb.f.e(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (iE != 0) {
            this.f6917a = "Unity";
            String string = context.getResources().getString(iE);
            this.f6918b = string;
            String strH = l.c.h("Unity Editor version is: ", string);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strH, null);
                return;
            }
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.f6917a = "Flutter";
                this.f6918b = null;
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Development platform is: Flutter", null);
                    return;
                }
                return;
            } catch (IOException unused) {
            }
        }
        this.f6917a = null;
        this.f6918b = null;
    }
}
