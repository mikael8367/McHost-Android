package hg;

import java.io.File;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import lf.e4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends wf.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f23445c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f23446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f23447e;

    public h(j jVar) {
        this.f23447e = jVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f23446d = arrayDeque;
        File rootFile = jVar.f23449a;
        if (rootFile.isDirectory()) {
            arrayDeque.push(c(rootFile));
        } else if (!rootFile.isFile()) {
            this.f35035a = 2;
        } else {
            kotlin.jvm.internal.m.f(rootFile, "rootFile");
            arrayDeque.push(new f(rootFile));
        }
    }

    @Override // wf.b
    public final void a() {
        File file;
        switch (this.f23445c) {
            case 0:
                ArrayDeque arrayDeque = (ArrayDeque) this.f23446d;
                while (true) {
                    i iVar = (i) arrayDeque.peek();
                    if (iVar == null) {
                        file = null;
                    } else {
                        File fileA = iVar.a();
                        if (fileA == null) {
                            arrayDeque.pop();
                        } else if (fileA.equals(iVar.f23448a) || !fileA.isDirectory() || arrayDeque.size() >= ((j) this.f23447e).f23453e) {
                            file = fileA;
                        } else {
                            arrayDeque.push(c(fileA));
                        }
                    }
                }
                if (file == null) {
                    this.f35035a = 2;
                } else {
                    this.f35036b = file;
                    this.f35035a = 1;
                }
                break;
            default:
                Iterator it = (Iterator) this.f23446d;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((HashSet) this.f23447e).add(next)) {
                        this.f35036b = next;
                        this.f35035a = 1;
                        break;
                    }
                }
                this.f35035a = 2;
                break;
        }
    }

    public d c(File file) {
        int iOrdinal = ((j) this.f23447e).f23450b.ordinal();
        if (iOrdinal == 0) {
            return new g(this, file);
        }
        if (iOrdinal == 1) {
            return new e(this, file);
        }
        throw new bb.m(false);
    }

    public h(Iterator source, e4 e4Var) {
        kotlin.jvm.internal.m.f(source, "source");
        this.f23446d = source;
        this.f23447e = new HashSet();
    }
}
