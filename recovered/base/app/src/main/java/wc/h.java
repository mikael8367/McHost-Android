package wc;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends GeneratedMessageLite.Builder implements MessageLiteOrBuilder {
    public final boolean h() {
        return ((j) this.instance).p();
    }

    public final void i(Map map) {
        copyOnWrite();
        j.j((j) this.instance).putAll(map);
    }

    public final void j(b bVar) {
        copyOnWrite();
        j.l((j) this.instance, (c) bVar.build());
    }

    public final void l(String str) {
        copyOnWrite();
        j.k((j) this.instance, str);
    }

    public final void m(l lVar) {
        copyOnWrite();
        j.i((j) this.instance, lVar);
    }

    public final void n(String str) {
        copyOnWrite();
        j.h((j) this.instance, str);
    }
}
