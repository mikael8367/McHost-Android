package androidx.room;

import cf.j5;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0 f1762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f1763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final vf.k f1764c;

    public w0(m0 database) {
        kotlin.jvm.internal.m.f(database, "database");
        this.f1762a = database;
        this.f1763b = new AtomicBoolean(false);
        this.f1764c = j5.z(new af.y(this, 3));
    }

    public final h5.f a() {
        m0 m0Var = this.f1762a;
        m0Var.assertNotMainThread();
        return this.f1763b.compareAndSet(false, true) ? (h5.f) this.f1764c.getValue() : m0Var.compileStatement(b());
    }

    public abstract String b();

    public final void c(h5.f statement) {
        kotlin.jvm.internal.m.f(statement, "statement");
        if (statement == ((h5.f) this.f1764c.getValue())) {
            this.f1763b.set(false);
        }
    }
}
