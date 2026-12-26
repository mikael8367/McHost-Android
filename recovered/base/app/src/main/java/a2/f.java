package a2;

import af.a3;
import cf.jg;
import com.google.android.gms.common.api.Scope;
import java.net.NetworkInterface;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ f f76b = new f(6);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f f77c = new f(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78a;

    public /* synthetic */ f(int i4) {
        this.f78a = i4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i4;
        switch (this.f78a) {
            case 0:
                return jg.i(Integer.valueOf(((e) obj).f73b), Integer.valueOf(((e) obj2).f73b));
            case 1:
                return jg.i(Long.valueOf(((a3) obj2).f423i), Long.valueOf(((a3) obj).f423i));
            case 2:
                return jg.i((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 3:
                return jg.i((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 4:
                return jg.i(((e5.i) obj).f20700a, ((e5.i) obj2).f20700a);
            case 5:
                return jg.i(((e5.k) obj).f20712a, ((e5.k) obj2).f20712a);
            case 6:
                return ((Scope) obj).f5935b.compareTo(((Scope) obj2).f5935b);
            case 7:
                return ((Scope) obj).f5935b.compareTo(((Scope) obj2).f5935b);
            case 8:
                Map.Entry entry = (Map.Entry) obj;
                Map.Entry entry2 = (Map.Entry) obj2;
                Objects.requireNonNull(entry);
                Objects.requireNonNull(entry2);
                Comparable comparable = (Comparable) entry.getKey();
                Comparable comparable2 = (Comparable) entry2.getKey();
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            case 9:
                return jg.i(((qh.f) obj).f31197a, ((qh.f) obj2).f31197a);
            case 10:
                return ((th.c) obj).f33026a - ((th.c) obj2).f33026a;
            case 11:
                NetworkInterface networkInterface = (NetworkInterface) obj;
                String name = networkInterface.getName();
                kotlin.jvm.internal.m.e(name, "getName(...)");
                int i10 = 0;
                if (sg.r.Y(name, "wlan", false)) {
                    i4 = 0;
                } else {
                    String name2 = networkInterface.getName();
                    kotlin.jvm.internal.m.e(name2, "getName(...)");
                    if (sg.r.Y(name2, "ap", false)) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                }
                Integer numValueOf = Integer.valueOf(i4);
                NetworkInterface networkInterface2 = (NetworkInterface) obj2;
                String name3 = networkInterface2.getName();
                kotlin.jvm.internal.m.e(name3, "getName(...)");
                if (!sg.r.Y(name3, "wlan", false)) {
                    String name4 = networkInterface2.getName();
                    kotlin.jvm.internal.m.e(name4, "getName(...)");
                    if (!sg.r.Y(name4, "ap", false)) {
                        i10 = 1;
                    }
                }
                return jg.i(numValueOf, Integer.valueOf(i10));
            case 12:
                return jg.i(Long.valueOf(((xe.g) obj).f35957d), Long.valueOf(((xe.g) obj2).f35957d));
            case 13:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 14:
                return jg.i(Long.valueOf(((xe.g) obj).f35956c), Long.valueOf(((xe.g) obj2).f35956c));
            default:
                return jg.i(Long.valueOf(((ze.l) obj2).f37350d), Long.valueOf(((ze.l) obj).f37350d));
        }
    }
}
