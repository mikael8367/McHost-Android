package com.android.billingclient.api;

import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final BillingResult A;
    public static final BillingResult B;
    public static final BillingResult C;
    public static final BillingResult D;
    public static final BillingResult E;
    public static final BillingResult F;
    public static final BillingResult G;
    public static final BillingResult H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BillingResult f5791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BillingResult f5792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BillingResult f5793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BillingResult f5794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BillingResult f5795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BillingResult f5796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BillingResult f5797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BillingResult f5798h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BillingResult f5799i;
    public static final BillingResult j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BillingResult f5800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BillingResult f5801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BillingResult f5802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final BillingResult f5803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final BillingResult f5804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final BillingResult f5805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final BillingResult f5806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final BillingResult f5807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final BillingResult f5808s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final BillingResult f5809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final BillingResult f5810u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final BillingResult f5811v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final BillingResult f5812w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final BillingResult f5813x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final BillingResult f5814y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final BillingResult f5815z;

    static {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(3);
        builderNewBuilder.setDebugMessage("Google Play In-app Billing API version is less than 3");
        builderNewBuilder.build();
        BillingResult.Builder builderNewBuilder2 = BillingResult.newBuilder();
        builderNewBuilder2.setResponseCode(3);
        builderNewBuilder2.setDebugMessage("Google Play In-app Billing API version is less than 9");
        f5791a = builderNewBuilder2.build();
        f5792b = f0.i(3, "Billing service unavailable on device.");
        f5793c = f0.i(2, "Billing service unavailable on device.");
        f5794d = f0.i(5, "Client is already in the process of connecting to billing service.");
        BillingResult.Builder builderNewBuilder3 = BillingResult.newBuilder();
        builderNewBuilder3.setResponseCode(5);
        builderNewBuilder3.setDebugMessage("The list of SKUs can't be empty.");
        builderNewBuilder3.build();
        BillingResult.Builder builderNewBuilder4 = BillingResult.newBuilder();
        builderNewBuilder4.setResponseCode(5);
        builderNewBuilder4.setDebugMessage("SKU type can't be empty.");
        builderNewBuilder4.build();
        BillingResult.Builder builderNewBuilder5 = BillingResult.newBuilder();
        builderNewBuilder5.setResponseCode(5);
        builderNewBuilder5.setDebugMessage("Product type can't be empty.");
        f5795e = builderNewBuilder5.build();
        f5796f = f0.i(-2, "Client does not support extra params.");
        f5797g = f0.i(5, "Invalid purchase token.");
        f5798h = f0.i(6, "An internal error occurred.");
        BillingResult.Builder builderNewBuilder6 = BillingResult.newBuilder();
        builderNewBuilder6.setResponseCode(5);
        builderNewBuilder6.setDebugMessage("SKU can't be null.");
        builderNewBuilder6.build();
        BillingResult.Builder builderNewBuilder7 = BillingResult.newBuilder();
        builderNewBuilder7.setResponseCode(0);
        f5799i = builderNewBuilder7.build();
        j = f0.i(-1, "Service connection is disconnected.");
        f5800k = f0.i(2, "Timeout communicating with service.");
        f5801l = f0.i(-2, "Client does not support subscriptions.");
        f5802m = f0.i(-2, "Client does not support subscriptions update.");
        BillingResult.Builder builderNewBuilder8 = BillingResult.newBuilder();
        builderNewBuilder8.setResponseCode(-2);
        builderNewBuilder8.setDebugMessage("Client does not support get purchase history.");
        builderNewBuilder8.build();
        BillingResult.Builder builderNewBuilder9 = BillingResult.newBuilder();
        builderNewBuilder9.setResponseCode(-2);
        builderNewBuilder9.setDebugMessage("Client does not support price change confirmation.");
        f5803n = builderNewBuilder9.build();
        f5804o = f0.i(-2, "Play Store version installed does not support cross selling products.");
        f5805p = f0.i(-2, "Client does not support multi-item purchases.");
        f5806q = f0.i(-2, "Client does not support offer_id_token.");
        f5807r = f0.i(-2, "Client does not support ProductDetails.");
        f5808s = f0.i(-2, "Client does not support in-app messages.");
        BillingResult.Builder builderNewBuilder10 = BillingResult.newBuilder();
        builderNewBuilder10.setResponseCode(-2);
        builderNewBuilder10.setDebugMessage("Client does not support user choice billing.");
        builderNewBuilder10.build();
        BillingResult.Builder builderNewBuilder11 = BillingResult.newBuilder();
        builderNewBuilder11.setResponseCode(-2);
        builderNewBuilder11.setDebugMessage("Play Store version installed does not support external offer.");
        f5809t = builderNewBuilder11.build();
        f5810u = f0.i(-2, "Play Store version installed does not support multi-item purchases with season pass in one cart.");
        f5811v = f0.i(-2, "Play Store version installed does not support querying AutoPay plan purchase.");
        f5812w = f0.i(-2, "Play Store version installed does not support including suspended subscriptions.");
        f5813x = f0.i(5, "Unknown feature");
        f5814y = f0.i(-2, "Play Store version installed does not support get billing config.");
        f5815z = f0.i(-2, "Query product details with serialized docid is not supported.");
        BillingResult.Builder builderNewBuilder12 = BillingResult.newBuilder();
        builderNewBuilder12.setResponseCode(-2);
        builderNewBuilder12.setDebugMessage("Play Store version installed does not support launching external offer flow.");
        builderNewBuilder12.build();
        BillingResult.Builder builderNewBuilder13 = BillingResult.newBuilder();
        builderNewBuilder13.setResponseCode(4);
        builderNewBuilder13.setDebugMessage("Item is unavailable for purchase.");
        A = builderNewBuilder13.build();
        B = f0.i(-2, "Query product details with developer specified account is not supported.");
        C = f0.i(-2, "Play Store version installed does not support alternative billing only.");
        D = f0.i(5, "To use this API you must specify a PurchasesUpdateListener when initializing a BillingClient.");
        E = f0.i(6, "An error occurred while retrieving billing override.");
        F = f0.i(-2, "Play Store version installed does not support the provided billing program.");
        G = f0.i(-2, "Play Store version installed does not support launching external links.");
        H = f0.i(5, "A DeveloperProvidedBillingListener must be provided when initializing the BillingClient in order to use multiple payment options for this billing program.");
    }

    public static BillingResult a(int i4, String str) {
        return f0.i(i4, str);
    }
}
