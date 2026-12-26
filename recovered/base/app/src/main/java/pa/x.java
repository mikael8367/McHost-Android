package pa;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class x extends k {
    public static final cf.f0 F;
    public static final Logger G = Logger.getLogger(x.class.getName());
    public volatile Set D;
    public volatile int E;

    static {
        cf.f0 wVar;
        try {
            wVar = new v(AtomicReferenceFieldUpdater.newUpdater(x.class, Set.class, "D"), AtomicIntegerFieldUpdater.newUpdater(x.class, "E"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            wVar = new w(13);
        }
        F = wVar;
        if (th != null) {
            G.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
