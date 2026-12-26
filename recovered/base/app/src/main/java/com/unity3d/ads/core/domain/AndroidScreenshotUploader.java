package com.unity3d.ads.core.domain;

import android.util.Base64;
import cf.n5;
import cf.th;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.RequestType;
import kotlin.jvm.internal.m;
import ug.c0;
import ug.e0;
import ug.y;
import vf.r;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidScreenshotUploader {
    public static final String CONTENT_TYPE_HEADER = "Content-Type";
    public static final Companion Companion = new Companion(null);
    public static final String SCREENSHOT_PATH = "adviewer/screenshots";
    public static final String SESSION_TOKEN_HEADER = "uads_session_token";
    private static final int UPLOAD_TIMEOUT_MS = 10000;
    private final HttpClientProvider httpClientProvider;
    private final y ioDispatcher;
    private final Logger logger;
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidScreenshotUploader$invoke$2", f = "AndroidScreenshotUploader.kt", l = {50, 50}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends cg.i implements kg.e {
        final /* synthetic */ byte[] $bytes;
        final /* synthetic */ String $contentType;
        final /* synthetic */ String $id;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, byte[] bArr, String str2, ag.c cVar) {
            super(2, cVar);
            this.$id = str;
            this.$bytes = bArr;
            this.$contentType = str2;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidScreenshotUploader.this.new AnonymousClass2(this.$id, this.$bytes, this.$contentType, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            Object objInvoke;
            HttpRequest httpRequest;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            try {
                if (i4 == 0) {
                    n5.y(obj);
                    String strEncodeToString = Base64.encodeToString(AndroidScreenshotUploader.this.sessionRepository.getSessionToken().toByteArray(), 2);
                    HttpRequest httpRequest2 = new HttpRequest(AndroidScreenshotUploader.this.sessionRepository.getGatewayUrl(), "adviewer/screenshots/" + this.$id, RequestType.POST, this.$bytes, z.p0(new vf.g("Content-Type", th.E(this.$contentType)), new vf.g("uads_session_token", th.E(strEncodeToString))), null, null, this.$contentType, null, null, 10000, 10000, 10000, 0, false, null, null, 0, 254816, null);
                    HttpClientProvider httpClientProvider = AndroidScreenshotUploader.this.httpClientProvider;
                    this.L$0 = httpRequest2;
                    this.label = 1;
                    objInvoke = httpClientProvider.invoke(this);
                    if (objInvoke != aVar) {
                        httpRequest = httpRequest2;
                    }
                }
                if (i4 != 1) {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                HttpRequest httpRequest3 = (HttpRequest) this.L$0;
                n5.y(obj);
                httpRequest = httpRequest3;
                objInvoke = obj;
                this.L$0 = null;
                this.label = 2;
                Object objExecute$default = HttpClient.DefaultImpls.execute$default((HttpClient) objInvoke, httpRequest, false, this, 2, null);
                return objExecute$default == aVar ? aVar : objExecute$default;
            } catch (Exception e10) {
                AndroidScreenshotUploader.this.logger.error("Screenshot upload failed for " + this.$id, e10);
                return r.f34459a;
            }
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidScreenshotUploader(y ioDispatcher, HttpClientProvider httpClientProvider, SessionRepository sessionRepository, Logger logger) {
        m.f(ioDispatcher, "ioDispatcher");
        m.f(httpClientProvider, "httpClientProvider");
        m.f(sessionRepository, "sessionRepository");
        m.f(logger, "logger");
        this.ioDispatcher = ioDispatcher;
        this.httpClientProvider = httpClientProvider;
        this.sessionRepository = sessionRepository;
        this.logger = logger;
    }

    public final Object invoke(String str, byte[] bArr, String str2, ag.c cVar) throws Throwable {
        Object objP = e0.P(this.ioDispatcher, new AnonymousClass2(str, bArr, str2, null), cVar);
        return objP == bg.a.f2840a ? objP : r.f34459a;
    }
}
