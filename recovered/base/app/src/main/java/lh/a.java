package lh;

import cf.n5;
import kotlin.jvm.internal.m;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f27833a;

    static {
        Object objI;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            m.e(property, "getProperty(...)");
            objI = r.a0(property);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        Integer num = (Integer) objI;
        f27833a = num != null ? num.intValue() : 2097152;
    }
}
