package gatewayprotocol.v1;

import com.google.protobuf.ByteString;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdRevenueDataKt {
    public static final AdRevenueDataKt INSTANCE = new AdRevenueDataKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final AdRevenueEventRequestOuterClass.AdRevenueData.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(AdRevenueEventRequestOuterClass.AdRevenueData.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(AdRevenueEventRequestOuterClass.AdRevenueData.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ AdRevenueEventRequestOuterClass.AdRevenueData _build() {
            AdRevenueEventRequestOuterClass.AdRevenueData adRevenueDataBuild = this._builder.build();
            kotlin.jvm.internal.m.e(adRevenueDataBuild, "build(...)");
            return adRevenueDataBuild;
        }

        public final void clearAdFormat() {
            this._builder.clearAdFormat();
        }

        public final void clearAdUnitId() {
            this._builder.clearAdUnitId();
        }

        public final void clearCountryCode() {
            this._builder.clearCountryCode();
        }

        public final void clearEventId() {
            this._builder.clearEventId();
        }

        public final void clearNetworkName() {
            this._builder.clearNetworkName();
        }

        public final void clearRevenue() {
            this._builder.clearRevenue();
        }

        public final void clearThirdPartyAdPlacementId() {
            this._builder.clearThirdPartyAdPlacementId();
        }

        public final AdFormatOuterClass.AdFormat getAdFormat() {
            AdFormatOuterClass.AdFormat adFormat = this._builder.getAdFormat();
            kotlin.jvm.internal.m.e(adFormat, "getAdFormat(...)");
            return adFormat;
        }

        public final int getAdFormatValue() {
            return this._builder.getAdFormatValue();
        }

        public final String getAdUnitId() {
            String adUnitId = this._builder.getAdUnitId();
            kotlin.jvm.internal.m.e(adUnitId, "getAdUnitId(...)");
            return adUnitId;
        }

        public final String getCountryCode() {
            String countryCode = this._builder.getCountryCode();
            kotlin.jvm.internal.m.e(countryCode, "getCountryCode(...)");
            return countryCode;
        }

        public final ByteString getEventId() {
            ByteString eventId = this._builder.getEventId();
            kotlin.jvm.internal.m.e(eventId, "getEventId(...)");
            return eventId;
        }

        public final String getNetworkName() {
            String networkName = this._builder.getNetworkName();
            kotlin.jvm.internal.m.e(networkName, "getNetworkName(...)");
            return networkName;
        }

        public final double getRevenue() {
            return this._builder.getRevenue();
        }

        public final String getThirdPartyAdPlacementId() {
            String thirdPartyAdPlacementId = this._builder.getThirdPartyAdPlacementId();
            kotlin.jvm.internal.m.e(thirdPartyAdPlacementId, "getThirdPartyAdPlacementId(...)");
            return thirdPartyAdPlacementId;
        }

        public final boolean hasAdUnitId() {
            return this._builder.hasAdUnitId();
        }

        public final boolean hasCountryCode() {
            return this._builder.hasCountryCode();
        }

        public final boolean hasNetworkName() {
            return this._builder.hasNetworkName();
        }

        public final boolean hasRevenue() {
            return this._builder.hasRevenue();
        }

        public final boolean hasThirdPartyAdPlacementId() {
            return this._builder.hasThirdPartyAdPlacementId();
        }

        public final void setAdFormat(AdFormatOuterClass.AdFormat value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAdFormat(value);
        }

        public final void setAdFormatValue(int i4) {
            this._builder.setAdFormatValue(i4);
        }

        public final void setAdUnitId(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAdUnitId(value);
        }

        public final void setCountryCode(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setCountryCode(value);
        }

        public final void setEventId(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setEventId(value);
        }

        public final void setNetworkName(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setNetworkName(value);
        }

        public final void setRevenue(double d10) {
            this._builder.setRevenue(d10);
        }

        public final void setThirdPartyAdPlacementId(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setThirdPartyAdPlacementId(value);
        }

        private Dsl(AdRevenueEventRequestOuterClass.AdRevenueData.Builder builder) {
            this._builder = builder;
        }
    }

    private AdRevenueDataKt() {
    }
}
