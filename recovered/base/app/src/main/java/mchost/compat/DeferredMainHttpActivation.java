package mchost.compat;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:mchost/compat/DeferredMainHttpActivation.class */
public final class DeferredMainHttpActivation {
    private static final List<Runnable> pending = new ArrayList();
    private static Consumer<Runnable> sink;

    private DeferredMainHttpActivation() {
    }

    public static synchronized void register(Runnable runnable) {
        Objects.requireNonNull(runnable);
        if (sink == null) {
            pending.add(runnable);
        } else {
            sink.accept(runnable);
        }
    }

    public static synchronized void connect(Consumer<Runnable> consumer) {
        Objects.requireNonNull(consumer);
        if (sink != null) {
            throw new IllegalStateException("Activation event already connected");
        }
        sink = consumer;
        Iterator<Runnable> it = pending.iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
        pending.clear();
    }
}
