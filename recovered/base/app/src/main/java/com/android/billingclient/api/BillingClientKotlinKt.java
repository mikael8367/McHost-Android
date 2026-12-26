package com.android.billingclient.api;

import java.util.List;
import ug.e0;
import ug.s;
import ug.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class BillingClientKotlinKt {
    public static final Object acknowledgePurchase(BillingClient billingClient, AcknowledgePurchaseParams acknowledgePurchaseParams, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.acknowledgePurchase(acknowledgePurchaseParams, new AcknowledgePurchaseResponseListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda5
            @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
            public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(billingResult);
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object consumePurchase(BillingClient billingClient, ConsumeParams consumeParams, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.consumeAsync(consumeParams, new ConsumeResponseListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda2
            @Override // com.android.billingclient.api.ConsumeResponseListener
            public final void onConsumeResponse(BillingResult billingResult, String str) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(new ConsumeResult(billingResult, str));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object createAlternativeBillingOnlyReportingDetails(BillingClient billingClient, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.createAlternativeBillingOnlyReportingDetailsAsync(new AlternativeBillingOnlyReportingDetailsListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda8
            @Override // com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener
            public final void onAlternativeBillingOnlyTokenResponse(BillingResult billingResult, AlternativeBillingOnlyReportingDetails alternativeBillingOnlyReportingDetails) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(new CreateAlternativeBillingOnlyReportingDetailsResult(billingResult, alternativeBillingOnlyReportingDetails));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object createBillingProgramReportingDetails(BillingClient billingClient, BillingProgramReportingDetailsParams billingProgramReportingDetailsParams, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.createBillingProgramReportingDetailsAsync(billingProgramReportingDetailsParams, new BillingProgramReportingDetailsListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda1
            @Override // com.android.billingclient.api.BillingProgramReportingDetailsListener
            public final void onCreateBillingProgramReportingDetailsResponse(BillingResult billingResult, BillingProgramReportingDetails billingProgramReportingDetails) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(new CreateBillingProgramReportingDetailsResult(billingResult, billingProgramReportingDetails));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object createExternalOfferReportingDetails(BillingClient billingClient, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.createExternalOfferReportingDetailsAsync(new ExternalOfferReportingDetailsListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda6
            @Override // com.android.billingclient.api.ExternalOfferReportingDetailsListener
            public final void onExternalOfferReportingDetailsResponse(BillingResult billingResult, ExternalOfferReportingDetails externalOfferReportingDetails) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(new CreateExternalOfferReportingDetailsResult(billingResult, externalOfferReportingDetails));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object isAlternativeBillingOnlyAvailable(BillingClient billingClient, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.isAlternativeBillingOnlyAvailableAsync(new AlternativeBillingOnlyAvailabilityListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda7
            @Override // com.android.billingclient.api.AlternativeBillingOnlyAvailabilityListener
            public final void onAlternativeBillingOnlyAvailabilityResponse(BillingResult billingResult) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(billingResult);
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object isBillingProgramAvailable(BillingClient billingClient, int i4, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.isBillingProgramAvailableAsync(i4, new BillingProgramAvailabilityListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda0
            @Override // com.android.billingclient.api.BillingProgramAvailabilityListener
            public final void onBillingProgramAvailabilityResponse(BillingResult billingResult, BillingProgramAvailabilityDetails billingProgramAvailabilityDetails) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                kotlin.jvm.internal.m.c(billingProgramAvailabilityDetails);
                ((t) sVar).G(new IsBillingProgramAvailableResult(billingResult, billingProgramAvailabilityDetails));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object isExternalOfferAvailable(BillingClient billingClient, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.isExternalOfferAvailableAsync(new ExternalOfferAvailabilityListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda3
            @Override // com.android.billingclient.api.ExternalOfferAvailabilityListener
            public final void onExternalOfferAvailabilityResponse(BillingResult billingResult) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(billingResult);
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object queryProductDetails(BillingClient billingClient, QueryProductDetailsParams queryProductDetailsParams, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.queryProductDetailsAsync(queryProductDetailsParams, new ProductDetailsResponseListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda4
            @Override // com.android.billingclient.api.ProductDetailsResponseListener
            public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                ((t) sVar).G(new ProductDetailsResult(billingResult, queryProductDetailsResult.getProductDetailsList()));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }

    public static final Object queryPurchasesAsync(BillingClient billingClient, QueryPurchasesParams queryPurchasesParams, ag.c cVar) throws Throwable {
        final t tVarA = e0.a();
        billingClient.queryPurchasesAsync(queryPurchasesParams, new PurchasesResponseListener() { // from class: com.android.billingclient.api.BillingClientKotlinKt$$ExternalSyntheticLambda9
            @Override // com.android.billingclient.api.PurchasesResponseListener
            public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                s sVar = tVarA;
                kotlin.jvm.internal.m.c(billingResult);
                kotlin.jvm.internal.m.c(list);
                ((t) sVar).G(new PurchasesResult(billingResult, list));
            }
        });
        Object objM = tVarA.m(cVar);
        bg.a aVar = bg.a.f2840a;
        return objM;
    }
}
