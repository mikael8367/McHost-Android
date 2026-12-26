package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetUniversalRequestCommonAttributes implements GetUniversalRequestCommonAttributes {
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final SessionRepository sessionRepository;

    public AndroidGetUniversalRequestCommonAttributes(SessionRepository sessionRepository, CoherenceLibraryManager coherenceLibraryManager) {
        m.f(sessionRepository, "sessionRepository");
        m.f(coherenceLibraryManager, "coherenceLibraryManager");
        this.sessionRepository = sessionRepository;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    @Override // com.unity3d.ads.core.domain.GetUniversalRequestCommonAttributes
    public ByteString invoke(boolean z2) {
        if (!this.sessionRepository.getNativeConfiguration().getFeatureFlags().getEnableDataLibraryRequestAttributes()) {
            return null;
        }
        byte[] commonAttributes = this.coherenceLibraryManager.getCommonAttributes(!z2 ? 1 : 0);
        if (commonAttributes != null) {
            return ByteString.copyFrom(commonAttributes);
        }
        return null;
    }
}
