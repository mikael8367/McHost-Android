package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dq implements eq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7358a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final my f7359b;

    public dq(qp qpVar, my myVar) {
        this.f7359b = myVar;
        Objects.requireNonNull(qpVar);
    }

    @Override // com.google.android.gms.internal.ads.eq
    public final void a(JSONObject jSONObject) {
        switch (this.f7358a) {
            case 0:
                this.f7359b.b(jSONObject);
                break;
            default:
                my myVar = this.f7359b;
                try {
                    myVar.b(jSONObject);
                } catch (IllegalStateException unused) {
                    return;
                } catch (JSONException e10) {
                    myVar.c(e10);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.eq
    public final void zzb(String str) {
        switch (this.f7358a) {
            case 0:
                this.f7359b.c(new ur(str, 0));
                break;
            default:
                my myVar = this.f7359b;
                try {
                    if (str == null) {
                        myVar.c(new ur(0));
                    } else {
                        myVar.c(new ur(str, 0));
                    }
                } catch (IllegalStateException unused) {
                    return;
                }
                break;
        }
    }

    public dq(fs fsVar, my myVar) {
        this.f7359b = myVar;
    }
}
