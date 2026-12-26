package com.android.billingclient.api;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class UnfetchedProduct {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5736e;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface StatusCode {
        public static final int INVALID_PRODUCT_ID_FORMAT = 2;
        public static final int NO_ELIGIBLE_OFFER = 4;
        public static final int PRODUCT_NOT_FOUND = 3;
        public static final int UNKNOWN = 0;
    }

    public UnfetchedProduct(String str) {
        this.f5732a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5733b = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        String strOptString = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
        this.f5734c = strOptString;
        this.f5735d = jSONObject.has("statusCode") ? jSONObject.optInt("statusCode") : 0;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f5736e = jSONObject.optString("serializedDocid");
    }

    public static UnfetchedProduct fromJson(String str) {
        return new UnfetchedProduct(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UnfetchedProduct) {
            return TextUtils.equals(this.f5732a, ((UnfetchedProduct) obj).f5732a);
        }
        return false;
    }

    public String getProductId() {
        return this.f5733b;
    }

    public String getProductType() {
        return this.f5734c;
    }

    public String getSerializedDocid() {
        return this.f5736e;
    }

    public int getStatusCode() {
        return this.f5735d;
    }

    public int hashCode() {
        return this.f5732a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UnfetchedProduct{productId='");
        sb2.append(this.f5733b);
        sb2.append("', productType='");
        sb2.append(this.f5734c);
        sb2.append("', statusCode=");
        return l.c.f(this.f5735d, "}", sb2);
    }
}
