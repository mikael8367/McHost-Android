package u6;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.billingclient.api.BillingProgramAvailabilityDetails;
import com.android.billingclient.api.BillingProgramAvailabilityListener;
import com.android.billingclient.api.BillingProgramReportingDetails;
import com.android.billingclient.api.BillingProgramReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.android.billingclient.api.n;
import com.android.billingclient.api.zzcy;
import com.google.android.gms.internal.play_billing.b1;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.h;
import com.google.android.gms.internal.play_billing.i;
import com.google.android.gms.internal.play_billing.x;
import java.util.concurrent.ExecutorService;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h implements com.google.android.gms.internal.play_billing.a {
    public final Object C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExecutorService f33262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f33263f;

    public a() {
        super("com.android.vending.billing.IInAppBillingDelegateToBackendCallback", 0);
    }

    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean Z(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) i.a(parcel);
        h.m0(parcel);
        v1(bundle);
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.a
    public final void v1(Bundle bundle) {
        switch (this.f33259b) {
            case 0:
                BillingProgramReportingDetailsListener billingProgramReportingDetailsListener = (BillingProgramReportingDetailsListener) this.C;
                int i4 = this.f33261d;
                g gVar = this.f33263f;
                if (bundle == null) {
                    BillingResult billingResult = m.f5798h;
                    v6.a.v(c4.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL, billingResult, gVar, 35, i4);
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
                    return;
                }
                BillingResult billingResultA = n.a(bundle, "CreateBillingProgramReportingDetailsDelegateToBackendCallback", 35, gVar, i4);
                if (billingProgramReportingDetailsListener == null) {
                    v6.a.v(c4.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResultA, gVar, 35, i4);
                    return;
                }
                if (billingResultA.getResponseCode() != 0) {
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResultA, null);
                    return;
                }
                try {
                    byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
                    if (byteArray == null) {
                        throw new Exception("Response data is null");
                    }
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResultA, new BillingProgramReportingDetails(b1.q(byteArray).r().r(), this.f33260c));
                    return;
                } catch (Exception e10) {
                    x.h("CreateBillingProgramReportingDetailsDelegateToBackendCallback", "Got a JSON exception trying to decode billing program reporting details.");
                    BillingResult billingResult2 = m.f5798h;
                    v vVar = (v) gVar;
                    vVar.n(zzcy.zzb(c4.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, 35, billingResult2, zzcy.zza(e10), f4.BROADCAST_ACTION_UNSPECIFIED), i4);
                    billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult2, null);
                    return;
                }
            default:
                BillingProgramAvailabilityListener billingProgramAvailabilityListener = (BillingProgramAvailabilityListener) this.C;
                BillingProgramAvailabilityDetails billingProgramAvailabilityDetails = new BillingProgramAvailabilityDetails(this.f33260c);
                int i10 = this.f33261d;
                g gVar2 = this.f33263f;
                if (bundle == null) {
                    BillingResult billingResult3 = m.f5798h;
                    v6.a.v(c4.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL, billingResult3, gVar2, 33, i10);
                    billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResult3, billingProgramAvailabilityDetails);
                    return;
                } else {
                    BillingResult billingResultA2 = n.a(bundle, "IsBillingProgramAvailableDelegateToBackendCallback", 33, gVar2, i10);
                    if (billingProgramAvailabilityListener == null) {
                        v6.a.v(c4.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResultA2, gVar2, 33, i10);
                        return;
                    } else {
                        billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResultA2, billingProgramAvailabilityDetails);
                        return;
                    }
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i4, v vVar, int i10, ExecutorService executorService) {
        this();
        this.f33259b = 1;
        billingProgramAvailabilityListener.getClass();
        this.C = billingProgramAvailabilityListener;
        this.f33260c = i4;
        this.f33263f = vVar;
        this.f33261d = i10;
        this.f33262e = executorService;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, int i4, v vVar, int i10, ExecutorService executorService) {
        this();
        this.f33259b = 0;
        billingProgramReportingDetailsListener.getClass();
        this.C = billingProgramReportingDetailsListener;
        this.f33260c = i4;
        this.f33263f = vVar;
        this.f33261d = i10;
        this.f33262e = executorService;
    }
}
