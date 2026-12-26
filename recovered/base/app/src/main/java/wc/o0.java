package wc;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final void h(List list) {
        copyOnWrite();
        r0.n((r0) this.instance, list);
    }

    public final void i(ArrayList arrayList) {
        copyOnWrite();
        r0.k((r0) this.instance, arrayList);
    }

    public final void j(k0 k0Var) {
        copyOnWrite();
        r0.m((r0) this.instance, k0Var);
    }

    public final void l(r0 r0Var) {
        copyOnWrite();
        r0.j((r0) this.instance, r0Var);
    }

    public final void m(HashMap map) {
        copyOnWrite();
        r0.i((r0) this.instance).putAll(map);
    }

    public final void n(Map map) {
        copyOnWrite();
        r0.l((r0) this.instance).putAll(map);
    }

    public final void o(long j, String str) {
        str.getClass();
        copyOnWrite();
        r0.i((r0) this.instance).put(str, Long.valueOf(j));
    }

    public final void p(String str) {
        copyOnWrite();
        r0.l((r0) this.instance).put("systemDeterminedForeground", str);
    }

    public final void q(long j) {
        copyOnWrite();
        r0.o((r0) this.instance, j);
    }

    public final void r(long j) {
        copyOnWrite();
        r0.p((r0) this.instance, j);
    }

    public final void s(String str) {
        copyOnWrite();
        r0.h((r0) this.instance, str);
    }
}
