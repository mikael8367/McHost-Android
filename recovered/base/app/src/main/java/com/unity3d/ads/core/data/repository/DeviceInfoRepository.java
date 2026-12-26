package com.unity3d.ads.core.data.repository;

import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.v1.PiiOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.List;
import xg.g;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface DeviceInfoRepository {
    StaticDeviceInfoOuterClass.StaticDeviceInfo cachedStaticDeviceInfo();

    DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfoWithAccelerometer();

    q0 getAllowedPii();

    String getAnalyticsUserId();

    String getAppName();

    Object getAuidByteString(ag.c cVar);

    Object getAuidString(ag.c cVar);

    double getBatteryLevel();

    int getBatteryStatus();

    String getBundleVersion();

    DynamicDeviceInfoOuterClass.ConnectionType getConnectionType();

    String getConnectionTypeStr();

    int getCurrentUiTheme();

    DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo();

    boolean getHasInternet();

    Object getIdfi(ag.c cVar);

    String getInstallSource();

    String getLanguage();

    boolean getLimitedTracking();

    List<String> getLocaleList();

    String getManufacturer();

    double getMaxVolume();

    String getModel();

    String getNetworkOperator();

    String getOrientation();

    String getOsVersion();

    PiiOuterClass.Pii getPiiData();

    int getRingerMode();

    int getScreenHeight();

    int getScreenWidth();

    long getSystemBootTime();

    long getTotalDiskSpace();

    long getTotalRamMemory();

    Object getUnityBuildGuid(ag.c cVar);

    double getVolume();

    g getVolumeSettingsChange();

    Object staticDeviceInfo(ag.c cVar);
}
