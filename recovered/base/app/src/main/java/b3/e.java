package b3;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f1926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1928e;

    public /* synthetic */ e(String str, Context context, Object obj, int i4, int i10) {
        this.f1924a = i10;
        this.f1925b = str;
        this.f1926c = context;
        this.f1928e = obj;
        this.f1927d = i4;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1924a) {
            case 0:
                Object[] objArr = {(d) this.f1928e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return h.b(this.f1925b, this.f1926c, Collections.unmodifiableList(arrayList), this.f1927d);
            default:
                try {
                    return h.b(this.f1925b, this.f1926c, (List) this.f1928e, this.f1927d);
                } catch (Throwable unused) {
                    return new g(-3);
                }
        }
    }
}
