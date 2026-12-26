package la;

import com.google.android.gms.internal.play_billing.f0;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26576c;

    public l(Object obj) {
        super(1);
        this.f26576c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f26575b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f26575b) {
            throw new NoSuchElementException();
        }
        this.f26575b = true;
        return this.f26576c;
    }
}
