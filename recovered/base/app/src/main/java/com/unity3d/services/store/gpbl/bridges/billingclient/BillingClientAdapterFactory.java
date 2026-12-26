package com.unity3d.services.store.gpbl.bridges.billingclient;

import android.content.Context;
import cf.n5;
import com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientBuilderBridge;
import com.unity3d.services.store.gpbl.bridges.billingclient.v8.QueryProductDetailsResultsBridge;
import kotlin.jvm.internal.m;
import vf.h;
import vf.i;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class BillingClientAdapterFactory {
    private final BillingClientAdapter createV6Adapter(Context context, int i4) {
        Object objI;
        try {
            BillingClientBuilderBridge billingClientBuilderBridgeNewBuilder = BillingClientBridge.newBuilder(context);
            m.c(billingClientBuilderBridgeNewBuilder);
            objI = new com.unity3d.services.store.gpbl.bridges.billingclient.v6.BillingClientAdapter(billingClientBuilderBridgeNewBuilder, i4);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof h) {
            objI = null;
        }
        return (BillingClientAdapter) objI;
    }

    public static /* synthetic */ BillingClientAdapter createV6Adapter$default(BillingClientAdapterFactory billingClientAdapterFactory, Context context, int i4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i4 = 6;
        }
        return billingClientAdapterFactory.createV6Adapter(context, i4);
    }

    /* JADX INFO: renamed from: createV8Adapter-IoAF18A, reason: not valid java name */
    private final Object m164createV8AdapterIoAF18A(Context context) {
        try {
            com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientAdapter billingClientAdapter = new com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientAdapter(com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientBridge.Companion.newBuilder(context));
            if (new QueryProductDetailsResultsBridge(new Object()).exists()) {
                return billingClientAdapter;
            }
            throw new FallbackException(7);
        } catch (Throwable th2) {
            return n5.i(th2);
        }
    }

    public final BillingClientAdapter createBillingClientAdapter(Context context) {
        m.f(context, "context");
        Object objM164createV8AdapterIoAF18A = m164createV8AdapterIoAF18A(context);
        Throwable thB = i.b(objM164createV8AdapterIoAF18A);
        if (thB != null) {
            objM164createV8AdapterIoAF18A = thB instanceof FallbackException ? createV6Adapter(context, ((FallbackException) thB).getDetectedVersion()) : createV6Adapter$default(this, context, 0, 2, null);
        }
        return (BillingClientAdapter) objM164createV8AdapterIoAF18A;
    }
}
