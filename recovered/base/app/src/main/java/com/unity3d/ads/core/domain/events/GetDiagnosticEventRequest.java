package com.unity3d.ads.core.domain.events;

import com.google.protobuf.ByteString;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import gatewayprotocol.v1.DiagnosticEventKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.DiagnosticTagKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import wf.z;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class GetDiagnosticEventRequest {
    private final GetSharedDataTimestamps getSharedDataTimestamps;
    private final q0 uniqueId;

    public GetDiagnosticEventRequest(GetSharedDataTimestamps getSharedDataTimestamps) {
        m.f(getSharedDataTimestamps, "getSharedDataTimestamps");
        this.getSharedDataTimestamps = getSharedDataTimestamps;
        this.uniqueId = k.c(-1);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final DiagnosticEventRequestOuterClass.DiagnosticTagType getTag(String str) {
        switch (str.hashCode()) {
            case -2140823688:
                if (str.equals("cache_source")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_CACHE;
                }
                break;
            case -1633575592:
                if (str.equals("mediation_provider")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_MEDIATION_PROVIDER;
                }
                break;
            case -989163880:
                if (str.equals("protocol")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_PROTOCOL;
                }
                break;
            case -896505829:
                if (str.equals("source")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_SOURCE;
                }
                break;
            case 116079:
                if (str.equals("url")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_HOST;
                }
                break;
            case 109757585:
                if (str.equals("state")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_STATE;
                }
                break;
            case 123374419:
                if (str.equals("is_retry")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_IS_RETRY;
                }
                break;
            case 296763041:
                if (str.equals("mediation_adapter_version")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_MEDIATION_ADAPTER_VERSION;
                }
                break;
            case 1162050705:
                if (str.equals("mediation_version")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_MEDIATION_VERSION;
                }
                break;
            case 1439091211:
                if (str.equals("complete_state")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_COMPLETE_STATE;
                }
                break;
            case 2105542229:
                if (str.equals("size_kb")) {
                    return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_SIZE_KB;
                }
                break;
        }
        return DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_CUSTOM;
    }

    private final List<DiagnosticEventRequestOuterClass.DiagnosticTag> getTags(Map<String, String> map, Map<String, Integer> map2) {
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                DiagnosticTagKt.Dsl.Companion companion = DiagnosticTagKt.Dsl.Companion;
                DiagnosticEventRequestOuterClass.DiagnosticTag.Builder builderNewBuilder = DiagnosticEventRequestOuterClass.DiagnosticTag.newBuilder();
                m.e(builderNewBuilder, "newBuilder(...)");
                DiagnosticTagKt.Dsl dsl_create = companion._create(builderNewBuilder);
                DiagnosticEventRequestOuterClass.DiagnosticTagType tag = getTag(entry.getKey());
                dsl_create.setType(tag);
                if (tag == DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_CUSTOM) {
                    dsl_create.setCustomTagType(entry.getKey());
                }
                dsl_create.setStringValue(entry.getValue());
                arrayList2.add(dsl_create._build());
            }
            arrayList.addAll(arrayList2);
        }
        if (map2 != null) {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Map.Entry<String, Integer> entry2 : map2.entrySet()) {
                DiagnosticTagKt.Dsl.Companion companion2 = DiagnosticTagKt.Dsl.Companion;
                DiagnosticEventRequestOuterClass.DiagnosticTag.Builder builderNewBuilder2 = DiagnosticEventRequestOuterClass.DiagnosticTag.newBuilder();
                m.e(builderNewBuilder2, "newBuilder(...)");
                DiagnosticTagKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
                DiagnosticEventRequestOuterClass.DiagnosticTagType tag2 = getTag(entry2.getKey());
                dsl_create2.setType(tag2);
                if (tag2 == DiagnosticEventRequestOuterClass.DiagnosticTagType.DIAGNOSTIC_TAG_TYPE_CUSTOM) {
                    dsl_create2.setCustomTagType(entry2.getKey());
                }
                dsl_create2.setIntValue(entry2.getValue().intValue());
                arrayList3.add(dsl_create2._build());
            }
            arrayList.addAll(arrayList3);
        }
        return arrayList;
    }

    public final DiagnosticEventRequestOuterClass.DiagnosticEvent invoke(DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Map<String, String> map, Map<String, Integer> map2, Double d10, Boolean bool, ByteString byteString, String str2, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, Integer num, ByteString byteString2) {
        h1 h1Var;
        Object value;
        int iIntValue;
        m.f(diagnosticEventType, "diagnosticEventType");
        DiagnosticEventKt.Dsl.Companion companion = DiagnosticEventKt.Dsl.Companion;
        DiagnosticEventRequestOuterClass.DiagnosticEvent.Builder builderNewBuilder = DiagnosticEventRequestOuterClass.DiagnosticEvent.newBuilder();
        m.e(builderNewBuilder, "newBuilder(...)");
        DiagnosticEventKt.Dsl dsl_create = companion._create(builderNewBuilder);
        LinkedHashMap linkedHashMapZ0 = map != null ? z.z0(map) : null;
        String strRemove = linkedHashMapZ0 != null ? linkedHashMapZ0.remove("reason") : null;
        String strRemove2 = linkedHashMapZ0 != null ? linkedHashMapZ0.remove("reason_debug") : null;
        q0 q0Var = this.uniqueId;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            iIntValue = ((Number) value).intValue() + 1;
        } while (!h1Var.i(value, Integer.valueOf(iIntValue)));
        dsl_create.setEventId(iIntValue);
        dsl_create.setEventType(diagnosticEventType);
        if (str != null) {
            dsl_create.setCustomEventType(str);
        }
        dsl_create.setTimestamps(this.getSharedDataTimestamps.invoke());
        if (d10 != null) {
            dsl_create.setTimeValue(d10.doubleValue());
        }
        if (bool != null) {
            dsl_create.setIsHeaderBidding(bool.booleanValue());
        }
        if (byteString != null) {
            dsl_create.setImpressionOpportunityId(byteString);
        }
        if (str2 != null) {
            dsl_create.setPlacementId(str2);
        }
        if (diagnosticAdType != null) {
            dsl_create.setAdType(diagnosticAdType);
        }
        if (num != null) {
            dsl_create.setHeaderBiddingTokenNumber(num.intValue());
        }
        if (strRemove != null) {
            dsl_create.setReason(strRemove);
        }
        if (strRemove2 != null) {
            dsl_create.setReasonDebug(strRemove2);
        }
        if (byteString2 != null) {
            dsl_create.setErrorToken(byteString2);
        }
        dsl_create.addAllTags(dsl_create.getTags(), getTags(linkedHashMapZ0, map2));
        return dsl_create._build();
    }
}
