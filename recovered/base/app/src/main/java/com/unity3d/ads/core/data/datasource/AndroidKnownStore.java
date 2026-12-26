package com.unity3d.ads.core.data.datasource;

import cf.j3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public enum AndroidKnownStore {
    GOOGLE("com.android.vending"),
    GOOGLE_MARKET("com.google.market"),
    AMAZON("com.amazon.venezia"),
    SAMSUNG("com.sec.android.app.samsungapps"),
    XIAOMI("com.xiaomi.market"),
    HUAWEI("com.huawei.appmarket"),
    OPPO("com.oppo.market"),
    VIVO("com.bbk.appstore"),
    UNKNOWN("unknown");

    private static final /* synthetic */ dg.a $ENTRIES = j3.h(values());
    private final String packageName;

    AndroidKnownStore(String str) {
        this.packageName = str;
    }

    public static dg.a getEntries() {
        return $ENTRIES;
    }

    public final String getPackageName() {
        return this.packageName;
    }
}
