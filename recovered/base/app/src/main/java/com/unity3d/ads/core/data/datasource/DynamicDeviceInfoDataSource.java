package com.unity3d.ads.core.data.datasource;

import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import java.util.List;
import xg.g;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface DynamicDeviceInfoDataSource {
    DynamicDeviceInfoOuterClass.DynamicDeviceInfo fetch(boolean z2);

    double getBatteryLevel();

    int getBatteryStatus();

    DynamicDeviceInfoOuterClass.ConnectionType getConnectionType();

    String getConnectionTypeStr();

    int getCurrentUiTheme();

    String getLanguage();

    List<String> getLocaleList();

    double getMaxVolume();

    String getNetworkOperator();

    String getOrientation();

    int getRingerMode();

    int getScreenHeight();

    int getScreenWidth();

    double getVolume();

    g getVolumeSettingsChange();

    boolean hasInternet();

    boolean isLimitAdTrackingEnabled();
}
