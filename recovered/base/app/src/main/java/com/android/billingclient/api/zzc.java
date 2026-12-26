package com.android.billingclient.api;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5818c;

    public /* synthetic */ zzc(JSONObject jSONObject) {
        this.f5816a = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.f5817b = jSONObject.optString("productType");
        String strOptString = jSONObject.optString("offerToken");
        this.f5818c = true == strOptString.isEmpty() ? null : strOptString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzc)) {
            return false;
        }
        zzc zzcVar = (zzc) obj;
        return this.f5816a.equals(zzcVar.f5816a) && this.f5817b.equals(zzcVar.f5817b) && Objects.equals(this.f5818c, zzcVar.f5818c);
    }

    public final int hashCode() {
        return Objects.hash(this.f5816a, this.f5817b, this.f5818c);
    }

    public final String toString() {
        return l.c.n(a4.a.l("{id: ", this.f5816a, ", type: ", this.f5817b, ", offer token: "), this.f5818c, "}");
    }
}
