package com.unity3d.ads.core.data.datasource;

import af.y;
import cf.j5;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.unity3d.ads.core.log.Logger;
import kotlin.jvm.internal.m;
import sg.k;
import vf.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidAdQualityVersionDataSource implements AdQualityVersionDataSource {
    private final d cachedVersion$delegate;
    private final Logger logger;

    public AndroidAdQualityVersionDataSource(Logger logger) {
        m.f(logger, "logger");
        this.logger = logger;
        this.cachedVersion$delegate = j5.z(new y(this, 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$4(AndroidAdQualityVersionDataSource androidAdQualityVersionDataSource) {
        try {
            String sDKVersion = IronSourceAdQuality.getSDKVersion();
            if (sDKVersion == null || k.s0(sDKVersion)) {
                return null;
            }
            return sDKVersion;
        } catch (ClassNotFoundException e10) {
            androidAdQualityVersionDataSource.logger.debug(new y(e10, 11));
            return null;
        } catch (NoClassDefFoundError e11) {
            androidAdQualityVersionDataSource.logger.debug(new y(e11, 10));
            return null;
        } catch (NoSuchMethodError e12) {
            androidAdQualityVersionDataSource.logger.debug(new y(e12, 12));
            return null;
        } catch (Throwable th2) {
            androidAdQualityVersionDataSource.logger.error("Failed to get Ad Quality version", th2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$4$lambda$1(NoClassDefFoundError noClassDefFoundError) {
        return "Ad Quality SDK not available: " + noClassDefFoundError.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$4$lambda$2(ClassNotFoundException classNotFoundException) {
        return "Ad Quality SDK not available: " + classNotFoundException.getMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$4$lambda$3(NoSuchMethodError noSuchMethodError) {
        return "Ad Quality SDK not available: " + noSuchMethodError.getMessage();
    }

    private final String getCachedVersion() {
        return (String) this.cachedVersion$delegate.getValue();
    }

    @Override // com.unity3d.ads.core.data.datasource.AdQualityVersionDataSource
    public String invoke() {
        return getCachedVersion();
    }
}
