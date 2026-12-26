package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.play_billing.x;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class BillingClient {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface BillingProgram {
        public static final int EXTERNAL_CONTENT_LINK = 1;
        public static final int EXTERNAL_OFFER = 3;
        public static final int EXTERNAL_PAYMENTS = 4;
        public static final int UNSPECIFIED_BILLING_PROGRAM = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface BillingResponseCode {
        public static final int BILLING_UNAVAILABLE = 3;
        public static final int DEVELOPER_ERROR = 5;
        public static final int ERROR = 6;
        public static final int FEATURE_NOT_SUPPORTED = -2;
        public static final int ITEM_ALREADY_OWNED = 7;
        public static final int ITEM_NOT_OWNED = 8;
        public static final int ITEM_UNAVAILABLE = 4;
        public static final int NETWORK_ERROR = 12;
        public static final int OK = 0;
        public static final int SERVICE_DISCONNECTED = -1;

        @Deprecated
        public static final int SERVICE_TIMEOUT = -3;
        public static final int SERVICE_UNAVAILABLE = 2;
        public static final int USER_CANCELED = 1;
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ConnectionState {
        public static final int CLOSED = 3;
        public static final int CONNECTED = 2;
        public static final int CONNECTING = 1;
        public static final int DISCONNECTED = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface FeatureType {
        public static final String ALTERNATIVE_BILLING_ONLY = "jjj";
        public static final String BILLING_CONFIG = "ggg";
        public static final String EXTERNAL_OFFER = "kkk";
        public static final String INCLUDE_SUSPENDED_SUBSCRIPTIONS = "nnn";
        public static final String IN_APP_MESSAGING = "bbb";
        public static final String PRICE_CHANGE_CONFIRMATION = "priceChangeConfirmation";
        public static final String PRODUCT_DETAILS = "fff";
        public static final String SUBSCRIPTIONS = "subscriptions";
        public static final String SUBSCRIPTIONS_UPDATE = "subscriptionsUpdate";
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OnPurchasesUpdatedSubResponseCode {
        public static final int NO_APPLICABLE_SUB_RESPONSE_CODE = 0;
        public static final int PAYMENT_DECLINED_DUE_TO_INSUFFICIENT_FUNDS = 1;
        public static final int USER_INELIGIBLE = 2;
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ProductType {
        public static final String INAPP = "inapp";
        public static final String SUBS = "subs";
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    public @interface SkuType {
        public static final String INAPP = "inapp";
        public static final String SUBS = "subs";
    }

    public static Builder newBuilder(Context context) {
        return new Builder(context);
    }

    public abstract void acknowledgePurchase(AcknowledgePurchaseParams acknowledgePurchaseParams, AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener);

    public abstract void consumeAsync(ConsumeParams consumeParams, ConsumeResponseListener consumeResponseListener);

    public abstract void createAlternativeBillingOnlyReportingDetailsAsync(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener);

    public abstract void createBillingProgramReportingDetailsAsync(BillingProgramReportingDetailsParams billingProgramReportingDetailsParams, BillingProgramReportingDetailsListener billingProgramReportingDetailsListener);

    @Deprecated
    public abstract void createExternalOfferReportingDetailsAsync(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener);

    public abstract void endConnection();

    public abstract void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, BillingConfigResponseListener billingConfigResponseListener);

    public abstract int getConnectionState();

    public abstract void isAlternativeBillingOnlyAvailableAsync(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener);

    public abstract void isBillingProgramAvailableAsync(int i4, BillingProgramAvailabilityListener billingProgramAvailabilityListener);

    @Deprecated
    public abstract void isExternalOfferAvailableAsync(ExternalOfferAvailabilityListener externalOfferAvailabilityListener);

    public abstract BillingResult isFeatureSupported(String str);

    public abstract boolean isReady();

    public abstract BillingResult launchBillingFlow(Activity activity, BillingFlowParams billingFlowParams);

    public abstract void launchExternalLink(Activity activity, LaunchExternalLinkParams launchExternalLinkParams, LaunchExternalLinkResponseListener launchExternalLinkResponseListener);

    public abstract void queryProductDetailsAsync(QueryProductDetailsParams queryProductDetailsParams, ProductDetailsResponseListener productDetailsResponseListener);

    public abstract void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, PurchasesResponseListener purchasesResponseListener);

    public abstract BillingResult showAlternativeBillingOnlyInformationDialog(Activity activity, AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener);

    @Deprecated
    public abstract BillingResult showExternalOfferInformationDialog(Activity activity, ExternalOfferInformationDialogListener externalOfferInformationDialogListener);

    public abstract BillingResult showInAppMessages(Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener);

    public abstract void startConnection(BillingClientStateListener billingClientStateListener);

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile PendingPurchasesParams f5541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f5542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile PurchasesUpdatedListener f5543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile UserChoiceBillingListener f5544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile DeveloperProvidedBillingListener f5545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile boolean f5546f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile boolean f5547g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile boolean f5548h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public volatile boolean f5549i;
        public volatile boolean j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public volatile boolean f5550k;

        public /* synthetic */ Builder(Context context) {
            this.f5542b = context;
        }

        public final boolean a() {
            try {
                Context context = this.f5542b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e10) {
                x.i("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e10);
                return false;
            }
        }

        public BillingClient build() {
            Context context = this.f5542b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f5543c == null) {
                if (this.f5544d != null) {
                    throw new IllegalArgumentException("Please provide a valid listener for Google Play Billing purchases updates when enabling User Choice Billing.");
                }
                if (this.f5546f || this.f5547g || this.f5548h || this.f5549i || this.j) {
                    return a() ? new l(context, this) : new a(context, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f5541a == null) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            this.f5541a.getClass();
            if (this.f5543c == null) {
                PendingPurchasesParams pendingPurchasesParams = this.f5541a;
                return a() ? new l(pendingPurchasesParams, context, this) : new a(pendingPurchasesParams, context, this);
            }
            if (this.f5544d == null && this.f5545e == null) {
                PendingPurchasesParams pendingPurchasesParams2 = this.f5541a;
                PurchasesUpdatedListener purchasesUpdatedListener = this.f5543c;
                return a() ? new l(pendingPurchasesParams2, context, purchasesUpdatedListener, this) : new a(pendingPurchasesParams2, context, purchasesUpdatedListener, this);
            }
            PendingPurchasesParams pendingPurchasesParams3 = this.f5541a;
            PurchasesUpdatedListener purchasesUpdatedListener2 = this.f5543c;
            UserChoiceBillingListener userChoiceBillingListener = this.f5544d;
            DeveloperProvidedBillingListener developerProvidedBillingListener = this.f5545e;
            return a() ? new l(pendingPurchasesParams3, context, purchasesUpdatedListener2, userChoiceBillingListener, developerProvidedBillingListener, this) : new a(pendingPurchasesParams3, context, purchasesUpdatedListener2, userChoiceBillingListener, developerProvidedBillingListener, this);
        }

        public Builder enableAlternativeBillingOnly() {
            this.f5546f = true;
            return this;
        }

        public Builder enableAutoServiceReconnection() {
            this.f5550k = true;
            return this;
        }

        public Builder enableBillingProgram(int i4) {
            EnableBillingProgramParams.Builder builderNewBuilder = EnableBillingProgramParams.newBuilder();
            builderNewBuilder.setBillingProgram(i4);
            enableBillingProgram(builderNewBuilder.build());
            return this;
        }

        @Deprecated
        public Builder enableExternalOffer() {
            this.f5547g = true;
            return this;
        }

        public Builder enablePendingPurchases(PendingPurchasesParams pendingPurchasesParams) {
            this.f5541a = pendingPurchasesParams;
            return this;
        }

        public Builder enableUserChoiceBilling(UserChoiceBillingListener userChoiceBillingListener) {
            this.f5544d = userChoiceBillingListener;
            if (this.f5545e == null) {
                return this;
            }
            throw new IllegalArgumentException("UserChoiceBillingListener and DeveloperProvidedBillingListener cannot be set at the same time.");
        }

        public Builder setListener(PurchasesUpdatedListener purchasesUpdatedListener) {
            this.f5543c = purchasesUpdatedListener;
            return this;
        }

        public Builder enableBillingProgram(EnableBillingProgramParams enableBillingProgramParams) {
            if (enableBillingProgramParams.getDeveloperProvidedBillingListener() != null) {
                if (this.f5544d == null) {
                    if (enableBillingProgramParams.getBillingProgram() == 4) {
                        this.f5545e = enableBillingProgramParams.getDeveloperProvidedBillingListener();
                    } else {
                        throw new IllegalArgumentException("DeveloperProvidedBillingListener can only be set when enabling the EXTERNAL_PAYMENTS billing program.");
                    }
                } else {
                    throw new IllegalArgumentException("UserChoiceBillingListener and DeveloperProvidedBillingListener cannot be set at the same time.");
                }
            }
            int billingProgram = enableBillingProgramParams.getBillingProgram();
            if (billingProgram == 1) {
                this.f5548h = true;
                return this;
            }
            if (billingProgram == 2) {
                this.f5549i = true;
                return this;
            }
            if (billingProgram == 3) {
                this.f5547g = true;
                return this;
            }
            if (billingProgram != 4) {
                throw new IllegalArgumentException("An invalid BillingProgram has been provided.");
            }
            this.j = true;
            return this;
        }
    }
}
