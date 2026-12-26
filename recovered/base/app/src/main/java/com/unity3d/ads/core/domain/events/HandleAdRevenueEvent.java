package com.unity3d.ads.core.domain.events;

import cg.c;
import cg.e;
import com.unity3d.ads.core.data.repository.AdRevenueRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleAdRevenueEvent {
    private final AdRevenueRepository adRevenueRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetAdRevenueEventData getAdRevenueEventData;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.events.HandleAdRevenueEvent$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.events.HandleAdRevenueEvent", f = "HandleAdRevenueEvent.kt", l = {26, 32}, m = "invoke")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HandleAdRevenueEvent.this.invoke(null, null, null, this);
        }
    }

    public HandleAdRevenueEvent(AdRevenueRepository adRevenueRepository, DeviceInfoRepository deviceInfoRepository, GetAdRevenueEventData getAdRevenueEventData) {
        m.f(adRevenueRepository, "adRevenueRepository");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(getAdRevenueEventData, "getAdRevenueEventData");
        this.adRevenueRepository = adRevenueRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.getAdRevenueEventData = getAdRevenueEventData;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00be, code lost:
    
        if (r9.emit(r8, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(com.unity3d.ads.core.data.model.AdRevenueData r8, gatewayprotocol.v1.ClientInfoOuterClass.MediationProvider r9, com.unity3d.ads.core.data.model.AdRevenueOrigin r10, ag.c r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.unity3d.ads.core.domain.events.HandleAdRevenueEvent.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r11
            com.unity3d.ads.core.domain.events.HandleAdRevenueEvent$invoke$1 r0 = (com.unity3d.ads.core.domain.events.HandleAdRevenueEvent.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.events.HandleAdRevenueEvent$invoke$1 r0 = new com.unity3d.ads.core.domain.events.HandleAdRevenueEvent$invoke$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            bg.a r1 = bg.a.f2840a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L53
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            cf.n5.y(r11)
            goto Lc1
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            java.lang.Object r8 = r0.L$5
            gatewayprotocol.v1.AdRevenueEventRequestKt$Dsl r8 = (gatewayprotocol.v1.AdRevenueEventRequestKt.Dsl) r8
            java.lang.Object r9 = r0.L$4
            gatewayprotocol.v1.AdRevenueEventRequestKt$Dsl r9 = (gatewayprotocol.v1.AdRevenueEventRequestKt.Dsl) r9
            java.lang.Object r10 = r0.L$3
            gatewayprotocol.v1.AdRevenueEventRequestKt$Dsl r10 = (gatewayprotocol.v1.AdRevenueEventRequestKt.Dsl) r10
            java.lang.Object r2 = r0.L$2
            com.unity3d.ads.core.data.model.AdRevenueOrigin r2 = (com.unity3d.ads.core.data.model.AdRevenueOrigin) r2
            java.lang.Object r4 = r0.L$1
            gatewayprotocol.v1.ClientInfoOuterClass$MediationProvider r4 = (gatewayprotocol.v1.ClientInfoOuterClass.MediationProvider) r4
            java.lang.Object r5 = r0.L$0
            com.unity3d.ads.core.data.model.AdRevenueData r5 = (com.unity3d.ads.core.data.model.AdRevenueData) r5
            cf.n5.y(r11)
            r6 = r11
            r11 = r10
            r10 = r2
            r2 = r6
            goto L80
        L53:
            cf.n5.y(r11)
            gatewayprotocol.v1.AdRevenueEventRequestKt$Dsl$Companion r11 = gatewayprotocol.v1.AdRevenueEventRequestKt.Dsl.Companion
            gatewayprotocol.v1.AdRevenueEventRequestOuterClass$AdRevenueEventRequest$Builder r2 = gatewayprotocol.v1.AdRevenueEventRequestOuterClass.AdRevenueEventRequest.newBuilder()
            java.lang.String r5 = "newBuilder(...)"
            kotlin.jvm.internal.m.e(r2, r5)
            gatewayprotocol.v1.AdRevenueEventRequestKt$Dsl r11 = r11._create(r2)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r2 = r7.deviceInfoRepository
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.L$3 = r11
            r0.L$4 = r11
            r0.L$5 = r11
            r0.label = r4
            java.lang.Object r2 = r2.staticDeviceInfo(r0)
            if (r2 != r1) goto L7c
            goto Lc0
        L7c:
            r5 = r8
            r4 = r9
            r8 = r11
            r9 = r8
        L80:
            gatewayprotocol.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo r2 = (gatewayprotocol.v1.StaticDeviceInfoOuterClass.StaticDeviceInfo) r2
            r8.setStaticDeviceInfo(r2)
            com.unity3d.ads.core.data.repository.DeviceInfoRepository r8 = r7.deviceInfoRepository
            gatewayprotocol.v1.DynamicDeviceInfoOuterClass$DynamicDeviceInfo r8 = r8.getDynamicDeviceInfo()
            r9.setDynamicDeviceInfo(r8)
            r9.setMediationProvider(r4)
            gatewayprotocol.v1.AdRevenueEventRequestOuterClass$AdRevenueOrigin r8 = com.unity3d.ads.core.domain.events.HandleAdRevenueEventKt.access$toProto(r10)
            r9.setAdRevenueOrigin(r8)
            com.unity3d.ads.core.domain.events.GetAdRevenueEventData r8 = r7.getAdRevenueEventData
            gatewayprotocol.v1.AdRevenueEventRequestOuterClass$AdRevenueData r8 = r8.invoke(r5)
            r9.setAdRevenueData(r8)
            gatewayprotocol.v1.AdRevenueEventRequestOuterClass$AdRevenueEventRequest r8 = r11._build()
            com.unity3d.ads.core.data.repository.AdRevenueRepository r9 = r7.adRevenueRepository
            xg.p0 r9 = r9.getAdRevenueEvents()
            r10 = 0
            r0.L$0 = r10
            r0.L$1 = r10
            r0.L$2 = r10
            r0.L$3 = r10
            r0.L$4 = r10
            r0.L$5 = r10
            r0.label = r3
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto Lc1
        Lc0:
            return r1
        Lc1:
            vf.r r8 = vf.r.f34459a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.HandleAdRevenueEvent.invoke(com.unity3d.ads.core.data.model.AdRevenueData, gatewayprotocol.v1.ClientInfoOuterClass$MediationProvider, com.unity3d.ads.core.data.model.AdRevenueOrigin, ag.c):java.lang.Object");
    }
}
