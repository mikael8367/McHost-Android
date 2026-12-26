package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import ug.b0;
import ug.c0;
import ug.c2;
import ug.e0;
import ug.f2;
import ug.h1;
import ug.i0;
import ug.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidCacheAssets implements CacheAssets {
    private final CacheFile cacheFile;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidCacheAssets$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidCacheAssets", f = "AndroidCacheAssets.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheAssets.this.invoke(null, null, this);
        }
    }

    public AndroidCacheAssets(c0 scope, CacheFile cacheFile, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(scope, "scope");
        m.f(cacheFile, "cacheFile");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.scope = scope;
        this.cacheFile = cacheFile;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.CacheAssets
    public Object invoke(AdObject adObject, List<CampaignMetadataOuterClass.CampaignAsset> list, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        CacheAssetsEvent.Failure failure;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object obj = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        try {
            if (i10 == 0) {
                n5.y(obj);
                ArrayList arrayList = new ArrayList();
                zg.d dVarB = e0.b(anonymousClass1.getContext().plus(new b0("AssetDownloading")).plus(new c2((i1) this.scope.getCoroutineContext().get(h1.f33558a))));
                for (CampaignMetadataOuterClass.CampaignAsset campaignAsset : list) {
                    i0 i0VarG = e0.g(dVarB, null, new AndroidCacheAssets$invoke$2$downloadJob$1(this, campaignAsset, adObject, null), 3);
                    if (campaignAsset.getRequired()) {
                        arrayList.add(i0VarG);
                    }
                }
                anonymousClass1.label = 1;
                if (e0.h(arrayList, anonymousClass1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return CacheAssetsEvent.Success.INSTANCE;
        } catch (f2 e10) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_webview_less_asset_cache_timeout", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            String message = e10.getMessage();
            failure = new CacheAssetsEvent.Failure(message != null ? message : "");
            return failure;
        } catch (RuntimeException e11) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_webview_less_asset_cache_fail", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
            String message2 = e11.getMessage();
            failure = new CacheAssetsEvent.Failure(message2 != null ? message2 : "");
            return failure;
        }
    }
}
