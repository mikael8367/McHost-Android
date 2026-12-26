package com.unity3d.ads.core.data.datasource;

import ag.c;
import cf.n5;
import cf.th;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetInitModuleListeners;
import com.unity3d.ads.core.domain.GetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ModuleInitParamsKt;
import gatewayprotocol.v1.ModuleInitParamsOuterClass;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;
import tg.d;
import tg.f;
import ug.c0;
import ug.e0;
import ug.y;
import vf.g;
import vf.h;
import vf.r;
import wf.a0;
import wf.t;
import wf.u;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidModuleInitParamsDataSource implements ModuleInitParamsDataSource {
    private final GetInitModuleListeners getInitModuleListeners;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final y ioDispatcher;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource$invoke$2", f = "AndroidModuleInitParamsDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        int label;

        public AnonymousClass2(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return AndroidModuleInitParamsDataSource.this.new AnonymousClass2(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return AndroidModuleInitParamsDataSource.this.collectInitParams();
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidModuleInitParamsDataSource(GetInitModuleListeners getInitModuleListeners, SendDiagnosticEvent sendDiagnosticEvent, y ioDispatcher, GetIsModulesInitEnabled getIsModulesInitEnabled) {
        m.f(getInitModuleListeners, "getInitModuleListeners");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(ioDispatcher, "ioDispatcher");
        m.f(getIsModulesInitEnabled, "getIsModulesInitEnabled");
        this.getInitModuleListeners = getInitModuleListeners;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.ioDispatcher = ioDispatcher;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ModuleInitParamsOuterClass.ModuleInitParams> collectInitParams() {
        Object objI;
        Object objI2;
        xf.b bVarR = th.r();
        u uVar = u.f35061a;
        for (UnityAdsInitModuleListener unityAdsInitModuleListener : this.getInitModuleListeners.invoke()) {
            long jB = d.b();
            try {
                String strModuleName = unityAdsInitModuleListener.moduleName();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED, (Double) null, a0.k0(new g("module_name", strModuleName)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                byte[] bArrInitParams = unityAdsInitModuleListener.initParams(uVar);
                if (bArrInitParams != null) {
                    ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.Companion;
                    ModuleInitParamsOuterClass.ModuleInitParams.Builder builderNewBuilder = ModuleInitParamsOuterClass.ModuleInitParams.newBuilder();
                    m.e(builderNewBuilder, "newBuilder(...)");
                    ModuleInitParamsKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setName(strModuleName);
                    dsl_create.setParams(ByteStringsKt.toByteString(bArrInitParams));
                    dsl_create.setClassName(unityAdsInitModuleListener.getClass().getName());
                    bVarR.add(dsl_create._build());
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new f(jB))), a0.k0(new g("module_name", strModuleName)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                objI = r.f34459a;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            Throwable thB = vf.i.b(objI);
            if (thB != null) {
                try {
                    objI2 = unityAdsInitModuleListener.moduleName();
                } catch (Throwable th3) {
                    objI2 = n5.i(th3);
                }
                if (objI2 instanceof h) {
                    objI2 = "";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new f(jB))), z.p0(new g("module_name", (String) objI2), new g("reason", "uncaught_exception"), new g("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(thB, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
            }
        }
        return th.g(bVarR);
    }

    @Override // com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource
    public Object invoke(c cVar) {
        return !this.getIsModulesInitEnabled.invoke() ? t.f35060a : e0.P(this.ioDispatcher, new AnonymousClass2(null), cVar);
    }
}
