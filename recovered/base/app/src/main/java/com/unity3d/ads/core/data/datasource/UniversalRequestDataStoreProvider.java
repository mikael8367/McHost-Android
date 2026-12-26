package com.unity3d.ads.core.data.datasource;

import android.content.Context;
import cf.oj;
import com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.ads.datastore.UniversalRequestStoreOuterClass;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;
import kotlin.jvm.internal.m;
import n6.d;
import ug.e0;
import ug.y;
import w3.g;
import w3.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UniversalRequestDataStoreProvider {
    private g cachedDataStore;
    private final Context context;
    private final y dispatcher;

    public UniversalRequestDataStoreProvider(Context context, y dispatcher) {
        m.f(context, "context");
        m.f(dispatcher, "dispatcher");
        this.context = context;
        this.dispatcher = dispatcher;
    }

    private final g createDataStore() {
        return h.c(new UniversalRequestStoreSerializer(), new d(new oj(6)), null, e0.b(this.dispatcher.plus(e0.e())), new af.y(this, 15), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UniversalRequestStoreOuterClass.UniversalRequestStore createDataStore$lambda$2(w3.b it) {
        m.f(it, "it");
        return new UniversalRequestStoreSerializer().getDefaultValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File createDataStore$lambda$3(UniversalRequestDataStoreProvider universalRequestDataStoreProvider) {
        return ContextExtensionsKt.unityAdsDataStoreFile(universalRequestDataStoreProvider.context, ServiceProvider.DATA_STORE_UNIVERSAL_REQUEST);
    }

    public final Context getContext() {
        return this.context;
    }

    public final y getDispatcher() {
        return this.dispatcher;
    }

    public final g invoke() {
        synchronized (this) {
            g gVar = this.cachedDataStore;
            if (gVar != null) {
                return gVar;
            }
            g gVarCreateDataStore = createDataStore();
            this.cachedDataStore = gVarCreateDataStore;
            return gVarCreateDataStore;
        }
    }
}
