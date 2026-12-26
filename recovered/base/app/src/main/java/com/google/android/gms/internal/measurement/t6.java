package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public interface t6 extends IInterface {
    void beginAdUnitExposure(String str, long j);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j);

    void endAdUnitExposure(String str, long j);

    void generateEventId(v6 v6Var);

    void getAppInstanceId(v6 v6Var);

    void getCachedAppInstanceId(v6 v6Var);

    void getConditionalUserProperties(String str, String str2, v6 v6Var);

    void getCurrentScreenClass(v6 v6Var);

    void getCurrentScreenName(v6 v6Var);

    void getGmpAppId(v6 v6Var);

    void getMaxUserProperties(String str, v6 v6Var);

    void getSessionId(v6 v6Var);

    void getTestFlag(v6 v6Var, int i4);

    void getUserProperties(String str, String str2, boolean z2, v6 v6Var);

    void initForTests(Map map);

    void initialize(e9.a aVar, d7 d7Var, long j);

    void initializeWithElapsedTime(e9.a aVar, d7 d7Var, long j, long j10);

    void isDataCollectionEnabled(v6 v6Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z8, long j);

    void logEventAndBundle(String str, String str2, Bundle bundle, v6 v6Var, long j);

    void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z2, boolean z8, long j, long j10);

    void logHealthData(int i4, String str, e9.a aVar, e9.a aVar2, e9.a aVar3);

    void onActivityCreated(e9.a aVar, Bundle bundle, long j);

    void onActivityCreatedByScionActivityInfo(f7 f7Var, Bundle bundle, long j);

    void onActivityDestroyed(e9.a aVar, long j);

    void onActivityDestroyedByScionActivityInfo(f7 f7Var, long j);

    void onActivityPaused(e9.a aVar, long j);

    void onActivityPausedByScionActivityInfo(f7 f7Var, long j);

    void onActivityResumed(e9.a aVar, long j);

    void onActivityResumedByScionActivityInfo(f7 f7Var, long j);

    void onActivitySaveInstanceState(e9.a aVar, v6 v6Var, long j);

    void onActivitySaveInstanceStateByScionActivityInfo(f7 f7Var, v6 v6Var, long j);

    void onActivityStarted(e9.a aVar, long j);

    void onActivityStartedByScionActivityInfo(f7 f7Var, long j);

    void onActivityStopped(e9.a aVar, long j);

    void onActivityStoppedByScionActivityInfo(f7 f7Var, long j);

    void performAction(Bundle bundle, v6 v6Var, long j);

    void registerOnMeasurementEventListener(z6 z6Var);

    void resetAnalyticsData(long j);

    void resetAnalyticsDataWithElapsedTime(long j, long j10);

    void retrieveAndUploadBatches(x6 x6Var);

    void setConditionalUserProperty(Bundle bundle, long j);

    void setConsent(Bundle bundle, long j);

    void setConsentThirdParty(Bundle bundle, long j);

    void setCurrentScreen(e9.a aVar, String str, String str2, long j);

    void setCurrentScreenByScionActivityInfo(f7 f7Var, String str, String str2, long j);

    void setDataCollectionEnabled(boolean z2);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(z6 z6Var);

    void setInstanceIdProvider(c7 c7Var);

    void setMeasurementEnabled(boolean z2, long j);

    void setMinimumSessionDuration(long j);

    void setSessionTimeoutDuration(long j);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j);

    void setUserProperty(String str, String str2, e9.a aVar, boolean z2, long j);

    void unregisterOnMeasurementEventListener(z6 z6Var);
}
