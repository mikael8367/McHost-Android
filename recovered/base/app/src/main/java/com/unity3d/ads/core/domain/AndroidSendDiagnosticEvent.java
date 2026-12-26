package com.unity3d.ads.core.domain;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.datasource.LifecycleDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventRequest;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import sg.k;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidSendDiagnosticEvent implements SendDiagnosticEvent {
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventRequest getDiagnosticEventRequest;
    private final LifecycleDataSource lifecycleDataSource;
    private final MediationRepository mediationRepository;

    public AndroidSendDiagnosticEvent(DiagnosticEventRepository diagnosticEventRepository, GetDiagnosticEventRequest getDiagnosticEventRequest, LifecycleDataSource lifecycleDataSource, MediationRepository mediationRepository) {
        m.f(diagnosticEventRepository, "diagnosticEventRepository");
        m.f(getDiagnosticEventRequest, "getDiagnosticEventRequest");
        m.f(lifecycleDataSource, "lifecycleDataSource");
        m.f(mediationRepository, "mediationRepository");
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.getDiagnosticEventRequest = getDiagnosticEventRequest;
        this.lifecycleDataSource = lifecycleDataSource;
        this.mediationRepository = mediationRepository;
    }

    private final void sendEvent(DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d10, Map<String, String> map, Map<String, Integer> map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo) {
        MediationInfo mediationInfo2;
        String name;
        String version;
        String adapterVersion;
        UnityAdsLoadOptions loadOptions;
        LoadConfigurationInternal loadConfigurationInternal;
        Boolean boolValueOf = adObject != null ? Boolean.valueOf(adObject.isHeaderBidding()) : null;
        ByteString opportunityId = adObject != null ? adObject.getOpportunityId() : null;
        String placementId = adObject != null ? adObject.getPlacementId() : null;
        DiagnosticEventRequestOuterClass.DiagnosticAdType adType = adObject != null ? adObject.getAdType() : null;
        LinkedHashMap linkedHashMapZ0 = map != null ? z.z0(map) : new LinkedHashMap();
        if (adObject != null && adObject.isOfferwallAd()) {
            linkedHashMapZ0.put("offerwall", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        }
        if ((adObject != null ? adObject.getWebViewLessLoadingRequiredData() : null) != null) {
            linkedHashMapZ0.put("webviewless", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        }
        linkedHashMapZ0.put("app_active", String.valueOf(this.lifecycleDataSource.appIsForeground()));
        if (mediationInfo == null) {
            mediationInfo2 = (adObject == null || (loadOptions = adObject.getLoadOptions()) == null || (loadConfigurationInternal = loadOptions.loadConfiguration) == null) ? null : loadConfigurationInternal.getMediationInfo();
        } else {
            mediationInfo2 = mediationInfo;
        }
        if (mediationInfo2 == null || (name = mediationInfo2.getName()) == null) {
            name = this.mediationRepository.getName();
        }
        if (name != null) {
            if (k.s0(name)) {
                name = null;
            }
            if (name != null) {
            }
        }
        if (mediationInfo2 == null || (version = mediationInfo2.getVersion()) == null) {
            version = this.mediationRepository.getVersion();
        }
        if (version != null) {
            if (k.s0(version)) {
                version = null;
            }
            if (version != null) {
            }
        }
        if (mediationInfo2 == null || (adapterVersion = mediationInfo2.getAdapterVersion()) == null) {
            adapterVersion = this.mediationRepository.getAdapterVersion();
        }
        if (adapterVersion != null) {
            String str2 = k.s0(adapterVersion) ? null : adapterVersion;
            if (str2 != null) {
                linkedHashMapZ0.put("mediation_adapter_version", str2);
            }
        }
        this.diagnosticEventRepository.addDiagnosticEvent(this.getDiagnosticEventRequest.invoke(diagnosticEventType, str, linkedHashMapZ0, map2, d10, boolValueOf, opportunityId, placementId, adType, num, byteString));
    }

    public static /* synthetic */ void sendEvent$default(AndroidSendDiagnosticEvent androidSendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d10, Map map, Map map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            str = null;
        }
        if ((i4 & 256) != 0) {
            mediationInfo = null;
        }
        androidSendDiagnosticEvent.sendEvent(diagnosticEventType, str, d10, map, map2, adObject, num, byteString, mediationInfo);
    }

    @Override // com.unity3d.ads.core.domain.SendDiagnosticEvent
    public void invoke(String event, Double d10, Map<String, String> map, Map<String, Integer> map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo) {
        m.f(event, "event");
        sendEvent(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_CUSTOM, event, d10, map, map2, adObject, num, byteString, mediationInfo);
    }

    @Override // com.unity3d.ads.core.domain.SendDiagnosticEvent
    public void invoke(DiagnosticEventRequestOuterClass.DiagnosticEventType event, Double d10, Map<String, String> map, Map<String, Integer> map2, AdObject adObject, Integer num, ByteString byteString, MediationInfo mediationInfo) {
        m.f(event, "event");
        sendEvent$default(this, event, null, d10, map, map2, adObject, num, byteString, mediationInfo, 2, null);
    }
}
