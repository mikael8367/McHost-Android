package com.unity3d.ads.core.data.repository;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.lifecycle.a0;
import cf.n5;
import cg.e;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.manager.OmidManager;
import com.unity3d.ads.core.data.model.OMData;
import com.unity3d.ads.core.data.model.OMResult;
import com.unity3d.ads.core.data.model.OmidOptions;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import je.d;
import je.h;
import je.i;
import je.j;
import kotlin.jvm.internal.m;
import le.f;
import le.g;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;
import wf.d0;
import wf.u;
import wf.v;
import wf.z;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidOpenMeasurementRepository implements OpenMeasurementRepository {
    private final q0 _isOMActive;
    private final q0 activeSessions;
    private final q0 finishedSessions;
    private final y mainDispatcher;
    private final OmidManager omidManager;
    private final i partner;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$activateOM$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$activateOM$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Context context, ag.c cVar) {
            super(2, cVar);
            this.$context = context;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidOpenMeasurementRepository.this.new AnonymousClass2(this.$context, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            if (AndroidOpenMeasurementRepository.this.isOMActive()) {
                return new OMResult.Failure("om_already_active", null, 2, null);
            }
            try {
                AndroidOpenMeasurementRepository.this.omidManager.activate(this.$context);
                AndroidOpenMeasurementRepository androidOpenMeasurementRepository = AndroidOpenMeasurementRepository.this;
                androidOpenMeasurementRepository.setOMActive(androidOpenMeasurementRepository.omidManager.isActive());
                return AndroidOpenMeasurementRepository.this.isOMActive() ? OMResult.Success.INSTANCE : new OMResult.Failure("om_activate_failure_time", null, 2, null);
            } catch (Throwable th2) {
                return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th2, 0, 1, null));
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$finishSession$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00532 extends cg.i implements kg.e {
        final /* synthetic */ ByteString $opportunityId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00532(ByteString byteString, ag.c cVar) {
            super(2, cVar);
            this.$opportunityId = byteString;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidOpenMeasurementRepository.this.new C00532(this.$opportunityId, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            if (!AndroidOpenMeasurementRepository.this.isOMActive()) {
                return new OMResult.Failure("om_not_active", null, 2, null);
            }
            je.b session = AndroidOpenMeasurementRepository.this.getSession(this.$opportunityId);
            if (session == null) {
                return new OMResult.Failure("om_session_not_found", null, 2, null);
            }
            j jVar = (j) session;
            if (!jVar.f25009g) {
                jVar.f25006d.clear();
                if (!jVar.f25009g) {
                    jVar.f25005c.clear();
                }
                jVar.f25009g = true;
                ne.a aVar2 = jVar.f25007e;
                f.f26641a.a(aVar2.e(), "finishSession", aVar2.f28453a);
                le.c cVar = le.c.f26636c;
                ArrayList arrayList = cVar.f26638b;
                ArrayList arrayList2 = cVar.f26638b;
                boolean z2 = arrayList.size() > 0;
                cVar.f26637a.remove(jVar);
                arrayList2.remove(jVar);
                if (z2 && arrayList2.size() <= 0) {
                    g gVarB = g.b();
                    gVarB.getClass();
                    pe.a aVar3 = pe.a.f29928g;
                    aVar3.getClass();
                    Handler handler = pe.a.f29930i;
                    if (handler != null) {
                        handler.removeCallbacks(pe.a.f29931k);
                        pe.a.f29930i = null;
                    }
                    aVar3.f29932a.clear();
                    pe.a.f29929h.post(new a0(aVar3, 19));
                    le.b bVar = le.b.f26635e;
                    bVar.f10694b = false;
                    bVar.f10696d = null;
                    ke.a aVar4 = gVarB.f26645c;
                    aVar4.f25920a.getContentResolver().unregisterContentObserver(aVar4);
                }
                jVar.f25007e.d();
                jVar.f25007e = null;
            }
            AndroidOpenMeasurementRepository.this.sessionFinished(this.$opportunityId);
            return OMResult.Success.INSTANCE;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00532) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$impressionOccurred$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00542 extends cg.i implements kg.e {
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ boolean $signalLoaded;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00542(ByteString byteString, boolean z2, ag.c cVar) {
            super(2, cVar);
            this.$opportunityId = byteString;
            this.$signalLoaded = z2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidOpenMeasurementRepository.this.new C00542(this.$opportunityId, this.$signalLoaded, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            je.b session = AndroidOpenMeasurementRepository.this.getSession(this.$opportunityId);
            if (session == null) {
                return new OMResult.Failure("om_session_not_found", null, 2, null);
            }
            je.a aVarCreateAdEvents = AndroidOpenMeasurementRepository.this.omidManager.createAdEvents(session);
            boolean z2 = this.$signalLoaded;
            h hVar = h.NATIVE;
            f fVar = f.f26641a;
            if (z2) {
                j jVar = aVarCreateAdEvents.f24969a;
                if (!jVar.f25008f) {
                    throw new IllegalStateException("AdSession is not started");
                }
                if (jVar.f25009g) {
                    throw new IllegalStateException("AdSession is finished");
                }
                if (hVar != jVar.f25004b.f24970a) {
                    throw new IllegalStateException("Impression event is not expected from the Native AdSession");
                }
                if (jVar.j) {
                    throw new IllegalStateException("Loaded event can only be sent once");
                }
                ne.a aVar2 = jVar.f25007e;
                fVar.a(aVar2.e(), "publishLoadedEvent", null, aVar2.f28453a);
                jVar.j = true;
            }
            j jVar2 = aVarCreateAdEvents.f24969a;
            boolean z8 = jVar2.f25009g;
            if (z8) {
                throw new IllegalStateException("AdSession is finished");
            }
            if (hVar != jVar2.f25004b.f24970a) {
                throw new IllegalStateException("Impression event is not expected from the Native AdSession");
            }
            if (!jVar2.f25008f || z8) {
                try {
                    jVar2.b();
                } catch (Exception unused) {
                }
            }
            if (jVar2.f25008f && !jVar2.f25009g) {
                if (jVar2.f25011i) {
                    throw new IllegalStateException("Impression event can only be sent once");
                }
                ne.a aVar3 = jVar2.f25007e;
                fVar.a(aVar3.e(), "publishImpressionEvent", aVar3.f28453a);
                jVar2.f25011i = true;
            }
            return OMResult.Success.INSTANCE;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00542) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2", f = "AndroidOpenMeasurementRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00552 extends cg.i implements kg.e {
        final /* synthetic */ ByteString $opportunityId;
        final /* synthetic */ OmidOptions $options;
        final /* synthetic */ WebView $webView;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidOpenMeasurementRepository$startSession$2$WhenMappings */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[je.f.values().length];
                try {
                    iArr[1] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[3] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00552(ByteString byteString, OmidOptions omidOptions, WebView webView, ag.c cVar) {
            super(2, cVar);
            this.$opportunityId = byteString;
            this.$options = omidOptions;
            this.$webView = webView;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidOpenMeasurementRepository.this.new C00552(this.$opportunityId, this.$options, this.$webView, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            d dVarCreateHtmlAdSessionContext;
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            try {
                if (!AndroidOpenMeasurementRepository.this.isOMActive()) {
                    return new OMResult.Failure("om_not_active", null, 2, null);
                }
                if (((Map) ((h1) AndroidOpenMeasurementRepository.this.activeSessions).getValue()).containsKey(this.$opportunityId.toStringUtf8())) {
                    return new OMResult.Failure("om_session_already_exists", null, 2, null);
                }
                je.f creativeType = this.$options.getCreativeType();
                if (creativeType == null) {
                    return new OMResult.Failure("om_creative_type_null", null, 2, null);
                }
                OmidManager omidManager = AndroidOpenMeasurementRepository.this.omidManager;
                je.g impressionType = this.$options.getImpressionType();
                if (impressionType == null) {
                    impressionType = je.g.DEFINED_BY_JAVASCRIPT;
                }
                je.g gVar = impressionType;
                h impressionOwner = this.$options.getImpressionOwner();
                h hVar = h.JAVASCRIPT;
                if (impressionOwner == null) {
                    impressionOwner = hVar;
                }
                h videoEventsOwner = this.$options.getVideoEventsOwner();
                if (videoEventsOwner == null) {
                    videoEventsOwner = hVar;
                }
                je.c cVarCreateAdSessionConfiguration = omidManager.createAdSessionConfiguration(creativeType, gVar, impressionOwner, videoEventsOwner, this.$options.getIsolateVerificationScripts());
                int iOrdinal = creativeType.ordinal();
                if (iOrdinal == 1) {
                    dVarCreateHtmlAdSessionContext = AndroidOpenMeasurementRepository.this.omidManager.createHtmlAdSessionContext(AndroidOpenMeasurementRepository.this.partner, this.$webView, null, this.$options.getCustomReferenceData());
                } else {
                    if (iOrdinal != 3) {
                        return new OMResult.Failure("om_creative_type_invalid", null, 2, null);
                    }
                    dVarCreateHtmlAdSessionContext = AndroidOpenMeasurementRepository.this.omidManager.createJavaScriptAdSessionContext(AndroidOpenMeasurementRepository.this.partner, this.$webView, null, this.$options.getCustomReferenceData());
                }
                je.b bVarCreateAdSession = AndroidOpenMeasurementRepository.this.omidManager.createAdSession(cVarCreateAdSessionConfiguration, dVarCreateHtmlAdSessionContext);
                bVarCreateAdSession.a(this.$webView);
                bVarCreateAdSession.b();
                AndroidOpenMeasurementRepository.this.addSession(this.$opportunityId, bVarCreateAdSession);
                return OMResult.Success.INSTANCE;
            } catch (Throwable th2) {
                return new OMResult.Failure("uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th2, 0, 1, null));
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00552) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidOpenMeasurementRepository(y mainDispatcher, OmidManager omidManager) {
        m.f(mainDispatcher, "mainDispatcher");
        m.f(omidManager, "omidManager");
        this.mainDispatcher = mainDispatcher;
        this.omidManager = omidManager;
        if (TextUtils.isEmpty(UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME)) {
            throw new IllegalArgumentException("Name is null or empty");
        }
        if (TextUtils.isEmpty("4.21.0")) {
            throw new IllegalArgumentException("Version is null or empty");
        }
        this.partner = new i();
        this.activeSessions = k.c(u.f35061a);
        this.finishedSessions = k.c(v.f35062a);
        this._isOMActive = k.c(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addSession(ByteString byteString, je.b bVar) {
        h1 h1Var;
        Object value;
        q0 q0Var = this.activeSessions;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
        } while (!h1Var.i(value, z.u0((Map) value, new vf.g(byteString.toStringUtf8(), bVar))));
    }

    private final OMData buildOmData() {
        return new OMData(this.omidManager.getVersion(), UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final je.b getSession(ByteString byteString) {
        return (je.b) ((Map) ((h1) this.activeSessions).getValue()).get(byteString.toStringUtf8());
    }

    private final void removeSession(ByteString byteString) {
        h1 h1Var;
        Object value;
        q0 q0Var = this.activeSessions;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
        } while (!h1Var.i(value, z.q0(byteString.toStringUtf8(), (Map) value)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sessionFinished(ByteString byteString) {
        h1 h1Var;
        Object value;
        q0 q0Var = this.finishedSessions;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
        } while (!h1Var.i(value, d0.I((Set) value, byteString.toStringUtf8())));
        removeSession(byteString);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object activateOM(Context context, ag.c cVar) {
        return e0.P(this.mainDispatcher, new AnonymousClass2(context, null), cVar);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object finishSession(ByteString byteString, ag.c cVar) {
        return e0.P(this.mainDispatcher, new C00532(byteString, null), cVar);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public OMData getOmData() {
        return buildOmData();
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public boolean hasSessionFinished(ByteString opportunityId) {
        m.f(opportunityId, "opportunityId");
        return ((Set) ((h1) this.finishedSessions).getValue()).contains(opportunityId.toStringUtf8());
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object impressionOccurred(ByteString byteString, boolean z2, ag.c cVar) {
        return e0.P(this.mainDispatcher, new C00542(byteString, z2, null), cVar);
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public boolean isOMActive() {
        return ((Boolean) ((h1) this._isOMActive).getValue()).booleanValue();
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public void setOMActive(boolean z2) {
        h1 h1Var;
        Object value;
        q0 q0Var = this._isOMActive;
        do {
            h1Var = (h1) q0Var;
            value = h1Var.getValue();
            ((Boolean) value).getClass();
        } while (!h1Var.i(value, Boolean.valueOf(z2)));
    }

    @Override // com.unity3d.ads.core.data.repository.OpenMeasurementRepository
    public Object startSession(ByteString byteString, WebView webView, OmidOptions omidOptions, ag.c cVar) {
        return e0.P(this.mainDispatcher, new C00552(byteString, omidOptions, webView, null), cVar);
    }
}
