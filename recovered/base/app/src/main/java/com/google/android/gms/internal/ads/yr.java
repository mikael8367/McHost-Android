package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yr implements eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final or f15364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final my f15365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zr f15366c;

    public yr(zr zrVar, or orVar, my myVar) {
        Objects.requireNonNull(zrVar);
        this.f15366c = zrVar;
        this.f15364a = orVar;
        this.f15365b = myVar;
    }

    @Override // com.google.android.gms.internal.ads.eq
    public final void a(JSONObject jSONObject) {
        or orVar = this.f15364a;
        my myVar = this.f15365b;
        try {
            try {
                myVar.b(((vr) this.f15366c.f15757c).a(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e10) {
                myVar.c(e10);
            }
        } finally {
            orVar.s();
        }
    }

    @Override // com.google.android.gms.internal.ads.eq
    public final void zzb(String str) {
        or orVar = this.f15364a;
        my myVar = this.f15365b;
        try {
            if (str == null) {
                myVar.c(new ur(0));
            } else {
                myVar.c(new ur(str, 0));
            }
        } catch (IllegalStateException unused) {
        } finally {
            orVar.s();
        }
    }
}
