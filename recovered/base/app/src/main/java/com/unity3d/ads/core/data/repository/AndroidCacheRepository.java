package com.unity3d.ads.core.data.repository;

import android.content.Context;
import cf.j5;
import cf.n5;
import cg.e;
import cg.i;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.datasource.CacheDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.domain.CreateFile;
import com.unity3d.ads.core.domain.GetAssetFileName;
import com.unity3d.ads.core.domain.GetCacheDirectory;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.work.DownloadPriorityQueue;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.m;
import org.json.JSONArray;
import rg.l;
import tg.f;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.s;
import ug.t;
import ug.x1;
import ug.y;
import vf.d;
import vf.g;
import vf.r;
import wf.a0;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidCacheRepository implements CacheRepository {
    private final d cacheDir$delegate;
    private final CleanupDirectory cleanupDirectory;
    private final Context context;
    private final CreateFile createFile;
    private final DownloadPriorityQueue downloadPriorityQueue;
    private final GetAssetFileName getAssetFileName;
    private final GetCacheDirectory getCacheDirectory;
    private final CacheDataSource localCacheDataSource;
    private final CacheDataSource remoteCacheDataSource;
    private final c0 scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final d webviewCacheDir$delegate;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$clearCache$2", f = "AndroidCacheRepository.kt", l = {144}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements kg.e {
        long J$0;
        boolean Z$0;
        int label;

        public AnonymousClass2(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidCacheRepository.this.new AnonymousClass2(cVar);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0066  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a0 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:18:0x0087, B:28:0x00ac, B:23:0x0094, B:25:0x00a0, B:27:0x00a4), top: B:59:0x0054 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00a4 A[Catch: all -> 0x008f, LOOP:0: B:26:0x00a2->B:27:0x00a4, LOOP_END, TryCatch #2 {all -> 0x008f, blocks: (B:18:0x0087, B:28:0x00ac, B:23:0x0094, B:25:0x00a0, B:27:0x00a4), top: B:59:0x0054 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0192 A[Catch: Exception -> 0x0184, TryCatch #1 {Exception -> 0x0184, blocks: (B:36:0x014d, B:39:0x015e, B:47:0x019d, B:42:0x0186, B:44:0x0192, B:46:0x0195), top: B:57:0x014d }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0195 A[Catch: Exception -> 0x0184, LOOP:1: B:45:0x0193->B:46:0x0195, LOOP_END, TryCatch #1 {Exception -> 0x0184, blocks: (B:36:0x014d, B:39:0x015e, B:47:0x019d, B:42:0x0186, B:44:0x0192, B:46:0x0195), top: B:57:0x014d }] */
        /* JADX WARN: Instruction removed from duplicated block: B:25:0x00a0, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:44:0x0192, please report this as an issue */
        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            boolean cleanCache;
            long jB;
            Object cacheSize;
            Object obj2;
            File[] fileArrListFiles;
            File[] fileArrListFiles2;
            int i4;
            bg.a aVar = bg.a.f2840a;
            int i10 = this.label;
            if (i10 == 0) {
                n5.y(obj);
                cleanCache = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getDebugSettings().getCleanCache();
                jB = tg.d.b();
                AndroidCacheRepository androidCacheRepository = AndroidCacheRepository.this;
                this.Z$0 = cleanCache;
                this.J$0 = jB;
                this.label = 1;
                cacheSize = androidCacheRepository.getCacheSize(this);
                if (cacheSize == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j = this.J$0;
                boolean z2 = this.Z$0;
                n5.y(obj);
                jB = j;
                cacheSize = obj;
                cleanCache = z2;
            }
            long jLongValue = ((Number) cacheSize).longValue();
            try {
                if (cleanCache) {
                    obj2 = "size_kb";
                    fileArrListFiles2 = AndroidCacheRepository.this.getCacheDir().listFiles();
                    if (fileArrListFiles2 != null) {
                        for (File file : fileArrListFiles2) {
                            file.delete();
                        }
                    }
                } else {
                    try {
                        if (AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedAssetsConfiguration()) {
                            NativeConfigurationOuterClass.CachedAssetsConfiguration cachedAssetsConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedAssetsConfiguration();
                            obj2 = "size_kb";
                            AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.getCacheDir(), cachedAssetsConfiguration.getMaxCachedAssetSizeMb(), cachedAssetsConfiguration.getMaxCachedAssetAgeMs());
                        } else {
                            obj2 = "size_kb";
                            fileArrListFiles2 = AndroidCacheRepository.this.getCacheDir().listFiles();
                            if (fileArrListFiles2 != null) {
                                while (i4 < r9) {
                                    file.delete();
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        obj2 = "size_kb";
                        SendDiagnosticEvent sendDiagnosticEvent = AndroidCacheRepository.this.sendDiagnosticEvent;
                        DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_ASSETS_FAILURE_TIME;
                        double dB = com.google.android.recaptcha.internal.a.b(jB);
                        Map mapK0 = a0.k0(new g(obj2, new Integer((int) (jLongValue / ((long) 1024)))));
                        g gVar = new g("reason", th.getClass().getSimpleName());
                        String message = th.getMessage();
                        if (message == null) {
                            message = th.getClass().getSimpleName();
                        }
                        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, diagnosticEventType, new Double(dB), z.p0(gVar, new g("reason_debug", message)), mapK0, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 240, (Object) null);
                    }
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_ASSETS_SUCCESS_TIME, new Double(TimeExtensionsKt.elapsedMillis(new f(jB))), (Map) null, a0.k0(new g(obj2, new Integer((int) (jLongValue / ((long) 1024))))), (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 244, (Object) null);
            } catch (Throwable th3) {
                th = th3;
            }
            long jB2 = tg.d.b();
            if (cleanCache) {
                fileArrListFiles = AndroidCacheRepository.this.getWebviewCacheDir().listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, new Double(TimeExtensionsKt.elapsedMillis(new f(jB2))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            } else {
                try {
                    if (AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().hasCachedWebviewFilesConfiguration()) {
                        NativeConfigurationOuterClass.CachedAssetsConfiguration cachedWebviewFilesConfiguration = AndroidCacheRepository.this.sessionRepository.getNativeConfiguration().getCachedWebviewFilesConfiguration();
                        AndroidCacheRepository.this.cleanupDirectory.invoke(AndroidCacheRepository.this.getWebviewCacheDir(), cachedWebviewFilesConfiguration.getMaxCachedAssetSizeMb(), cachedWebviewFilesConfiguration.getMaxCachedAssetAgeMs());
                    } else {
                        fileArrListFiles = AndroidCacheRepository.this.getWebviewCacheDir().listFiles();
                        if (fileArrListFiles != null) {
                            while (i < r2) {
                                file2.delete();
                            }
                        }
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(AndroidCacheRepository.this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_SUCCESS_TIME, new Double(TimeExtensionsKt.elapsedMillis(new f(jB2))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
                } catch (Exception e10) {
                    SendDiagnosticEvent sendDiagnosticEvent2 = AndroidCacheRepository.this.sendDiagnosticEvent;
                    DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType2 = DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_CLEAN_WEBVIEW_FAILURE_TIME;
                    Double d10 = new Double(com.google.android.recaptcha.internal.a.b(jB2));
                    g gVar2 = new g("reason", e10.getClass().getSimpleName());
                    String message2 = e10.getMessage();
                    if (message2 == null) {
                        message2 = e10.getClass().getSimpleName();
                    }
                    SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent2, diagnosticEventType2, d10, z.p0(gVar2, new g("reason_debug", message2)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                }
            }
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((AnonymousClass2) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$doesFileExist$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository", f = "AndroidCacheRepository.kt", l = {135}, m = "doesFileExist")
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
            return AndroidCacheRepository.this.doesFileExist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2", f = "AndroidCacheRepository.kt", l = {}, m = "invokeSuspend")
    public static final class C00502 extends i implements kg.e {
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getCacheSize$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public /* synthetic */ class AnonymousClass1 extends k implements kg.c {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            public AnonymousClass1() {
                super(1, File.class, "isFile", "isFile()Z", 0);
            }

            @Override // kg.c
            public final Boolean invoke(File p10) {
                m.f(p10, "p0");
                return Boolean.valueOf(p10.isFile());
            }
        }

        public C00502(ag.c cVar) {
            super(2, cVar);
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidCacheRepository.this.new C00502(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            rg.g gVar = new rg.g(l.C(hg.l.E(AndroidCacheRepository.this.getCacheDir(), hg.k.f23454a), AnonymousClass1.INSTANCE));
            long length = 0;
            while (gVar.hasNext()) {
                length += ((File) gVar.next()).length();
            }
            return new Long(length);
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00502) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2", f = "AndroidCacheRepository.kt", l = {120, 124}, m = "invokeSuspend")
    public static final class C00512 extends i implements kg.e {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileFromRemote$2$1", f = "AndroidCacheRepository.kt", l = {121}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements kg.c {
            final /* synthetic */ File $cacheDirectory;
            final /* synthetic */ s $fileResult;
            final /* synthetic */ String $filename;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, s sVar, ag.c cVar) {
                super(1, cVar);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$fileResult = sVar;
            }

            @Override // cg.a
            public final ag.c create(ag.c cVar) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$fileResult, cVar);
            }

            @Override // kg.c
            public final Object invoke(ag.c cVar) {
                return ((AnonymousClass1) create(cVar)).invokeSuspend(r.f34459a);
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                AnonymousClass1 anonymousClass1;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    CacheDataSource cacheDataSource = this.this$0.remoteCacheDataSource;
                    File file = this.$cacheDirectory;
                    String str = this.$filename;
                    String str2 = this.$url;
                    Integer num = new Integer(0);
                    this.label = 1;
                    anonymousClass1 = this;
                    obj = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, str, str2, num, 0, null, anonymousClass1, 48, null);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    anonymousClass1 = this;
                }
                ((t) anonymousClass1.$fileResult).G((CacheResult) obj);
                return r.f34459a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00512(String str, File file, ag.c cVar) {
            super(2, cVar);
            this.$url = str;
            this.$cacheDirectory = file;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidCacheRepository.this.new C00512(this.$url, this.$cacheDirectory, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            s sVar;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                String filename = AndroidCacheRepository.this.getFilename(this.$url);
                t tVarA = e0.a();
                DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, filename, this.$url, tVarA, null);
                this.L$0 = tVarA;
                this.label = 1;
                if (downloadPriorityQueue.invoke(0, anonymousClass1, this) != aVar) {
                    sVar = tVarA;
                }
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(obj);
                return obj;
            }
            sVar = (s) this.L$0;
            n5.y(obj);
            this.L$0 = null;
            this.label = 2;
            Object objM = ((t) sVar).m(this);
            return objM == aVar ? aVar : objM;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00512) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2", f = "AndroidCacheRepository.kt", l = {91, 98, 111}, m = "invokeSuspend")
    public static final class C00522 extends i implements kg.e {
        final /* synthetic */ File $cacheDirectory;
        final /* synthetic */ int $intervalMs;
        final /* synthetic */ kg.f $onProgress;
        final /* synthetic */ int $priority;
        final /* synthetic */ String $url;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @e(c = "com.unity3d.ads.core.data.repository.AndroidCacheRepository$getFileInternal$2$1", f = "AndroidCacheRepository.kt", l = {100, 107}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements kg.c {
            final /* synthetic */ File $cacheDirectory;
            final /* synthetic */ s $fileResult;
            final /* synthetic */ String $filename;
            final /* synthetic */ int $intervalMs;
            final /* synthetic */ kg.f $onProgress;
            final /* synthetic */ int $priority;
            final /* synthetic */ String $url;
            int label;
            final /* synthetic */ AndroidCacheRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AndroidCacheRepository androidCacheRepository, File file, String str, String str2, int i4, s sVar, int i10, kg.f fVar, ag.c cVar) {
                super(1, cVar);
                this.this$0 = androidCacheRepository;
                this.$cacheDirectory = file;
                this.$filename = str;
                this.$url = str2;
                this.$priority = i4;
                this.$fileResult = sVar;
                this.$intervalMs = i10;
                this.$onProgress = fVar;
            }

            @Override // cg.a
            public final ag.c create(ag.c cVar) {
                return new AnonymousClass1(this.this$0, this.$cacheDirectory, this.$filename, this.$url, this.$priority, this.$fileResult, this.$intervalMs, this.$onProgress, cVar);
            }

            @Override // kg.c
            public final Object invoke(ag.c cVar) {
                return ((AnonymousClass1) create(cVar)).invokeSuspend(r.f34459a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
            
                if (r0 == r10) goto L19;
             */
            @Override // cg.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                /*
                    r13 = this;
                    bg.a r10 = bg.a.f2840a
                    int r0 = r13.label
                    vf.r r11 = vf.r.f34459a
                    r12 = 2
                    r1 = 1
                    if (r0 == 0) goto L21
                    if (r0 == r1) goto L1c
                    if (r0 != r12) goto L14
                    cf.n5.y(r14)
                    r0 = r14
                    goto L7a
                L14:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L1c:
                    cf.n5.y(r14)
                    r0 = r14
                    goto L4a
                L21:
                    cf.n5.y(r14)
                    com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r13.this$0
                    com.unity3d.ads.core.data.datasource.CacheDataSource r0 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getLocalCacheDataSource$p(r0)
                    java.io.File r2 = r13.$cacheDirectory
                    r3 = r2
                    java.lang.String r2 = r13.$filename
                    r4 = r3
                    java.lang.String r3 = r13.$url
                    int r5 = r13.$priority
                    r6 = r4
                    java.lang.Integer r4 = new java.lang.Integer
                    r4.<init>(r5)
                    r13.label = r1
                    r5 = 0
                    r1 = r6
                    r6 = 0
                    r8 = 48
                    r9 = 0
                    r7 = r13
                    java.lang.Object r0 = com.unity3d.ads.core.data.datasource.CacheDataSource.DefaultImpls.getFile$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                    if (r0 != r10) goto L4a
                    goto L79
                L4a:
                    com.unity3d.ads.core.data.model.CacheResult r0 = (com.unity3d.ads.core.data.model.CacheResult) r0
                    boolean r1 = r0 instanceof com.unity3d.ads.core.data.model.CacheResult.Success
                    if (r1 == 0) goto L58
                    ug.s r1 = r13.$fileResult
                    ug.t r1 = (ug.t) r1
                    r1.G(r0)
                    return r11
                L58:
                    com.unity3d.ads.core.data.repository.AndroidCacheRepository r0 = r13.this$0
                    com.unity3d.ads.core.data.datasource.CacheDataSource r0 = com.unity3d.ads.core.data.repository.AndroidCacheRepository.access$getRemoteCacheDataSource$p(r0)
                    java.io.File r1 = r13.$cacheDirectory
                    java.lang.String r2 = r13.$filename
                    java.lang.String r3 = r13.$url
                    int r4 = r13.$priority
                    java.lang.Integer r5 = new java.lang.Integer
                    r5.<init>(r4)
                    r4 = r5
                    int r5 = r13.$intervalMs
                    kg.f r6 = r13.$onProgress
                    r13.label = r12
                    r7 = r13
                    java.lang.Object r0 = r0.getFile(r1, r2, r3, r4, r5, r6, r7)
                    if (r0 != r10) goto L7a
                L79:
                    return r10
                L7a:
                    com.unity3d.ads.core.data.model.CacheResult r0 = (com.unity3d.ads.core.data.model.CacheResult) r0
                    ug.s r1 = r13.$fileResult
                    ug.t r1 = (ug.t) r1
                    r1.G(r0)
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.repository.AndroidCacheRepository.C00522.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00522(String str, File file, int i4, int i10, kg.f fVar, ag.c cVar) {
            super(2, cVar);
            this.$url = str;
            this.$cacheDirectory = file;
            this.$priority = i4;
            this.$intervalMs = i10;
            this.$onProgress = fVar;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return AndroidCacheRepository.this.new C00522(this.$url, this.$cacheDirectory, this.$priority, this.$intervalMs, this.$onProgress, cVar);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00ad A[RETURN] */
        @Override // cg.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object file$default;
            String str;
            s sVar;
            Object objM;
            bg.a aVar = bg.a.f2840a;
            int i4 = this.label;
            if (i4 == 0) {
                n5.y(obj);
                String filename = AndroidCacheRepository.this.getFilename(this.$url);
                CacheDataSource cacheDataSource = AndroidCacheRepository.this.localCacheDataSource;
                File file = this.$cacheDirectory;
                String str2 = this.$url;
                Integer num = new Integer(this.$priority);
                this.L$0 = filename;
                this.label = 1;
                file$default = CacheDataSource.DefaultImpls.getFile$default(cacheDataSource, file, filename, str2, num, 0, null, this, 48, null);
                if (file$default != aVar) {
                    str = filename;
                }
                return aVar;
            }
            if (i4 == 1) {
                String str3 = (String) this.L$0;
                n5.y(obj);
                str = str3;
                file$default = obj;
            } else {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                sVar = (s) this.L$0;
                n5.y(obj);
            }
            this.L$0 = null;
            this.label = 3;
            objM = ((t) sVar).m(this);
            if (objM != aVar) {
                return aVar;
            }
            return objM;
            CacheResult cacheResult = (CacheResult) file$default;
            if (cacheResult instanceof CacheResult.Success) {
                return cacheResult;
            }
            t tVarA = e0.a();
            DownloadPriorityQueue downloadPriorityQueue = AndroidCacheRepository.this.downloadPriorityQueue;
            int i10 = this.$priority;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(AndroidCacheRepository.this, this.$cacheDirectory, str, this.$url, i10, tVarA, this.$intervalMs, this.$onProgress, null);
            this.L$0 = tVarA;
            this.label = 2;
            if (downloadPriorityQueue.invoke(i10, anonymousClass1, this) != aVar) {
                sVar = tVarA;
                this.L$0 = null;
                this.label = 3;
                objM = ((t) sVar).m(this);
                if (objM != aVar) {
                    return objM;
                }
            }
            return aVar;
        }

        @Override // kg.e
        public final Object invoke(c0 c0Var, ag.c cVar) {
            return ((C00522) create(c0Var, cVar)).invokeSuspend(r.f34459a);
        }
    }

    public AndroidCacheRepository(y ioDispatcher, GetCacheDirectory getCacheDirectory, CacheDataSource localCacheDataSource, CacheDataSource remoteCacheDataSource, Context context, SessionRepository sessionRepository, CleanupDirectory cleanupDirectory, DownloadPriorityQueue downloadPriorityQueue, CreateFile createFile, SendDiagnosticEvent sendDiagnosticEvent, GetAssetFileName getAssetFileName) {
        m.f(ioDispatcher, "ioDispatcher");
        m.f(getCacheDirectory, "getCacheDirectory");
        m.f(localCacheDataSource, "localCacheDataSource");
        m.f(remoteCacheDataSource, "remoteCacheDataSource");
        m.f(context, "context");
        m.f(sessionRepository, "sessionRepository");
        m.f(cleanupDirectory, "cleanupDirectory");
        m.f(downloadPriorityQueue, "downloadPriorityQueue");
        m.f(createFile, "createFile");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(getAssetFileName, "getAssetFileName");
        this.getCacheDirectory = getCacheDirectory;
        this.localCacheDataSource = localCacheDataSource;
        this.remoteCacheDataSource = remoteCacheDataSource;
        this.context = context;
        this.sessionRepository = sessionRepository;
        this.cleanupDirectory = cleanupDirectory;
        this.downloadPriorityQueue = downloadPriorityQueue;
        this.createFile = createFile;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.getAssetFileName = getAssetFileName;
        this.scope = e0.F(e0.F(e0.b(ioDispatcher), new b0("CacheRepository")), x1.f33620a);
        final int i4 = 0;
        this.cacheDir$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.repository.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidCacheRepository f18823b;

            {
                this.f18823b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return AndroidCacheRepository.cacheDir_delegate$lambda$0(this.f18823b);
                    default:
                        return AndroidCacheRepository.webviewCacheDir_delegate$lambda$1(this.f18823b);
                }
            }
        });
        final int i10 = 1;
        this.webviewCacheDir$delegate = j5.z(new kg.a(this) { // from class: com.unity3d.ads.core.data.repository.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AndroidCacheRepository f18823b;

            {
                this.f18823b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return AndroidCacheRepository.cacheDir_delegate$lambda$0(this.f18823b);
                    default:
                        return AndroidCacheRepository.webviewCacheDir_delegate$lambda$1(this.f18823b);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File cacheDir_delegate$lambda$0(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_DIR_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getCacheDir() {
        return (File) this.cacheDir$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileFromRemote(File file, String str, ag.c cVar) {
        return e0.P(this.scope.getCoroutineContext(), new C00512(str, file, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getFileInternal(File file, String str, JSONArray jSONArray, int i4, int i10, kg.f fVar, ag.c cVar) {
        return e0.P(this.scope.getCoroutineContext(), new C00522(str, file, i4, i10, fVar, null), cVar);
    }

    public static /* synthetic */ Object getFileInternal$default(AndroidCacheRepository androidCacheRepository, File file, String str, JSONArray jSONArray, int i4, int i10, kg.f fVar, ag.c cVar, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        int i12 = i10;
        if ((i11 & 32) != 0) {
            fVar = null;
        }
        return androidCacheRepository.getFileInternal(file, str, jSONArray, i4, i12, fVar, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getWebviewCacheDir() {
        return (File) this.webviewCacheDir$delegate.getValue();
    }

    private final File initCacheDir(String str) {
        File filesDir = this.sessionRepository.getFeatureFlags().getUseFilesDir() ? this.context.getFilesDir() : this.context.getCacheDir();
        GetCacheDirectory getCacheDirectory = this.getCacheDirectory;
        m.c(filesDir);
        File fileInvoke = getCacheDirectory.invoke(filesDir, str);
        fileInvoke.mkdirs();
        return fileInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File webviewCacheDir_delegate$lambda$1(AndroidCacheRepository androidCacheRepository) {
        return androidCacheRepository.initCacheDir(UnityAdsConstants.DefaultUrls.CACHE_WEBVIEW_DIR_NAME);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object clearCache(ag.c cVar) throws Throwable {
        Object objP = e0.P(this.scope.getCoroutineContext(), new AnonymousClass2(null), cVar);
        return objP == bg.a.f2840a ? objP : r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object doesFileExist(String str, ag.c cVar) {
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
        Object objRetrieveFile = anonymousClass1.result;
        Object obj = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objRetrieveFile);
            anonymousClass1.label = 1;
            objRetrieveFile = retrieveFile(str, anonymousClass1);
            if (objRetrieveFile == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objRetrieveFile);
        }
        return Boolean.valueOf(objRetrieveFile instanceof CacheResult.Success);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getCacheSize(ag.c cVar) {
        return e0.P(this.scope.getCoroutineContext(), new C00502(null), cVar);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getFile(String str, JSONArray jSONArray, int i4, int i10, kg.f fVar, ag.c cVar) {
        return getFileInternal(getCacheDir(), str, jSONArray, i4, i10, fVar, cVar);
    }

    public final String getFilename(String url) {
        m.f(url, "url");
        return this.getAssetFileName.invoke(url);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getWebviewFile(String str, String str2, boolean z2, ag.c cVar) {
        File fileInvoke = this.createFile.invoke(getWebviewCacheDir(), str2);
        fileInvoke.mkdirs();
        return z2 ? getFileFromRemote(fileInvoke, str, cVar) : getFileInternal$default(this, fileInvoke, str, null, 0, 0, null, cVar, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object getWebviewFileFromDisk(String str, String str2, ag.c cVar) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, this.createFile.invoke(getWebviewCacheDir(), str2), getFilename(str), str, new Integer(0), 0, null, cVar, 48, null);
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public boolean removeFile(CachedFile cachedFile) {
        m.f(cachedFile, "cachedFile");
        File file = cachedFile.getFile();
        if (file == null) {
            return false;
        }
        if (!file.exists()) {
            file = null;
        }
        if (file != null) {
            return file.delete();
        }
        return false;
    }

    @Override // com.unity3d.ads.core.data.repository.CacheRepository
    public Object retrieveFile(String str, ag.c cVar) {
        return CacheDataSource.DefaultImpls.getFile$default(this.localCacheDataSource, getCacheDir(), str, null, null, 0, null, cVar, 60, null);
    }
}
