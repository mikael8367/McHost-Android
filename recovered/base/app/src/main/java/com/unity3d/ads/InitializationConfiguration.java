package com.unity3d.ads;

import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class InitializationConfiguration {
    private final Map<String, String> extras;
    private final String gameId;
    private final boolean isTestModeEnabled;
    private final LogLevel logLevel;
    private final MediationInfo mediationInfo;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {
        private Map<String, String> extras;
        private final String gameId;
        private boolean isTestModeEnabled;
        private LogLevel logLevel;
        private MediationInfo mediationInfo;

        public Builder(String gameId) {
            m.f(gameId, "gameId");
            this.gameId = gameId;
            this.logLevel = LogLevel.INFO;
            this.extras = u.f35061a;
        }

        public final InitializationConfiguration build() {
            return new InitializationConfiguration(this.gameId, this.isTestModeEnabled, this.logLevel, this.extras, this.mediationInfo);
        }

        public final Builder withExtras(Map<String, String> extras) {
            m.f(extras, "extras");
            this.extras = extras;
            return this;
        }

        public final Builder withLogLevel(LogLevel logLevel) {
            m.f(logLevel, "logLevel");
            this.logLevel = logLevel;
            return this;
        }

        public final Builder withMediationInfo(MediationInfo mediationInfo) {
            this.mediationInfo = mediationInfo;
            return this;
        }

        public final Builder withTestMode(boolean z2) {
            this.isTestModeEnabled = z2;
            return this;
        }
    }

    public InitializationConfiguration(String gameId, boolean z2, LogLevel logLevel, Map<String, String> extras, MediationInfo mediationInfo) {
        m.f(gameId, "gameId");
        m.f(logLevel, "logLevel");
        m.f(extras, "extras");
        this.gameId = gameId;
        this.isTestModeEnabled = z2;
        this.logLevel = logLevel;
        this.extras = extras;
        this.mediationInfo = mediationInfo;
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

    public final boolean isTestModeEnabled() {
        return this.isTestModeEnabled;
    }

    public /* synthetic */ InitializationConfiguration(String str, boolean z2, LogLevel logLevel, Map map, MediationInfo mediationInfo, int i4, g gVar) {
        this(str, z2, (i4 & 4) != 0 ? LogLevel.INFO : logLevel, (i4 & 8) != 0 ? u.f35061a : map, (i4 & 16) != 0 ? null : mediationInfo);
    }
}
