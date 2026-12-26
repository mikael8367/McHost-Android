package com.unity3d.ads.core.data.datasource;

import ag.c;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface StaticDeviceInfoDataSource {
    Object fetch(List<String> list, c cVar);

    StaticDeviceInfoOuterClass.StaticDeviceInfo fetchCached();

    String getAnalyticsUserId();

    String getAppName();

    Object getAuid(c cVar);

    String getBundleVersion();

    Object getIdfi(c cVar);

    String getInstallSource();

    String getManufacturer();

    String getModel();

    String getOsVersion();

    long getSystemBootTime();

    long getTotalDiskSpace();

    long getTotalRamMemory();

    Object getUnityBuildGuid(c cVar);
}
