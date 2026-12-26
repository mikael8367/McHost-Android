package com.unity3d.ads.adplayer.probe;

import ag.c;
import android.content.Context;
import bg.a;
import cf.n5;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import java.util.Map;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidWebViewProbe implements WebViewProbe {
    private final Context context;
    private final y ioDispatcher;
    private final y mainDispatcher;
    private final c0 sdkScope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$invoke$1", f = "AndroidWebViewProbe.kt", l = {37}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements kg.e {
        int label;

        public AnonymousClass1(c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return AndroidWebViewProbe.this.new AnonymousClass1(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                AndroidWebViewProbe androidWebViewProbe = AndroidWebViewProbe.this;
                this.label = 1;
                if (androidWebViewProbe.runProbe(this) == aVar) {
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

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe", f = "AndroidWebViewProbe.kt", l = {88, 90, 98}, m = "runProbe")
    public static final class C00291 extends cg.c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C00291(c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewProbe.this.runProbe(this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$3", f = "AndroidWebViewProbe.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends i implements kg.e {
        final /* synthetic */ double $elapsedMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(double d10, c cVar) {
            super(2, cVar);
            this.$elapsedMs = d10;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return AndroidWebViewProbe.this.new AnonymousClass3(this.$elapsedMs, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWebViewProbe.this.sendDiagnosticEvent, "native_webview_probe_time", new Double(this.$elapsedMs), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass3) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.adplayer.probe.AndroidWebViewProbe$runProbe$4", f = "AndroidWebViewProbe.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends i implements kg.e {
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(String str, c cVar) {
            super(2, cVar);
            this.$reason = str;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return AndroidWebViewProbe.this.new AnonymousClass4(this.$reason, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidWebViewProbe.this.sendDiagnosticEvent, "native_webview_probe_failure", (Double) null, a4.a.m("reason", this.$reason), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, c cVar) {
            return ((AnonymousClass4) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidWebViewProbe(Context context, SendDiagnosticEvent sendDiagnosticEvent, c0 sdkScope, y mainDispatcher, y ioDispatcher) {
        m.f(context, "context");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(sdkScope, "sdkScope");
        m.f(mainDispatcher, "mainDispatcher");
        m.f(ioDispatcher, "ioDispatcher");
        this.context = context;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sdkScope = sdkScope;
        this.mainDispatcher = mainDispatcher;
        this.ioDispatcher = ioDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb A[Catch: all -> 0x004e, Exception -> 0x0063, TryCatch #4 {Exception -> 0x0063, blocks: (B:28:0x005f, B:38:0x00b7, B:40:0x00bb, B:42:0x00c7), top: B:78:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f8 A[Catch: all -> 0x004e, TryCatch #6 {all -> 0x004e, blocks: (B:21:0x0049, B:55:0x00f0, B:57:0x00f8, B:60:0x0100, B:28:0x005f, B:38:0x00b7, B:40:0x00bb, B:42:0x00c7), top: B:77:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0114  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    /* JADX WARN: Code duplicated, block: B:67:0x011c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d8, code lost:
    
        if (ug.e0.P(r15, r10, r0) == r1) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.webkit.WebView] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runProbe(ag.c r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe.runProbe(ag.c):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.probe.WebViewProbe
    public void invoke() {
        e0.D(this.sdkScope, this.mainDispatcher, null, new AnonymousClass1(null), 2);
    }
}
