package com.unity3d.ads.core.domain.adquality;

import com.google.protobuf.ByteString;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.unity3d.ads.adplayer.g;
import com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.StringExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import kotlin.jvm.internal.m;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidUpdateAdQualitySessionToken implements UpdateAdQualitySessionToken {
    private final AdQualityVersionDataSource adQualityVersionDataSource;
    private final Logger logger;

    public AndroidUpdateAdQualitySessionToken(Logger logger, AdQualityVersionDataSource adQualityVersionDataSource) {
        m.f(logger, "logger");
        m.f(adQualityVersionDataSource, "adQualityVersionDataSource");
        this.logger = logger;
        this.adQualityVersionDataSource = adQualityVersionDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$lambda$0(String str) {
        return f0.o("Ad Quality SDK version ", str, " is below minimum 9.5.1, skipping session token update");
    }

    @Override // com.unity3d.ads.core.domain.adquality.UpdateAdQualitySessionToken
    public void invoke(ByteString sessionToken) {
        m.f(sessionToken, "sessionToken");
        String strInvoke = this.adQualityVersionDataSource.invoke();
        if (strInvoke == null) {
            return;
        }
        if (StringExtensionsKt.compareVersion(strInvoke, "9.5.1") < 0) {
            this.logger.debug(new g(strInvoke, 1));
            return;
        }
        try {
            IronSourceAdQuality.getInstance().setMetaData("uads_session_token", ProtobufExtensionsKt.toBase64$default(sessionToken, false, 1, null));
        } catch (Throwable th2) {
            this.logger.error("Ad Quality SDK setMetaData failed", th2);
        }
    }
}
