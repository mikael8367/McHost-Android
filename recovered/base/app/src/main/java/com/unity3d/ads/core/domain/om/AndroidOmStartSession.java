package com.unity3d.ads.core.domain.om;

import android.webkit.WebView;
import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OMResult;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidOmStartSession extends AndroidOmInteraction {
    private final OpenMeasurementRepository openMeasurementRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.om.AndroidOmStartSession$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.om.AndroidOmStartSession", f = "AndroidOmStartSession.kt", l = {18}, m = "invoke")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidOmStartSession.this.invoke(null, null, this);
        }
    }

    public AndroidOmStartSession(OpenMeasurementRepository openMeasurementRepository, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(openMeasurementRepository, "openMeasurementRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.openMeasurementRepository = openMeasurementRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.unity3d.ads.core.domain.om.OmInteraction
    public Object invoke(AdObject adObject, JSONObject jSONObject, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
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
        Object objStartSession = anonymousClass1.result;
        a aVar = a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objStartSession);
            OpenMeasurementRepository openMeasurementRepository = this.openMeasurementRepository;
            ByteString opportunityId = adObject.getOpportunityId();
            WebView webview = getWebview(adObject);
            OmidOptions oMidOptions = getOMidOptions(jSONObject);
            anonymousClass1.L$0 = adObject;
            anonymousClass1.label = 1;
            objStartSession = openMeasurementRepository.startSession(opportunityId, webview, oMidOptions, anonymousClass1);
            if (objStartSession == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adObject = (AdObject) anonymousClass1.L$0;
            n5.y(objStartSession);
        }
        AdObject adObject2 = adObject;
        OMResult oMResult = (OMResult) objStartSession;
        if (oMResult instanceof OMResult.Success) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "om_session_start_success", (Double) null, (Map) null, (Map) null, adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
        } else {
            if (!(oMResult instanceof OMResult.Failure)) {
                throw new bb.m(false);
            }
            SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
            xf.e eVar = new xf.e();
            OMResult.Failure failure = (OMResult.Failure) oMResult;
            eVar.put("reason", failure.getReason());
            if (failure.getReasonDebug() != null) {
                eVar.put("reason_debug", failure.getReasonDebug());
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, "om_session_start_failure", (Double) null, eVar.c(), (Map) null, adObject2, (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
        }
        return r.f34459a;
    }
}
