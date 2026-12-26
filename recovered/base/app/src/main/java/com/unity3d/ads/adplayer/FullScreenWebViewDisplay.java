package com.unity3d.ads.adplayer;

import af.x2;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.WebView;
import androidx.lifecycle.t0;
import cf.hj;
import cf.j5;
import cf.n5;
import cf.oj;
import cf.rc;
import cf.x5;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.domain.ISDKDispatchers;
import d.a0;
import d.o;
import e3.a1;
import e3.b1;
import e3.c1;
import g4.x;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import ug.c0;
import ug.e0;
import ug.i1;
import vf.r;
import xg.k;
import xg.m1;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class FullScreenWebViewDisplay extends o implements IServiceComponent {
    private final vf.d adObject$delegate;
    private final vf.d dispatchers$delegate;
    private boolean finishRequestedBySdk;
    private boolean isRecoveryReattach;
    private String opportunityId = "";
    private final vf.d recoverFullscreenDisplayEnabled$delegate;
    private final vf.d sendDiagnosticEvent$delegate;
    private final vf.d sessionRepository$delegate;
    private Map<String, ? extends Object> showOptions;
    private final g.c startForResult;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$loadWebView$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$loadWebView$1", f = "FullScreenWebViewDisplay.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        final /* synthetic */ WebView $webView;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$loadWebView$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$loadWebView$1$1", f = "FullScreenWebViewDisplay.kt", l = {232}, m = "invokeSuspend")
        public static final class C00021 extends i implements kg.e {
            int label;
            final /* synthetic */ FullScreenWebViewDisplay this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00021(FullScreenWebViewDisplay fullScreenWebViewDisplay, ag.c cVar) {
                super(2, cVar);
                this.this$0 = fullScreenWebViewDisplay;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new C00021(this.this$0, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayReady displayReady = new DisplayMessage.DisplayReady(this.this$0.opportunityId, this.this$0.showOptions, this.this$0.isRecoveryReattach);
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
            public final Object invoke(c0 c0Var, ag.c cVar) {
                return ((C00021) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$loadWebView$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$loadWebView$1$2", f = "FullScreenWebViewDisplay.kt", l = {238}, m = "invokeSuspend")
        public static final class AnonymousClass2 extends i implements kg.e {
            int label;
            final /* synthetic */ FullScreenWebViewDisplay this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(FullScreenWebViewDisplay fullScreenWebViewDisplay, ag.c cVar) {
                super(2, cVar);
                this.this$0 = fullScreenWebViewDisplay;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                return new AnonymousClass2(this.this$0, cVar);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayError displayError = new DisplayMessage.DisplayError(this.this$0.opportunityId, "WebView failed to attach to FullScreenWebViewDisplay.");
                    this.label = 1;
                    if (displayMessages.emit(displayError, this) == aVar) {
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
            public final Object invoke(c0 c0Var, ag.c cVar) {
                return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WebView webView, FullScreenWebViewDisplay fullScreenWebViewDisplay, ag.c cVar) {
            super(2, cVar);
            this.$webView = webView;
            this.this$0 = fullScreenWebViewDisplay;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass1(this.$webView, this.this$0, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            r rVar = r.f34459a;
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            try {
                ViewParent parent = this.$webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(this.$webView);
                }
                this.this$0.setContentView(this.$webView);
                e0.D(e0.b(this.this$0.getDispatchers().getDefault()), null, null, new C00021(this.this$0, null), 3);
                return rVar;
            } catch (Throwable th2) {
                if (th2 instanceof CancellationException) {
                    return rVar;
                }
                e0.D(e0.b(this.this$0.getDispatchers().getDefault()), null, null, new AnonymousClass2(this.this$0, null), 3);
                this.this$0.setResult(0);
                this.this$0.finishBySdk();
                return rVar;
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$1", f = "FullScreenWebViewDisplay.kt", l = {90}, m = "invokeSuspend")
    public static final class C00211 extends i implements kg.e {
        int label;

        public C00211(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new C00211(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.DisplayError displayError = new DisplayMessage.DisplayError(FullScreenWebViewDisplay.this.opportunityId, "Opportunity ID not found");
                this.label = 1;
                if (displayMessages.emit(displayError, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00211) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$2", f = "FullScreenWebViewDisplay.kt", l = {100}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new AnonymousClass2(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.DisplayError displayError = new DisplayMessage.DisplayError(FullScreenWebViewDisplay.this.opportunityId, "AdPlayer is not active. Could be because show was called while the app was in background.");
                this.label = 1;
                if (displayMessages.emit(displayError, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$6", f = "FullScreenWebViewDisplay.kt", l = {121}, m = "invokeSuspend")
    public static final class AnonymousClass6 extends i implements kg.e {
        final /* synthetic */ i1 $playerJob;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(i1 i1Var, FullScreenWebViewDisplay fullScreenWebViewDisplay, ag.c cVar) {
            super(2, cVar);
            this.$playerJob = i1Var;
            this.this$0 = fullScreenWebViewDisplay;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass6(this.$playerJob, this.this$0, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                i1 i1Var = this.$playerJob;
                this.label = 1;
                if (i1Var.join(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
            }
            this.this$0.finishBySdk();
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass6) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onCreate$7", f = "FullScreenWebViewDisplay.kt", l = {127}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends i implements kg.e {
        int label;

        public AnonymousClass7(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new AnonymousClass7(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                FullScreenWebViewDisplay fullScreenWebViewDisplay = FullScreenWebViewDisplay.this;
                this.label = 1;
                if (fullScreenWebViewDisplay.listenToAdPlayerEvents(this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass7) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onDestroy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onDestroy$1", f = "FullScreenWebViewDisplay.kt", l = {284}, m = "invokeSuspend")
    public static final class C00221 extends i implements kg.e {
        int label;

        public C00221(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new C00221(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.DisplayDestroyed displayDestroyed = new DisplayMessage.DisplayDestroyed(FullScreenWebViewDisplay.this.opportunityId, FullScreenWebViewDisplay.this.finishRequestedBySdk);
                this.label = 1;
                if (displayMessages.emit(displayDestroyed, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00221) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onPause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onPause$1", f = "FullScreenWebViewDisplay.kt", l = {271}, m = "invokeSuspend")
    public static final class C00231 extends i implements kg.e {
        int label;

        public C00231(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new C00231(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.VisibilityChanged visibilityChanged = new DisplayMessage.VisibilityChanged(FullScreenWebViewDisplay.this.opportunityId, false);
                this.label = 1;
                if (displayMessages.emit(visibilityChanged, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00231) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onPause$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onPause$2", f = "FullScreenWebViewDisplay.kt", l = {276}, m = "invokeSuspend")
    public static final class C00242 extends i implements kg.e {
        int label;

        public C00242(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new C00242(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.DisplayDestroyed displayDestroyed = new DisplayMessage.DisplayDestroyed(FullScreenWebViewDisplay.this.opportunityId, FullScreenWebViewDisplay.this.finishRequestedBySdk);
                this.label = 1;
                if (displayMessages.emit(displayDestroyed, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00242) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onResume$1", f = "FullScreenWebViewDisplay.kt", l = {263}, m = "invokeSuspend")
    public static final class C00251 extends i implements kg.e {
        int label;

        public C00251(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new C00251(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.VisibilityChanged visibilityChanged = new DisplayMessage.VisibilityChanged(FullScreenWebViewDisplay.this.opportunityId, true);
                this.label = 1;
                if (displayMessages.emit(visibilityChanged, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00251) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onWindowFocusChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$onWindowFocusChanged$1", f = "FullScreenWebViewDisplay.kt", l = {300}, m = "invokeSuspend")
    public static final class C00261 extends i implements kg.e {
        final /* synthetic */ boolean $hasFocus;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00261(boolean z2, ag.c cVar) {
            super(2, cVar);
            this.$hasFocus = z2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return FullScreenWebViewDisplay.this.new C00261(this.$hasFocus, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.FocusChanged focusChanged = new DisplayMessage.FocusChanged(FullScreenWebViewDisplay.this.opportunityId, this.$hasFocus);
                this.label = 1;
                if (displayMessages.emit(focusChanged, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00261) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$openUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$openUrl$1", f = "FullScreenWebViewDisplay.kt", l = {212}, m = "invokeSuspend")
    public static final class C00271 extends i implements kg.e {
        final /* synthetic */ String $opportunityId;
        final /* synthetic */ boolean $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00271(String str, boolean z2, ag.c cVar) {
            super(2, cVar);
            this.$opportunityId = str;
            this.$result = z2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new C00271(this.$opportunityId, this.$result, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                p0 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                DisplayMessage.OpenUrlResult openUrlResult = new DisplayMessage.OpenUrlResult(this.$opportunityId, this.$result);
                this.label = 1;
                if (displayMessages.emit(openUrlResult, this) == aVar) {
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
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00271) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public FullScreenWebViewDisplay() {
        final String str = "";
        vf.e eVar = vf.e.f34443b;
        this.sendDiagnosticEvent$delegate = j5.y(eVar, new kg.a() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // kg.a
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(SendDiagnosticEvent.class));
            }
        });
        final int i4 = 0;
        this.adObject$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.adplayer.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FullScreenWebViewDisplay f18799b;

            {
                this.f18799b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return FullScreenWebViewDisplay.adObject_delegate$lambda$2(this.f18799b);
                    default:
                        return Boolean.valueOf(FullScreenWebViewDisplay.recoverFullscreenDisplayEnabled_delegate$lambda$3(this.f18799b));
                }
            }
        });
        this.dispatchers$delegate = j5.y(eVar, new kg.a() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.core.domain.ISDKDispatchers, java.lang.Object] */
            @Override // kg.a
            public final ISDKDispatchers invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(ISDKDispatchers.class));
            }
        });
        this.sessionRepository$delegate = j5.y(eVar, new kg.a() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.repository.SessionRepository, java.lang.Object] */
            @Override // kg.a
            public final SessionRepository invoke() {
                IServiceComponent iServiceComponent = this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(SessionRepository.class));
            }
        });
        final int i10 = 1;
        this.recoverFullscreenDisplayEnabled$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.adplayer.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FullScreenWebViewDisplay f18799b;

            {
                this.f18799b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return FullScreenWebViewDisplay.adObject_delegate$lambda$2(this.f18799b);
                    default:
                        return Boolean.valueOf(FullScreenWebViewDisplay.recoverFullscreenDisplayEnabled_delegate$lambda$3(this.f18799b));
                }
            }
        });
        g.c cVarRegisterForActivityResult = registerForActivityResult(new x(5), new a6.o(7));
        m.e(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.startForResult = cVarRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdObject adObject_delegate$lambda$2(final FullScreenWebViewDisplay fullScreenWebViewDisplay) {
        Object objI;
        final String str = "";
        try {
            AdRepository adRepositoryAdObject_delegate$lambda$2$lambda$0 = adObject_delegate$lambda$2$lambda$0(j5.y(vf.e.f34443b, new kg.a() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$adObject_delegate$lambda$2$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.repository.AdRepository, java.lang.Object] */
                @Override // kg.a
                public final AdRepository invoke() {
                    IServiceComponent iServiceComponent = fullScreenWebViewDisplay;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str, d0.a(AdRepository.class));
                }
            }));
            UUID uuidFromString = UUID.fromString(fullScreenWebViewDisplay.opportunityId);
            m.e(uuidFromString, "fromString(...)");
            objI = adRepositoryAdObject_delegate$lambda$2$lambda$0.getAd(ProtobufExtensionsKt.toByteString(uuidFromString));
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        return (AdObject) objI;
    }

    private static final AdRepository adObject_delegate$lambda$2$lambda$0(vf.d dVar) {
        return (AdRepository) dVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishBySdk() {
        this.finishRequestedBySdk = true;
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdObject getAdObject() {
        return (AdObject) this.adObject$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ISDKDispatchers getDispatchers() {
        return (ISDKDispatchers) this.dispatchers$delegate.getValue();
    }

    private final boolean getRecoverFullscreenDisplayEnabled() {
        return ((Boolean) this.recoverFullscreenDisplayEnabled$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SendDiagnosticEvent getSendDiagnosticEvent() {
        return (SendDiagnosticEvent) this.sendDiagnosticEvent$delegate.getValue();
    }

    private final SessionRepository getSessionRepository() {
        return (SessionRepository) this.sessionRepository$delegate.getValue();
    }

    private final void hideSystemNavBar() {
        rc b1Var;
        Window window = getWindow();
        r8.i iVar = new r8.i(getWindow().getDecorView());
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 35) {
            b1Var = new c1(window, iVar);
        } else {
            b1Var = i4 >= 30 ? new b1(window, iVar) : new a1(window, iVar);
        }
        b1Var.s();
        b1Var.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object listenToAdPlayerEvents(ag.c cVar) {
        ug.m mVar = new ug.m(1, hj.l(cVar));
        mVar.s();
        final m1 m1Var = new m1(AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages(), new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this, mVar, null));
        k.s(new androidx.room.m(6, new xg.g() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;
                final /* synthetic */ FullScreenWebViewDisplay this$0;

                /* JADX INFO: renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2", f = "FullScreenWebViewDisplay.kt", l = {50}, m = "emit")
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

                public AnonymousClass2(xg.h hVar, FullScreenWebViewDisplay fullScreenWebViewDisplay) {
                    this.$this_unsafeFlow = hVar;
                    this.this$0 = fullScreenWebViewDisplay;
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
            public Object collect(xg.h hVar, ag.c cVar2) {
                Object objCollect = m1Var.collect(new AnonymousClass2(hVar, this), cVar2);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3(this, null)), t0.h(this));
        Object objR = mVar.r();
        return objR == bg.a.f2840a ? objR : r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadWebView(WebView webView) {
        e0.D(e0.b(getDispatchers().getMain()), null, null, new AnonymousClass1(webView, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r onCreate$lambda$8(d.r addCallback) {
        m.f(addCallback, "$this$addCallback");
        return r.f34459a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openUrl(String str, Intent intent, boolean z2) {
        Object objI;
        try {
            if (z2) {
                this.startForResult.a(intent);
            } else {
                intent.setFlags(268435456);
                startActivity(intent);
            }
            objI = r.f34459a;
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        e0.D(t0.h(this), getDispatchers().getDefault(), null, new C00271(str, !(objI instanceof vf.h), null), 2);
    }

    public static /* synthetic */ void openUrl$default(FullScreenWebViewDisplay fullScreenWebViewDisplay, String str, Intent intent, boolean z2, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        fullScreenWebViewDisplay.openUrl(str, intent, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recoverFullscreenDisplayEnabled_delegate$lambda$3(FullScreenWebViewDisplay fullScreenWebViewDisplay) {
        return fullScreenWebViewDisplay.getSessionRepository().getFeatureFlags().getRecoverFullscreenDisplayEnabled();
    }

    private final void updateTaskRemovalDetection(boolean z2) {
        if (getRecoverFullscreenDisplayEnabled()) {
            if (z2) {
                AdTaskRemovalDetectionService.Companion companion = AdTaskRemovalDetectionService.Companion;
                Context applicationContext = getApplicationContext();
                m.e(applicationContext, "getApplicationContext(...)");
                companion.stop(applicationContext);
                return;
            }
            AdTaskRemovalDetectionService.Companion companion2 = AdTaskRemovalDetectionService.Companion;
            Context applicationContext2 = getApplicationContext();
            m.e(applicationContext2, "getApplicationContext(...)");
            companion2.start(applicationContext2);
        }
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    @Override // d.o, t2.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        c0 scope;
        Object objI;
        Map<String, ? extends Object> map;
        super.onCreate(bundle);
        x5.m(getWindow(), false);
        hideSystemNavBar();
        String stringExtra = getIntent().getStringExtra("opportunityId");
        if (stringExtra == null) {
            stringExtra = "not_provided";
        }
        this.opportunityId = stringExtra;
        AdObject adObject = getAdObject();
        if ((adObject != null ? adObject.getWebViewLessLoadingRequiredData() : null) != null && bundle == null) {
            SendDiagnosticEvent.DefaultImpls.invoke$default(getSendDiagnosticEvent(), "native_webview_less_ad_activity_launched", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
        }
        if (m.a(this.opportunityId, "not_provided")) {
            setResult(0);
            e0.D(e0.b(getDispatchers().getDefault()), null, null, new C00211(null), 3);
            finishBySdk();
            return;
        }
        AdObject adObject2 = getAdObject();
        AdPlayer adPlayer = adObject2 != null ? adObject2.getAdPlayer() : null;
        if (adPlayer == null || (scope = adPlayer.getScope()) == null || !e0.z(scope)) {
            setResult(0);
            e0.D(e0.b(getDispatchers().getDefault()), null, null, new AnonymousClass2(null), 3);
            finishBySdk();
            return;
        }
        boolean zHasExtra = getIntent().hasExtra("orientation");
        Boolean boolValueOf = Boolean.valueOf(zHasExtra);
        if (!zHasExtra) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            setRequestedOrientation(getIntent().getIntExtra("orientation", -1));
        }
        String stringExtra2 = getIntent().getStringExtra("showOptions");
        if (stringExtra2 != null) {
            try {
                objI = JSONObjectExtensionsKt.toBuiltInMap(new JSONObject(stringExtra2));
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            map = (Map) objI;
        } else {
            map = null;
        }
        this.showOptions = map;
        boolean booleanExtra = getIntent().getBooleanExtra(DisplayRecoverer.EXTRA_RECOVERY_REATTACH, false);
        this.isRecoveryReattach = booleanExtra;
        if (booleanExtra) {
            e0.D(t0.h(this), null, null, new AnonymousClass6(e0.u(adPlayer.getScope().getCoroutineContext()), this, null), 3);
        }
        e0.D(t0.h(this), null, null, new AnonymousClass7(null), 3);
        a0 onBackPressedDispatcher = getOnBackPressedDispatcher();
        m.e(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        x2.a(onBackPressedDispatcher, this, new oj(5));
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (isFinishing()) {
            e0.D(e0.b(getDispatchers().getDefault()), null, null, new C00221(null), 3);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i4, KeyEvent keyEvent) {
        return i4 == 4;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        e0.D(e0.b(getDispatchers().getDefault()), null, null, new C00231(null), 3);
        if (isFinishing()) {
            e0.D(e0.b(getDispatchers().getDefault()), null, null, new C00242(null), 3);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        e0.D(e0.b(getDispatchers().getDefault()), null, null, new C00251(null), 3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            hideSystemNavBar();
        }
        updateTaskRemovalDetection(z2);
        e0.D(e0.b(getDispatchers().getDefault()), null, null, new C00261(z2, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startForResult$lambda$12(g.a aVar) {
    }
}
