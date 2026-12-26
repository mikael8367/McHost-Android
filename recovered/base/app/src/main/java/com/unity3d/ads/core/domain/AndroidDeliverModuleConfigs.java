package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.ModuleOuterClass;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.sync.Mutex;
import sg.r;
import ug.c0;
import ug.e0;
import ug.y;
import wf.u;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidDeliverModuleConfigs implements DeliverModuleConfigs {
    private final GetInitModuleListeners getInitModuleListeners;
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;
    private final y ioDispatcher;
    private final ConcurrentHashMap<UnityAdsInitModuleListener, Mutex> listenerLocks;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;

    public AndroidDeliverModuleConfigs(GetInitModuleListeners getInitModuleListeners, SessionRepository sessionRepository, SendDiagnosticEvent sendDiagnosticEvent, c0 scope, y ioDispatcher, GetIsModulesInitEnabled getIsModulesInitEnabled) {
        m.f(getInitModuleListeners, "getInitModuleListeners");
        m.f(sessionRepository, "sessionRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(scope, "scope");
        m.f(ioDispatcher, "ioDispatcher");
        m.f(getIsModulesInitEnabled, "getIsModulesInitEnabled");
        this.getInitModuleListeners = getInitModuleListeners;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = scope;
        this.ioDispatcher = ioDispatcher;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.listenerLocks = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deliver(UnityAdsInitModuleListener unityAdsInitModuleListener, InitializationResponseOuterClass.InitializationResponse initializationResponse, Map<String, ? extends Object> map) {
        String strModuleName;
        Throwable th2;
        boolean z2;
        Object next;
        long jB = tg.d.b();
        try {
            strModuleName = unityAdsInitModuleListener.moduleName();
            try {
                sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED, strModuleName, null, null, null, 28, null);
                List<ModuleOuterClass.Module> modulesList = initializationResponse.getModulesList();
                m.e(modulesList, "getModulesList(...)");
                Iterator<T> it = modulesList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!r.R(((ModuleOuterClass.Module) next).getName(), strModuleName));
                ModuleOuterClass.Module module = (ModuleOuterClass.Module) next;
                ByteString config = module != null ? module.getConfig() : null;
                try {
                    if (config != null && !config.isEmpty()) {
                        byte[] byteArray = config.toByteArray();
                        m.e(byteArray, "toByteArray(...)");
                        unityAdsInitModuleListener.onSuccess(byteArray, map);
                        sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS, strModuleName, Double.valueOf(TimeExtensionsKt.elapsedMillis(new tg.f(jB))), null, null, 24, null);
                        return;
                    }
                    String str = "no config for " + strModuleName;
                    unityAdsInitModuleListener.onFailure(str, 2);
                    sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, strModuleName, Double.valueOf(TimeExtensionsKt.elapsedMillis(new tg.f(jB))), "no_config", str);
                    return;
                } catch (Throwable th3) {
                    th2 = th3;
                    z2 = true;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                z2 = false;
            }
        } catch (Throwable th5) {
            th = th5;
            strModuleName = "";
        }
        String str2 = strModuleName;
        String message = th2.getMessage();
        if (message == null) {
            message = "module init failed";
        }
        if (!z2) {
            try {
                unityAdsInitModuleListener.onFailure(message, 3);
            } catch (Throwable th6) {
                n5.i(th6);
            }
        }
        sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, str2, Double.valueOf(TimeExtensionsKt.elapsedMillis(new tg.f(jB))), "uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th2, 0, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(UnityAdsInitModuleListener unityAdsInitModuleListener, String str) {
        Object objI;
        try {
            unityAdsInitModuleListener.onFailure(str, 1);
        } catch (Throwable th2) {
            n5.i(th2);
        }
        try {
            objI = unityAdsInitModuleListener.moduleName();
        } catch (Throwable th3) {
            objI = n5.i(th3);
        }
        if (objI instanceof vf.h) {
            objI = "unknown";
        }
        sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, (String) objI, null, "failed", str, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Mutex lockFor(UnityAdsInitModuleListener unityAdsInitModuleListener) {
        Mutex mutexPutIfAbsent;
        ConcurrentHashMap<UnityAdsInitModuleListener, Mutex> concurrentHashMap = this.listenerLocks;
        Mutex bVar = concurrentHashMap.get(unityAdsInitModuleListener);
        if (bVar == null && (mutexPutIfAbsent = concurrentHashMap.putIfAbsent(unityAdsInitModuleListener, (bVar = new dh.b()))) != null) {
            bVar = mutexPutIfAbsent;
        }
        return bVar;
    }

    private final void sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d10, String str2, String str3) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        xf.e eVar = new xf.e();
        eVar.put("module_name", str);
        if (str2 != null) {
        }
        if (str3 != null) {
            eVar.put("reason_debug", str3);
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, d10, eVar.c(), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
    }

    public static /* synthetic */ void sendModuleDiagnostic$default(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d10, String str2, String str3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            d10 = null;
        }
        if ((i4 & 8) != 0) {
            str2 = null;
        }
        if ((i4 & 16) != 0) {
            str3 = null;
        }
        androidDeliverModuleConfigs.sendModuleDiagnostic(diagnosticEventType, str, d10, str2, str3);
    }

    private final Map<String, Object> sessionExtras() {
        Object objI;
        try {
            objI = z.p0(new vf.g("sessionId", ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()).toString()), new vf.g("sessionToken", this.sessionRepository.getSessionToken().toByteArray()));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = u.f35061a;
        }
        return (Map) objI;
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void invoke(InitializationResponseOuterClass.InitializationResponse initResponse) {
        m.f(initResponse, "initResponse");
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> listInvoke = this.getInitModuleListeners.invoke();
            if (listInvoke.isEmpty()) {
                return;
            }
            Map<String, Object> mapSessionExtras = sessionExtras();
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                InitializationResponseOuterClass.InitializationResponse initializationResponse = initResponse;
                e0.D(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$invoke$1$1(this, (UnityAdsInitModuleListener) it.next(), initializationResponse, mapSessionExtras, null), 2);
                initResponse = initializationResponse;
            }
        }
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void notifyFailure(String reason) {
        m.f(reason, "reason");
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> listInvoke = this.getInitModuleListeners.invoke();
            if (listInvoke.isEmpty()) {
                return;
            }
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                e0.D(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$notifyFailure$1$1(this, (UnityAdsInitModuleListener) it.next(), reason, null), 2);
            }
        }
    }
}
