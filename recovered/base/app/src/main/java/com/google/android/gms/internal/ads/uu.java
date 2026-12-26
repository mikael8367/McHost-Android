package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f13678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f13684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f13685h;

    public uu(boolean z2, String str, boolean z8, boolean z10, String str2, int i4, String str3, String str4) {
        this.f13678a = z2;
        this.f13679b = str;
        this.f13680c = z8;
        this.f13681d = z10;
        this.f13682e = str2;
        this.f13683f = i4;
        this.f13684g = str3;
        Bundle bundleX = null;
        if (!TextUtils.isEmpty(str4)) {
            try {
                bundleX = kb.a2.x(new JSONObject(str4));
            } catch (JSONException e10) {
                u7.k.C.f33314h.d("PlayPrewarmOptions.parseHsdpExtraQueryParams", e10);
            }
        }
        this.f13685h = bundleX;
    }
}
