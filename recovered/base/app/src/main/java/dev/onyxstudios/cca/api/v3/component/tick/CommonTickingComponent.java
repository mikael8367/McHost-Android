package dev.onyxstudios.cca.api.v3.component.tick;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/tick/CommonTickingComponent.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/tick/CommonTickingComponent.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/api/v3/component/tick/CommonTickingComponent.class */
public interface CommonTickingComponent extends ServerTickingComponent, ClientTickingComponent {
    void tick();

    @Override // dev.onyxstudios.cca.api.v3.component.tick.ClientTickingComponent
    default void clientTick() {
        tick();
    }

    @Override // dev.onyxstudios.cca.api.v3.component.tick.ServerTickingComponent
    default void serverTick() {
        tick();
    }
}
