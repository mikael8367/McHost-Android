package com.unity3d.ads.core.domain.coherence;

import android.content.Context;
import com.google.android.gms.internal.ads.r9;
import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.coherence.e;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import tg.d;
import tg.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidCoherenceLibraryManager implements CoherenceLibraryManager {
    private static final Companion Companion = new Companion(null);
    private static final int PRODUCT_ID = 2;
    private final Context appContext;
    private e cachedPipeline;
    private final AtomicBoolean initialized;
    private final Logger logger;
    private final Object pipelineLock;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    public AndroidCoherenceLibraryManager(Context context, Logger logger, SendDiagnosticEvent sendDiagnosticEvent) {
        m.f(context, "context");
        m.f(logger, "logger");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.logger = logger;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.appContext = context.getApplicationContext();
        this.initialized = new AtomicBoolean(false);
        this.pipelineLock = new Object();
    }

    private final void initializeLibrary() {
        if (this.initialized.get()) {
            return;
        }
        synchronized (this) {
            if (this.initialized.get()) {
                return;
            }
            Context context = this.appContext;
            Objects.requireNonNull(context, "context must not be null");
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            long jB = d.b();
            if (com.unity3d.coherence.d.f18856d == null) {
                synchronized (com.unity3d.coherence.d.class) {
                    try {
                        if (com.unity3d.coherence.d.f18856d == null) {
                            com.unity3d.coherence.d.f18856d = new com.unity3d.coherence.d(context);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.initialized.set(true);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_init_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new f(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public byte[] executeWasmData() {
        e eVar;
        synchronized (this.pipelineLock) {
            eVar = this.cachedPipeline;
        }
        if (eVar == null) {
            return new byte[0];
        }
        try {
            long jB = d.b();
            byte[] bArrI = ((com.unity3d.coherence.g) eVar).I(new byte[0]);
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_execute_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new f(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return bArrI;
        } catch (Throwable th2) {
            this.logger.error("CoherenceLibrary WASM execution failed", th2);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public byte[] getCommonAttributes(int i4) {
        try {
            initializeLibrary();
            r9 r9Var = new r9(i4, 12);
            long jB = d.b();
            com.unity3d.coherence.d dVar = com.unity3d.coherence.d.f18856d;
            if (dVar == null) {
                throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
            }
            byte[] bArrA = dVar.f18857a.a(r9Var);
            if (bArrA == null) {
                return bArrA;
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_get_common_attributes_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new f(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            return bArrA;
        } catch (Throwable th2) {
            this.logger.error("CoherenceLibrary fetching payload failed", th2);
            return null;
        }
    }

    @Override // com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager
    public void initialize(byte[] wasmModule) {
        m.f(wasmModule, "wasmModule");
        try {
            initializeLibrary();
            if (wasmModule.length == 0) {
                return;
            }
            long jB = d.b();
            synchronized (this.pipelineLock) {
                e eVar = this.cachedPipeline;
                if (eVar != null) {
                    ((com.unity3d.coherence.g) eVar).Q(wasmModule);
                } else {
                    byte[] bArr = (byte[]) wasmModule.clone();
                    com.unity3d.coherence.d dVar = com.unity3d.coherence.d.f18856d;
                    if (dVar == null) {
                        throw new IllegalStateException("CoherenceLibrary not initialized — call CoherenceLibrary.init(CoherenceInitConfig) first");
                    }
                    this.cachedPipeline = new com.unity3d.coherence.g(dVar.f18858b.f18860a.f18859c, bArr);
                }
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_coherence_warm_wasm_time", Double.valueOf(TimeExtensionsKt.elapsedMillis(new f(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
        } catch (Throwable th2) {
            this.logger.error("CoherenceLibrary WASM warm-up failed", th2);
        }
    }
}
