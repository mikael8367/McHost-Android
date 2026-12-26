package com.android.billingclient.api;

import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends com.google.android.gms.internal.play_billing.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f5778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ResultReceiver f5779d;

    public f(WeakReference weakReference, ResultReceiver resultReceiver) {
        super("com.android.vending.billing.IInAppBillingGetAlternativeBillingOnlyDialogIntentCallback", 0);
        this.f5778c = weakReference;
        this.f5779d = resultReceiver;
    }
}
