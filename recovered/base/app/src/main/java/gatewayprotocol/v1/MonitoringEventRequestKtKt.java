package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MonitoringEventRequestKtKt {
    /* JADX INFO: renamed from: -initializemonitoringEventRequest, reason: not valid java name */
    public static final MonitoringEventRequestOuterClass.MonitoringEventRequest m280initializemonitoringEventRequest(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        MonitoringEventRequestKt.Dsl.Companion companion = MonitoringEventRequestKt.Dsl.Companion;
        MonitoringEventRequestOuterClass.MonitoringEventRequest.Builder builderNewBuilder = MonitoringEventRequestOuterClass.MonitoringEventRequest.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        MonitoringEventRequestKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MonitoringEventRequestOuterClass.MonitoringEventRequest copy(MonitoringEventRequestOuterClass.MonitoringEventRequest monitoringEventRequest, kg.c block) {
        kotlin.jvm.internal.m.f(monitoringEventRequest, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        MonitoringEventRequestKt.Dsl.Companion companion = MonitoringEventRequestKt.Dsl.Companion;
        MonitoringEventRequestOuterClass.MonitoringEventRequest.Builder builder = monitoringEventRequest.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        MonitoringEventRequestKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfoOrNull(MonitoringEventRequestOuterClass.MonitoringEventRequestOrBuilder monitoringEventRequestOrBuilder) {
        kotlin.jvm.internal.m.f(monitoringEventRequestOrBuilder, "<this>");
        if (monitoringEventRequestOrBuilder.hasDynamicDeviceInfo()) {
            return monitoringEventRequestOrBuilder.getDynamicDeviceInfo();
        }
        return null;
    }

    public static final MonitoringEventRequestOuterClass.MonitoringEvent getMonitoringEventOrNull(MonitoringEventRequestOuterClass.MonitoringEventRequestOrBuilder monitoringEventRequestOrBuilder) {
        kotlin.jvm.internal.m.f(monitoringEventRequestOrBuilder, "<this>");
        if (monitoringEventRequestOrBuilder.hasMonitoringEvent()) {
            return monitoringEventRequestOrBuilder.getMonitoringEvent();
        }
        return null;
    }

    public static final StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfoOrNull(MonitoringEventRequestOuterClass.MonitoringEventRequestOrBuilder monitoringEventRequestOrBuilder) {
        kotlin.jvm.internal.m.f(monitoringEventRequestOrBuilder, "<this>");
        if (monitoringEventRequestOrBuilder.hasStaticDeviceInfo()) {
            return monitoringEventRequestOrBuilder.getStaticDeviceInfo();
        }
        return null;
    }
}
