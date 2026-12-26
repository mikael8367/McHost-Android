package le;

import android.view.View;
import com.google.android.gms.internal.ads.mv0;
import java.util.Collections;
import java.util.Iterator;
import je.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends mv0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f26635e = new b(1);

    @Override // com.google.android.gms.internal.ads.mv0
    public final void a(boolean z2) {
        Iterator it = Collections.unmodifiableCollection(c.f26636c.f26637a).iterator();
        while (it.hasNext()) {
            ne.a aVar = ((j) it.next()).f25007e;
            if (aVar.f28454b.get() != 0) {
                f.f26641a.a(aVar.e(), "setState", z2 ? "foregrounded" : "backgrounded", aVar.f28453a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.mv0
    public final boolean b() {
        Iterator it = Collections.unmodifiableCollection(c.f26636c.f26638b).iterator();
        while (it.hasNext()) {
            View view = (View) ((j) it.next()).f25006d.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
