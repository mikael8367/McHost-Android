package cb;

import a6.v;
import androidx.room.z0;
import androidx.work.impl.WorkDatabase;
import com.google.android.gms.internal.ads.zu;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3111d;

    public /* synthetic */ f(int i4, Object obj, Object obj2, Object obj3) {
        this.f3108a = i4;
        this.f3109b = obj;
        this.f3110c = obj2;
        this.f3111d = obj3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f3108a) {
            case 0:
                return ((g) this.f3109b).f3112a.submit(new z0(6, (Callable) this.f3110c, (xc.c) this.f3111d));
            default:
                s5.c cVar = (s5.c) this.f3109b;
                ArrayList arrayList = (ArrayList) this.f3110c;
                String str = (String) this.f3111d;
                WorkDatabase workDatabase = cVar.f31990e;
                arrayList.addAll(((zu) workDatabase.workTagDao()).m(str));
                return ((v) workDatabase.workSpecDao()).j(str);
        }
    }
}
