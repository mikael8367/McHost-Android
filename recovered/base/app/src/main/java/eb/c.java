package eb;

import android.util.Log;
import androidx.room.z0;
import cd.e;
import com.google.android.gms.internal.ads.ed;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final nb.c f20843a;

    public c(nb.c cVar) {
        this.f20843a = cVar;
    }

    public final void a(cd.d dVar) {
        nb.c cVar = this.f20843a;
        HashSet hashSet = dVar.f3168a;
        ArrayList arrayList = new ArrayList(n.T(hashSet, 10));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            cd.c cVar2 = (cd.c) ((e) it.next());
            String str = cVar2.f3163b;
            String str2 = cVar2.f3165d;
            String strSubstring = cVar2.f3166e;
            String str3 = cVar2.f3164c;
            long j = cVar2.f3167f;
            oj.a aVar = jb.n.f24947a;
            if (strSubstring.length() > 256) {
                strSubstring = strSubstring.substring(0, 256);
            }
            arrayList.add(new jb.b(str, str2, strSubstring, str3, j));
        }
        synchronized (((ed) cVar.f28449f)) {
            try {
                if (((ed) cVar.f28449f).b(arrayList)) {
                    ((ib.d) cVar.f28446c).f23722b.a(new z0(18, cVar, ((ed) cVar.f28449f).a()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Updated Crashlytics Rollout State", null);
        }
    }
}
