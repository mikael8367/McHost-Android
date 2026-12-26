package vc;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f34274a;

    public d() {
        this.f34274a = null;
    }

    public final Object a() {
        Object obj = this.f34274a;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean b() {
        return this.f34274a != null;
    }

    public d(Object obj) {
        if (obj != null) {
            this.f34274a = obj;
            return;
        }
        throw new NullPointerException("value for optional is empty.");
    }
}
