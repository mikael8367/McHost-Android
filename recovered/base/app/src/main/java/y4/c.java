package y4;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.m;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f36487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f36488b;

    public c(List topics, List list) {
        m.f(topics, "topics");
        this.f36487a = topics;
        this.f36488b = list;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        List list = this.f36487a;
        int size = list.size();
        c cVar = (c) obj;
        List r7 = (List) cVar.f36488b;
        List list2 = cVar.f36487a;
        if (size != list2.size()) {
            return false;
        }
        List r10 = (List) this.f36488b;
        return r10.size() == r7.size() && new HashSet(list).equals(new HashSet(list2)) && new HashSet((Collection) r10).equals(new HashSet((Collection) r7));
    }

    public final int hashCode() {
        return Objects.hash(this.f36487a, this.f36488b);
    }

    public final String toString() {
        return "GetTopicsResponse: Topics=" + this.f36487a + ", EncryptedTopics=" + this.f36488b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(List topics) {
        this(topics, t.f35060a);
        m.f(topics, "topics");
    }
}
