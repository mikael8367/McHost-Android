package com.unity3d.ads.core.configuration;

import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import com.unity3d.services.core.misc.JsonStorage;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MediationTraitsMetadataReader extends MetadataReader<JSONObject> {
    public static final String ASYNC_TOKEN_SIGNALS = "asyncTokenSignals";
    public static final String BOLD_SDK_ENABLED = "boldSdkEnabled";
    public static final Companion Companion = new Companion(null);
    public static final String HTTP_CLIENT_FETCH_TIMEOUT_MS = "httpClientFetchTimeoutMs";
    public static final String LAZY_STATIC_DEVICE_INFO = "lazyStaticDeviceInfo";
    public static final String MEDIATION_TRAITS = "mediation.traits.value";
    public static final String REPORT_CAPABILITIES = "reportCapabilities";
    public static final String USE_FAST_INIT = "useFastInit";
    public static final String USE_HTTP_CLIENT = "useHttpClient";
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationTraitsMetadataReader(JsonStorage jsonStorage, SessionRepository sessionRepository) {
        super(jsonStorage, MEDIATION_TRAITS);
        m.f(jsonStorage, "jsonStorage");
        m.f(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    private final String extra(String str) {
        Map<String, String> extras;
        InitializationConfigurationInternal initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
        if (initializationConfiguration == null || (extras = initializationConfiguration.getExtras()) == null) {
            return null;
        }
        return extras.get(str);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    public final Boolean getBooleanTrait(String key) {
        Boolean bool;
        m.f(key, "key");
        String strExtra = extra(key);
        if (strExtra != null) {
            if (strExtra.equals(AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE)) {
                bool = Boolean.TRUE;
            } else {
                bool = strExtra.equals("false") ? Boolean.FALSE : null;
            }
            if (bool != null) {
                return bool;
            }
        }
        Object obj = getJsonStorage().get(getKey());
        if (obj == null) {
            obj = null;
        } else {
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            if (obj == null) {
                obj = null;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            if (!jSONObject.has(key)) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Boolean.valueOf(jSONObject.optBoolean(key));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    public final Long getLongTrait(String key) {
        Long lC0;
        m.f(key, "key");
        String strExtra = extra(key);
        if (strExtra != null && (lC0 = r.c0(strExtra)) != null) {
            return lC0;
        }
        Object obj = getJsonStorage().get(getKey());
        if (obj == null) {
            obj = null;
        } else {
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            if (obj == null) {
                obj = null;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            if (!jSONObject.has(key)) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Long.valueOf(jSONObject.optLong(key));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    public final String getStringTrait(String key) {
        m.f(key, "key");
        String strExtra = extra(key);
        if (strExtra != null) {
            return strExtra;
        }
        Object obj = getJsonStorage().get(getKey());
        if (obj == null) {
            obj = null;
        } else {
            if (!(obj instanceof JSONObject)) {
                obj = null;
            }
            if (obj == null) {
                obj = null;
            }
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            if (!jSONObject.has(key)) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return jSONObject.optString(key);
            }
        }
        return null;
    }
}
