package u6;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.billingclient.api.AlternativeBillingOnlyAvailabilityListener;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetails;
import com.android.billingclient.api.AlternativeBillingOnlyReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ExternalOfferAvailabilityListener;
import com.android.billingclient.api.ExternalOfferReportingDetails;
import com.android.billingclient.api.ExternalOfferReportingDetailsListener;
import com.android.billingclient.api.m;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.h;
import com.google.android.gms.internal.play_billing.i;
import com.google.android.gms.internal.play_billing.x;
import org.json.JSONException;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33274b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f33275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f33277e;

    public e(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, v vVar, int i4) {
        super("com.android.vending.billing.IInAppBillingIsAlternativeBillingOnlyAvailableCallback", 0);
        this.f33277e = alternativeBillingOnlyAvailabilityListener;
        this.f33275c = vVar;
        this.f33276d = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean Z(int i4, Parcel parcel, Parcel parcel2) {
        switch (this.f33274b) {
            case 0:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator = Bundle.CREATOR;
                Bundle bundle = (Bundle) i.a(parcel);
                h.m0(parcel);
                AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener = (AlternativeBillingOnlyReportingDetailsListener) this.f33277e;
                int i10 = this.f33276d;
                f4 f4Var = f4.BROADCAST_ACTION_UNSPECIFIED;
                g gVar = this.f33275c;
                if (bundle == null) {
                    BillingResult billingResult = m.f5798h;
                    ((v) gVar).n(zzcy.zzb(c4.NULL_BUNDLE_FROM_CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL, 15, billingResult, null, f4Var), i10);
                    alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
                    return true;
                }
                int iA = x.a(bundle, "BillingClient");
                BillingResult billingResultA = m.a(iA, x.f(bundle, "BillingClient"));
                if (iA != 0) {
                    x.h("BillingClient", "createAlternativeBillingOnlyReportingDetailsAsync() failed. Response code: " + iA);
                    ((v) gVar).n(zzcy.zzb(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, 15, billingResultA, null, f4Var), i10);
                    alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResultA, null);
                    return true;
                }
                try {
                    alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResultA, new AlternativeBillingOnlyReportingDetails(bundle.getString("CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS")));
                    return true;
                } catch (JSONException e10) {
                    x.i("BillingClient", "Error when parsing invalid alternative billing only reporting details. \n Exception: ", e10);
                    BillingResult billingResult2 = m.f5798h;
                    ((v) gVar).n(zzcy.zzb(c4.ERROR_DECODING_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS, 15, billingResult2, null, f4Var), i10);
                    alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult2, null);
                    return true;
                }
            case 1:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle2 = (Bundle) i.a(parcel);
                h.m0(parcel);
                ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener = (ExternalOfferReportingDetailsListener) this.f33277e;
                int i11 = this.f33276d;
                f4 f4Var2 = f4.BROADCAST_ACTION_UNSPECIFIED;
                g gVar2 = this.f33275c;
                if (bundle2 == null) {
                    BillingResult billingResult3 = m.f5798h;
                    ((v) gVar2).n(zzcy.zzb(c4.NULL_BUNDLE_FROM_CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL, 24, billingResult3, null, f4Var2), i11);
                    externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult3, null);
                    return true;
                }
                int iA2 = x.a(bundle2, "BillingClient");
                BillingResult billingResultA2 = m.a(iA2, x.f(bundle2, "BillingClient"));
                if (iA2 != 0) {
                    x.h("BillingClient", "createExternalOfferReportingDetailsAsync() failed. Response code: " + iA2);
                    ((v) gVar2).n(zzcy.zzb(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, 24, billingResultA2, null, f4Var2), i11);
                    externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResultA2, null);
                    return true;
                }
                try {
                    externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResultA2, new ExternalOfferReportingDetails(bundle2.getString("CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS")));
                    return true;
                } catch (JSONException e11) {
                    x.i("BillingClient", "Error when parsing invalid external offer reporting details. \n Exception: ", e11);
                    BillingResult billingResult4 = m.f5798h;
                    ((v) gVar2).n(zzcy.zzb(c4.ERROR_DECODING_EXTERNAL_OFFER_REPORTING_DETAILS, 24, billingResult4, null, f4Var2), i11);
                    externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult4, null);
                    return true;
                }
            case 2:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator3 = Bundle.CREATOR;
                Bundle bundle3 = (Bundle) i.a(parcel);
                h.m0(parcel);
                AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener = (AlternativeBillingOnlyAvailabilityListener) this.f33277e;
                int i12 = this.f33276d;
                f4 f4Var3 = f4.BROADCAST_ACTION_UNSPECIFIED;
                g gVar3 = this.f33275c;
                if (bundle3 == null) {
                    BillingResult billingResult5 = m.f5798h;
                    ((v) gVar3).n(zzcy.zzb(c4.NULL_BUNDLE_FROM_IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL, 14, billingResult5, null, f4Var3), i12);
                    alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult5);
                    return true;
                }
                int iA3 = x.a(bundle3, "BillingClient");
                BillingResult billingResultA3 = m.a(iA3, x.f(bundle3, "BillingClient"));
                if (iA3 != 0) {
                    x.h("BillingClient", "isAlternativeBillingOnlyAvailableAsync() failed. Response code: " + iA3);
                    ((v) gVar3).n(zzcy.zzb(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, 14, billingResultA3, null, f4Var3), i12);
                }
                alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResultA3);
                return true;
            default:
                if (i4 != 1) {
                    return false;
                }
                Parcelable.Creator creator4 = Bundle.CREATOR;
                Bundle bundle4 = (Bundle) i.a(parcel);
                h.m0(parcel);
                ExternalOfferAvailabilityListener externalOfferAvailabilityListener = (ExternalOfferAvailabilityListener) this.f33277e;
                int i13 = this.f33276d;
                f4 f4Var4 = f4.BROADCAST_ACTION_UNSPECIFIED;
                g gVar4 = this.f33275c;
                if (bundle4 == null) {
                    BillingResult billingResult6 = m.f5798h;
                    ((v) gVar4).n(zzcy.zzb(c4.NULL_BUNDLE_FROM_IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL, 23, billingResult6, null, f4Var4), i13);
                    externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult6);
                    return true;
                }
                int iA4 = x.a(bundle4, "BillingClient");
                BillingResult billingResultA4 = m.a(iA4, x.f(bundle4, "BillingClient"));
                if (iA4 != 0) {
                    x.h("BillingClient", "isExternalOfferAvailableAsync() failed. Response code: " + iA4);
                    ((v) gVar4).n(zzcy.zzb(c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, 23, billingResultA4, null, f4Var4), i13);
                }
                externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResultA4);
                return true;
        }
    }

    public e(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, v vVar, int i4) {
        super("com.android.vending.billing.IInAppBillingCreateAlternativeBillingOnlyTokenCallback", 0);
        this.f33277e = alternativeBillingOnlyReportingDetailsListener;
        this.f33275c = vVar;
        this.f33276d = i4;
    }

    public e(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, v vVar, int i4) {
        super("com.android.vending.billing.IInAppBillingIsExternalPaymentAvailableCallback", 0);
        this.f33277e = externalOfferAvailabilityListener;
        this.f33275c = vVar;
        this.f33276d = i4;
    }

    public e(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, v vVar, int i4) {
        super("com.android.vending.billing.IInAppBillingCreateExternalPaymentReportingDetailsCallback", 0);
        this.f33277e = externalOfferReportingDetailsListener;
        this.f33275c = vVar;
        this.f33276d = i4;
    }
}
