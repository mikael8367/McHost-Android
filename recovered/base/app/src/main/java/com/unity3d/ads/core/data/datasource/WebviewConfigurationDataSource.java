package com.unity3d.ads.core.data.datasource;

import ag.c;
import cf.n5;
import cg.e;
import cg.i;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import kg.f;
import kotlin.jvm.internal.m;
import vf.r;
import w3.g;
import xg.h;
import xg.k;
import xg.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class WebviewConfigurationDataSource {
    private final g webviewConfigurationStore;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$get$2", f = "WebviewConfigurationDataSource.kt", l = {15}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements f {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass2(c cVar) {
            super(3, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                h hVar = (h) this.L$0;
                Throwable th2 = (Throwable) this.L$1;
                if (!(th2 instanceof w3.b)) {
                    throw th2;
                }
                WebviewConfigurationStore.WebViewConfigurationStore defaultInstance = WebviewConfigurationStore.WebViewConfigurationStore.getDefaultInstance();
                m.e(defaultInstance, "getDefaultInstance(...)");
                this.L$0 = null;
                this.label = 1;
                if (hVar.emit(defaultInstance, this) == aVar) {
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

        @Override // kg.f
        public final Object invoke(h hVar, Throwable th2, c cVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(cVar);
            anonymousClass2.L$0 = hVar;
            anonymousClass2.L$1 = th2;
            return anonymousClass2.invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$set$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource$set$2", f = "WebviewConfigurationDataSource.kt", l = {}, m = "invokeSuspend")
    public static final class C00432 extends i implements kg.e {
        final /* synthetic */ WebviewConfigurationStore.WebViewConfigurationStore $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00432(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, c cVar) {
            super(2, cVar);
            this.$data = webViewConfigurationStore;
        }

        @Override // cg.a
        public final c create(Object obj, c cVar) {
            return new C00432(this.$data, cVar);
        }

        @Override // kg.e
        public final Object invoke(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, c cVar) {
            return ((C00432) create(webViewConfigurationStore, cVar)).invokeSuspend(r.f34459a);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return this.$data;
        }
    }

    public WebviewConfigurationDataSource(g webviewConfigurationStore) {
        m.f(webviewConfigurationStore, "webviewConfigurationStore");
        this.webviewConfigurationStore = webviewConfigurationStore;
    }

    public final Object get(c cVar) {
        return k.o(new p(this.webviewConfigurationStore.getData(), new AnonymousClass2(null)), cVar);
    }

    public final Object set(WebviewConfigurationStore.WebViewConfigurationStore webViewConfigurationStore, c cVar) {
        Object objA = this.webviewConfigurationStore.a(new C00432(webViewConfigurationStore, null), cVar);
        return objA == bg.a.f2840a ? objA : r.f34459a;
    }
}
