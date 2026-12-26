package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidShouldUseFastInit implements ShouldUseFastInit {
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;

    public AndroidShouldUseFastInit(MediationTraitsMetadataReader mediationTraitsMetadataReader) {
        m.f(mediationTraitsMetadataReader, "mediationTraitsMetadataReader");
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
    }

    @Override // com.unity3d.ads.core.domain.ShouldUseFastInit
    public boolean invoke() {
        Boolean booleanTrait = this.mediationTraitsMetadataReader.getBooleanTrait(MediationTraitsMetadataReader.USE_FAST_INIT);
        if (booleanTrait != null) {
            return booleanTrait.booleanValue();
        }
        return false;
    }
}
