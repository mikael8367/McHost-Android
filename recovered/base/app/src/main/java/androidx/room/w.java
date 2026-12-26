package androidx.room;

import cf.hj;
import com.google.android.gms.internal.ads.zu;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zu f1758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f1759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f1760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f1761d;

    public w(zu observer, int[] tableIds, String[] tableNames) {
        kotlin.jvm.internal.m.f(observer, "observer");
        kotlin.jvm.internal.m.f(tableIds, "tableIds");
        kotlin.jvm.internal.m.f(tableNames, "tableNames");
        this.f1758a = observer;
        this.f1759b = tableIds;
        this.f1760c = tableNames;
        if (tableIds.length != tableNames.length) {
            throw new IllegalStateException("Check failed.");
        }
        this.f1761d = !(tableNames.length == 0) ? hj.r(tableNames[0]) : wf.v.f35062a;
    }
}
