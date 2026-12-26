package gatewayprotocol.v1;

import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickCapabilitiesKt {
    public static final QuickCapabilitiesKt INSTANCE = new QuickCapabilitiesKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class AndroidKt {
        public static final AndroidKt INSTANCE = new AndroidKt();

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Dsl {
            public static final Companion Companion = new Companion(null);
            private final InitializationRequestOuterClass.QuickCapabilities.Android.Builder _builder;

            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class CapabilitiesProxy extends DslProxy {
                private CapabilitiesProxy() {
                }
            }

            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class Companion {
                public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                    this();
                }

                public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder) {
                    kotlin.jvm.internal.m.f(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder, kotlin.jvm.internal.g gVar) {
                this(builder);
            }

            public final /* synthetic */ InitializationRequestOuterClass.QuickCapabilities.Android _build() {
                InitializationRequestOuterClass.QuickCapabilities.Android androidBuild = this._builder.build();
                kotlin.jvm.internal.m.e(androidBuild, "build(...)");
                return androidBuild;
            }

            public final /* synthetic */ void addAllCapabilities(DslList dslList, Iterable values) {
                kotlin.jvm.internal.m.f(dslList, "<this>");
                kotlin.jvm.internal.m.f(values, "values");
                this._builder.addAllCapabilities(values);
            }

            public final /* synthetic */ void addCapabilities(DslList dslList, InitializationRequestOuterClass.QuickCapabilities.Android.Capability value) {
                kotlin.jvm.internal.m.f(dslList, "<this>");
                kotlin.jvm.internal.m.f(value, "value");
                this._builder.addCapabilities(value);
            }

            public final /* synthetic */ void clearCapabilities(DslList dslList) {
                kotlin.jvm.internal.m.f(dslList, "<this>");
                this._builder.clearCapabilities();
            }

            public final /* synthetic */ DslList getCapabilities() {
                List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> capabilitiesList = this._builder.getCapabilitiesList();
                kotlin.jvm.internal.m.e(capabilitiesList, "getCapabilitiesList(...)");
                return new DslList(capabilitiesList);
            }

            public final /* synthetic */ void plusAssignAllCapabilities(DslList<InitializationRequestOuterClass.QuickCapabilities.Android.Capability, CapabilitiesProxy> dslList, Iterable<? extends InitializationRequestOuterClass.QuickCapabilities.Android.Capability> values) {
                kotlin.jvm.internal.m.f(dslList, "<this>");
                kotlin.jvm.internal.m.f(values, "values");
                addAllCapabilities(dslList, values);
            }

            public final /* synthetic */ void plusAssignCapabilities(DslList<InitializationRequestOuterClass.QuickCapabilities.Android.Capability, CapabilitiesProxy> dslList, InitializationRequestOuterClass.QuickCapabilities.Android.Capability value) {
                kotlin.jvm.internal.m.f(dslList, "<this>");
                kotlin.jvm.internal.m.f(value, "value");
                addCapabilities(dslList, value);
            }

            public final /* synthetic */ void setCapabilities(DslList dslList, int i4, InitializationRequestOuterClass.QuickCapabilities.Android.Capability value) {
                kotlin.jvm.internal.m.f(dslList, "<this>");
                kotlin.jvm.internal.m.f(value, "value");
                this._builder.setCapabilities(i4, value);
            }

            private Dsl(InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder) {
                this._builder = builder;
            }
        }

        private AndroidKt() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final InitializationRequestOuterClass.QuickCapabilities.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.QuickCapabilities.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(InitializationRequestOuterClass.QuickCapabilities.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ InitializationRequestOuterClass.QuickCapabilities _build() {
            InitializationRequestOuterClass.QuickCapabilities quickCapabilitiesBuild = this._builder.build();
            kotlin.jvm.internal.m.e(quickCapabilitiesBuild, "build(...)");
            return quickCapabilitiesBuild;
        }

        public final void clearAndroid() {
            this._builder.clearAndroid();
        }

        public final void clearIos() {
            this._builder.clearIos();
        }

        public final void clearPlatformSpecific() {
            this._builder.clearPlatformSpecific();
        }

        public final InitializationRequestOuterClass.QuickCapabilities.Android getAndroid() {
            InitializationRequestOuterClass.QuickCapabilities.Android android2 = this._builder.getAndroid();
            kotlin.jvm.internal.m.e(android2, "getAndroid(...)");
            return android2;
        }

        public final InitializationRequestOuterClass.QuickCapabilities.Ios getIos() {
            InitializationRequestOuterClass.QuickCapabilities.Ios ios = this._builder.getIos();
            kotlin.jvm.internal.m.e(ios, "getIos(...)");
            return ios;
        }

        public final InitializationRequestOuterClass.QuickCapabilities.PlatformSpecificCase getPlatformSpecificCase() {
            InitializationRequestOuterClass.QuickCapabilities.PlatformSpecificCase platformSpecificCase = this._builder.getPlatformSpecificCase();
            kotlin.jvm.internal.m.e(platformSpecificCase, "getPlatformSpecificCase(...)");
            return platformSpecificCase;
        }

        public final boolean hasAndroid() {
            return this._builder.hasAndroid();
        }

        public final boolean hasIos() {
            return this._builder.hasIos();
        }

        public final void setAndroid(InitializationRequestOuterClass.QuickCapabilities.Android value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setAndroid(value);
        }

        public final void setIos(InitializationRequestOuterClass.QuickCapabilities.Ios value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setIos(value);
        }

        private Dsl(InitializationRequestOuterClass.QuickCapabilities.Builder builder) {
            this._builder = builder;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class IosKt {
        public static final IosKt INSTANCE = new IosKt();

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Dsl {
            public static final Companion Companion = new Companion(null);
            private final InitializationRequestOuterClass.QuickCapabilities.Ios.Builder _builder;

            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class Companion {
                public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                    this();
                }

                public final /* synthetic */ Dsl _create(InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder) {
                    kotlin.jvm.internal.m.f(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder, kotlin.jvm.internal.g gVar) {
                this(builder);
            }

            public final /* synthetic */ InitializationRequestOuterClass.QuickCapabilities.Ios _build() {
                InitializationRequestOuterClass.QuickCapabilities.Ios iosBuild = this._builder.build();
                kotlin.jvm.internal.m.e(iosBuild, "build(...)");
                return iosBuild;
            }

            private Dsl(InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder) {
                this._builder = builder;
            }
        }

        private IosKt() {
        }
    }

    private QuickCapabilitiesKt() {
    }

    /* JADX INFO: renamed from: -initializeandroid, reason: not valid java name */
    public final InitializationRequestOuterClass.QuickCapabilities.Android m290initializeandroid(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        AndroidKt.Dsl.Companion companion = AndroidKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.Android.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        AndroidKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: renamed from: -initializeios, reason: not valid java name */
    public final InitializationRequestOuterClass.QuickCapabilities.Ios m291initializeios(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        IosKt.Dsl.Companion companion = IosKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.Ios.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        IosKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
