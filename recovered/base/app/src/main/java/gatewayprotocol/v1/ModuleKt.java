package gatewayprotocol.v1;

import com.google.protobuf.ByteString;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ModuleKt {
    public static final ModuleKt INSTANCE = new ModuleKt();

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final ModuleOuterClass.Module.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
                this();
            }

            public final /* synthetic */ Dsl _create(ModuleOuterClass.Module.Builder builder) {
                kotlin.jvm.internal.m.f(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(ModuleOuterClass.Module.Builder builder, kotlin.jvm.internal.g gVar) {
            this(builder);
        }

        public final /* synthetic */ ModuleOuterClass.Module _build() {
            ModuleOuterClass.Module moduleBuild = this._builder.build();
            kotlin.jvm.internal.m.e(moduleBuild, "build(...)");
            return moduleBuild;
        }

        public final void clearConfig() {
            this._builder.clearConfig();
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final ByteString getConfig() {
            ByteString config = this._builder.getConfig();
            kotlin.jvm.internal.m.e(config, "getConfig(...)");
            return config;
        }

        public final String getName() {
            String name = this._builder.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            return name;
        }

        public final void setConfig(ByteString value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setConfig(value);
        }

        public final void setName(String value) {
            kotlin.jvm.internal.m.f(value, "value");
            this._builder.setName(value);
        }

        private Dsl(ModuleOuterClass.Module.Builder builder) {
            this._builder = builder;
        }
    }

    private ModuleKt() {
    }
}
