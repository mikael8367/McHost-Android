package com.unity3d.ads.core.data.model;

import com.unity3d.ads.LogLevel;
import com.unity3d.ads.MediationInfo;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;
import s.f0;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class InitializationConfigurationInternal {
    private final Map<String, String> extras;
    private final String gameId;
    private final boolean isTestModeEnabled;
    private final LogLevel logLevel;
    private final MediationInfo mediationInfo;

    public InitializationConfigurationInternal(String gameId, boolean z2, LogLevel logLevel, Map<String, String> extras, MediationInfo mediationInfo) {
        m.f(gameId, "gameId");
        m.f(logLevel, "logLevel");
        m.f(extras, "extras");
        this.gameId = gameId;
        this.isTestModeEnabled = z2;
        this.logLevel = logLevel;
        this.extras = extras;
        this.mediationInfo = mediationInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InitializationConfigurationInternal copy$default(InitializationConfigurationInternal initializationConfigurationInternal, String str, boolean z2, LogLevel logLevel, Map map, MediationInfo mediationInfo, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = initializationConfigurationInternal.gameId;
        }
        if ((i4 & 2) != 0) {
            z2 = initializationConfigurationInternal.isTestModeEnabled;
        }
        if ((i4 & 4) != 0) {
            logLevel = initializationConfigurationInternal.logLevel;
        }
        if ((i4 & 8) != 0) {
            map = initializationConfigurationInternal.extras;
        }
        if ((i4 & 16) != 0) {
            mediationInfo = initializationConfigurationInternal.mediationInfo;
        }
        MediationInfo mediationInfo2 = mediationInfo;
        LogLevel logLevel2 = logLevel;
        return initializationConfigurationInternal.copy(str, z2, logLevel2, map, mediationInfo2);
    }

    public final String component1() {
        return this.gameId;
    }

    public final boolean component2() {
        return this.isTestModeEnabled;
    }

    public final LogLevel component3() {
        return this.logLevel;
    }

    public final Map<String, String> component4() {
        return this.extras;
    }

    public final MediationInfo component5() {
        return this.mediationInfo;
    }

    public final InitializationConfigurationInternal copy(String gameId, boolean z2, LogLevel logLevel, Map<String, String> extras, MediationInfo mediationInfo) {
        m.f(gameId, "gameId");
        m.f(logLevel, "logLevel");
        m.f(extras, "extras");
        return new InitializationConfigurationInternal(gameId, z2, logLevel, extras, mediationInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InitializationConfigurationInternal)) {
            return false;
        }
        InitializationConfigurationInternal initializationConfigurationInternal = (InitializationConfigurationInternal) obj;
        return m.a(this.gameId, initializationConfigurationInternal.gameId) && this.isTestModeEnabled == initializationConfigurationInternal.isTestModeEnabled && this.logLevel == initializationConfigurationInternal.logLevel && m.a(this.extras, initializationConfigurationInternal.extras) && m.a(this.mediationInfo, initializationConfigurationInternal.mediationInfo);
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getGameId() {
        return this.gameId;
    }

    public final LogLevel getLogLevel() {
        return this.logLevel;
    }

    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public int hashCode() {
        int iC = c.c((this.logLevel.hashCode() + f0.f(this.gameId.hashCode() * 31, 31, this.isTestModeEnabled)) * 31, 31, this.extras);
        MediationInfo mediationInfo = this.mediationInfo;
        return iC + (mediationInfo == null ? 0 : mediationInfo.hashCode());
    }

    public final boolean isTestModeEnabled() {
        return this.isTestModeEnabled;
    }

    public String toString() {
        return "InitializationConfigurationInternal(gameId=" + this.gameId + ", isTestModeEnabled=" + this.isTestModeEnabled + ", logLevel=" + this.logLevel + ", extras=" + this.extras + ", mediationInfo=" + this.mediationInfo + ')';
    }

    public /* synthetic */ InitializationConfigurationInternal(String str, boolean z2, LogLevel logLevel, Map map, MediationInfo mediationInfo, int i4, g gVar) {
        this(str, z2, (i4 & 4) != 0 ? LogLevel.INFO : logLevel, (i4 & 8) != 0 ? u.f35061a : map, (i4 & 16) != 0 ? null : mediationInfo);
    }
}
