package com.android.billingclient.api;

import android.text.TextUtils;
import com.google.android.gms.internal.play_billing.t;
import com.google.android.gms.internal.play_billing.v;
import com.google.android.gms.internal.play_billing.z;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class BillingFlowParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SubscriptionUpdateParams f5555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f5556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f5557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public DeveloperBillingOptionParams f5559h;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ArrayList f5562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList f5563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f5564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SubscriptionUpdateParams.Builder f5565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public DeveloperBillingOptionParams f5566g;

        public BillingFlowParams build() {
            v vVarJ;
            ArrayList arrayList = this.f5563d;
            boolean z2 = true;
            boolean z8 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            ArrayList arrayList2 = this.f5562c;
            boolean z10 = (arrayList2 == null || arrayList2.isEmpty()) ? false : true;
            if (!z8 && !z10) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z8 && z10) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            if (!z8) {
                ArrayList arrayList3 = this.f5562c;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList3.get(i4);
                        i4++;
                        if (((ProductDetailsParams) obj) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f5563d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f5563d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f5563d.get(0);
                    String type = skuDetails.getType();
                    ArrayList arrayList4 = this.f5563d;
                    int size2 = arrayList4.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList4.get(i10);
                        if (!type.equals("play_pass_subs") && !skuDetails2.getType().equals("play_pass_subs") && !type.equals(skuDetails2.getType())) {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String strZzd = skuDetails.zzd();
                    ArrayList arrayList5 = this.f5563d;
                    int size3 = arrayList5.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList5.get(i11);
                        if (!type.equals("play_pass_subs") && !skuDetails3.getType().equals("play_pass_subs") && !strZzd.equals(skuDetails3.zzd())) {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
            }
            BillingFlowParams billingFlowParams = new BillingFlowParams();
            if ((!z8 || ((SkuDetails) this.f5563d.get(0)).zzd().isEmpty()) && (!z10 || ((ProductDetailsParams) this.f5562c.get(0)).zza().zza().isEmpty())) {
                z2 = false;
            }
            billingFlowParams.f5552a = z2;
            billingFlowParams.f5553b = this.f5560a;
            billingFlowParams.f5554c = this.f5561b;
            billingFlowParams.f5555d = this.f5565f.build();
            ArrayList arrayList6 = this.f5563d;
            billingFlowParams.f5557f = arrayList6 != null ? new ArrayList(arrayList6) : new ArrayList();
            billingFlowParams.f5558g = this.f5564e;
            ArrayList arrayList7 = this.f5562c;
            if (arrayList7 != null) {
                vVarJ = v.j(arrayList7);
            } else {
                t tVar = v.f18118b;
                vVarJ = z.f18156e;
            }
            billingFlowParams.f5556e = vVarJ;
            billingFlowParams.f5559h = this.f5566g;
            return billingFlowParams;
        }

        public Builder enableDeveloperBillingOption(DeveloperBillingOptionParams developerBillingOptionParams) {
            this.f5566g = developerBillingOptionParams;
            return this;
        }

        public Builder setIsOfferPersonalized(boolean z2) {
            this.f5564e = z2;
            return this;
        }

        public Builder setObfuscatedAccountId(String str) {
            this.f5560a = str;
            return this;
        }

        public Builder setObfuscatedProfileId(String str) {
            this.f5561b = str;
            return this;
        }

        public Builder setProductDetailsParamsList(List<ProductDetailsParams> list) {
            this.f5562c = new ArrayList(list);
            return this;
        }

        @Deprecated
        public Builder setSkuDetails(SkuDetails skuDetails) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(skuDetails);
            this.f5563d = arrayList;
            return this;
        }

        public Builder setSubscriptionUpdateParams(SubscriptionUpdateParams subscriptionUpdateParams) {
            SubscriptionUpdateParams.Builder builderNewBuilder = SubscriptionUpdateParams.newBuilder();
            builderNewBuilder.zzb(subscriptionUpdateParams.f5577a);
            builderNewBuilder.setSubscriptionReplacementMode(subscriptionUpdateParams.f5579c);
            builderNewBuilder.setOriginalExternalTransactionId(subscriptionUpdateParams.f5578b);
            this.f5565f = builderNewBuilder;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class ProductDetailsParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SubscriptionProductReplacementParams f5567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ProductDetails f5568b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f5569c;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public SubscriptionProductReplacementParams f5570a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public ProductDetails f5571b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public String f5572c;

            public ProductDetailsParams build() {
                if (this.f5571b != null) {
                    return new ProductDetailsParams(this);
                }
                throw new NullPointerException("ProductDetails is required for constructing ProductDetailsParams.");
            }

            public Builder setOfferToken(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f5572c = str;
                return this;
            }

            public Builder setProductDetails(ProductDetails productDetails) {
                this.f5571b = productDetails;
                if (productDetails.getOneTimePurchaseOfferDetails() != null) {
                    productDetails.getOneTimePurchaseOfferDetails().getClass();
                    ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                    if (oneTimePurchaseOfferDetails.getOfferToken() != null) {
                        this.f5572c = oneTimePurchaseOfferDetails.getOfferToken();
                    }
                }
                return this;
            }

            public Builder setSubscriptionProductReplacementParams(SubscriptionProductReplacementParams subscriptionProductReplacementParams) {
                this.f5570a = subscriptionProductReplacementParams;
                return this;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static class SubscriptionProductReplacementParams {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f5573a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f5574b;

            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static class Builder {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public String f5575a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f5576b;

                public SubscriptionProductReplacementParams build() {
                    SubscriptionProductReplacementParams subscriptionProductReplacementParams = new SubscriptionProductReplacementParams();
                    subscriptionProductReplacementParams.f5573a = this.f5575a;
                    subscriptionProductReplacementParams.f5574b = this.f5576b;
                    return subscriptionProductReplacementParams;
                }

                public Builder setOldProductId(String str) {
                    this.f5575a = str;
                    return this;
                }

                public Builder setReplacementMode(int i4) {
                    this.f5576b = i4;
                    return this;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            @Retention(RetentionPolicy.SOURCE)
            public @interface ReplacementMode {
                public static final int CHARGE_FULL_PRICE = 4;
                public static final int CHARGE_PRORATED_PRICE = 2;
                public static final int DEFERRED = 5;
                public static final int KEEP_EXISTING = 6;
                public static final int UNKNOWN_REPLACEMENT_MODE = 0;
                public static final int WITHOUT_PRORATION = 3;
                public static final int WITH_TIME_PRORATION = 1;
            }

            public static Builder newBuilder() {
                Builder builder = new Builder();
                builder.f5576b = 0;
                return builder;
            }

            public String getOldProductId() {
                return this.f5573a;
            }

            public int getReplacementMode() {
                return this.f5574b;
            }
        }

        public /* synthetic */ ProductDetailsParams(Builder builder) {
            this.f5568b = builder.f5571b;
            this.f5569c = builder.f5572c;
            this.f5567a = builder.f5570a;
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public SubscriptionProductReplacementParams getSubscriptionProductReplacementParams() {
            return this.f5567a;
        }

        public final ProductDetails zza() {
            return this.f5568b;
        }

        public final String zzb() {
            return this.f5569c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class SubscriptionUpdateParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5579c;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f5580a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f5581b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f5582c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f5583d;

            public SubscriptionUpdateParams build() {
                boolean z2 = true;
                if (TextUtils.isEmpty(this.f5580a) && TextUtils.isEmpty(null)) {
                    z2 = false;
                }
                boolean zIsEmpty = TextUtils.isEmpty(this.f5581b);
                if (z2 && !zIsEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f5582c && !z2 && zIsEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                SubscriptionUpdateParams subscriptionUpdateParams = new SubscriptionUpdateParams();
                subscriptionUpdateParams.f5577a = this.f5580a;
                subscriptionUpdateParams.f5579c = this.f5583d;
                subscriptionUpdateParams.f5578b = this.f5581b;
                return subscriptionUpdateParams;
            }

            public Builder setOldPurchaseToken(String str) {
                this.f5580a = str;
                return this;
            }

            public Builder setOriginalExternalTransactionId(String str) {
                this.f5581b = str;
                return this;
            }

            @Deprecated
            public Builder setSubscriptionReplacementMode(int i4) {
                this.f5583d = i4;
                return this;
            }

            @Deprecated
            public final Builder zzb(String str) {
                this.f5580a = str;
                return this;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
            public static final int CHARGE_FULL_PRICE = 5;
            public static final int CHARGE_PRORATED_PRICE = 2;
            public static final int DEFERRED = 6;
            public static final int UNKNOWN_REPLACEMENT_MODE = 0;
            public static final int WITHOUT_PRORATION = 3;
            public static final int WITH_TIME_PRORATION = 1;
        }

        public static Builder newBuilder() {
            Builder builder = new Builder();
            builder.f5583d = 0;
            return builder;
        }
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        SubscriptionUpdateParams.Builder builderNewBuilder = SubscriptionUpdateParams.newBuilder();
        builderNewBuilder.f5582c = true;
        builder.f5565f = builderNewBuilder;
        return builder;
    }

    public DeveloperBillingOptionParams getDeveloperBillingOptionParams() {
        return this.f5559h;
    }

    public int zza() {
        return 0;
    }

    public final int zzb() {
        return this.f5555d.f5579c;
    }

    public long zzc() {
        return 0L;
    }

    public final String zze() {
        return this.f5553b;
    }

    public final String zzf() {
        return this.f5554c;
    }

    public String zzg() {
        return null;
    }

    public final String zzh() {
        return this.f5555d.f5577a;
    }

    public final String zzi() {
        return this.f5555d.f5578b;
    }

    public final ArrayList zzj() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f5557f);
        return arrayList;
    }

    public final List zzk() {
        return this.f5556e;
    }

    public final boolean zzt() {
        return this.f5558g;
    }
}
