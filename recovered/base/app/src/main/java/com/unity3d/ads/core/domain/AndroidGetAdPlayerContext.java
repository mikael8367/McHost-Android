package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.core.properties.SdkProperties;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetAdPlayerContext {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_GAME_ID = "gameId";
    private final DeviceInfoRepository deviceInfoRepository;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidGetAdPlayerContext(DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository) {
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(sessionRepository, "sessionRepository");
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
    }

    public final Map<String, Object> invoke() {
        String gameId = this.sessionRepository.getGameId();
        if (gameId == null) {
            gameId = "";
        }
        return z.p0(new vf.g("bundleId", this.deviceInfoRepository.getAppName()), new vf.g("bundleVersion", this.deviceInfoRepository.getBundleVersion()), new vf.g("webviewHash", "unknown"), new vf.g("sdkVersion", Integer.valueOf(SdkProperties.getVersionCode())), new vf.g("sdkVersionName", SdkProperties.getVersionName()), new vf.g("osVersion", this.deviceInfoRepository.getOsVersion()), new vf.g("systemLanguage", Locale.getDefault().toString()), new vf.g("deviceModel", this.deviceInfoRepository.getModel()), new vf.g("limitAdTracking", Boolean.valueOf(this.deviceInfoRepository.getLimitedTracking())), new vf.g("maxVolume", Double.valueOf(this.deviceInfoRepository.getMaxVolume())), new vf.g(KEY_GAME_ID, gameId));
    }
}
