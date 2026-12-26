package wf;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends p {
    public static void W(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void X(List list, Comparator comparator) {
        kotlin.jvm.internal.m.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
