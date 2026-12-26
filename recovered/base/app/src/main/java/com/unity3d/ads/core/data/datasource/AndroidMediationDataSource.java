package com.unity3d.ads.core.data.datasource;

import com.unity3d.services.core.misc.JsonStorage;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidMediationDataSource implements MediationDataSource {
    public static final Companion Companion = new Companion(null);
    private static final String MEDIATION_ADAPTER_VERSION = "adapter_version";
    public static final String MEDIATION_ADAPTER_VERSION_KEY = "mediation.adapter_version.value";
    private static final String MEDIATION_NAME = "name";
    public static final String MEDIATION_NAME_KEY = "mediation.name.value";
    private static final String MEDIATION_STORAGE_NAME = "mediation";
    private static final String MEDIATION_VALUE = "value";
    private static final String MEDIATION_VERSION = "version";
    public static final String MEDIATION_VERSION_KEY = "mediation.version.value";
    private final JsonStorage storage;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidMediationDataSource(JsonStorage storage) {
        m.f(storage, "storage");
        this.storage = storage;
    }

    @Override // com.unity3d.ads.core.data.datasource.MediationDataSource
    public String getAdapterVersion() {
        Object obj = this.storage.get(MEDIATION_ADAPTER_VERSION_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.unity3d.ads.core.data.datasource.MediationDataSource
    public String getName() {
        Object obj = this.storage.get(MEDIATION_NAME_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // com.unity3d.ads.core.data.datasource.MediationDataSource
    public String getVersion() {
        Object obj = this.storage.get(MEDIATION_VERSION_KEY);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
