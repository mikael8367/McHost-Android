package com.android.billingclient.api;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SkuDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f5727b;

    public SkuDetails(String str) {
        this.f5726a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5727b = jSONObject;
        if (TextUtils.isEmpty(jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID))) {
            throw new IllegalArgumentException("SKU cannot be empty.");
        }
        if (TextUtils.isEmpty(jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE))) {
            throw new IllegalArgumentException("SkuType cannot be empty.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SkuDetails) {
            return TextUtils.equals(this.f5726a, ((SkuDetails) obj).f5726a);
        }
        return false;
    }

    public String getDescription() {
        return this.f5727b.optString("description");
    }

    public String getFreeTrialPeriod() {
        return this.f5727b.optString("freeTrialPeriod");
    }

    public String getIconUrl() {
        return this.f5727b.optString("iconUrl");
    }

    public String getIntroductoryPrice() {
        return this.f5727b.optString("introductoryPrice");
    }

    public long getIntroductoryPriceAmountMicros() {
        return this.f5727b.optLong("introductoryPriceAmountMicros");
    }

    public int getIntroductoryPriceCycles() {
        return this.f5727b.optInt("introductoryPriceCycles");
    }

    public String getIntroductoryPricePeriod() {
        return this.f5727b.optString("introductoryPricePeriod");
    }

    public String getOriginalJson() {
        return this.f5726a;
    }

    public String getOriginalPrice() {
        JSONObject jSONObject = this.f5727b;
        return jSONObject.has("original_price") ? jSONObject.optString("original_price") : getPrice();
    }

    public long getOriginalPriceAmountMicros() {
        JSONObject jSONObject = this.f5727b;
        return jSONObject.has("original_price_micros") ? jSONObject.optLong("original_price_micros") : getPriceAmountMicros();
    }

    public String getPrice() {
        return this.f5727b.optString(InAppPurchaseMetaData.KEY_PRICE);
    }

    public long getPriceAmountMicros() {
        return this.f5727b.optLong("price_amount_micros");
    }

    public String getPriceCurrencyCode() {
        return this.f5727b.optString("price_currency_code");
    }

    public String getSku() {
        return this.f5727b.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
    }

    public String getSubscriptionPeriod() {
        return this.f5727b.optString("subscriptionPeriod");
    }

    public String getTitle() {
        return this.f5727b.optString("title");
    }

    public String getType() {
        return this.f5727b.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
    }

    public int hashCode() {
        return this.f5726a.hashCode();
    }

    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f5726a));
    }

    public int zza() {
        return this.f5727b.optInt("offer_type");
    }

    public String zzb() {
        return this.f5727b.optString("offer_id");
    }

    public String zzc() {
        JSONObject jSONObject = this.f5727b;
        String strOptString = jSONObject.optString("offerIdToken");
        return strOptString.isEmpty() ? jSONObject.optString("offer_id_token") : strOptString;
    }

    public final String zzd() {
        return this.f5727b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }

    public String zze() {
        return this.f5727b.optString("serializedDocid");
    }
}
