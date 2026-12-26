package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidShouldUseLazyStaticDeviceInfo implements ShouldUseLazyStaticDeviceInfo {
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;

    public AndroidShouldUseLazyStaticDeviceInfo(MediationTraitsMetadataReader mediationTraitsMetadataReader) {
        m.f(mediationTraitsMetadataReader, "mediationTraitsMetadataReader");
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
    }

    @Override // com.unity3d.ads.core.domain.ShouldUseLazyStaticDeviceInfo
    public boolean invoke() {
        Boolean booleanTrait = this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.LAZY_STATIC_DEVICE_INFO);
        if (booleanTrait != null) {
            return booleanTrait.booleanValue();
        }
        return false;
    }
}
