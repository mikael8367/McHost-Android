package com.unity3d.services.ads.offerwall;

import ag.c;
import cf.j5;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.services.core.log.DeviceLog;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import vf.d;
import vf.h;
import vf.r;
import xg.k;
import xg.p0;
import xg.r0;
import xg.t0;
import xg.w0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OfferwallAdapterBridge {
    public static final Companion Companion = new Companion(null);
    private static final String TAPJOY_CLASS_NAME = "com.tapjoy.Tapjoy";
    private static final String UNKNOWN_VERSION = "0.0.0";
    private final p0 _offerwallEventFlow;
    private final d cachedVersion$delegate;
    private final t0 offerwallEventFlow;
    private final HashMap<String, Object> placementsMap;
    private final c0 scope;
    private final d tapjoyClass$delegate;
    private final String tapjoyClassName;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$showAd$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$showAd$1", f = "OfferwallAdapterBridge.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ String $placementName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, c cVar) {
            super(2, cVar);
            this.$placementName = str;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return OfferwallAdapterBridge.this.new AnonymousClass1(this.$placementName, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 p0Var = OfferwallAdapterBridge.this._offerwallEventFlow;
                OfferwallEventData offerwallEventData = new OfferwallEventData(OfferwallEvent.SHOW_FAILED, this.$placementName, null, null, 12, null);
                this.label = 1;
                if (p0Var.emit(offerwallEventData, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public OfferwallAdapterBridge(c0 scope, String tapjoyClassName) {
        m.f(scope, "scope");
        m.f(tapjoyClassName, "tapjoyClassName");
        this.scope = scope;
        this.tapjoyClassName = tapjoyClassName;
        w0 w0VarB = k.b(0, 0, 7);
        this._offerwallEventFlow = w0VarB;
        this.offerwallEventFlow = new r0(w0VarB);
        this.placementsMap = new HashMap<>();
        final int i4 = 0;
        this.tapjoyClass$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.services.ads.offerwall.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ OfferwallAdapterBridge f18870b;

            {
                this.f18870b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return OfferwallAdapterBridge.tapjoyClass_delegate$lambda$1(this.f18870b);
                    default:
                        return OfferwallAdapterBridge.cachedVersion_delegate$lambda$3(this.f18870b);
                }
            }
        });
        final int i10 = 1;
        this.cachedVersion$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.services.ads.offerwall.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ OfferwallAdapterBridge f18870b;

            {
                this.f18870b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return OfferwallAdapterBridge.tapjoyClass_delegate$lambda$1(this.f18870b);
                    default:
                        return OfferwallAdapterBridge.cachedVersion_delegate$lambda$3(this.f18870b);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$3(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object objI;
        Method declaredMethod;
        try {
            Class<?> tapjoyClass = offerwallAdapterBridge.getTapjoyClass();
            objI = (String) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("getVersion", null)) == null) ? null : declaredMethod.invoke(null, null));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        String str = (String) (objI instanceof h ? null : objI);
        return str == null ? UNKNOWN_VERSION : str;
    }

    private final String getCachedVersion() {
        return (String) this.cachedVersion$delegate.getValue();
    }

    private final Object getPlacement(String str) {
        return Class.forName(this.tapjoyClassName).getDeclaredMethod("getPlacement", String.class, Class.forName("com.tapjoy.TJPlacementListener")).invoke(null, str, Proxy.newProxyInstance(Class.forName("com.tapjoy.TJPlacementListener").getClassLoader(), new Class[]{Class.forName("com.tapjoy.TJPlacementListener")}, tapjoyPlacementListener()));
    }

    private final String getPlacementName(Object obj) {
        return (String) obj.getClass().getDeclaredMethod("getName", null).invoke(obj, null);
    }

    private final Class<?> getTapjoyClass() {
        return (Class) this.tapjoyClass$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class tapjoyClass_delegate$lambda$1(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object objI;
        try {
            objI = Class.forName(offerwallAdapterBridge.tapjoyClassName);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof h) {
            objI = null;
        }
        return (Class) objI;
    }

    private final InvocationHandler tapjoyPlacementListener() {
        return new InvocationHandler() { // from class: com.unity3d.services.ads.offerwall.b
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                return OfferwallAdapterBridge.tapjoyPlacementListener$lambda$5(this.f18871a, obj, method, objArr);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object tapjoyPlacementListener$lambda$5(OfferwallAdapterBridge offerwallAdapterBridge, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1508301783:
                    if (name.equals("onContentReady")) {
                        Object obj2 = objArr[0];
                        m.e(obj2, "get(...)");
                        String placementName = offerwallAdapterBridge.getPlacementName(obj2);
                        DeviceLog.debug("Placement content ready: " + placementName);
                        e0.D(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$3(offerwallAdapterBridge, placementName, null), 3);
                    }
                    break;
                case -1482787952:
                    if (name.equals("onContentDismiss")) {
                        Object obj3 = objArr[0];
                        m.e(obj3, "get(...)");
                        String placementName2 = offerwallAdapterBridge.getPlacementName(obj3);
                        DeviceLog.debug("Placement content dismissed: " + placementName2);
                        e0.D(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$5(offerwallAdapterBridge, placementName2, null), 3);
                        return null;
                    }
                    break;
                case 89925559:
                    if (name.equals("onContentShow")) {
                        Object obj4 = objArr[0];
                        m.e(obj4, "get(...)");
                        String placementName3 = offerwallAdapterBridge.getPlacementName(obj4);
                        DeviceLog.debug("Placement content shown: " + placementName3);
                        e0.D(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$4(offerwallAdapterBridge, placementName3, null), 3);
                        return null;
                    }
                    break;
                case 1356881459:
                    if (name.equals("onRequestSuccess")) {
                        Object obj5 = objArr[0];
                        m.c(obj5);
                        String placementName4 = offerwallAdapterBridge.getPlacementName(obj5);
                        Boolean bool = (Boolean) obj5.getClass().getDeclaredMethod("isContentAvailable", null).invoke(obj5, null);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        DeviceLog.debug("Placement request succeeded: " + placementName4 + " - isContentAvailable: " + zBooleanValue);
                        e0.D(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$1(zBooleanValue, offerwallAdapterBridge, placementName4, null), 3);
                        return null;
                    }
                    break;
                case 2137477050:
                    if (name.equals("onRequestFailure")) {
                        Object obj6 = objArr[0];
                        m.e(obj6, "get(...)");
                        String placementName5 = offerwallAdapterBridge.getPlacementName(obj6);
                        offerwallAdapterBridge.placementsMap.remove(placementName5 == null ? "" : placementName5);
                        Object obj7 = objArr[1];
                        DeviceLog.error("Placement request failed: " + placementName5 + " - errorCode: " + ((Integer) obj7.getClass().getField("code").get(obj7)) + ", errorMessage: " + ((String) obj7.getClass().getField("message").get(obj7)));
                        e0.D(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$2(offerwallAdapterBridge, placementName5, null), 3);
                        return null;
                    }
                    break;
            }
        }
        return null;
    }

    public final t0 getOfferwallEventFlow() {
        return this.offerwallEventFlow;
    }

    public final String getVersion() {
        return getCachedVersion();
    }

    public final boolean isAdReady(String placementName) {
        m.f(placementName, "placementName");
        Object placement = getPlacement(placementName);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("isContentReady", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(placement, null) : null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean isConnected() {
        Object objI;
        Method declaredMethod;
        try {
            Class<?> tapjoyClass = getTapjoyClass();
            objI = (Boolean) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("isConnected", null)) == null) ? null : declaredMethod.invoke(null, null));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Boolean bool = (Boolean) (objI instanceof h ? null : objI);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void loadAd(String placementName) throws IllegalAccessException, InvocationTargetException {
        m.f(placementName, "placementName");
        Object placement = getPlacement(placementName);
        this.placementsMap.put(placementName, placement);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("requestContent", null) : null;
        if (declaredMethod != null) {
            declaredMethod.invoke(placement, null);
        }
    }

    public final void showAd(String placementName) throws IllegalAccessException, InvocationTargetException {
        m.f(placementName, "placementName");
        Object obj = this.placementsMap.get(placementName);
        Method declaredMethod = obj != null ? obj.getClass().getDeclaredMethod("isContentAvailable", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(obj, null) : null);
        if (bool != null ? bool.booleanValue() : false) {
            Method declaredMethod2 = obj != null ? obj.getClass().getDeclaredMethod("showContent", null) : null;
            if (declaredMethod2 != null) {
                declaredMethod2.invoke(obj, null);
            }
        } else {
            e0.D(this.scope, null, null, new AnonymousClass1(placementName, null), 3);
        }
        this.placementsMap.remove(placementName);
    }

    public /* synthetic */ OfferwallAdapterBridge(c0 c0Var, String str, int i4, g gVar) {
        this(c0Var, (i4 & 2) != 0 ? TAPJOY_CLASS_NAME : str);
    }
}
