package u6;

import android.os.Looper;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.m;
import com.google.android.gms.internal.play_billing.a5;
import com.google.android.gms.internal.play_billing.x;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements BillingClientStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a5 f33272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.a f33273b;

    public d(com.android.billingclient.api.a aVar, a5 a5Var) {
        this.f33272a = a5Var;
        Objects.requireNonNull(aVar);
        this.f33273b = aVar;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
        x.g("BillingClient", "Reconnection attempt failed.");
        try {
            this.f33272a.a(m.j);
        } catch (Throwable th2) {
            x.i("BillingClient", "Exception setting completer.", th2);
        }
        com.android.billingclient.api.a aVar = this.f33273b;
        if (aVar.H != null) {
            Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.zzbq
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.zza.f33273b.H.onBillingServiceDisconnected();
                    } catch (Throwable th3) {
                        x.i("BillingClient", "Exception calling onBillingServiceDisconnected.", th3);
                    }
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                aVar.f5746e.post(runnable);
            }
        }
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(final BillingResult billingResult) {
        x.g("BillingClient", "Reconnection finished with result: " + billingResult.getResponseCode());
        try {
            this.f33272a.a(billingResult);
        } catch (Throwable th2) {
            x.i("BillingClient", "Exception setting completer.", th2);
        }
        com.android.billingclient.api.a aVar = this.f33273b;
        if (aVar.H != null) {
            Runnable runnable = new Runnable() { // from class: com.android.billingclient.api.zzbr
                @Override // java.lang.Runnable
                public final void run() {
                    u6.d dVar = this.zza;
                    try {
                        dVar.f33273b.H.onBillingSetupFinished(billingResult);
                    } catch (Throwable th3) {
                        x.i("BillingClient", "Exception calling onBillingSetupFinished.", th3);
                    }
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                aVar.f5746e.post(runnable);
            }
        }
    }
}
