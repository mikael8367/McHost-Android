package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class SessionCountersKt {
    public static final SessionCountersKt INSTANCE = new SessionCountersKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final SessionCountersOuterClass.SessionCounters.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(SessionCountersOuterClass.SessionCounters.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(SessionCountersOuterClass.SessionCounters.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ SessionCountersOuterClass.SessionCounters _build() {
            SessionCountersOuterClass.SessionCounters sessionCountersBuild = this._builder.build();
            kotlin.jvm.internal.m.e(sessionCountersBuild, "build(...)");
            return sessionCountersBuild;
        }

        public final void clearAllErrorsCount() {
            this._builder.clearAllErrorsCount();
        }

        public final void clearBannerImpressions() {
            this._builder.clearBannerImpressions();
        }

        public final void clearBannerLoadRequests() {
            this._builder.clearBannerLoadRequests();
        }

        public final void clearBannerRequestsAdm() {
            this._builder.clearBannerRequestsAdm();
        }

        public final void clearCacheTimeoutErrorsCount() {
            this._builder.clearCacheTimeoutErrorsCount();
        }

        public final void clearFocusChangeCount() {
            this._builder.clearFocusChangeCount();
        }

        public final void clearGlobalAdsFocusChangeCount() {
            this._builder.clearGlobalAdsFocusChangeCount();
        }

        public final void clearGlobalAdsFocusTime() {
            this._builder.clearGlobalAdsFocusTime();
        }

        public final void clearInitializationLatency() {
            this._builder.clearInitializationLatency();
        }

        public final void clearLastLoadLatency() {
            this._builder.clearLastLoadLatency();
        }

        public final void clearLoadRequests() {
            this._builder.clearLoadRequests();
        }

        public final void clearLoadRequestsAdm() {
            this._builder.clearLoadRequestsAdm();
        }

        public final void clearSuccessCount() {
            this._builder.clearSuccessCount();
        }

        public final int getAllErrorsCount() {
            return this._builder.getAllErrorsCount();
        }

        public final int getBannerImpressions() {
            return this._builder.getBannerImpressions();
        }

        public final int getBannerLoadRequests() {
            return this._builder.getBannerLoadRequests();
        }

        public final int getBannerRequestsAdm() {
            return this._builder.getBannerRequestsAdm();
        }

        public final int getCacheTimeoutErrorsCount() {
            return this._builder.getCacheTimeoutErrorsCount();
        }

        public final int getFocusChangeCount() {
            return this._builder.getFocusChangeCount();
        }

        public final int getGlobalAdsFocusChangeCount() {
            return this._builder.getGlobalAdsFocusChangeCount();
        }

        public final int getGlobalAdsFocusTime() {
            return this._builder.getGlobalAdsFocusTime();
        }

        public final int getInitializationLatency() {
            return this._builder.getInitializationLatency();
        }

        public final int getLastLoadLatency() {
            return this._builder.getLastLoadLatency();
        }

        public final int getLoadRequests() {
            return this._builder.getLoadRequests();
        }

        public final int getLoadRequestsAdm() {
            return this._builder.getLoadRequestsAdm();
        }

        public final int getSuccessCount() {
            return this._builder.getSuccessCount();
        }

        public final void setAllErrorsCount(int i4) {
            this._builder.setAllErrorsCount(i4);
        }

        public final void setBannerImpressions(int i4) {
            this._builder.setBannerImpressions(i4);
        }

        public final void setBannerLoadRequests(int i4) {
            this._builder.setBannerLoadRequests(i4);
        }

        public final void setBannerRequestsAdm(int i4) {
            this._builder.setBannerRequestsAdm(i4);
        }

        public final void setCacheTimeoutErrorsCount(int i4) {
            this._builder.setCacheTimeoutErrorsCount(i4);
        }

        public final void setFocusChangeCount(int i4) {
            this._builder.setFocusChangeCount(i4);
        }

        public final void setGlobalAdsFocusChangeCount(int i4) {
            this._builder.setGlobalAdsFocusChangeCount(i4);
        }

        public final void setGlobalAdsFocusTime(int i4) {
            this._builder.setGlobalAdsFocusTime(i4);
        }

        public final void setInitializationLatency(int i4) {
            this._builder.setInitializationLatency(i4);
        }

        public final void setLastLoadLatency(int i4) {
            this._builder.setLastLoadLatency(i4);
        }

        public final void setLoadRequests(int i4) {
            this._builder.setLoadRequests(i4);
        }

        public final void setLoadRequestsAdm(int i4) {
            this._builder.setLoadRequestsAdm(i4);
        }

        public final void setSuccessCount(int i4) {
            this._builder.setSuccessCount(i4);
        }

        private Dsl(SessionCountersOuterClass.SessionCounters.Builder builder) {
            this._builder = builder;
        }
    }

    private SessionCountersKt() {
    }
}
