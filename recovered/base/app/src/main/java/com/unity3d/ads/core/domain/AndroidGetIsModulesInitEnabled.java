package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.InitializationConfigurationInternal;
import com.unity3d.ads.core.data.repository.SessionRepository;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetIsModulesInitEnabled implements GetIsModulesInitEnabled {
    public static final Companion Companion = new Companion(null);
    public static final String ENABLE_MODULES_INIT_KEY = "enable_modules_init";
    public static final String ENABLE_MODULES_INIT_VALUE = "true";
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidGetIsModulesInitEnabled(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    @Override // com.unity3d.ads.core.domain.GetIsModulesInitEnabled
    public boolean invoke() {
        Map<String, String> extras;
        InitializationConfigurationInternal initializationConfiguration = this.sessionRepository.getInitializationConfiguration();
        return m.a((initializationConfiguration == null || (extras = initializationConfiguration.getExtras()) == null) ? null : extras.get(ENABLE_MODULES_INIT_KEY), ENABLE_MODULES_INIT_VALUE);
    }
}
