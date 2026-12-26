package com.unity3d.ads.core.domain;

import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidBuildHeaderBiddingToken implements BuildHeaderBiddingToken {
    private final AwaitInitialization awaitInitialization;
    private final CampaignRepository campaignRepository;
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final DeviceInfoRepository deviceInfoRepository;
    private final c0 deviceInfoScope;
    private final GetByteStringId generateId;
    private final GetClientInfo getClientInfo;
    private final GetInitializationData getInitializationData;
    private final GetInitializationState getInitializationState;
    private final GetLimitedSessionToken getLimitedSessionToken;
    private final GetSharedDataTimestamps getTimestamps;
    private final MediationInfoConverter mediationInfoConverter;
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;
    private final OfferwallManager offerwallManager;
    private final SessionRepository sessionRepository;
    private final ShouldUseFastInit shouldUseFastInit;
    private final TcfRepository tcfRepository;
    private final AndroidTestDataInfo testDataInfo;
    private final WarmNonInitSignals warmNonInitSignals;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2", f = "AndroidBuildHeaderBiddingToken.kt", l = {93, 101, 101, 102, 105, 115, 118, 120, 120}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ TokenConfiguration $tokenConfiguration;
        final /* synthetic */ int $tokenNumber;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i4, TokenConfiguration tokenConfiguration, ag.c cVar) {
            super(2, cVar);
            this.$tokenNumber = i4;
            this.$tokenConfiguration = tokenConfiguration;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = AndroidBuildHeaderBiddingToken.this.new AnonymousClass2(this.$tokenNumber, this.$tokenConfiguration, cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:106:0x041f  */
        /* JADX WARN: Code duplicated, block: B:109:0x0439  */
        /* JADX WARN: Code duplicated, block: B:112:0x0444  */
        /* JADX WARN: Code duplicated, block: B:115:0x0459  */
        /* JADX WARN: Code duplicated, block: B:119:0x0461  */
        /* JADX WARN: Code duplicated, block: B:120:0x0464  */
        /* JADX WARN: Code duplicated, block: B:124:0x047f  */
        /* JADX WARN: Code duplicated, block: B:127:0x0492  */
        /* JADX WARN: Code duplicated, block: B:129:0x049f  */
        /* JADX WARN: Code duplicated, block: B:133:0x04c1  */
        /* JADX WARN: Code duplicated, block: B:138:0x04dc  */
        /* JADX WARN: Code duplicated, block: B:54:0x0297  */
        /* JADX WARN: Code duplicated, block: B:57:0x02a4  */
        /* JADX WARN: Code duplicated, block: B:60:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:63:0x02f1  */
        /* JADX WARN: Code duplicated, block: B:66:0x02f9  */
        /* JADX WARN: Code duplicated, block: B:67:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:68:0x0305  */
        /* JADX WARN: Code duplicated, block: B:75:0x0338  */
        /* JADX WARN: Code duplicated, block: B:78:0x0353  */
        /* JADX WARN: Code duplicated, block: B:82:0x0360  */
        /* JADX WARN: Code duplicated, block: B:83:0x0361 A[PHI: r2 r3 r5 r8 r10 r11 r12
          0x0361: PHI (r2v15 int) = (r2v12 int), (r2v18 int) binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]
          0x0361: PHI (r3v13 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) = (r3v8 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl), (r3v21 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]
          0x0361: PHI (r5v18 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) = (r5v12 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl), (r5v30 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]
          0x0361: PHI (r8v9 long) = (r8v6 long), (r8v13 long) binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]
          0x0361: PHI (r10v40 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) = (r10v36 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl), (r10v42 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]
          0x0361: PHI (r11v21 com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken) = 
          (r11v17 com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken)
          (r11v23 com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken)
         binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]
          0x0361: PHI (r12v19 ug.h0) = (r12v15 ug.h0), (r12v21 ug.h0) binds: [B:82:0x0360, B:80:0x0356] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:86:0x037b  */
        /* JADX WARN: Code duplicated, block: B:88:0x0393  */
        /* JADX WARN: Code duplicated, block: B:91:0x03ba  */
        /* JADX WARN: Code duplicated, block: B:96:0x03e8  */
        /* JADX WARN: Code duplicated, block: B:98:0x03f2  */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0329, code lost:
        
            if (r4 == r1) goto L123;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 1294
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidBuildHeaderBiddingToken(GetByteStringId generateId, GetClientInfo getClientInfo, GetSharedDataTimestamps getTimestamps, GetLimitedSessionToken getLimitedSessionToken, GetInitializationData getInitializationData, GetInitializationState getInitializationState, AwaitInitialization awaitInitialization, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, CampaignRepository campaignRepository, TcfRepository tcfRepository, AndroidTestDataInfo testDataInfo, OfferwallManager offerwallManager, MediationInfoConverter mediationInfoConverter, MediationTraitsMetadataReader mediationTraitsMetadataReader, WarmNonInitSignals warmNonInitSignals, ShouldUseFastInit shouldUseFastInit, c0 deviceInfoScope, CoherenceLibraryManager coherenceLibraryManager) {
        m.f(generateId, "generateId");
        m.f(getClientInfo, "getClientInfo");
        m.f(getTimestamps, "getTimestamps");
        m.f(getLimitedSessionToken, "getLimitedSessionToken");
        m.f(getInitializationData, "getInitializationData");
        m.f(getInitializationState, "getInitializationState");
        m.f(awaitInitialization, "awaitInitialization");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(sessionRepository, "sessionRepository");
        m.f(campaignRepository, "campaignRepository");
        m.f(tcfRepository, "tcfRepository");
        m.f(testDataInfo, "testDataInfo");
        m.f(offerwallManager, "offerwallManager");
        m.f(mediationInfoConverter, "mediationInfoConverter");
        m.f(mediationTraitsMetadataReader, "mediationTraitsMetadataReader");
        m.f(warmNonInitSignals, "warmNonInitSignals");
        m.f(shouldUseFastInit, "shouldUseFastInit");
        m.f(deviceInfoScope, "deviceInfoScope");
        m.f(coherenceLibraryManager, "coherenceLibraryManager");
        this.generateId = generateId;
        this.getClientInfo = getClientInfo;
        this.getTimestamps = getTimestamps;
        this.getLimitedSessionToken = getLimitedSessionToken;
        this.getInitializationData = getInitializationData;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
        this.tcfRepository = tcfRepository;
        this.testDataInfo = testDataInfo;
        this.offerwallManager = offerwallManager;
        this.mediationInfoConverter = mediationInfoConverter;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.warmNonInitSignals = warmNonInitSignals;
        this.shouldUseFastInit = shouldUseFastInit;
        this.deviceInfoScope = deviceInfoScope;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    @Override // com.unity3d.ads.core.domain.BuildHeaderBiddingToken
    public Object invoke(int i4, TokenConfiguration tokenConfiguration, ag.c cVar) {
        return e0.m(new AnonymousClass2(i4, tokenConfiguration, null), cVar);
    }
}
