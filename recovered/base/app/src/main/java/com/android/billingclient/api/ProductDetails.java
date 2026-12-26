package com.android.billingclient.api;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ProductDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f5639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f5643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f5644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f5645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f5646i;
    public final ArrayList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f5647k;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class InstallmentPlanDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5649b;

        public InstallmentPlanDetails(JSONObject jSONObject) {
            this.f5648a = jSONObject.getInt("commitmentPaymentsCount");
            this.f5649b = jSONObject.optInt("subsequentCommitmentPaymentsCount");
        }

        public int getInstallmentPlanCommitmentPaymentsCount() {
            return this.f5648a;
        }

        public int getSubsequentInstallmentPlanCommitmentPaymentsCount() {
            return this.f5649b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class OneTimePurchaseOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5652c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5653d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f5654e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f5655f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ArrayList f5656g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Long f5657h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final DiscountDisplayInfo f5658i;
        public final ValidTimeWindow j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final LimitedQuantityInfo f5659k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f5660l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final PreorderDetails f5661m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final RentalDetails f5662n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final zzdt f5663o;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class DiscountDisplayInfo {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Integer f5664a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final DiscountAmount f5665b;

            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class DiscountAmount {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final String f5666a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final long f5667b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final String f5668c;

                public DiscountAmount(JSONObject jSONObject) {
                    this.f5666a = jSONObject.optString("formattedDiscountAmount");
                    this.f5667b = jSONObject.optLong("discountAmountMicros");
                    this.f5668c = jSONObject.optString("discountAmountCurrencyCode");
                }

                public String getDiscountAmountCurrencyCode() {
                    return this.f5668c;
                }

                public long getDiscountAmountMicros() {
                    return this.f5667b;
                }

                public String getFormattedDiscountAmount() {
                    return this.f5666a;
                }
            }

            public DiscountDisplayInfo(JSONObject jSONObject) {
                this.f5664a = jSONObject.has("percentageDiscount") ? Integer.valueOf(jSONObject.optInt("percentageDiscount")) : null;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountAmount");
                this.f5665b = jSONObjectOptJSONObject != null ? new DiscountAmount(jSONObjectOptJSONObject) : null;
            }

            public DiscountAmount getDiscountAmount() {
                return this.f5665b;
            }

            public Integer getPercentageDiscount() {
                return this.f5664a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class LimitedQuantityInfo {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f5669a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f5670b;

            public LimitedQuantityInfo(JSONObject jSONObject) {
                this.f5669a = jSONObject.getInt("maximumQuantity");
                this.f5670b = jSONObject.getInt("remainingQuantity");
            }

            public int getMaximumQuantity() {
                return this.f5669a;
            }

            public int getRemainingQuantity() {
                return this.f5670b;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class PreorderDetails {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final long f5671a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final long f5672b;

            public PreorderDetails(JSONObject jSONObject) {
                this.f5671a = jSONObject.getLong("preorderReleaseTimeMillis");
                this.f5672b = jSONObject.getLong("preorderPresaleEndTimeMillis");
            }

            public long getPreorderPresaleEndTimeMillis() {
                return this.f5672b;
            }

            public long getPreorderReleaseTimeMillis() {
                return this.f5671a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class RentalDetails {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f5673a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f5674b;

            public RentalDetails(JSONObject jSONObject) {
                this.f5673a = jSONObject.getString("rentalPeriod");
                String strOptString = jSONObject.optString("rentalExpirationPeriod");
                this.f5674b = true == strOptString.isEmpty() ? null : strOptString;
            }

            public String getRentalExpirationPeriod() {
                return this.f5674b;
            }

            public String getRentalPeriod() {
                return this.f5673a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class ValidTimeWindow {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Long f5675a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Long f5676b;

            public ValidTimeWindow(JSONObject jSONObject) {
                this.f5675a = jSONObject.has("startTimeMillis") ? Long.valueOf(jSONObject.optLong("startTimeMillis")) : null;
                this.f5676b = jSONObject.has("endTimeMillis") ? Long.valueOf(jSONObject.optLong("endTimeMillis")) : null;
            }

            public Long getEndTimeMillis() {
                return this.f5676b;
            }

            public Long getStartTimeMillis() {
                return this.f5675a;
            }
        }

        public OneTimePurchaseOfferDetails(JSONObject jSONObject) throws JSONException {
            this.f5650a = jSONObject.optString("formattedPrice");
            this.f5651b = jSONObject.optLong("priceAmountMicros");
            this.f5652c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            zzdt zzdtVar = null;
            this.f5653d = true == strOptString.isEmpty() ? null : strOptString;
            String strOptString2 = jSONObject.optString("offerId");
            this.f5654e = true == strOptString2.isEmpty() ? null : strOptString2;
            String strOptString3 = jSONObject.optString("purchaseOptionId");
            this.f5655f = true == strOptString3.isEmpty() ? null : strOptString3;
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f5656g = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    this.f5656g.add(jSONArrayOptJSONArray.getString(i4));
                }
            }
            this.f5657h = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f5658i = jSONObjectOptJSONObject == null ? null : new DiscountDisplayInfo(jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.j = jSONObjectOptJSONObject2 == null ? null : new ValidTimeWindow(jSONObjectOptJSONObject2);
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f5659k = jSONObjectOptJSONObject3 == null ? null : new LimitedQuantityInfo(jSONObjectOptJSONObject3);
            this.f5660l = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("preorderDetails");
            this.f5661m = jSONObjectOptJSONObject4 == null ? null : new PreorderDetails(jSONObjectOptJSONObject4);
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rentalDetails");
            this.f5662n = jSONObjectOptJSONObject5 == null ? null : new RentalDetails(jSONObjectOptJSONObject5);
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("autoPayDetails");
            if (jSONObjectOptJSONObject6 != null) {
                zzdtVar = new zzdt();
                jSONObjectOptJSONObject6.getString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
            }
            this.f5663o = zzdtVar;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            new PricingPhases(jSONArrayOptJSONArray2);
        }

        public DiscountDisplayInfo getDiscountDisplayInfo() {
            return this.f5658i;
        }

        public String getFormattedPrice() {
            return this.f5650a;
        }

        public Long getFullPriceMicros() {
            return this.f5657h;
        }

        public LimitedQuantityInfo getLimitedQuantityInfo() {
            return this.f5659k;
        }

        public String getOfferId() {
            return this.f5654e;
        }

        public List<String> getOfferTags() {
            return this.f5656g;
        }

        public String getOfferToken() {
            return this.f5653d;
        }

        public PreorderDetails getPreorderDetails() {
            return this.f5661m;
        }

        public long getPriceAmountMicros() {
            return this.f5651b;
        }

        public String getPriceCurrencyCode() {
            return this.f5652c;
        }

        public String getPurchaseOptionId() {
            return this.f5655f;
        }

        public RentalDetails getRentalDetails() {
            return this.f5662n;
        }

        public ValidTimeWindow getValidTimeWindow() {
            return this.j;
        }

        public final zzdt zza() {
            return this.f5663o;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class PricingPhase {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f5680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f5681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f5682f;

        public PricingPhase(JSONObject jSONObject) {
            this.f5680d = jSONObject.optString("billingPeriod");
            this.f5679c = jSONObject.optString("priceCurrencyCode");
            this.f5677a = jSONObject.optString("formattedPrice");
            this.f5678b = jSONObject.optLong("priceAmountMicros");
            this.f5682f = jSONObject.optInt("recurrenceMode");
            this.f5681e = jSONObject.optInt("billingCycleCount");
        }

        public int getBillingCycleCount() {
            return this.f5681e;
        }

        public String getBillingPeriod() {
            return this.f5680d;
        }

        public String getFormattedPrice() {
            return this.f5677a;
        }

        public long getPriceAmountMicros() {
            return this.f5678b;
        }

        public String getPriceCurrencyCode() {
            return this.f5679c;
        }

        public int getRecurrenceMode() {
            return this.f5682f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class PricingPhases {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f5683a;

        public PricingPhases(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new PricingPhase(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f5683a = arrayList;
        }

        public List<PricingPhase> getPricingPhaseList() {
            return this.f5683a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class SubscriptionOfferDetails {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final PricingPhases f5687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f5688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final InstallmentPlanDetails f5689f;

        public SubscriptionOfferDetails(JSONObject jSONObject) throws JSONException {
            this.f5684a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f5685b = true == strOptString.isEmpty() ? null : strOptString;
            this.f5686c = jSONObject.getString("offerIdToken");
            this.f5687d = new PricingPhases(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f5689f = jSONObjectOptJSONObject != null ? new InstallmentPlanDetails(jSONObjectOptJSONObject) : null;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString(MediationMetaData.KEY_NAME);
                jSONObjectOptJSONObject2.optString("description");
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    new PricingPhase(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i4));
                }
            }
            this.f5688e = arrayList;
        }

        public String getBasePlanId() {
            return this.f5684a;
        }

        public InstallmentPlanDetails getInstallmentPlanDetails() {
            return this.f5689f;
        }

        public String getOfferId() {
            return this.f5685b;
        }

        public List<String> getOfferTags() {
            return this.f5688e;
        }

        public String getOfferToken() {
            return this.f5686c;
        }

        public PricingPhases getPricingPhases() {
            return this.f5687d;
        }
    }

    public ProductDetails(String str) {
        this.f5638a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f5639b = jSONObject;
        String strOptString = jSONObject.optString(InAppPurchaseMetaData.KEY_PRODUCT_ID);
        this.f5640c = strOptString;
        String strOptString2 = jSONObject.optString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
        this.f5641d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f5642e = jSONObject.optString("title");
        this.f5643f = jSONObject.optString(MediationMetaData.KEY_NAME);
        this.f5644g = jSONObject.optString("description");
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f5645h = jSONObject.optString("skuDetailsToken");
        this.f5646i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray.length(); i4++) {
                arrayList.add(new SubscriptionOfferDetails(jSONArrayOptJSONArray.getJSONObject(i4)));
            }
            this.j = arrayList;
        } else {
            this.j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f5639b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f5639b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray2.length(); i10++) {
                arrayList2.add(new OneTimePurchaseOfferDetails(jSONArrayOptJSONArray2.getJSONObject(i10)));
            }
            this.f5647k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f5647k = null;
        } else {
            arrayList2.add(new OneTimePurchaseOfferDetails(jSONObjectOptJSONObject));
            this.f5647k = arrayList2;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ProductDetails) {
            return TextUtils.equals(this.f5638a, ((ProductDetails) obj).f5638a);
        }
        return false;
    }

    public String getDescription() {
        return this.f5644g;
    }

    public String getName() {
        return this.f5643f;
    }

    public OneTimePurchaseOfferDetails getOneTimePurchaseOfferDetails() {
        ArrayList arrayList = this.f5647k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (OneTimePurchaseOfferDetails) arrayList.get(0);
    }

    public List<OneTimePurchaseOfferDetails> getOneTimePurchaseOfferDetailsList() {
        return this.f5647k;
    }

    public String getProductId() {
        return this.f5640c;
    }

    public String getProductType() {
        return this.f5641d;
    }

    public List<SubscriptionOfferDetails> getSubscriptionOfferDetails() {
        return this.j;
    }

    public String getTitle() {
        return this.f5642e;
    }

    public int hashCode() {
        return this.f5638a.hashCode();
    }

    public String toString() {
        String string = this.f5639b.toString();
        String strValueOf = String.valueOf(this.j);
        StringBuilder sb2 = new StringBuilder("ProductDetails{jsonString='");
        a4.a.u(sb2, this.f5638a, "', parsedJson=", string, ", productId='");
        sb2.append(this.f5640c);
        sb2.append("', productType='");
        sb2.append(this.f5641d);
        sb2.append("', title='");
        sb2.append(this.f5642e);
        sb2.append("', productDetailsToken='");
        return f0.q(sb2, this.f5645h, "', subscriptionOfferDetails=", strValueOf, "}");
    }

    public final String zza() {
        return this.f5639b.optString(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);
    }
}
