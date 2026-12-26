package com.unity3d.ads.core.data.datasource;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18817c;

    public /* synthetic */ a(int i4, Object obj, Object obj2) {
        this.f18815a = i4;
        this.f18816b = obj;
        this.f18817c = obj2;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18815a) {
            case 0:
                return AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1.invokeSuspend$lambda$0((AndroidDynamicDeviceInfoDataSource) this.f18816b, (AndroidDynamicDeviceInfoDataSource$volumeSettingsChange$1$contentObserver$1) this.f18817c);
            default:
                return MaxAdRevenueListener.onMessageReceived$lambda$0((MaxAdRevenueListener) this.f18816b, (Bundle) this.f18817c);
        }
    }
}
