package com.unity3d.ads.core.configuration;

import android.content.Context;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidManifestStringPropertyReader {
    private final Context context;

    public AndroidManifestStringPropertyReader(Context context) {
        m.f(context, "context");
        this.context = context;
    }

    public final String getPropertyByName(String propertyName) {
        m.f(propertyName, "propertyName");
        try {
            return this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128).metaData.getString(propertyName);
        } catch (Exception unused) {
            return null;
        }
    }
}
