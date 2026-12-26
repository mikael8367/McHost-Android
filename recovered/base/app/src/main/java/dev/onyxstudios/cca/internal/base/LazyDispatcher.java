package dev.onyxstudios.cca.internal.base;

import org.jetbrains.annotations.ApiStatus;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/LazyDispatcher.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/LazyDispatcher.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/LazyDispatcher.class */
public abstract class LazyDispatcher {
    private volatile State state = State.UNLOADED;
    private final String likelyInitTrigger;

    /* JADX WARN: Classes with same name are omitted, all sources:
      base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/LazyDispatcher$State.class
      base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/LazyDispatcher$State.class
     */
    /* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/LazyDispatcher$State.class */
    enum State {
        UNLOADED,
        LOADING,
        LOADED,
        ERRED
    }

    @ApiStatus.OverrideOnly
    protected abstract void init();

    protected LazyDispatcher(String likelyInitTrigger) {
        this.likelyInitTrigger = likelyInitTrigger;
    }

    public void ensureInitialized() {
        if (this.state == State.ERRED) {
            throw new IllegalStateException("Initialization failed, check the log above for likely causes");
        }
        if (this.state != State.LOADED) {
            synchronized (this) {
                if (this.state == State.LOADING) {
                    onCircularLoading();
                } else if (this.state == State.UNLOADED) {
                    this.state = State.LOADING;
                    try {
                        init();
                        this.state = State.LOADED;
                        postInit();
                    } catch (Throwable t10) {
                        this.state = State.ERRED;
                        ComponentsInternals.LOGGER.fatal("[Cardinal Components API] Initialization failed: ", t10);
                        throw t10;
                    }
                }
            }
        }
    }

    protected void onCircularLoading() {
        throw new IllegalStateException("Circular loading issue, a mod is probably " + this.likelyInitTrigger + " in the wrong place");
    }

    protected boolean requiresInitialization() {
        return this.state == State.UNLOADED;
    }

    public void checkLoading(Class<?> ownerClass, String methodName) {
        if (this.state != State.LOADING) {
            throw new IllegalStateException(ownerClass.getSimpleName() + "#" + methodName + " called at the wrong time");
        }
    }

    protected void postInit() {
    }
}
