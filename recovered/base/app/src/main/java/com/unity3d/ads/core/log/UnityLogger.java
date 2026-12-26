package com.unity3d.ads.core.log;

import android.util.Log;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CreateFile;
import kg.a;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class UnityLogger implements Logger {
    public static final Companion Companion = new Companion(null);
    private static final String LOG_TAG = "UnityAds";
    private LogLevelInternal _fileLogLevel;
    private LogLevelInternal _userLogLevel;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public UnityLogger(SessionRepository sessionRepository, CreateFile createFile) {
        m.f(sessionRepository, "sessionRepository");
        m.f(createFile, "createFile");
        this.sessionRepository = sessionRepository;
        this._userLogLevel = LogLevelInternal.INFO;
        try {
            if (createFile.invoke("/data/local/tmp/UnityAdsForceDebugMode").exists()) {
                this._fileLogLevel = LogLevelInternal.TRACE;
                debug("Unity logger initialized in TRACE mode");
            }
        } catch (Throwable unused) {
            Log.w(LOG_TAG, "An issue occurred reading: /data/local/tmp/UnityAdsForceDebugMode");
        }
    }

    private final boolean canLog(int i4) {
        return i4 >= getLogLevel().toAndroidLogLevel();
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void debug(String message) {
        m.f(message, "message");
        if (canLog(3)) {
            Log.d(LOG_TAG, message);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void error(String message, Throwable th2) {
        m.f(message, "message");
        if (canLog(6)) {
            Log.e(LOG_TAG, message, th2);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public LogLevelInternal getLogLevel() {
        if (this.sessionRepository.isNativeConfigReady() && this.sessionRepository.getNativeConfiguration().getDebugSettings().getEnableTracing()) {
            return LogLevelInternal.TRACE;
        }
        LogLevelInternal logLevelInternal = this._fileLogLevel;
        return logLevelInternal == null ? this._userLogLevel : logLevelInternal;
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void info(String message) {
        m.f(message, "message");
        if (canLog(4)) {
            Log.i(LOG_TAG, message);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void setLogLevel(LogLevelInternal value) {
        m.f(value, "value");
        this._userLogLevel = value;
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void trace(String message, Throwable th2) {
        m.f(message, "message");
        if (canLog(2)) {
            Log.v(LOG_TAG, message, th2);
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void debug(a fb2) {
        m.f(fb2, "fb");
        if (canLog(3)) {
            debug((String) fb2.invoke());
        }
    }

    @Override // com.unity3d.ads.core.log.Logger
    public void trace(a fb2) {
        m.f(fb2, "fb");
        if (canLog(2)) {
            Log.v(LOG_TAG, (String) fb2.invoke());
        }
    }
}
