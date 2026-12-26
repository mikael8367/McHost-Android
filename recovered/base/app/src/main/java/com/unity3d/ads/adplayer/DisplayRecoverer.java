package com.unity3d.ads.adplayer;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import cf.n5;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import ug.c0;
import vf.r;
import xg.k;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayRecoverer {
    public static final Companion Companion = new Companion(null);
    public static final long DEFAULT_MAX_BACKGROUND_AGE_MS = 30000;
    public static final String EXTRA_RECOVERY_REATTACH = "isRecoveryReattach";
    private static final long RECOVERY_TIMEOUT_MS = 5000;
    private final AdObject adObject;
    private final Context context;
    private final AtomicLong displayHiddenAtMs;
    private final FocusRepository focusRepository;
    private final AtomicBoolean incidentInProgress;
    private final String opportunityId;
    private final OrientationRepository orientationRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final AndroidShowOptions showOptions;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer", f = "DisplayRecoverer.kt", l = {151, 172}, m = "attemptDisplayRecovery")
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
            return DisplayRecoverer.this.attemptDisplayRecovery(false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer", f = "DisplayRecoverer.kt", l = {113}, m = "handleExternalDestroy")
    public static final class C00201 extends cg.c {
        int label;
        /* synthetic */ Object result;

        public C00201(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DisplayRecoverer.this.handleExternalDestroy(false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$2", f = "DisplayRecoverer.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass2 anonymousClass2 = DisplayRecoverer.this.new AnonymousClass2(cVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kg.e
        public final Object invoke(DisplayMessage.VisibilityChanged visibilityChanged, ag.c cVar) {
            return ((AnonymousClass2) create(visibilityChanged, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            if (((DisplayMessage.VisibilityChanged) this.L$0).isVisible()) {
                DisplayRecoverer.this.displayHiddenAtMs.set(0L);
            } else {
                DisplayRecoverer.this.displayHiddenAtMs.compareAndSet(0L, SystemClock.elapsedRealtime());
            }
            return r.f34459a;
        }
    }

    public DisplayRecoverer(String opportunityId, AdObject adObject, SessionRepository sessionRepository, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, Context context, OrientationRepository orientationRepository, AndroidShowOptions showOptions) {
        m.f(opportunityId, "opportunityId");
        m.f(sessionRepository, "sessionRepository");
        m.f(focusRepository, "focusRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(context, "context");
        m.f(orientationRepository, "orientationRepository");
        m.f(showOptions, "showOptions");
        this.opportunityId = opportunityId;
        this.adObject = adObject;
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.orientationRepository = orientationRepository;
        this.showOptions = showOptions;
        this.incidentInProgress = new AtomicBoolean(false);
        this.displayHiddenAtMs = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d9, code lost:
    
        if (r1 == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object attemptDisplayRecovery(boolean r22, ag.c r23) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer.attemptDisplayRecovery(boolean, ag.c):java.lang.Object");
    }

    private final void fail(String str) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_recovery_failure", (Double) null, a4.a.m("reason", str), (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 234, (Object) null);
    }

    private final Intent getIntent(Context context, int i4) {
        Intent intent = new Intent(context, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = this.showOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(i4);
        intent.putExtra("orientation", ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        intent.putExtra(EXTRA_RECOVERY_REATTACH, true);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: launchDisplay-IoAF18A, reason: not valid java name */
    public final Object m127launchDisplayIoAF18A(Context context) {
        Object objI;
        Object objI2 = r.f34459a;
        int overwriteIntentFlagActivity = this.sessionRepository.getNativeConfiguration().getOverwriteIntentFlagActivity();
        Integer numValueOf = Integer.valueOf(overwriteIntentFlagActivity);
        if (overwriteIntentFlagActivity == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 268500992;
        try {
            context.startActivity(getIntent(context, iIntValue));
            objI = objI2;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        Throwable thB = vf.i.b(objI);
        if (thB == null) {
            return objI;
        }
        try {
            if (iIntValue == 268500992) {
                throw thB;
            }
            context.startActivity(getIntent(context, 268500992));
            return objI2;
        } catch (Throwable th3) {
            objI2 = n5.i(th3);
        }
    }

    private final long maxBackgroundAgeMs() {
        Integer numValueOf = Integer.valueOf(this.sessionRepository.getFeatureFlags().getRecoverFullscreenDisplayMaxBackgroundAgeMs());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : DEFAULT_MAX_BACKGROUND_AGE_MS;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a A[Catch: all -> 0x002c, CancellationException -> 0x002e, TryCatch #2 {CancellationException -> 0x002e, all -> 0x002c, blocks: (B:11:0x0028, B:28:0x006e, B:33:0x007a, B:34:0x0081, B:23:0x0046, B:25:0x0065), top: B:42:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object handleExternalDestroy(boolean z2, ag.c cVar) {
        C00201 c00201;
        Object objI;
        Boolean bool;
        if (cVar instanceof C00201) {
            c00201 = (C00201) cVar;
            int i4 = c00201.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c00201.label = i4 - Integer.MIN_VALUE;
            } else {
                c00201 = new C00201(cVar);
            }
        } else {
            c00201 = new C00201(cVar);
        }
        Object objAttemptDisplayRecovery = c00201.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = c00201.label;
        boolean z8 = true;
        try {
            if (i10 == 0) {
                n5.y(objAttemptDisplayRecovery);
                if (!this.incidentInProgress.compareAndSet(false, true)) {
                    return Boolean.TRUE;
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_external_destroy", (Double) null, (Map) null, (Map) null, this.adObject, (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
                boolean zConsumeTaskRemoved = AdTaskRemovalDetectionService.Companion.consumeTaskRemoved();
                if (z2) {
                    z8 = false;
                } else {
                    c00201.label = 1;
                    objAttemptDisplayRecovery = attemptDisplayRecovery(zConsumeTaskRemoved, c00201);
                    if (objAttemptDisplayRecovery == aVar) {
                        return aVar;
                    }
                }
                if (z8) {
                    this.incidentInProgress.set(false);
                }
                objI = Boolean.valueOf(z8);
                bool = Boolean.FALSE;
                if (objI instanceof vf.h) {
                    return bool;
                }
                return objI;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objAttemptDisplayRecovery);
            if (!((Boolean) objAttemptDisplayRecovery).booleanValue()) {
                z8 = false;
            }
            if (z8) {
                this.incidentInProgress.set(false);
            }
            objI = Boolean.valueOf(z8);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        bool = Boolean.FALSE;
        if (objI instanceof vf.h) {
            return bool;
        }
        return objI;
    }

    public final void start(c0 scope) {
        m.f(scope, "scope");
        final p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
        final xg.g gVar = new xg.g() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2", f = "DisplayRecoverer.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends cg.c {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(ag.c cVar) {
                        super(cVar);
                    }

                    @Override // cg.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(xg.h hVar) {
                    this.$this_unsafeFlow = hVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // xg.h
                public final Object emit(Object obj, ag.c cVar) {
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
                    Object obj2 = anonymousClass1.result;
                    bg.a aVar = bg.a.f2840a;
                    int i10 = anonymousClass1.label;
                    if (i10 == 0) {
                        n5.y(obj2);
                        xg.h hVar = this.$this_unsafeFlow;
                        if (obj instanceof DisplayMessage.VisibilityChanged) {
                            anonymousClass1.label = 1;
                            if (hVar.emit(obj, anonymousClass1) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj2);
                    }
                    return r.f34459a;
                }
            }

            @Override // xg.g
            public Object collect(xg.h hVar, ag.c cVar) {
                Object objCollect = displayMessages.collect(new AnonymousClass2(hVar), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        };
        k.s(new androidx.room.m(6, new xg.g() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;
                final /* synthetic */ DisplayRecoverer this$0;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2", f = "DisplayRecoverer.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends cg.c {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(ag.c cVar) {
                        super(cVar);
                    }

                    @Override // cg.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(xg.h hVar, DisplayRecoverer displayRecoverer) {
                    this.$this_unsafeFlow = hVar;
                    this.this$0 = displayRecoverer;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // xg.h
                public final Object emit(Object obj, ag.c cVar) {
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
                    Object obj2 = anonymousClass1.result;
                    bg.a aVar = bg.a.f2840a;
                    int i10 = anonymousClass1.label;
                    if (i10 == 0) {
                        n5.y(obj2);
                        xg.h hVar = this.$this_unsafeFlow;
                        if (m.a(((DisplayMessage.VisibilityChanged) obj).getOpportunityId(), this.this$0.opportunityId)) {
                            anonymousClass1.label = 1;
                            if (hVar.emit(obj, anonymousClass1) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj2);
                    }
                    return r.f34459a;
                }
            }

            @Override // xg.g
            public Object collect(xg.h hVar, ag.c cVar) {
                Object objCollect = gVar.collect(new AnonymousClass2(hVar, this), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new AnonymousClass2(null)), scope);
    }

    public final void stop() {
        AdTaskRemovalDetectionService.Companion.stop(this.context);
    }
}
