package com.unity3d.ads.core.domain.coherence;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface CoherenceLibraryManager {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int EVENT_ID_DEFAULT = 1;
    public static final int EVENT_ID_INITIALIZATION = 0;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int EVENT_ID_DEFAULT = 1;
        public static final int EVENT_ID_INITIALIZATION = 0;

        private Companion() {
        }
    }

    byte[] executeWasmData();

    byte[] getCommonAttributes(int i4);

    void initialize(byte[] bArr);
}
