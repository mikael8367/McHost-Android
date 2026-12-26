package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MonitoringEventKtKt {
    /* JADX INFO: renamed from: -initializemonitoringEvent, reason: not valid java name */
    public static final MonitoringEventRequestOuterClass.MonitoringEvent m279initializemonitoringEvent(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        MonitoringEventKt.Dsl.Companion companion = MonitoringEventKt.Dsl.Companion;
        MonitoringEventRequestOuterClass.MonitoringEvent.Builder builderNewBuilder = MonitoringEventRequestOuterClass.MonitoringEvent.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        MonitoringEventKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final MonitoringEventRequestOuterClass.MonitoringEvent copy(MonitoringEventRequestOuterClass.MonitoringEvent monitoringEvent, kg.c block) {
        kotlin.jvm.internal.m.f(monitoringEvent, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        MonitoringEventKt.Dsl.Companion companion = MonitoringEventKt.Dsl.Companion;
        MonitoringEventRequestOuterClass.MonitoringEvent.Builder builder = monitoringEvent.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        MonitoringEventKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
