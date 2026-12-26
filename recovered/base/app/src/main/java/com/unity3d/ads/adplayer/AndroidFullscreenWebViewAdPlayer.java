package com.unity3d.ads.adplayer;

import af.y;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cf.j5;
import cf.n5;
import cg.i;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.CurrentActivityDataSource;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.OfferwallShowEvent;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.OpenMeasurementRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import com.unity3d.services.core.properties.ClientProperties;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import ug.c0;
import ug.e0;
import ug.i1;
import ug.s;
import ug.t;
import ug.x1;
import vf.r;
import xg.k;
import xg.m1;
import xg.p0;
import xg.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidFullscreenWebViewAdPlayer implements AdPlayer, FullscreenAdPlayer {
    public static final Companion Companion = new Companion(null);
    private static final p0 displayMessages = k.b(0, 0, 7);
    private final vf.d adObject$delegate;
    private final AdRepository adRepository;
    private final Context context;
    private final CurrentActivityDataSource currentActivityDataSource;
    private final DeviceInfoRepository deviceInfoRepository;
    private final DisplayRecovererFactory displayRecovererFactory;
    private final OfferwallManager offerwallManager;
    private final OpenMeasurementRepository openMeasurementRepository;
    private final String opportunityId;
    private final OrientationRepository orientationRepository;
    private DisplayRecoverer recoverer;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final AtomicBoolean wasDestroyed;
    private final WebViewAdPlayer webViewAdPlayer;
    private final WebViewContainer webViewContainer;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final p0 getDisplayMessages() {
            return AndroidFullscreenWebViewAdPlayer.displayMessages;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {225, 230, 234, 238}, m = "destroy")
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
            return AndroidFullscreenWebViewAdPlayer.this.destroy(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {247, 248, 249, 250, 253, 254, 257}, m = "invokeSuspend")
    public static final class C00081 extends i implements kg.e {
        final /* synthetic */ DisplayMessage $displayMessage;
        int label;
        final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00081(DisplayMessage displayMessage, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ag.c cVar) {
            super(2, cVar);
            this.$displayMessage = displayMessage;
            this.this$0 = androidFullscreenWebViewAdPlayer;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00081(this.$displayMessage, this.this$0, cVar);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
        
            if (r5.requestShow(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
        
            if (r5.emit(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
        
            if (r5.sendVisibilityChange(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
        
            if (r5.sendFocusChange(r1, r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00cb, code lost:
        
            if (r5 == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00e4, code lost:
        
            if (r5.sendActivityDestroyed(r4) == r0) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f4, code lost:
        
            if (r5.destroy(r4) == r0) goto L49;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                Method dump skipped, instruction units count: 270
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.C00081.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00081) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
    public static final class C00091 extends i implements kg.e {
        final /* synthetic */ s $listenerStarted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00091(s sVar, ag.c cVar) {
            super(2, cVar);
            this.$listenerStarted = sVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00091(this.$listenerStarted, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            t tVar = (t) this.$listenerStarted;
            r rVar = r.f34459a;
            tVar.G(rVar);
            return rVar;
        }

        @Override // kg.e
        public final Object invoke(xg.h hVar, ag.c cVar) {
            return ((C00091) create(hVar, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$11", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {158}, m = "invokeSuspend")
    public static final class AnonymousClass11 extends i implements kg.e {
        final /* synthetic */ int $defaultIntentFlags;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ s $listenerStarted;
        final /* synthetic */ int $selectedIntentFlags;
        final /* synthetic */ ShowOptions $showOptions;
        final /* synthetic */ Context $startContext;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(s sVar, int i4, int i10, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, Context context, ShowOptions showOptions, Intent intent, ag.c cVar) {
            super(2, cVar);
            this.$listenerStarted = sVar;
            this.$selectedIntentFlags = i4;
            this.$defaultIntentFlags = i10;
            this.this$0 = androidFullscreenWebViewAdPlayer;
            this.$startContext = context;
            this.$showOptions = showOptions;
            this.$intent = intent;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            AnonymousClass11 anonymousClass11 = new AnonymousClass11(this.$listenerStarted, this.$selectedIntentFlags, this.$defaultIntentFlags, this.this$0, this.$startContext, this.$showOptions, this.$intent, cVar);
            anonymousClass11.L$0 = obj;
            return anonymousClass11;
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objI;
            Object objI2;
            Activity currentActivity;
            Object objI3;
            r rVar = r.f34459a;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                c0 c0Var = (c0) this.L$0;
                s sVar = this.$listenerStarted;
                this.L$0 = c0Var;
                this.label = 1;
                if (((t) sVar).m(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            int i10 = this.$selectedIntentFlags;
            int i11 = this.$defaultIntentFlags;
            Intent intent = i10 != i11 ? this.this$0.getIntent(this.$startContext, (AndroidShowOptions) this.$showOptions, i11) : this.$intent;
            try {
                this.$startContext.startActivity(this.$intent);
                objI = rVar;
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            int i12 = this.$selectedIntentFlags;
            int i13 = this.$defaultIntentFlags;
            Context context = this.$startContext;
            AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = this.this$0;
            Throwable thB = vf.i.b(objI);
            if (thB != null) {
                if (i12 != i13) {
                    try {
                        context.startActivity(intent);
                        objI2 = rVar;
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                } else {
                    objI2 = n5.i(thB);
                }
                Throwable thB2 = vf.i.b(objI2);
                if (thB2 != null) {
                    if (!androidFullscreenWebViewAdPlayer.sessionRepository.getNativeConfiguration().getFeatureFlags().getRetryShowWithCurrentActivity() || (currentActivity = androidFullscreenWebViewAdPlayer.currentActivityDataSource.getCurrentActivity()) == null) {
                        throw thB2;
                    }
                    try {
                        currentActivity.startActivity(intent);
                        objI3 = rVar;
                    } catch (Throwable th4) {
                        objI3 = n5.i(th4);
                    }
                    if (!(objI3 instanceof vf.h)) {
                        SendDiagnosticEvent.DefaultImpls.invoke$default(androidFullscreenWebViewAdPlayer.sendDiagnosticEvent, "native_show_start_activity_retried_with_current_activity", (Double) null, (Map) null, (Map) null, androidFullscreenWebViewAdPlayer.getAdObject(), (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
                    }
                    Throwable thB3 = vf.i.b(objI3);
                    if (thB3 != null) {
                        throw thB3;
                    }
                }
            }
            return rVar;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass11) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {191, 194, 199}, m = "invokeSuspend")
    public static final class AnonymousClass12 extends i implements kg.e {
        final /* synthetic */ s $listenerStarted;
        final /* synthetic */ ShowOptions $showOptions;
        int label;
        final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$1", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {193}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements kg.e {
            final /* synthetic */ ShowOptions $showOptions;
            int label;
            final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ShowOptions showOptions, ag.c cVar) {
                super(2, cVar);
                this.this$0 = androidFullscreenWebViewAdPlayer;
                this.$showOptions = showOptions;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new AnonymousClass1(this.this$0, this.$showOptions, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayReady displayReady = new DisplayMessage.DisplayReady(this.this$0.opportunityId, ((AndroidShowOptions) this.$showOptions).getUnityAdsShowOptions(), false, 4, null);
                    this.label = 1;
                    if (displayMessages.emit(displayReady, this) == aVar) {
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
            public final Object invoke(xg.h hVar, ag.c cVar) {
                return ((AnonymousClass1) create(hVar, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends i implements kg.e {
            /* synthetic */ Object L$0;
            int label;

            public AnonymousClass2(ag.c cVar) {
                super(2, cVar);
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kg.e
            public final Object invoke(OfferwallShowEvent offerwallShowEvent, ag.c cVar) {
                return ((AnonymousClass2) create(offerwallShowEvent, cVar)).invokeSuspend(r.f34459a);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return Boolean.valueOf(m.a((OfferwallShowEvent) this.L$0, OfferwallShowEvent.Show.INSTANCE));
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$4, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public /* synthetic */ class AnonymousClass4 implements xg.h, kotlin.jvm.internal.h {
            final /* synthetic */ WebViewAdPlayer $tmp0;

            public AnonymousClass4(WebViewAdPlayer webViewAdPlayer) {
                this.$tmp0 = webViewAdPlayer;
            }

            @Override // xg.h
            public final Object emit(OfferwallEvent offerwallEvent, ag.c cVar) {
                Object objSendOfferwallEvent = this.$tmp0.sendOfferwallEvent(offerwallEvent, cVar);
                return objSendOfferwallEvent == bg.a.f2840a ? objSendOfferwallEvent : r.f34459a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof xg.h) && (obj instanceof kotlin.jvm.internal.h)) {
                    return m.a(getFunctionDelegate(), ((kotlin.jvm.internal.h) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.h
            public final vf.a getFunctionDelegate() {
                return new kotlin.jvm.internal.k(2, 0, WebViewAdPlayer.class, this.$tmp0, "sendOfferwallEvent", "sendOfferwallEvent(Lcom/unity3d/services/ads/offerwall/OfferwallEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(s sVar, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, ShowOptions showOptions, ag.c cVar) {
            super(2, cVar);
            this.$listenerStarted = sVar;
            this.this$0 = androidFullscreenWebViewAdPlayer;
            this.$showOptions = showOptions;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass12(this.$listenerStarted, this.this$0, this.$showOptions, cVar);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0067  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x008e, code lost:
        
            if (r1.collect(r3, r7) == r0) goto L23;
         */
        @Override // cg.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                bg.a r0 = bg.a.f2840a
                int r1 = r7.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                cf.n5.y(r8)
                goto L91
            L14:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1c:
                cf.n5.y(r8)
                goto L57
            L20:
                cf.n5.y(r8)
                goto L34
            L24:
                cf.n5.y(r8)
                ug.s r8 = r7.$listenerStarted
                r7.label = r4
                ug.t r8 = (ug.t) r8
                java.lang.Object r8 = r8.m(r7)
                if (r8 != r0) goto L34
                goto L90
            L34:
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer r8 = r7.this$0
                xg.g r8 = r8.getOnOfferwallEvent()
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$1 r1 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$1
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer r4 = r7.this$0
                com.unity3d.ads.adplayer.ShowOptions r5 = r7.$showOptions
                r6 = 0
                r1.<init>(r4, r5, r6)
                xg.p r4 = new xg.p
                r4.<init>(r1, r8)
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$2 r8 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$2
                r8.<init>(r6)
                r7.label = r3
                java.lang.Object r8 = xg.k.p(r4, r8, r7)
                if (r8 != r0) goto L57
                goto L90
            L57:
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer r8 = r7.this$0
                com.unity3d.ads.core.data.manager.OfferwallManager r8 = com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.access$getOfferwallManager$p(r8)
                com.unity3d.ads.adplayer.ShowOptions r1 = r7.$showOptions
                com.unity3d.ads.adplayer.AndroidShowOptions r1 = (com.unity3d.ads.adplayer.AndroidShowOptions) r1
                java.lang.String r1 = r1.getOfferwallPlacementName()
                if (r1 != 0) goto L69
                java.lang.String r1 = ""
            L69:
                xg.g r8 = r8.showAd(r1)
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer r1 = r7.this$0
                ug.c0 r1 = r1.getScope()
                r3 = 5
                xg.r0 r8 = xg.k.v(r8, r1, r3)
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1 r1 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$invokeSuspend$$inlined$mapNotNull$1
                r1.<init>()
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer r8 = r7.this$0
                com.unity3d.ads.adplayer.WebViewAdPlayer r8 = com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.access$getWebViewAdPlayer$p(r8)
                com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$4 r3 = new com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$12$4
                r3.<init>(r8)
                r7.label = r2
                java.lang.Object r8 = r1.collect(r3, r7)
                if (r8 != r0) goto L91
            L90:
                return r0
            L91:
                vf.r r8 = vf.r.f34459a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer.AnonymousClass12.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass12) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass3 extends kotlin.jvm.internal.a implements kg.e {
        public AnonymousClass3(Object obj) {
            super(2, 12, AndroidFullscreenWebViewAdPlayer.class, obj, "displayEventsRouter", "displayEventsRouter(Lcom/unity3d/ads/adplayer/DisplayMessage;)Lkotlinx/coroutines/Job;");
        }

        @Override // kg.e
        public final Object invoke(DisplayMessage displayMessage, ag.c cVar) {
            return AndroidFullscreenWebViewAdPlayer.show$displayEventsRouter((AndroidFullscreenWebViewAdPlayer) this.receiver, displayMessage, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass4 extends kotlin.jvm.internal.k implements kg.e {
        public AnonymousClass4(Object obj) {
            super(2, 0, AndroidFullscreenWebViewAdPlayer.class, obj, "handleVolumeSettingsChange", "handleVolumeSettingsChange(Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }

        @Override // kg.e
        public final Object invoke(VolumeSettingsChange volumeSettingsChange, ag.c cVar) {
            return ((AndroidFullscreenWebViewAdPlayer) this.receiver).handleVolumeSettingsChange(volumeSettingsChange, cVar);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$6", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {115}, m = "invokeSuspend")
    public static final class AnonymousClass6 extends i implements kg.e {
        int label;

        public AnonymousClass6(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass6(cVar);
        }

        @Override // kg.e
        public final Object invoke(ShowEvent showEvent, ag.c cVar) {
            return ((AnonymousClass6) create(showEvent, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = AndroidFullscreenWebViewAdPlayer.this;
                this.label = 1;
                if (androidFullscreenWebViewAdPlayer.destroy(this) == aVar) {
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
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$8", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {120}, m = "invokeSuspend")
    public static final class AnonymousClass8 extends i implements kg.e {
        int label;

        public AnonymousClass8(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidFullscreenWebViewAdPlayer.this.new AnonymousClass8(cVar);
        }

        @Override // kg.e
        public final Object invoke(ShowEvent showEvent, ag.c cVar) {
            return ((AnonymousClass8) create(showEvent, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.DisplayStarted displayStarted = new DisplayMessage.DisplayStarted(AndroidFullscreenWebViewAdPlayer.this.opportunityId);
                this.label = 1;
                if (displayMessages.emit(displayStarted, this) == aVar) {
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
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class AnonymousClass9 extends kotlin.jvm.internal.k implements kg.e {
        public AnonymousClass9(Object obj) {
            super(2, 0, AndroidFullscreenWebViewAdPlayer.class, obj, "handleSessionChange", "handleSessionChange(Lcom/unity3d/ads/core/data/model/SessionChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }

        @Override // kg.e
        public final Object invoke(SessionChange sessionChange, ag.c cVar) {
            return ((AndroidFullscreenWebViewAdPlayer) this.receiver).handleSessionChange(sessionChange, cVar);
        }
    }

    public AndroidFullscreenWebViewAdPlayer(WebViewAdPlayer webViewAdPlayer, String opportunityId, WebViewContainer webViewContainer, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository, OpenMeasurementRepository openMeasurementRepository, OfferwallManager offerwallManager, SendDiagnosticEvent sendDiagnosticEvent, AdRepository adRepository, OrientationRepository orientationRepository, Context context, CurrentActivityDataSource currentActivityDataSource, DisplayRecovererFactory displayRecovererFactory) {
        m.f(webViewAdPlayer, "webViewAdPlayer");
        m.f(opportunityId, "opportunityId");
        m.f(webViewContainer, "webViewContainer");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(sessionRepository, "sessionRepository");
        m.f(openMeasurementRepository, "openMeasurementRepository");
        m.f(offerwallManager, "offerwallManager");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(adRepository, "adRepository");
        m.f(orientationRepository, "orientationRepository");
        m.f(context, "context");
        m.f(currentActivityDataSource, "currentActivityDataSource");
        m.f(displayRecovererFactory, "displayRecovererFactory");
        this.webViewAdPlayer = webViewAdPlayer;
        this.opportunityId = opportunityId;
        this.webViewContainer = webViewContainer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.openMeasurementRepository = openMeasurementRepository;
        this.offerwallManager = offerwallManager;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.adRepository = adRepository;
        this.orientationRepository = orientationRepository;
        this.context = context;
        this.currentActivityDataSource = currentActivityDataSource;
        this.displayRecovererFactory = displayRecovererFactory;
        this.adObject$delegate = j5.z(new y(this, 8));
        this.wasDestroyed = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdObject adObject_delegate$lambda$1(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
        Object objI;
        try {
            AdRepository adRepository = androidFullscreenWebViewAdPlayer.adRepository;
            UUID uuidFromString = UUID.fromString(androidFullscreenWebViewAdPlayer.opportunityId);
            m.e(uuidFromString, "fromString(...)");
            objI = adRepository.getAd(ProtobufExtensionsKt.toByteString(uuidFromString));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        return (AdObject) objI;
    }

    private final i1 displayEventsRouter(DisplayMessage displayMessage) {
        return e0.D(getScope(), null, null, new C00081(displayMessage, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getAdObject() {
        return (AdObject) this.adObject$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Intent getIntent(Context context, AndroidShowOptions androidShowOptions, int i4) {
        Intent intent = new Intent(context, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = androidShowOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(i4);
        intent.putExtra("orientation", ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleSessionChange(SessionChange sessionChange, ag.c cVar) {
        boolean z2 = sessionChange instanceof SessionChange.UserConsentChange;
        r rVar = r.f34459a;
        if (z2) {
            WebViewAdPlayer webViewAdPlayer = this.webViewAdPlayer;
            byte[] byteArray = ((SessionChange.UserConsentChange) sessionChange).getValue().toByteArray();
            m.e(byteArray, "toByteArray(...)");
            Object objSendUserConsentChange = webViewAdPlayer.sendUserConsentChange(byteArray, cVar);
            return objSendUserConsentChange == bg.a.f2840a ? objSendUserConsentChange : rVar;
        }
        if (!(sessionChange instanceof SessionChange.PrivacyFsmChange)) {
            throw new bb.m(false);
        }
        WebViewAdPlayer webViewAdPlayer2 = this.webViewAdPlayer;
        byte[] byteArray2 = ((SessionChange.PrivacyFsmChange) sessionChange).getValue().toByteArray();
        m.e(byteArray2, "toByteArray(...)");
        Object objSendPrivacyFsmChange = webViewAdPlayer2.sendPrivacyFsmChange(byteArray2, cVar);
        return objSendPrivacyFsmChange == bg.a.f2840a ? objSendPrivacyFsmChange : rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleVolumeSettingsChange(VolumeSettingsChange volumeSettingsChange, ag.c cVar) {
        boolean z2 = volumeSettingsChange instanceof VolumeSettingsChange.MuteChange;
        r rVar = r.f34459a;
        if (z2) {
            Object objSendMuteChange = this.webViewAdPlayer.sendMuteChange(((VolumeSettingsChange.MuteChange) volumeSettingsChange).isMuted(), cVar);
            return objSendMuteChange == bg.a.f2840a ? objSendMuteChange : rVar;
        }
        if (!(volumeSettingsChange instanceof VolumeSettingsChange.VolumeChange)) {
            throw new bb.m(false);
        }
        Object objSendVolumeChange = this.webViewAdPlayer.sendVolumeChange(((VolumeSettingsChange.VolumeChange) volumeSettingsChange).getVolume(), cVar);
        return objSendVolumeChange == bg.a.f2840a ? objSendVolumeChange : rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object show$displayEventsRouter(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, DisplayMessage displayMessage, ag.c cVar) {
        androidFullscreenWebViewAdPlayer.displayEventsRouter(displayMessage);
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r show$lambda$7(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, Throwable th2) {
        if (th2 != null) {
            e0.D(e0.b(androidFullscreenWebViewAdPlayer.getScope().getCoroutineContext().plus(x1.f33620a)), null, null, new AndroidFullscreenWebViewAdPlayer$show$10$1(androidFullscreenWebViewAdPlayer, null), 3);
        }
        return r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object destroy(ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        WebViewContainer webViewContainer;
        DisplayRecoverer displayRecoverer;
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
        r rVar = r.f34459a;
        if (i10 == 0) {
            n5.y(obj);
            if (this.wasDestroyed.getAndSet(true)) {
                return rVar;
            }
            this.webViewAdPlayer.dispatchShowCompleted();
            p0 p0Var = displayMessages;
            DisplayMessage.DisplayFinishRequest displayFinishRequest = new DisplayMessage.DisplayFinishRequest(this.opportunityId);
            anonymousClass1.label = 1;
            if (p0Var.emit(displayFinishRequest, anonymousClass1) != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            n5.y(obj);
        } else {
            if (i10 == 2) {
                n5.y(obj);
                webViewContainer = getWebViewContainer();
                anonymousClass1.label = 3;
                if (webViewContainer.destroy(anonymousClass1) != aVar) {
                    displayRecoverer = this.recoverer;
                    if (displayRecoverer != null) {
                        displayRecoverer.stop();
                    }
                    anonymousClass1.label = 4;
                    if (AdPlayer.DefaultImpls.destroy(this, anonymousClass1) == aVar) {
                    }
                }
                return aVar;
            }
            if (i10 == 3) {
                n5.y(obj);
                displayRecoverer = this.recoverer;
                if (displayRecoverer != null) {
                    displayRecoverer.stop();
                }
                anonymousClass1.label = 4;
                if (AdPlayer.DefaultImpls.destroy(this, anonymousClass1) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
        }
        return rVar;
        if (this.openMeasurementRepository.hasSessionFinished(ByteStringsKt.toByteStringUtf8(this.opportunityId))) {
            anonymousClass1.label = 2;
            if (e0.n(1000L, anonymousClass1) != aVar) {
                webViewContainer = getWebViewContainer();
                anonymousClass1.label = 3;
                if (webViewContainer.destroy(anonymousClass1) != aVar) {
                    displayRecoverer = this.recoverer;
                    if (displayRecoverer != null) {
                        displayRecoverer.stop();
                    }
                    anonymousClass1.label = 4;
                    if (AdPlayer.DefaultImpls.destroy(this, anonymousClass1) == aVar) {
                        return rVar;
                    }
                }
            }
        } else {
            webViewContainer = getWebViewContainer();
            anonymousClass1.label = 3;
            if (webViewContainer.destroy(anonymousClass1) != aVar) {
                displayRecoverer = this.recoverer;
                if (displayRecoverer != null) {
                    displayRecoverer.stop();
                }
                anonymousClass1.label = 4;
                if (AdPlayer.DefaultImpls.destroy(this, anonymousClass1) == aVar) {
                    return rVar;
                }
            }
        }
        return aVar;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void dispatchShowCompleted() {
        this.webViewAdPlayer.dispatchShowCompleted();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public xg.g getOnLoadEvent() {
        return this.webViewAdPlayer.getOnLoadEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public xg.g getOnOfferwallEvent() {
        return this.webViewAdPlayer.getOnOfferwallEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public xg.g getOnShowEvent() {
        return this.webViewAdPlayer.getOnShowEvent();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public c0 getScope() {
        return this.webViewAdPlayer.getScope();
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public WebViewContainer getWebViewContainer() {
        return this.webViewContainer;
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onAllowedPiiChange(byte[] bArr, ag.c cVar) {
        return this.webViewAdPlayer.onAllowedPiiChange(bArr, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object onBroadcastEvent(String str, ag.c cVar) {
        return this.webViewAdPlayer.onBroadcastEvent(str, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object requestShow(Map<String, ? extends Object> map, ag.c cVar) {
        return this.webViewAdPlayer.requestShow(map, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendActivityDestroyed(ag.c cVar) {
        return this.webViewAdPlayer.sendActivityDestroyed(cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendFocusChange(boolean z2, ag.c cVar) {
        return this.webViewAdPlayer.sendFocusChange(z2, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendMuteChange(boolean z2, ag.c cVar) {
        return this.webViewAdPlayer.sendMuteChange(z2, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendOfferwallEvent(OfferwallEvent offerwallEvent, ag.c cVar) {
        return this.webViewAdPlayer.sendOfferwallEvent(offerwallEvent, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendPrivacyFsmChange(byte[] bArr, ag.c cVar) {
        return this.webViewAdPlayer.sendPrivacyFsmChange(bArr, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendUserConsentChange(byte[] bArr, ag.c cVar) {
        return this.webViewAdPlayer.sendUserConsentChange(bArr, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVisibilityChange(boolean z2, ag.c cVar) {
        return this.webViewAdPlayer.sendVisibilityChange(z2, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public Object sendVolumeChange(double d10, ag.c cVar) {
        return this.webViewAdPlayer.sendVolumeChange(d10, cVar);
    }

    @Override // com.unity3d.ads.adplayer.AdPlayer
    public void show(ShowOptions showOptions) {
        Context context;
        m.f(showOptions, "showOptions");
        if (!(showOptions instanceof AndroidShowOptions)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        AndroidShowOptions androidShowOptions = (AndroidShowOptions) showOptions;
        this.recoverer = this.displayRecovererFactory.create(this.opportunityId, getAdObject(), androidShowOptions, getScope());
        boolean zIsOfferwallAd = androidShowOptions.isOfferwallAd();
        t tVarA = e0.a();
        final m1 m1Var = new m1(displayMessages, new C00091(tVarA, null));
        int i4 = 6;
        k.s(new androidx.room.m(i4, new xg.g() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;
                final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$1$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(xg.h hVar, AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
                    this.$this_unsafeFlow = hVar;
                    this.this$0 = androidFullscreenWebViewAdPlayer;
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
                        if (m.a(((DisplayMessage) obj).getOpportunityId(), this.this$0.opportunityId)) {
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
                Object objCollect = m1Var.collect(new AnonymousClass2(hVar, this), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new AnonymousClass3(this)), getScope());
        k.s(new androidx.room.m(i4, this.deviceInfoRepository.getVolumeSettingsChange(), new AnonymousClass4(this)), getScope());
        final t0 onShowEvent = this.webViewAdPlayer.getOnShowEvent();
        k.s(new androidx.room.m(i4, new xg.g() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$2$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {50}, m = "emit")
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
                        ShowEvent showEvent = (ShowEvent) obj;
                        if ((showEvent instanceof ShowEvent.Completed) || (showEvent instanceof ShowEvent.Error)) {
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
                Object objCollect = onShowEvent.collect(new AnonymousClass2(hVar), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new AnonymousClass6(null)), getScope());
        final t0 onShowEvent2 = this.webViewAdPlayer.getOnShowEvent();
        k.s(new androidx.room.m(i4, new xg.g() { // from class: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter$3$2", f = "AndroidFullscreenWebViewAdPlayer.kt", l = {50}, m = "emit")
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
                        if (((ShowEvent) obj) instanceof ShowEvent.Started) {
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
                Object objCollect = onShowEvent2.collect(new AnonymousClass2(hVar), cVar);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new AnonymousClass8(null)), getScope());
        k.s(new androidx.room.m(i4, this.sessionRepository.getOnChange(), new AnonymousClass9(this)), getScope());
        e0.u(getScope().getCoroutineContext()).invokeOnCompletion(new af.i(this, 11));
        AdObject adObject = getAdObject();
        WeakReference<Activity> activity = adObject != null ? adObject.getActivity() : null;
        Activity activity2 = activity != null ? activity.get() : null;
        boolean z2 = activity2 != null;
        if (z2) {
            ClientProperties.setActivity(activity2);
        }
        if (activity != null && !z2) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_activity_not_available", (Double) null, (Map) null, (Map) null, getAdObject(), (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
        }
        if (zIsOfferwallAd) {
            e0.D(getScope(), null, null, new AnonymousClass12(tVarA, this, showOptions, null), 3);
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_ad_viewer_fullscreen", (Double) null, (Map) null, (Map) null, getAdObject(), (Integer) null, (ByteString) null, (MediationInfo) null, 238, (Object) null);
        int overwriteIntentFlagActivity = this.sessionRepository.getNativeConfiguration().getOverwriteIntentFlagActivity();
        Integer numValueOf = Integer.valueOf(overwriteIntentFlagActivity);
        if (overwriteIntentFlagActivity == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 268500992;
        if (z2) {
            m.c(activity2);
            context = activity2;
        } else {
            context = this.context;
        }
        e0.D(getScope(), null, null, new AnonymousClass11(tVarA, iIntValue, 268500992, this, context, showOptions, getIntent(context, androidShowOptions, iIntValue), null), 3);
    }
}
